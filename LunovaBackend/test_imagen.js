require('dotenv').config();
const { GoogleGenerativeAI } = require('@google/generative-ai');

(async () => {
    try {
        const genAI = new GoogleGenerativeAI(process.env.GEMINI_API_KEY);
        const model = genAI.getGenerativeModel({ model: "imagen-4.0-generate-001" });
        
        const result = await model.generateImages({
            prompt: "A beautiful modern living room interior design",
            numberOfImages: 1,
            outputMimeType: "image/jpeg"
        });
        
        console.log("SUCCESS");
        // Output image uri or byte string length to confirm it works
        const images = result.images;
        if(images && images.length > 0) {
            console.log("Image 0 buffer length:", images[0].image.length);
        }
    } catch (e) {
        console.error("ERROR:");
        console.error(e);
    }
})();
