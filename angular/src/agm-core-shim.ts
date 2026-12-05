import { Component, Input, NgModule, ModuleWithProviders, Output, EventEmitter, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DomSanitizer } from '@angular/platform-browser';

@Component({
  selector: 'agm-map',
  template: `
    <div class="agm-map-container-shim" style="width: 100%; height: 300px; background: #eee; display: flex; flex-direction: column; align-items: center; justify-content: center; border: 1px solid #ccc; position: relative; font-family: sans-serif; box-sizing: border-box; overflow: hidden; border-radius: 4px;">
      <iframe
        width="100%"
        height="100%"
        frameborder="0"
        style="border:0; position: absolute; top:0; left:0;"
        [src]="getMapUrl()"
        allowfullscreen>
      </iframe>
      <div style="position: absolute; bottom: 10px; right: 10px; background: rgba(255,255,255,0.8); padding: 2px 6px; font-size: 11px; border-radius: 3px; pointer-events: none; color: #333; z-index: 10;">
        Lat: {{latitude}}, Lng: {{longitude}}
      </div>
      <ng-content></ng-content>
    </div>
  `
})
export class AgmMap {
  @Input() latitude: number = 0;
  @Input() longitude: number = 0;
  @Input() zoom: number = 15;

  private sanitizer = inject(DomSanitizer);

  getMapUrl() {
    const lat = Number(this.latitude) || 0;
    const lng = Number(this.longitude) || 0;
    const delta = 0.003;
    const bbox = `${lng - delta}%2C${lat - delta}%2C${lng + delta}%2C${lat + delta}`;
    const url = `https://www.openstreetmap.org/export/embed.html?bbox=${bbox}&layer=mapnik&marker=${lat}%2C${lng}`;
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}

@Component({
  selector: 'agm-marker',
  template: '<ng-content></ng-content>'
})
export class AgmMarker {
  @Input() latitude: number = 0;
  @Input() longitude: number = 0;
  @Output() mouseOver = new EventEmitter<void>();
  @Output() mouseOut = new EventEmitter<void>();
}

@Component({
  selector: 'agm-info-window',
  template: '<div style="display:none"><ng-content></ng-content></div>'
})
export class AgmInfoWindow {
  open() {}
  close() {}
}

const AGM_DECLARATIONS = [AgmMap, AgmMarker, AgmInfoWindow];

@NgModule({
  imports: [CommonModule],
  declarations: AGM_DECLARATIONS,
  exports: AGM_DECLARATIONS
})
export class AgmCoreModule {
  static forRoot(config?: any): ModuleWithProviders<AgmCoreModule> {
    return {
      ngModule: AgmCoreModule,
      providers: []
    };
  }
}
