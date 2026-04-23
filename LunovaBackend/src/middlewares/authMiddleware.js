const jwt = require('jsonwebtoken');

exports.protect = async (req, res, next) => {
    try {
        let token;
        
        // Isolate Bearer injection out of authorization header payload securely
        if (req.headers.authorization && req.headers.authorization.startsWith('Bearer')) {
            token = req.headers.authorization.split(' ')[1];
        }

        if (!token) {
            return res.status(401).json({
                status: 'error',
                message: 'Unauthenticated origin. Please supply a valid JWT bearer token to access this gateway.'
            });
        }

        // Deep verification resolving against asymmetric environment secrets
        const decoded = jwt.verify(token, process.env.JWT_SECRET);

        // Bind transient user session explicitly into HTTP execution sequence
        req.user = decoded;
        next();
    } catch (error) {
        // Falls sequentially into our Express /errorHandler middleware trapping JWT exceptions mapping perfectly into 401s
        next(error); 
    }
};
