const express = require('express');
const subscriptionController = require('../controllers/subscriptionController');
const { protect } = require('../middlewares/authMiddleware');

const router = express.Router();

router.post('/upgrade', protect, subscriptionController.upgrade);
router.get('/status', protect, subscriptionController.getStatus);

module.exports = router;
