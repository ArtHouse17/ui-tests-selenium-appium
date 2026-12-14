import { createHash } from 'node:crypto';
import { mkdir, readFile, writeFile } from 'node:fs/promises';

const url = 'https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50524-r-2025-03-04.apk';
const expected = '53c03d267c4318899e6549e2b2c45b7623e6a0c6e7d916ecc76ecff990e4eeb2';

const path = 'target/wikipedia.apk';

async function download() {
  const response = await fetch(url, {
    headers: { 'User-Agent': 'WikipediaAndroidUITests/1.0 (educational UI testing; APK setup)' },
    signal: AbortSignal.timeout(180_000)
  });
  if (!response.ok) {
    throw new Error(`Wikimedia вернула HTTP ${response.status}. Повторите позже или скачайте ${url} в ${path}.`);
  }
  return Buffer.from(await response.arrayBuffer());
}

const cached = await readFile(path).catch(error => {
  if (error.code !== 'ENOENT') throw error;
  return null;
});
const bytes = cached ?? await download();
if (createHash('sha256').update(bytes).digest('hex') !== expected) {
  throw new Error(`SHA-256 не совпал. Проверьте версию APK в ${path}.`);
}
if (!cached) {
  await mkdir('target', { recursive: true });
  await writeFile(path, bytes, { flag: 'wx' });
}
console.log('Файл target/wikipedia.apk готов. SHA-256 проверен.');
