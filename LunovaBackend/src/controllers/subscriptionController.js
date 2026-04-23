const { Subscription } = require('../models');

exports.upgrade = async (req, res, next) => {
    try {
        const userId = req.user.id;
        const { plan } = req.body;

        if (plan !== 'pro') {
            return res.status(400).json({ status: 'error', message: 'Target plan unidentifiable. Dummy logic mandates "pro" upgrade string.' });
        }

        // Configure transient 30-day timeline cleanly binding into database timestamp objects
        const expiresAt = new Date();
        expiresAt.setDate(expiresAt.getDate() + 30);

        // Execute Upsert flow ensuring UUID relationships seamlessly track
        let subscription = await Subscription.findOne({ where: { user_id: userId } });
        
        if (subscription) {
            subscription.plan = 'pro';
            subscription.status = 'active';
            subscription.expires_at = expiresAt;
            await subscription.save();
        } else {
            subscription = await Subscription.create({
                user_id: userId,
                plan: 'pro',
                status: 'active',
                expires_at: expiresAt
            });
        }

        res.status(200).json({
            status: 'success',
            message: 'Tier successfully upgraded to Pro!',
            data: {
                plan: subscription.plan,
                expires_at: subscription.expires_at
            }
        });

    } catch (error) {
        next(error);
    }
};

exports.getStatus = async (req, res, next) => {
    try {
        const userId = req.user.id;
        const subscription = await Subscription.findOne({ where: { user_id: userId } });
        
        // Define base variables gracefully assuming user has no DB entry (defaulting mapping to Free)
        let plan = 'free';
        let status = 'active';
        let remaining_days = 0;

        if (subscription) {
            plan = subscription.plan;
            status = subscription.status;

            if (subscription.expires_at) {
                const now = new Date();
                const expiry = new Date(subscription.expires_at);
                const diffTime = expiry - now;
                remaining_days = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
                
                // Force passive tier downgrade if chronos-time limit bounds are violated
                if (remaining_days <= 0 && plan === 'pro') {
                    plan = 'free';
                    subscription.plan = 'free';
                    subscription.status = 'inactive';
                    await subscription.save();
                    remaining_days = 0;
                }
            }
        }

        res.status(200).json({
            status: 'success',
            data: {
                plan,
                status,
                remaining_days
            }
        });

    } catch (error) {
        next(error);
    }
};
