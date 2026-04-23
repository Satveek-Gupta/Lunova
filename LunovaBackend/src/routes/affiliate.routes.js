const express = require('express');
const affiliateController = require('../controllers/affiliateController');
const { protect } = require('../middlewares/authMiddleware');

const router = express.Router();

// Maps click tracking telemetrics natively mapping directly behind secured auth instances avoiding botnet spam 
router.post('/click', protect, affiliateController.trackClick);

module.exports = router;
