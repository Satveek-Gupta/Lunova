const mockDesignService = require('../services/mockDesignService');
const { Design } = require('../models/sqliteModels');

exports.generateDesign = async (req, res, next) => {
    try {
        const { image_url, room_type, style, color_palette, budget, description } = req.body;

        if (!room_type || !style) {
            return res.status(400).json({ 
                status: 'error', 
                message: 'room_type and style are required.' 
            });
        }

        // Call the Mock Design Service
        const mockResult = await mockDesignService.getMockDesign(room_type, style);

        const protocol = req.protocol;
        const host = req.get('host');
        const generatedImgUrl = `${protocol}://${host}/${mockResult.urlPath}`;

        const finalResponse = {
            generated_image_url: generatedImgUrl,
            concept: `A stylish ${style} ${room_type} designed for comfort and aesthetics with a focus on your ${color_palette || 'unique'} palette.`,
            furniture_items: [
                {
                    name: `${style} Style Sofa`,
                    price: "$200",
                    category: "sofa",
                    affiliate_link: "https://amzn.to/mock-sofa"
                },
                {
                    name: "Accent Wooden Table",
                    price: "$120",
                    category: "table",
                    affiliate_link: "https://amzn.to/mock-table"
                }
            ]
        };

        // Store result in database (designs table)
        if (req.user && req.user.id) {
            await Design.create({
                user_id: req.user.id,
                input_image_url: image_url || null,
                generated_image_url: finalResponse.generated_image_url || null,
                metadata: {
                    room_type,
                    style,
                    color_palette,
                    budget,
                    concept: finalResponse.concept,
                    furniture_count: finalResponse.furniture_items.length
                }
            });
        }

        return res.status(200).json({
            status: 'success',
            ...finalResponse
        });

    } catch (error) {
        console.error('Design Controller Error:', error);
        next(error);
    }
};
