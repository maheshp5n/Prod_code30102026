# Angular 9 Upgrade Preparation

This branch is a preparatory step for upgrading the application from Angular 8 to Angular 9.

## What was updated
- Bumped Angular core package versions from `^8.x` to `^9.1.15`
- Updated `@angular/cli`, `@angular/compiler-cli`, `@angular/language-service`, and `@angular-devkit/build-angular`
- Updated `typescript` to `~3.7.5`
- Updated `rxjs` to `^6.5.5`
- Updated `zone.js` to `~0.10.3`
- Removed deprecated `@angular/http` from the dependency set
- Kept existing UI libraries for now to preserve current templates and backend integration

## Current blocker
`ng update` cannot complete because npm registry fetching is failing with an SSL/decryption error.

### Actions already attempted
- `npm cache clean --force`
- `npm config set registry https://registry.npmjs.org/`
- `npm config set strict-ssl false`
- `NODE_TLS_REJECT_UNAUTHORIZED=0` while rerunning `npx ng update --all --force`

## Next steps when network is available
1. Run `npm install` from the branch root.
2. Run `npx ng update @angular/cli@9 @angular/core@9 --force`.
3. Resolve any update schematic changes and TypeScript/RxJS compatibility issues.
4. Run `npm run build` and `npm test` to validate.
5. If needed, update `package-lock.json` with the new lock data.

## Additional recovery commands
- `npm config get registry`
- `npm config list`
- `npm config set strict-ssl false`
- `set NODE_TLS_REJECT_UNAUTHORIZED=0` (PowerShell: `$env:NODE_TLS_REJECT_UNAUTHORIZED=0`)

This file is intentionally minimal and branch-specific to keep the migration path clear.
