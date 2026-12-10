const { defineConfig } = require('@playwright/test');
const { defineBddConfig } = require('playwright-bdd');

// bddgen reads the features and step files and generates plain Playwright
// Test files from them (into .features-gen) — that is what actually runs.
const testDir = defineBddConfig({
  features: 'features/*.feature',
  steps: 'steps/*.js',
});

// Same proxy rule as the other projects — honour HTTPS_PROXY if it's set.
const proxyServer = process.env.HTTPS_PROXY || process.env.https_proxy;

module.exports = defineConfig({
  testDir,
  // The demo sites run on free hosting and are slow to wake up on a cold
  // start, so the 5s default per test is far too tight for a first run.
  timeout: 60 * 1000,
  expect: {
    timeout: 15 * 1000,
  },
  fullyParallel: false,
  workers: 2,
  reporter: [['list']],
  use: {
    // Playwright Test is headless by default; HEADLESS=false to watch it.
    headless: process.env.HEADLESS !== 'false',
    launchOptions: {
      // --no-sandbox is what CI containers need; harmless anywhere else.
      args: ['--no-sandbox', '--disable-dev-shm-usage'],
    },
    screenshot: 'only-on-failure',
    ...(proxyServer ? { proxy: { server: proxyServer } } : {}),
  },
});
