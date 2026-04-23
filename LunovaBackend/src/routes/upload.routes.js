const express = require('express');
const uploadController = require('../controllers/uploadController');
const { protect } = require('../middlewares/authMiddleware');
const upload = require('../middlewares/upload');

const router = express.Router();

// New multipart upload route
router.post('/', protect, upload.single('image'), uploadController.uploadFile);

// Legacy bridge
router.post('/presigned-url', protect, uploadController.getPresignedUrl);
router.get('/presigned-url', protect, uploadController.getPresignedUrl);

module.exports = router;
