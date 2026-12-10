const { defineConfig } = require('@playwright/test');

module.exports = defineConfig({
  testDir: './tests',
  fullyParallel: true,
  // The demo sites run on free hosting and take a while to wake up on a
  // cold start (the-internet has taken 20s+ just to serve the first page),
  // so the default 30s timeout is too tight. 60s still fails fast on a
  // genuinely broken locator.
  timeout: 60000,
  // One retry on CI only — locally a failure should fail fast so I actually look at it.
  retries: process.env.CI ? 1 : 0,
  use: {
    headless: true,
    trace: 'on-first-retry',
    screenshot: 'only-on-failure',
    // Corporate networks and sandboxes that sit behind a proxy: honour the
    // standard env vars instead of hardcoding anything. No env var, no proxy.
    ...(process.env.HTTPS_PROXY || process.env.https_proxy
      ? { proxy: { server: process.env.HTTPS_PROXY || process.env.https_proxy } }
      : {}),
  },
  projects: [
    {
      name: 'chromium',
      use: { browserName: 'chromium' },
    },
  ],
});
