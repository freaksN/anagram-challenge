import { expect, test } from '@playwright/test';

test('renders anagram page', async ({ page }) => {
  await page.goto('/');
  await expect(page.getByRole('heading', { name: 'Anagram Checker' })).toBeVisible();
  await expect(page.getByRole('heading', { name: 'Feature #1: Check if two texts are anagrams' })).toBeVisible();
  await expect(page.getByRole('heading', { name: 'Feature #2: Show previous anagrams' })).toBeVisible();
});
