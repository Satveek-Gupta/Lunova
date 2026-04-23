require('dotenv').config();
const http = require('http');
const app = require('./app');
const { initDB } = require('./config/db');

const PORT = process.env.PORT || 3000;
const server = http.createServer(app);

// Graceful Shutdown Variables
let isShuttingDown = false;

// Initialize Server and Database Connection
const startServer = async () => {
    try {
        // Initialize SQLite Database
        await initDB();

        // Start listening
        server.listen(PORT, '0.0.0.0', () => {
            console.log(`🚀 Lunova Backend server is running on port ${PORT}`);
            console.log(`🌐 Environment: ${process.env.NODE_ENV}`);
        });

    } catch (error) {
        console.error('❌ Unable to connect to the database:', error);
        process.exit(1);
    }
};

startServer();

// Handling unhandled exceptions and rejections
process.on('unhandledRejection', (reason, promise) => {
    console.error('🚨 Unhandled Rejection at:', promise, 'reason:', reason);
    // Suggestion: Send to error tracking service (e.g. Sentry) here
});

process.on('uncaughtException', (error) => {
    console.error('🚨 Uncaught Exception thrown:', error);
    process.exit(1);
});
