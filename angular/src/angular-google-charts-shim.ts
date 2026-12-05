import { CommonModule } from '@angular/common';
import {
  AfterViewInit,
  Component,
  ElementRef,
  EventEmitter,
  Input,
  LOCALE_ID,
  ModuleWithProviders,
  NgModule,
  OnChanges,
  OnDestroy,
  Output,
  Provider,
  SimpleChanges,
  inject
} from '@angular/core';
import { Observable, of } from 'rxjs';

declare const google: any;

export interface ChartEvent {
  column: number;
  row: number;
}

export interface ChartErrorEvent {
  id: string;
  message: string;
  detailedMessage: string;
  options: object;
}

export interface Role {
  type: string;
  role: string;
  p?: object;
}

export class GoogleChartPackagesHelper {
  static getPackageForChartName(chartName: string): string {
    if (chartName === 'Map') {
      return 'map';
    }

    if (chartName === 'Table') {
      return 'table';
    }

    if (chartName === 'Timeline') {
      return 'timeline';
    }

    return 'corechart';
  }
}

export class ScriptLoaderService {
  private static loadingPromise: Promise<void> | null = null;
  private loaded = false;

  constructor(
    private localeId: string = 'en',
    private googleApiKey?: string,
    private chartVersion: string = 'current'
  ) { }

  get onReady(): Observable<boolean> {
    return of(this.doneLoading);
  }

  get doneLoading(): boolean {
    return this.loaded || !!(window as any).google?.charts;
  }

  loadChartPackages(packages: Array<string>): Observable<void> {
    return new Observable<void>((observer) => {
      this.load(packages)
        .then(() => {
          observer.next();
          observer.complete();
        })
        .catch((error) => observer.error(error));
    });
  }

  private load(packages: Array<string>): Promise<void> {
    if ((window as any).google?.charts) {
      return this.loadPackages(packages);
    }

    if (!ScriptLoaderService.loadingPromise) {
      ScriptLoaderService.loadingPromise = new Promise<void>((resolve, reject) => {
        const script = document.createElement('script');
        script.src = 'https://www.gstatic.com/charts/loader.js';
        script.async = true;
        script.onload = () => resolve();
        script.onerror = () => reject(new Error('Google Charts loader failed'));
        document.head.appendChild(script);
      });
    }

    return ScriptLoaderService.loadingPromise.then(() => this.loadPackages(packages));
  }

  private loadPackages(packages: Array<string>): Promise<void> {
    return new Promise<void>((resolve) => {
      const loadOptions: any = {
        packages: packages && packages.length ? packages : ['corechart'],
        language: this.localeId
      };

      if (this.googleApiKey) {
        loadOptions.mapsApiKey = this.googleApiKey;
      }

      google.charts.load(this.chartVersion || 'current', loadOptions);
      google.charts.setOnLoadCallback(() => {
        this.loaded = true;
        resolve();
      });
    });
  }
}

@Component({
  selector: 'google-chart, raw-chart',
  template: '<div class="google-chart-host"></div>',
  styles: [':host{display:block}.google-chart-host{width:100%;min-height:inherit}']
})
export class GoogleChartComponent implements AfterViewInit, OnChanges, OnDestroy {
  @Input() chartData: any;
  @Input() formatter: any;
  @Input() dynamicResize = false;
  @Input() firstRowIsData = false;
  @Input() data: Array<Array<string | number | boolean | Date>> = [];
  @Input() columnNames: Array<string> = [];
  @Input() roles: Array<Role> = [];
  @Input() title = '';
  @Input() width?: number;
  @Input() height?: number;
  @Input() options: any = {};
  @Input() type = 'ColumnChart';

  @Output() error = new EventEmitter<ChartErrorEvent>();
  @Output() ready = new EventEmitter<{}>();
  @Output() select = new EventEmitter<ChartEvent>();
  @Output() mouseenter = new EventEmitter<ChartEvent>();
  @Output() mouseleave = new EventEmitter<ChartEvent>();

  wrapper: any;
  private viewReady = false;
  private resizeListener = () => this.draw();
  private loaderService = inject(ScriptLoaderService);

  constructor(private element: ElementRef<HTMLElement>) { }

  ngAfterViewInit(): void {
    this.viewReady = true;
    if (this.dynamicResize) {
      window.addEventListener('resize', this.resizeListener);
    }
    this.draw();
  }

  ngOnChanges(_changes: SimpleChanges): void {
    this.draw();
  }

  ngOnDestroy(): void {
    window.removeEventListener('resize', this.resizeListener);
  }

  getChartElement(): HTMLElement {
    return this.element.nativeElement.querySelector('.google-chart-host') as HTMLElement;
  }

  protected createChart(): void {
    this.draw();
  }

  protected loadNeededPackages(): Observable<void> {
    return this.loaderService.loadChartPackages([
      GoogleChartPackagesHelper.getPackageForChartName(this.getChartType())
    ]);
  }

  protected updateChart(): void {
    this.draw();
  }

  protected formatData(_dataTable: any): void { }

  private draw(): void {
    if (!this.viewReady) {
      return;
    }

    const host = this.getChartElement();
    if (!host) {
      return;
    }

    if (this.height) {
      host.style.minHeight = `${this.height}px`;
    }

    this.loadNeededPackages().subscribe({
      next: () => this.renderChart(host),
      error: (loadError) => {
        this.showFallback(host);
        this.error.emit({
          id: 'load',
          message: loadError?.message || 'Unable to load Google Charts',
          detailedMessage: loadError?.message || '',
          options: {}
        });
      }
    });
  }

  private renderChart(host: HTMLElement): void {
    const chartData = this.buildChartData(host);

    try {
      this.wrapper = new google.visualization.ChartWrapper(chartData);
      google.visualization.events.addListener(this.wrapper, 'ready', () => this.ready.emit({}));
      google.visualization.events.addListener(this.wrapper, 'select', () => {
        const selection = this.wrapper.getChart().getSelection()?.[0] || {};
        this.select.emit({ row: selection.row ?? -1, column: selection.column ?? -1 });
      });
      this.wrapper.draw();
    } catch (chartError: any) {
      this.showFallback(host);
      this.error.emit({
        id: 'draw',
        message: chartError?.message || 'Unable to draw Google Chart',
        detailedMessage: chartError?.stack || chartError?.message || '',
        options: chartData.options || {}
      });
    }
  }

  private buildChartData(host: HTMLElement): any {
    if (this.chartData) {
      return { ...this.chartData, containerId: host.id || this.ensureHostId(host) };
    }

    return {
      chartType: this.getChartType(),
      containerId: host.id || this.ensureHostId(host),
      dataTable: this.getDataTable(),
      options: this.parseOptions()
    };
  }

  private getChartType(): string {
    return this.type || this.chartData?.chartType || 'ColumnChart';
  }

  private parseOptions(): any {
    return {
      title: this.title || this.options?.title,
      width: this.width || this.options?.width,
      height: this.height || this.options?.height,
      ...this.options
    };
  }

  private getDataTable(): Array<any> {
    const rows = this.data || [];

    if (!this.columnNames?.length || this.firstRowIsData) {
      return rows;
    }

    return [this.parseColumns(rows), ...rows];
  }

  private parseColumns(rows: Array<Array<any>>): Array<any> {
    return this.columnNames.map((name, index) => {
      const role = this.roles?.[index];
      if (role) {
        return { label: name, ...role };
      }

      return name;
    });
  }

  private showFallback(host: HTMLElement): void {
    host.innerHTML = '<div style="min-height:200px;display:flex;align-items:center;justify-content:center;color:#6c757d;background:#f8f9fa;border:1px solid #e9ecef">Chart unavailable</div>';
  }

  private ensureHostId(host: HTMLElement): string {
    host.id = `google-chart-${Math.random().toString(36).slice(2)}`;
    return host.id;
  }
}

export class RawChartComponent extends GoogleChartComponent { }

export const GOOGLE_CHARTS_PROVIDERS: Provider[] = [
  {
    provide: ScriptLoaderService,
    useFactory: (localeId: string) => new ScriptLoaderService(localeId),
    deps: [LOCALE_ID]
  }
];

export function setupScriptLoaderService(localeId: string, googleApiKey: string, chartVersion: string): ScriptLoaderService {
  return new ScriptLoaderService(localeId, googleApiKey, chartVersion);
}

@NgModule({
  imports: [CommonModule],
  declarations: [GoogleChartComponent],
  exports: [GoogleChartComponent],
  providers: GOOGLE_CHARTS_PROVIDERS
})
export class GoogleChartsModule {
  static forRoot(googleApiKey?: string, chartVersion?: string): ModuleWithProviders<GoogleChartsModule> {
    return {
      ngModule: GoogleChartsModule,
      providers: [
        {
          provide: ScriptLoaderService,
          useFactory: (localeId: string) => setupScriptLoaderService(localeId, googleApiKey || '', chartVersion || 'current'),
          deps: [LOCALE_ID]
        }
      ]
    };
  }
}
