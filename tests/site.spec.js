const { test, expect } = require('@playwright/test');

test('CV loads and its essential interactions work', async ({ page, request }) => {
  const pageErrors = [];
  page.on('pageerror', error => pageErrors.push(error.message));

  await test.step('Load the site and its styles and scripts', async () => {
    const [stylesheet, script, home] = await Promise.all([
      page.waitForResponse(response => new URL(response.url()).pathname === '/styles.css'),
      page.waitForResponse(response => new URL(response.url()).pathname === '/site.js'),
      page.goto('/'),
    ]);
    expect(home.ok()).toBe(true);
    expect(stylesheet.ok()).toBe(true);
    expect(script.ok()).toBe(true);
    await expect(page.getByRole('heading', { level: 1 })).toBeVisible();
  });

  await test.step('Verify the favicon', async () => {
    const icon = page.locator('head link[rel="icon"]');
    await expect(icon).toHaveAttribute('href', 'favicon.ico');
    const response = await request.get('favicon.ico');
    expect(response.ok()).toBe(true);
    const bytes = await response.body();
    expect(bytes.subarray(0, 4)).toEqual(Buffer.from([0, 0, 1, 0]));
    expect(bytes.readUInt16LE(4)).toBeGreaterThan(0);
  });

  await test.step('Verify navigation and CV download', async () => {
    const navigation = page.getByRole('navigation', { name: 'Main navigation' });
    for (const section of ['experience', 'skills', 'contact']) {
      await expect(navigation.locator(`a[href="#${section}"]`)).toBeVisible();
      await expect(page.locator(`#${section}`)).toBeAttached();
    }

    const download = page.getByRole('link', { name: /Download CV/ });
    await expect(download).toHaveAttribute('download', '');
    const href = await download.getAttribute('href');
    expect(href).toMatch(/\.pdf$/i);
    const pdf = await request.get(href);
    expect(pdf.ok()).toBe(true);
    expect((await pdf.body()).subarray(0, 5).toString()).toBe('%PDF-');
  });

  await test.step('Expand and collapse experience entries', async () => {
    const experience = page.locator('#experience');
    const positions = experience.locator('details.position');
    const count = await positions.count();
    expect(count).toBeGreaterThan(0);
    await expect(experience.locator('details.position[open]')).toHaveCount(0);

    await experience.getByRole('button', { name: 'Expand all' }).click();
    await expect(experience.locator('details.position[open]')).toHaveCount(count);

    await experience.getByRole('button', { name: 'Collapse all' }).click();
    await expect(experience.locator('details.position[open]')).toHaveCount(0);
  });

  expect(pageErrors).toEqual([]);
});
