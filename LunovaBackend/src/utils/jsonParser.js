/**
 * Safely parses JSON strings produced by AI models, removing markdown decorators.
 */
exports.parseSecureJSON = (inputString) => {
    try {
        // Remove markdown backticks and possible "json" language specifier
        const cleanJson = inputString.replace(/```json/gi, '').replace(/```/g, '').trim();
        return JSON.parse(cleanJson);
    } catch (parseError) {
        console.error('JSON Parsing Error on AI output:', parseError);
        throw new Error('Failed to parse the AI generated content into valid JSON.');
    }
};
