const path = require('path');

exports.uploadFile = async (req, res, next) => {
    try {
        if (!req.file) {
            return res.status(400).json({ 
                status: 'error', 
                message: 'No file uploaded.' 
            });
        }

        // Construct the accessible local URL
        // Based on Step 9, we assume localhost:5000 or the provided server port
        const protocol = req.protocol;
        const host = req.get('host');
        const fileUrl = `${protocol}://${host}/uploads/${req.file.filename}`;

        res.status(200).json({
            status: 'success',
            file_url: fileUrl
        });

    } catch (error) {
        next(error);
    }
};

// Bridging older method if still needed for some parts of the app
exports.getPresignedUrl = async (req, res) => {
    res.status(501).json({ 
        status: 'error', 
        message: 'Presigned URLs are deprecated in this local refactor. Use direct multipart /upload instead.' 
    });
};
