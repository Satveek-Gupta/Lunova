const express = require('express');
const router = express.Router();

// Individual route imports would normally go here
const authRoutes = require('./auth.routes');
const uploadRoutes = require('./upload.routes');
const designRoutes = require('./design.routes');
const subscriptionRoutes = require('./subscription.routes');
const affiliateRoutes = require('./affiliate.routes');

router.use('/auth', authRoutes);
router.use('/upload', uploadRoutes);
router.use('/design', designRoutes);
router.use('/subscription', subscriptionRoutes);
router.use('/affiliate', affiliateRoutes);

router.get('/config-test', (req, res) => {
    res.json({ message: 'v1 Routes configured correctly!' });
});

module.exports = router;
