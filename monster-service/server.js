const express = require('express');
const db = require('./db');
const eureka = require('./eureka');

const app = express();
app.use(express.json());
const PORT = Number(process.env.PORT || 8083);
const FIELDS = ['name', 'type', 'health', 'attack', 'defense', 'difficulty'];

function validate(m = {}) {
  for (const f of ['name', 'type', 'difficulty'])
    if (typeof m[f] !== 'string' || !m[f].trim()) return `${f} is required`;
  if (!Number.isInteger(m.health) || m.health <= 0) return 'health must be a positive integer';
  for (const f of ['attack', 'defense'])
    if (!Number.isInteger(m[f]) || m[f] < 0) return `${f} must be an integer >= 0`;
  return null;
}
const find = id => db.prepare('SELECT * FROM monsters WHERE id = ?').get(Number(id));
const notFound = res => res.status(404).json({ error: 'Monster not found' });

app.post('/api/monsters', (req, res) => {
  const error = validate(req.body);
  if (error) return res.status(400).json({ error });
  const r = db.prepare(`INSERT INTO monsters (${FIELDS}) VALUES (?,?,?,?,?,?)`)
    .run(...FIELDS.map(f => req.body[f]));
  res.status(201).json(find(r.lastInsertRowid));
});
app.get('/api/monsters', (req, res) => res.json(db.prepare('SELECT * FROM monsters').all()));
app.get('/api/monsters/:id', (req, res) => {
  const m = find(req.params.id);
  return m ? res.json(m) : notFound(res);
});
app.put('/api/monsters/:id', (req, res) => {
  if (!find(req.params.id)) return notFound(res);
  const error = validate(req.body);
  if (error) return res.status(400).json({ error });
  db.prepare(`UPDATE monsters SET ${FIELDS.map(f => `${f} = ?`)} WHERE id = ?`)
    .run(...FIELDS.map(f => req.body[f]), Number(req.params.id));
  res.json(find(req.params.id));
});
app.delete('/api/monsters/:id', (req, res) => {
  const r = db.prepare('DELETE FROM monsters WHERE id = ?').run(Number(req.params.id));
  return r.changes ? res.status(204).end() : notFound(res);
});
app.get('/actuator/health', (req, res) => res.json({ status: 'UP' }));

app.listen(PORT, () => {
  console.log(`monster-service on ${PORT}`);
  eureka.register('monster-service', PORT);
});
