const express = require('express');
const rateLimit = require('express-rate-limit');
const authController = require('../controllers/authController');
const { validateRequest, signupSchema, loginSchema } = require('../middlewares/validationMiddleware');

const router = express.Router();

// Enforce strict algorithmic rate limiting mitigating remote dictionary attacks
const authLimiter = rateLimit({
    windowMs: 15 * 60 * 1000, 
    max: 10, 
    message: { status: 'error', message: 'Rate Limit Exhausted: Origin flagged. Try again in 15 minutes.' },
    standardHeaders: true, 
    legacyHeaders: false, 
});

router.post('/signup', authLimiter, validateRequest(signupSchema), authController.signup);
router.post('/login', authLimiter, validateRequest(loginSchema), authController.login);





module.exports = router;
