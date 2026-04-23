const { AffiliateClick } = require('../models');

exports.trackClick = async (req, res, next) => {
    try {
        const userId = req.user.id;
        const { product_name } = req.body;

        if (!product_name) {
            return res.status(400).json({ 
                status: 'error', 
                message: 'Payload strictly requires a product_name sequence string to initiate database logging tracking bounds.' 
            });
        }

        // Binds user origin securely pushing metric log mappings directly into strict Postgres table logic 
        const clickRecord = await AffiliateClick.create({
            user_id: userId,
            product_name: product_name
            // Timestamp executes natively inside PostgreSQL dynamically mapping the current time into `createdAt` alias bounds
        });

        res.status(201).json({
            status: 'success',
            message: 'Telemetric click successfully tracked.',
            data: {
                id: clickRecord.id,
                product_name: clickRecord.product_name,
                timestamp: clickRecord.timestamp
            }
        });

    } catch (error) {
        next(error);
    }
};
