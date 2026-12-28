const express = require('express');
const db = require('./db');
const eureka = require('./eureka');
const simulate = require('./combat');
const { characters, monsters } = require('./clients');

const app = express();
app.use(express.json());
const PORT = Number(process.env.PORT || 8085);
const find = id => db.prepare('SELECT * FROM battles WHERE id = ?').get(Number(id));

app.post('/api/battles', async (req, res) => {
  const { characterId, monsterId } = req.body || {};
  if (![characterId, monsterId].every(n => Number.isInteger(n) && n > 0))
    return res.status(400).json({ error: 'characterId and monsterId must be positive integers' });

  let character, monster;
  try {
    character = await characters.fire(characterId);
    monster = await monsters.fire(monsterId);
  } catch (e) {
    console.warn(e.message);
    if (e.status === 404) return res.status(404).json({ error: 'Character or monster not found' });
    return res.status(503).json({ error: 'Battle simulation is temporarily unavailable' });
  }
  // never save an incomplete battle
  const stats = [character, monster].flatMap(x => [x.health, x.attack, x.defense]);
  if (!stats.every(Number.isFinite))
    return res.status(503).json({ error: 'Incomplete statistics received' });

  const b = simulate(character, monster);
  const r = db.prepare(`INSERT INTO battles
    (characterId, monsterId, characterDamage, monsterDamage, result, battleDate) VALUES (?,?,?,?,?,?)`)
    .run(characterId, monsterId, b.characterDamage, b.monsterDamage, b.result, new Date().toISOString());
  res.status(201).json(find(r.lastInsertRowid));
});
app.get('/api/battles', (req, res) => res.json(db.prepare('SELECT * FROM battles ORDER BY id DESC').all()));
app.get('/api/battles/character/:id', (req, res) =>
  res.json(db.prepare('SELECT * FROM battles WHERE characterId = ? ORDER BY id DESC').all(Number(req.params.id))));
app.get('/api/battles/:id', (req, res) => {
  const b = find(req.params.id);
  return b ? res.json(b) : res.status(404).json({ error: 'Battle not found' });
});
app.get('/actuator/health', (req, res) => res.json({ status: 'UP' }));

app.listen(PORT, () => {
  console.log(`battle-service on ${PORT}`);
  eureka.register('battle-service', PORT);
});
