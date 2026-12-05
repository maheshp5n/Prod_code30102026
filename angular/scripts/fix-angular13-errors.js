/**
 * Fix Angular 13 TypeScript 4.6 breaking changes:
 * 1. msSaveOrOpenBlob - removed from Navigator type, cast to any
 * 2. ThrowStmt - removed from @angular/compiler, remove the import
 */
const fs = require('fs');
const path = require('path');

function fixFile(filePath) {
  let content = fs.readFileSync(filePath, 'utf8');
  let changed = false;

  // Fix 1: msSaveOrOpenBlob - cast navigator to any
  if (content.includes('window.navigator.msSaveOrOpenBlob') || content.includes('navigator.msSaveOrOpenBlob')) {
    content = content.replace(/window\.navigator\.msSaveOrOpenBlob/g, '(window.navigator as any).msSaveOrOpenBlob');
    content = content.replace(/\bnavigator\.msSaveOrOpenBlob/g, '(navigator as any).msSaveOrOpenBlob');
    // Also fix the if-check: window.navigator && window.navigator.msSaveOrOpenBlob
    content = content.replace(
      /window\.navigator && \(window\.navigator as any\)\.msSaveOrOpenBlob/g,
      'window.navigator && (window.navigator as any).msSaveOrOpenBlob'
    );
    changed = true;
  }

  // Fix 2: ThrowStmt - remove import from @angular/compiler
  if (content.includes("ThrowStmt") && content.includes("@angular/compiler")) {
    // Remove entire import line if it only imports ThrowStmt
    content = content.replace(/import\s*\{\s*ThrowStmt\s*\}\s*from\s*['"]@angular\/compiler['"]\s*;?\r?\n/g, '');
    // Remove ThrowStmt from multi-import
    content = content.replace(/,\s*ThrowStmt/g, '');
    content = content.replace(/ThrowStmt,\s*/g, '');
    changed = true;
  }

  if (changed) {
    fs.writeFileSync(filePath, content, 'utf8');
    return true;
  }
  return false;
}

function walkDir(dir) {
  const entries = fs.readdirSync(dir, { withFileTypes: true });
  let count = 0;
  for (const entry of entries) {
    const fullPath = path.join(dir, entry.name);
    if (entry.isDirectory() && entry.name !== 'node_modules') {
      count += walkDir(fullPath);
    } else if (entry.isFile() && entry.name.endsWith('.ts')) {
      if (fixFile(fullPath)) {
        console.log('Fixed:', path.basename(fullPath));
        count++;
      }
    }
  }
  return count;
}

const srcDir = path.join(__dirname, '..', 'src');
console.log('Fixing Angular 13 TS errors in', srcDir);
const total = walkDir(srcDir);
console.log(`\nDone! Fixed ${total} files.`);
