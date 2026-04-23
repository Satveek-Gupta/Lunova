const express = require('express');
const designController = require('../controllers/designController');
const { protect } = require('../middlewares/authMiddleware');
const { checkDesignLimit } = require('../middlewares/usageLimitMiddleware');
const { validateRequest, designGenerateSchema } = require('../middlewares/validationMiddleware');

const router = express.Router();

// Design generation securely routed bounding Auth → Usage Limits → Input Schemas → Execution Core
router.post('/generate', protect, checkDesignLimit, validateRequest(designGenerateSchema), designController.generateDesign);

module.exports = router;
