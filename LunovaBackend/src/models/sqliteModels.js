const { getDB } = require('../config/db');
const bcrypt = require('bcryptjs');

const User = {
    async findByEmail(email) {
        const db = getDB();
        return await db.get('SELECT * FROM users WHERE email = ?', [email]);
    },

    async findById(id) {
        const db = getDB();
        return await db.get('SELECT * FROM users WHERE id = ?', [id]);
    },

    async create(email, password) {
        const db = getDB();
        const salt = await bcrypt.genSalt(10);
        const hash = await bcrypt.hash(password, salt);
        
        const result = await db.run(
            'INSERT INTO users (email, password_hash) VALUES (?, ?)',
            [email, hash]
        );
        
        return await this.findById(result.lastID);
    },

    async validatePassword(user, password) {
        return await bcrypt.compare(password, user.password_hash);
    }
};

const Design = {
    async create(data) {
        const db = getDB();
        const { user_id, input_image_url, generated_image_url, metadata } = data;
        
        const result = await db.run(
            'INSERT INTO designs (user_id, input_image_url, generated_image_url, metadata) VALUES (?, ?, ?, ?)',
            [user_id, input_image_url, generated_image_url, JSON.stringify(metadata)]
        );
        
        return result.lastID;
    },

    async findByUserId(user_id) {
        const db = getDB();
        const rows = await db.all('SELECT * FROM designs WHERE user_id = ? ORDER BY created_at DESC', [user_id]);
        return rows.map(row => ({
            ...row,
            metadata: JSON.parse(row.metadata)
        }));
    },

    async countSince(user_id, date) {
        const db = getDB();
        const result = await db.get(
            'SELECT COUNT(*) as count FROM designs WHERE user_id = ? AND created_at >= ?',
            [user_id, date.toISOString()]
        );
        return result.count;
    }
};

module.exports = { User, Design };
