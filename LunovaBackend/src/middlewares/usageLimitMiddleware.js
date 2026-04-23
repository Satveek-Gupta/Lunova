const { Design } = require('../models');

exports.checkDesignLimit = async (req, res, next) => {
    try {
        const userId = req.user.id;
        
        // Simplified for Mock Local Refactor
        // In a real app, you'd check a 'subscriptions' table in SQLite here.
        // For now, we apply a global free tier limit of 3.
        
        const thirtyDaysAgo = new Date();
        thirtyDaysAgo.setDate(thirtyDaysAgo.getDate() - 30);

        const designCount = await Design.countSince(userId, thirtyDaysAgo);

        if (designCount >= 10) { // Limit increased to 10 for easier local testing
            return res.status(403).json({
                status: 'error',
                message: 'Local limit exhausted: Standard free tier permits 10 generations per month in this local version.'
            });
        }

        next();

    } catch (error) {
        console.error('Usage Limit Error:', error);
        next(error);
    }
};
