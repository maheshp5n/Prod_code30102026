/**
 * Post-install script to patch ngx-bootstrap v5+ for backward compatibility.
 * ngx-bootstrap v5 removed root barrel exports. This script creates them.
 * Run automatically after `npm install` via the "postinstall" script in package.json.
 */
const fs = require('fs');
const path = require('path');

const ngxBootstrapDir = path.join(__dirname, '..', 'node_modules', 'ngx-bootstrap');

// Create index.js barrel
const indexJs = `"use strict";
var tslib = require("tslib");
tslib.__exportStar(require("ngx-bootstrap/accordion"), exports);
tslib.__exportStar(require("ngx-bootstrap/alert"), exports);
tslib.__exportStar(require("ngx-bootstrap/datepicker"), exports);
tslib.__exportStar(require("ngx-bootstrap/dropdown"), exports);
tslib.__exportStar(require("ngx-bootstrap/modal"), exports);
tslib.__exportStar(require("ngx-bootstrap/pagination"), exports);
tslib.__exportStar(require("ngx-bootstrap/popover"), exports);
tslib.__exportStar(require("ngx-bootstrap/tabs"), exports);
tslib.__exportStar(require("ngx-bootstrap/timepicker"), exports);
tslib.__exportStar(require("ngx-bootstrap/tooltip"), exports);
tslib.__exportStar(require("ngx-bootstrap/typeahead"), exports);
`;

fs.writeFileSync(path.join(ngxBootstrapDir, 'index.js'), indexJs);

// Update package.json main field
const pkgPath = path.join(ngxBootstrapDir, 'package.json');
const pkg = JSON.parse(fs.readFileSync(pkgPath, 'utf8'));
pkg.main = 'index.js';
fs.writeFileSync(pkgPath, JSON.stringify(pkg, null, 2) + '\n');

console.log('ngx-bootstrap patched successfully for backward-compatible imports.');
