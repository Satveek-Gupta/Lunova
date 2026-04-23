const express = require('express');
const cors = require('cors');
const helmet = require('helmet');
const morgan = require('morgan');

const routes = require('./routes');
const errorHandler = require('./middlewares/errorHandler');

const { globalLimiter, xssSanitizer } = require('./middlewares/security');

// Initialize express app
const app = express();

// Serve static files for local storage
app.use("/uploads", express.static("uploads"));
app.use("/designs", express.static("designs"));

// 1. GLOBAL SECURITY MIDDLEWARES
// Security headers enforcing strict HTTP limits bounding Content-Type protocols and isolating frame execution
app.use(helmet());

// Cross-Origin Resource Sharing isolated bounds
app.use(cors({
    origin: '*', // Ideally maps exactly to your App domain or mobile hooks in direct production 
    methods: ['GET', 'POST', 'PUT', 'DELETE', 'OPTIONS'],
    allowedHeaders: ['Content-Type', 'Authorization']
}));

// Apply Volumetric limiter broadly onto the v1 namespace mitigating sweeping crawler strikes
app.use('/v1', globalLimiter);

// 2. PAYLOAD BOUNDARY
// Hard clamping payload buffer mapping strictly to 10kb defeating structural memory exhaustions (JSON Bomb / DoS attacks)
app.use(express.json({ limit: '10kb' }));
app.use(express.urlencoded({ extended: true, limit: '10kb' }));

// Sanitize intercepted JSON blocks neutralizing remote XSS injection vectors instantly 
app.use(xssSanitizer);

// HTTP request logger
if (process.env.NODE_ENV === 'development') {
    app.use(morgan('dev'));
}

// 2. ROOT ENDPOINT (Health check)
app.get('/health', (req, res) => {
    res.status(200).json({
        status: 'success',
        message: 'Lunova Interiors API is running smoothly.',
        timestamp: new Date().toISOString()
    });
});

// 3. API ROUTES
app.use('/v1', routes);
app.use('/', routes); // Support for Android BASE_URL without /v1 prefix

// 4. UNHANDLED ROUTES & 404 HANDLER
app.all('*', (req, res, next) => {
    res.status(404).json({
        status: 'error',
        message: `Can't find ${req.originalUrl} on this server!`
    });
});

// 5. GLOBAL ERROR HANDLER
app.use(errorHandler);

module.exports = app;
