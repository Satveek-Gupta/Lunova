const { User } = require('../models/sqliteModels');
const jwt = require('jsonwebtoken');

const signAccessToken = (userId) => {
    return jwt.sign({ id: userId }, process.env.JWT_SECRET, {
        expiresIn: process.env.JWT_EXPIRES_IN || '24h'
    });
};

const signRefreshToken = (userId) => {
    return jwt.sign({ id: userId }, process.env.JWT_REFRESH_SECRET, {
        expiresIn: process.env.JWT_REFRESH_EXPIRES_IN || '7d'
    });
};

exports.signup = async (req, res, next) => {
    try {
        const { email, password } = req.body;

        if (!email || !password) {
            return res.status(400).json({ status: 'error', message: 'Email and password are required.' });
        }

        const existingUser = await User.findByEmail(email);
        if (existingUser) {
            return res.status(409).json({ status: 'error', message: 'User already exists.' });
        }

        const user = await User.create(email, password); 

        const accessToken = signAccessToken(user.id);
        const refreshToken = signRefreshToken(user.id);

        res.status(201).json({
            status: 'success',
            data: {
                user: { id: user.id, email: user.email, created_at: user.created_at }
            },
            token: accessToken,
            refreshToken
        });
    } catch (error) {
        next(error);
    }
};

exports.login = async (req, res, next) => {
    try {
        const { email, password } = req.body;

        if (!email || !password) {
            return res.status(400).json({ status: 'error', message: 'Email and password are required.' });
        }

        const user = await User.findByEmail(email);
        if (!user || !(await User.validatePassword(user, password))) {
            return res.status(401).json({ status: 'error', message: 'Invalid credentials.' });
        }

        const accessToken = signAccessToken(user.id);
        const refreshToken = signRefreshToken(user.id);

        res.status(200).json({
            status: 'success',
            data: {
                user: { id: user.id, email: user.email, created_at: user.created_at }
            },
            token: accessToken,
            refreshToken
        });
    } catch (error) {
        next(error);
    }
};
