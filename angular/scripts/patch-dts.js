const fs = require('fs');
const path = require('path');

const angularDir = path.join(__dirname, '..');

// 1. Patch @agm/core
const agmDtsPath = path.join(angularDir, 'node_modules', '@agm', 'core', 'core.module.d.ts');
if (fs.existsSync(agmDtsPath)) {
  let content = fs.readFileSync(agmDtsPath, 'utf8');
  if (content.includes('ModuleWithProviders;') && !content.includes('ModuleWithProviders<AgmCoreModule>;')) {
    content = content.replace(
      'static forRoot(lazyMapsAPILoaderConfig?: LazyMapsAPILoaderConfigLiteral): ModuleWithProviders;',
      'static forRoot(lazyMapsAPILoaderConfig?: LazyMapsAPILoaderConfigLiteral): ModuleWithProviders<AgmCoreModule>;'
    );
    fs.writeFileSync(agmDtsPath, content, 'utf8');
    console.log('Successfully patched @agm/core/core.module.d.ts');
  } else {
    console.log('@agm/core already patched or not matching expected content.');
  }
} else {
  console.log('@agm/core declaration file not found at: ' + agmDtsPath);
}

// 2. Patch ngx-embed-video
const embedVideoDtsPath = path.join(angularDir, 'node_modules', 'ngx-embed-video', 'dist', 'index.d.ts');
if (fs.existsSync(embedVideoDtsPath)) {
  let content = fs.readFileSync(embedVideoDtsPath, 'utf8');
  if (content.includes('static forRoot(): ModuleWithProviders;') && !content.includes('ModuleWithProviders<EmbedVideo>;')) {
    content = content.replace(
      'static forRoot(): ModuleWithProviders;',
      'static forRoot(): ModuleWithProviders<EmbedVideo>;'
    );
    fs.writeFileSync(embedVideoDtsPath, content, 'utf8');
    console.log('Successfully patched ngx-embed-video/dist/index.d.ts');
  } else {
    console.log('ngx-embed-video already patched or not matching expected content.');
  }
} else {
  console.log('ngx-embed-video declaration file not found at: ' + embedVideoDtsPath);
}
