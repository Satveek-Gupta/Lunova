# 🌌 Lunova Interiors - Core API Engine

This repository maps the entire production-ready Node.js backend executing scalable integrations for the Lunova Interiors Android Application.

## ⚡ Deployment & Startup

### 1. Database Prerequisite (PostgreSQL)
Ensure you have a live **PostgreSQL** engine running on port `5432` (`127.0.0.1` locally or AWS RDS via production bounds). 
*Note:* The server will **crash** with `ECONNREFUSED` if PostgreSQL isn't detected by the ORM on startup mapping to the `.env` identifiers!

### 2. Environment Verification
Ensure your root `.env` reflects exact credentials matching your targets:
```bash
DB_HOST=127.0.0.1
DB_USER=postgres
DB_PASSWORD=your_password
DB_NAME=lunova_db
# ... plus your AWS and Gemini integrations
```

### 3. Initialize the Core Database Schema
Run the custom Sequelize synchronizer bridging PostgreSQL into our internal application model structures securely:
```bash
npm run db:migrate
```

### 4. Ignite the Backend
```bash
npm run dev
```
The console will verify `Database connected successfully` and bind explicitly to port `3000` (or the ENV target).

---

## 🛡 Security Defenses Inherited
- **JSON Bounds:** Block payloads over `10kb`.
- **Global Rate Limiting:** Soft IP lockdowns limiting `150` non-Auth requests identically across all API gateways per rolling 15 minutes. Auth endpoints clamped down strictly to `10`.
- **Dynamic XSS Scrubbing:** Neutralizes script insertions natively inside requests mapped securely prior to validation layers.
- **Deep Input Isolation:** Joi securely verifies logic parameters isolating remote JSON collisions instantly throwing 400 Bad Request.

---

## 🛠 Testing Guide
Simply open **Postman** and import `lunova-api-collection.json` located dynamically in the root. 
1. Use **Signup Sequence** entirely natively. 
2. Copy the resulting `"token"` map string.
3. Paste it directly into the collection's centralized `Variables` tab under `accessToken`.
4. Fire the **Design Generative Pipelines**. (NOTE: Make sure to upgrade your dummy tier bounds using `/subscription/upgrade` when triggering limits!)
