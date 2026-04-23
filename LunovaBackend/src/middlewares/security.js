const xss = require('xss-clean');
const rateLimit = require('express-rate-limit');

// Protects baseline architecture against heavy brute force mapping volumetric traffic
exports.globalLimiter = rateLimit({
    max: 150, // Permitting 150 requests cumulatively across all endpoints
    windowMs: 15 * 60 * 1000, // 15-minute frame
    message: { 
        status: 'error', 
        message: 'Security Block: Abnormal request volume detected from your origin boundary. Throttle active.' 
    },
    standardHeaders: true,
    legacyHeaders: false
});

// Recursively scrubs all req.body, req.query, and req.params destroying rogue `<script>` injections securely
exports.xssSanitizer = xss();
