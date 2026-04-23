const fs = require('fs');
const path = require('path');
const mockDesigns = require('../../mockData/designs');

const templatesDir = path.join(__dirname, '../../mockData/templates');
const designsDir = path.join(__dirname, '../../designs');

// Ensure designs directory exists
if (!fs.existsSync(designsDir)) {
    fs.mkdirSync(designsDir, { recursive: true });
}

exports.getMockDesign = async (room_type, style) => {
    const typeKey = room_type.toLowerCase().replace(/\s+/g, '_');
    const styleKey = style.toLowerCase();

    let templateList = mockDesigns[typeKey] ? mockDesigns[typeKey][styleKey] : null;

    // Fallback logic
    if (!templateList) {
        // Try to get any style for this room type
        if (mockDesigns[typeKey]) {
            const styles = Object.keys(mockDesigns[typeKey]);
            templateList = mockDesigns[typeKey][styles[0]];
        } else {
            // Ultimate fallback to first available type and style
            const types = Object.keys(mockDesigns);
            const styles = Object.keys(mockDesigns[types[0]]);
            templateList = mockDesigns[types[0]][styles[0]];
        }
    }

    // Randomly select image from the list
    const templateName = templateList[Math.floor(Math.random() * templateList.length)];
    const templatePath = path.join(templatesDir, templateName);

    // Create unique filename for "generated" design
    const uniqueName = `generated-${Date.now()}-${templateName}`;
    const destinationPath = path.join(designsDir, uniqueName);

    // Simulate generation by copying the template
    if (fs.existsSync(templatePath)) {
        fs.copyFileSync(templatePath, destinationPath);
    } else {
        throw new Error(`Template ${templateName} not found at ${templatePath}`);
    }

    return {
        urlPath: `designs/${uniqueName}`,
        templateName
    };
};
