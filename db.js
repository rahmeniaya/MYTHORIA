const { DatabaseSync } = require('node:sqlite');
const fs = require('node:fs');

fs.mkdirSync('data', { recursive: true });
const db = new DatabaseSync(process.env.DB_FILE || 'data/combat.db');
db.exec(`CREATE TABLE IF NOT EXISTS battles (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  characterId INTEGER NOT NULL, monsterId INTEGER NOT NULL,
  characterDamage INTEGER NOT NULL, monsterDamage INTEGER NOT NULL,
  result TEXT NOT NULL, battleDate TEXT NOT NULL
)`);
module.exports = db;
