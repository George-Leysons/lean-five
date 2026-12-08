// Copies the web app into www/ for the Android build (GitHub Pages serves the repo root directly).
import { mkdirSync, copyFileSync, rmSync } from 'node:fs';
const files = ['index.html', 'privacypolicy.html', 'manifest.webmanifest', 'sw.js', 'icon-192.png', 'icon-512.png', 'icon-maskable-512.png', 'apple-touch-icon.png'];
rmSync('www', { recursive: true, force: true });
mkdirSync('www');
for (const f of files) copyFileSync(f, `www/${f}`);
console.log(`Copied ${files.length} files to www/`);
