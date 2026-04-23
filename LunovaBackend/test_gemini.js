require('dotenv').config();
const geminiService = require('./src/services/geminiService');

(async () => {
    try {
        const result = await geminiService.generateInteriorDesign({
            image_url: "https://d27nuo3otjhesz.cloudfront.net/sample.jpg",
            room_type: "Living Room",
            style: "Modern",
            color_palette: "#FFFFFF",
            budget: 7800.0,
            description: "clean look"
        });
        console.log("SUCCESS:", result);
    } catch (e) {
        console.error("ERROR:", e);
    }
})();
