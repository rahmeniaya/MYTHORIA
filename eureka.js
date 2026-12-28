// Minimal Eureka client using Eureka's REST API
const EUREKA = process.env.EUREKA_URL; // e.g. http://eureka-server:8761/eureka
const HOST = process.env.HOSTNAME_SERVICE || 'localhost';
const JSON_HEADERS = { 'Content-Type': 'application/json', Accept: 'application/json' };

async function register(name, port) {
  if (!EUREKA) return; // running without Eureka
  const app = name.toUpperCase();
  const id = `${HOST}:${name}:${port}`;
  const body = JSON.stringify({ instance: {
    instanceId: id, app, hostName: HOST, ipAddr: HOST, vipAddress: name, status: 'UP',
    port: { $: port, '@enabled': 'true' },
    healthCheckUrl: `http://${HOST}:${port}/actuator/health`,
    dataCenterInfo: { '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo', name: 'MyOwn' }
  } });
  const send = () => fetch(`${EUREKA}/apps/${app}`, { method: 'POST', headers: JSON_HEADERS, body });
  const beat = async () => {
    try {
      const r = await fetch(`${EUREKA}/apps/${app}/${id}`, { method: 'PUT' });
      if (r.status === 404) await send(); // Eureka restarted or not registered yet
    } catch (e) { console.warn('Eureka unreachable:', e.message); }
  };
  await send().catch(e => console.warn('Eureka unreachable:', e.message));
  setInterval(beat, 30000);
}

async function resolve(name, fallbackUrl) {
  if (!EUREKA) return fallbackUrl;
  const r = await fetch(`${EUREKA}/apps/${name.toUpperCase()}`, { headers: JSON_HEADERS, signal: AbortSignal.timeout(2000) });
  if (!r.ok) throw new Error(`${name} not found in Eureka`);
  const list = [].concat((await r.json()).application.instance).filter(i => i.status === 'UP');
  if (!list.length) throw new Error(`no ${name} instance is UP`);
  const i = list[Math.floor(Math.random() * list.length)];
  return `http://${i.hostName}:${i.port.$}`;
}

module.exports = { register, resolve };
