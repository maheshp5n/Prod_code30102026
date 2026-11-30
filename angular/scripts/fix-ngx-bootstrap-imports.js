/**
 * Converts `import { X, Y } from 'ngx-bootstrap'` to sub-path imports.
 * Required for ngx-bootstrap v5+ AOT compatibility.
 */
const fs = require('fs');
const path = require('path');

// Map each export to its sub-path
const MODULE_MAP = {
  AccordionModule: 'accordion',
  AlertModule: 'alert',
  AlertConfig: 'alert',
  BsDatepickerModule: 'datepicker',
  BsDatepickerConfig: 'datepicker',
  DatepickerModule: 'datepicker',
  BsLocaleService: 'datepicker',
  BsDropdownModule: 'dropdown',
  BsDropdownConfig: 'dropdown',
  BsDropdownDirective: 'dropdown',
  ModalModule: 'modal',
  BsModalRef: 'modal',
  BsModalService: 'modal',
  PaginationModule: 'pagination',
  PaginationConfig: 'pagination',
  PopoverModule: 'popover',
  PopoverConfig: 'popover',
  TabsModule: 'tabs',
  TabsetConfig: 'tabs',
  TimepickerModule: 'timepicker',
  TimepickerConfig: 'timepicker',
  TooltipModule: 'tooltip',
  TooltipConfig: 'tooltip',
  TypeaheadModule: 'typeahead',
  TypeaheadMatch: 'typeahead',
  CollapseModule: 'collapse',
  ButtonsModule: 'buttons',
  CarouselModule: 'carousel',
  CarouselConfig: 'carousel',
  ProgressbarModule: 'progressbar',
  ProgressbarConfig: 'progressbar',
  RatingModule: 'rating',
  RatingConfig: 'rating',
  SortableModule: 'sortable',
};

function fixFile(filePath) {
  let content = fs.readFileSync(filePath, 'utf8');

  // Match import lines from 'ngx-bootstrap' (barrel)
  const importRegex = /import\s*\{([^}]+)\}\s*from\s*['"]ngx-bootstrap['"]\s*;?/g;
  let match;
  let changed = false;

  while ((match = importRegex.exec(content)) !== null) {
    const fullImport = match[0];
    const names = match[1].split(',').map(n => n.trim()).filter(Boolean);

    // Group names by sub-path
    const groups = {};
    const unmapped = [];
    for (const name of names) {
      const subpath = MODULE_MAP[name];
      if (subpath) {
        if (!groups[subpath]) groups[subpath] = [];
        groups[subpath].push(name);
      } else {
        unmapped.push(name);
      }
    }

    // Build replacement lines
    const lines = [];
    for (const [subpath, exports] of Object.entries(groups)) {
      lines.push(`import { ${exports.join(', ')} } from 'ngx-bootstrap/${subpath}';`);
    }
    if (unmapped.length > 0) {
      // Keep unmapped in original barrel (fallback)
      lines.push(`import { ${unmapped.join(', ')} } from 'ngx-bootstrap';`);
    }

    const replacement = lines.join('\n');
    content = content.replace(fullImport, replacement);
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
        console.log('Fixed:', fullPath);
        count++;
      }
    }
  }
  return count;
}

const srcDir = path.join(__dirname, '..', 'src');
console.log('Scanning', srcDir, '...');
const total = walkDir(srcDir);
console.log(`\nDone! Fixed ${total} files.`);
