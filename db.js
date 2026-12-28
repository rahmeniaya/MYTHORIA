const { DatabaseSync } = require('node:sqlite');
const fs = require('node:fs');

fs.mkdirSync('data', { recursive: true });
const db = new DatabaseSync(process.env.DB_FILE || 'data/monster.db');
db.exec(`CREATE TABLE IF NOT EXISTS monsters (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  name TEXT NOT NULL, type TEXT NOT NULL,
  health INTEGER NOT NULL, attack INTEGER NOT NULL, defense INTEGER NOT NULL,
  difficulty TEXT NOT NULL
)`);
module.exports = db;
