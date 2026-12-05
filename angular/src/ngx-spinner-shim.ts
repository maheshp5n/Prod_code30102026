import { CommonModule } from '@angular/common';
import { Component, Injectable, Input, ModuleWithProviders, NgModule } from '@angular/core';

export enum NgxSpinner {
  BallScaleMultiple = 'ball-scale-multiple',
  LineScaleParty = 'line-scale-party'
}

@Injectable({
  providedIn: 'root'
})
export class NgxSpinnerService {
  show(name?: string, spinner?: any): Promise<true> {
    return Promise.resolve(true);
  }

  hide(name?: string, debounce?: number): Promise<true> {
    return Promise.resolve(true);
  }

  getSpinner(name?: string): any {
    return null;
  }
}

@Component({
  selector: 'ngx-spinner',
  template: '<ng-content></ng-content>'
})
export class NgxSpinnerComponent {
  @Input() bdColor: any;
  @Input() size: any;
  @Input() color: any;
  @Input() type: any;
  @Input() fullScreen: any;
  @Input() name: any;
  @Input() zIndex: any;
  @Input() template: any;
}

@NgModule({
  imports: [CommonModule],
  declarations: [NgxSpinnerComponent],
  exports: [NgxSpinnerComponent],
  providers: [NgxSpinnerService]
})
export class NgxSpinnerModule {
  static forRoot(): ModuleWithProviders<NgxSpinnerModule> {
    return {
      ngModule: NgxSpinnerModule,
      providers: [NgxSpinnerService]
    };
  }
}
