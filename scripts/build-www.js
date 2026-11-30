// Copies the website files (which live in the repo root for GitHub Pages) into www/ for Capacitor.
// Run with: npm run build:www
const fs = require('fs');
const path = require('path');

const root = path.join(__dirname, '..');
const out = path.join(root, 'www');
const FILES = ['index.html', 'manifest.json', 'sw.js', 'icon-192.png', 'icon-512.png'];
const DIRS = ['fonts'];

fs.rmSync(out, { recursive: true, force: true });
fs.mkdirSync(out, { recursive: true });
for (const f of FILES) fs.copyFileSync(path.join(root, f), path.join(out, f));
for (const d of DIRS) fs.cpSync(path.join(root, d), path.join(out, d), { recursive: true });
console.log('www/ ready:', [...FILES, ...DIRS.map(d => d + '/')].join(', '));
