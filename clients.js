// Equivalent of OpenFeign + Resilience4j: fetch with timeout + opossum circuit breaker
const CircuitBreaker = require('opossum');
const eureka = require('./eureka');

function client(service, path, fallbackUrl) {
  const call = async id => {
    const base = await eureka.resolve(service, fallbackUrl);
    const r = await fetch(`${base}${path}/${id}`, { signal: AbortSignal.timeout(2000) });
    if (!r.ok) throw Object.assign(new Error(`${service} answered ${r.status}`), { status: r.status });
    return r.json();
  };
  return new CircuitBreaker(call, {
    timeout: 3000,
    errorThresholdPercentage: 50,
    volumeThreshold: 5,
    resetTimeout: 10000,
    errorFilter: e => e.status === 404 // "not found" is not an outage
  });
}

module.exports = {
  characters: client('character-service', '/api/characters', process.env.CHARACTER_URL || 'http://localhost:8082'),
  monsters: client('monster-service', '/api/monsters', process.env.MONSTER_URL || 'http://localhost:8083')
};
