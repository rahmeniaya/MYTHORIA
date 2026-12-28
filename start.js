const { name } = require('./package.json');

async function start() {
  const url = process.env.CONFIG_URL;
  if (url) {
    try {
      const r = await fetch(`${url}/${name}/default`, { signal: AbortSignal.timeout(3000) });
      if (!r.ok) throw new Error(`HTTP ${r.status}`);
      const { propertySources } = await r.json();
      const config = Object.assign({}, ...propertySources.map(p => p.source));
      const port = config['server.port'];
      const eurekaUrl = config['eureka.client.service-url.defaultZone'];
      if (port) process.env.PORT ??= port;
      if (eurekaUrl) process.env.EUREKA_URL ??= eurekaUrl.replace(/\/$/, '');
      console.log('Config received:', config);
    } catch (e) {
      console.warn('Config Server not used:', e.message);
    }
  }
  require('./server'); // start the service after the settings are loaded
}
start();