const { defineConfig, devices } = require('@playwright/test');

const baseURL = 'http://127.0.0.1:8766';

module.exports = defineConfig({
  testDir: './tests',
  reporter: 'list',
  use: { baseURL },
  projects: [
    { name: 'desktop', use: { ...devices['Desktop Chrome'], viewport: { width: 1440, height: 900 } } },
    { name: 'mobile', use: { ...devices['Pixel 7'] } },
  ],
  webServer: {
    command: 'python3 -m http.server 8766 --bind 127.0.0.1 --directory build/site',
    url: baseURL,
  },
});
