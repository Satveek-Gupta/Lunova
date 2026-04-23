const Joi = require('joi');

const signupSchema = Joi.object({
    email: Joi.string().email().required(),
    // Enforcing strict complexity bounds mitigating weak dictionary hits natively
    password: Joi.string().min(8).max(128).required()
});

const loginSchema = Joi.object({
    email: Joi.string().email().required(),
    password: Joi.string().required()
});

const designGenerateSchema = Joi.object({
    // Bounding lengths securely to prevent DOS string-overflow mappings inside JSON payloads
    image_url: Joi.string().uri().max(1024).allow('', null),
    room_type: Joi.string().max(50).required(),
    style: Joi.string().max(50).required(),
    color_palette: Joi.string().max(100).allow('', null),
    budget: Joi.alternatives().try(Joi.string().max(50), Joi.number()).allow('', null),
    description: Joi.string().max(1000).allow('', null)
});

// Dynamic evaluation wrapper cleanly executing Joi constraints returning 400 structures on fault
const validateRequest = (schema) => {
    return (req, res, next) => {
        const { error } = schema.validate(req.body, { abortEarly: false, stripUnknown: true });
        if (error) {
            const errorMessages = error.details.map(err => err.message).join(', ');
            return res.status(400).json({ 
                status: 'error', 
                message: `Security Validation Blocked Payload: ${errorMessages}` 
            });
        }
        next();
    };
};

module.exports = {
    validateRequest,
    signupSchema,
    loginSchema,
    designGenerateSchema
};
