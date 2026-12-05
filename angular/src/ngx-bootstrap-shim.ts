import { CommonModule, DOCUMENT } from '@angular/common';
import {
  Component,
  Directive,
  ElementRef,
  EventEmitter,
  forwardRef,
  HostBinding,
  HostListener,
  Inject,
  Injectable,
  Input,
  ModuleWithProviders,
  NgModule,
  NgZone,
  OnChanges,
  OnDestroy,
  OnInit,
  Optional,
  Output,
  Renderer2,
  SimpleChanges,
  TemplateRef,
  Type,
  ViewContainerRef
} from '@angular/core';
import { ControlValueAccessor, NG_VALUE_ACCESSOR } from '@angular/forms';

function withRoot<T>(ngModule: Type<T>): ModuleWithProviders<T> {
  return {
    ngModule,
    providers: []
  };
}

export function isNumber(value: any): value is number {
  return typeof value === 'number' && !isNaN(value);
}

export class TypeaheadMatch {
  constructor(public item: any = null, public value: string = '') {}
}

export interface DatepickerDateCustomClasses {
  date: Date;
  classes: string | string[];
}

export type Event = any;

export function getMinutes(value: Date): number {
  return value instanceof Date ? value.getMinutes() : 0;
}

export function isObjectEmpty(value: any): boolean {
  return !value || Object.keys(value).length === 0;
}

@Injectable()
export class BsDropdownConfig {}

@Injectable()
export class AccordionConfig {}

@Injectable()
export class AlertConfig {}

@Injectable()
export class BsDatepickerConfig {
  dateInputFormat = 'YYYY-MM-DD';
  containerClass = 'theme-green';
  adaptivePosition = false;
  showWeekNumbers = false;
}

@Injectable()
export class CarouselConfig {}

@Injectable()
export class PaginationConfig {}

@Injectable()
export class PopoverConfig {}

@Injectable()
export class TimepickerConfig {}

@Injectable()
export class TooltipConfig {}

@Injectable()
export class TypeaheadConfig {
  hideResultsOnBlur = true;
}

export class BsModalRef {
  content: any;
  hide: () => void = () => {};
}

@Directive({
  selector: '[bsModal]',
  exportAs: 'bs-modal'
})
export class ModalDirective {
  @Input() config: any;
  @Input() animated: any;
  @Output() onShow = new EventEmitter<ModalDirective>();
  @Output() onShown = new EventEmitter<ModalDirective>();
  @Output() onHide = new EventEmitter<ModalDirective>();
  @Output() onHidden = new EventEmitter<ModalDirective>();

  @HostBinding('class.show') isShown = false;
  @HostBinding('attr.aria-modal') get ariaModal(): string | null {
    return this.isShown ? 'true' : null;
  }
  @HostBinding('style.display') get display(): string | null {
    return this.isShown ? 'block' : 'none';
  }

  constructor(private element: ElementRef, private renderer: Renderer2) {}

  show(): void {
    this.onShow.emit(this);
    this.isShown = true;
    this.renderer.setStyle(this.element.nativeElement, 'display', 'block');
    this.onShown.emit(this);
  }

  hide(): void {
    this.onHide.emit(this);
    this.isShown = false;
    this.renderer.setStyle(this.element.nativeElement, 'display', 'none');
    this.onHidden.emit(this);
  }

  toggle(): void {
    if (this.isShown) {
      this.hide();
    } else {
      this.show();
    }
  }
}

@Injectable()
export class BsModalService {
  show(content?: any, config?: any): BsModalRef {
    const ref = new BsModalRef();
    ref.content = content;
    return ref;
  }
}

@Component({
  selector: 'modal-backdrop',
  template: ''
})
export class ModalBackdropComponent {}

@Component({
  selector: 'modal-container',
  template: '<ng-content></ng-content>'
})
export class ModalContainerComponent {}

@Directive({
  selector: '[dropdown],[bsDropdown]',
  exportAs: 'bs-dropdown'
})
export class BsDropdownDirective {
  @Input() placement: any;
  @Input() autoClose: any;
  @Input() insideClick: any;
  @Input() isDisabled: any;
  @Input() dropup: any;
  @Input() @HostBinding('class.show') isOpen = false;
  @Output() isOpenChange = new EventEmitter<boolean>();

  @HostBinding('class.open') get openClass(): boolean {
    return this.isOpen;
  }

  show(): void {
    this.isOpen = true;
    this.isOpenChange.emit(this.isOpen);
  }

  hide(): void {
    this.isOpen = false;
    this.isOpenChange.emit(this.isOpen);
  }

  toggle(): void {
    this.isOpen ? this.hide() : this.show();
  }
}

@Directive({
  selector: '[dropdownToggle],[bsDropdownToggle]'
})
export class BsDropdownToggleDirective {
  constructor(@Optional() private dropdown: BsDropdownDirective) {}

  @HostListener('click', ['$event'])
  toggle(event: Event): void {
    event.preventDefault();
    if (this.dropdown) {
      this.dropdown.toggle();
    }
  }
}

@Directive({
  selector: '[dropdownMenu],[bsDropdownMenu]'
})
export class BsDropdownMenuDirective implements OnInit {
  constructor(
    @Optional() private templateRef: TemplateRef<any>,
    @Optional() private viewContainer: ViewContainerRef
  ) {}

  ngOnInit(): void {
    if (this.templateRef && this.viewContainer) {
      this.viewContainer.createEmbeddedView(this.templateRef);
    }
  }
}

const DP_MONTH_SHORT = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
const DP_MONTH_FULL = [
  'January', 'February', 'March', 'April', 'May', 'June',
  'July', 'August', 'September', 'October', 'November', 'December'
];
const DP_WEEKDAYS = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];

function dpPad2(n: number): string {
  return n < 10 ? `0${n}` : String(n);
}

function dpDayKey(date: Date): number {
  return date.getFullYear() * 10000 + date.getMonth() * 100 + date.getDate();
}

function dpIsSameDay(a: Date, b: Date): boolean {
  return a.getFullYear() === b.getFullYear() &&
    a.getMonth() === b.getMonth() &&
    a.getDate() === b.getDate();
}

function dpBuildValidDate(year: number, month: number, day: number): Date | null {
  if (month < 0 || month > 11 || day < 1 || day > 31) {
    return null;
  }
  const d = new Date(year, month, day, 12, 0, 0, 0);
  if (d.getFullYear() !== year || d.getMonth() !== month || d.getDate() !== day) {
    return null;
  }
  return d;
}

function dpParseDate(value: any, format?: string): Date | null {
  if (value === null || value === undefined || value === '') {
    return null;
  }
  if (value instanceof Date) {
    return isNaN(value.getTime()) ? null : value;
  }
  if (typeof value === 'number') {
    const d = new Date(value);
    return isNaN(d.getTime()) ? null : d;
  }
  if (typeof value !== 'string') {
    return null;
  }
  const raw = value.trim();
  if (!raw) {
    return null;
  }

  const fmt = (format || 'YYYY-MM-DD').toUpperCase();
  const ymd = raw.match(/^(\d{4})[-/](\d{1,2})[-/](\d{1,2})$/);
  if (ymd) {
    return dpBuildValidDate(Number(ymd[1]), Number(ymd[2]) - 1, Number(ymd[3]));
  }

  const dmyOrMdy = raw.match(/^(\d{1,2})[-/](\d{1,2})[-/](\d{4})$/);
  if (dmyOrMdy) {
    const p1 = Number(dmyOrMdy[1]);
    const p2 = Number(dmyOrMdy[2]);
    const y = Number(dmyOrMdy[3]);
    if (fmt.startsWith('MM') || fmt === 'L') {
      return dpBuildValidDate(y, p1 - 1, p2);
    }
    return dpBuildValidDate(y, p2 - 1, p1);
  }

  const parsed = new Date(raw);
  return isNaN(parsed.getTime()) ? null : parsed;
}

function dpFormatDate(date: Date | null, format?: string): string {
  if (!date || isNaN(date.getTime())) {
    return '';
  }
  const fmt = format || 'YYYY-MM-DD';
  const y = String(date.getFullYear());
  const yy = y.slice(-2);
  const m = String(date.getMonth() + 1);
  const mm = dpPad2(date.getMonth() + 1);
  const d = String(date.getDate());
  const dd = dpPad2(date.getDate());

  if (fmt === 'L') {
    return `${mm}/${dd}/${y}`;
  }

  return fmt.replace(/YYYY|YY|MM|M|DD|D/g, (token) => {
    switch (token) {
      case 'YYYY': return y;
      case 'YY': return yy;
      case 'MM': return mm;
      case 'M': return m;
      case 'DD': return dd;
      case 'D': return d;
      default: return token;
    }
  });
}

@Directive({
  selector: '[bsDatepicker]',
  exportAs: 'bsDatepicker',
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      useExisting: forwardRef(() => BsDatepickerDirective),
      multi: true
    }
  ]
})
export class BsDatepickerDirective implements ControlValueAccessor, OnChanges, OnDestroy {
  @Input() bsConfig: any;
  @Input() set bsValue(value: any) {
    const parsed = dpParseDate(value, this.getInputFormat());
    this._selectedDate = parsed;
    this.syncInputDisplay();
  }
  get bsValue(): any {
    return this._selectedDate;
  }
  @Input() minDate: any;
  @Input() maxDate: any;
  @Input() dateCustomClasses: DatepickerDateCustomClasses[];
  @Input() dateTooltipTexts: any;
  @Input() datesDisabled: any;
  @Input() datesEnabled: any;
  @Input() daysDisabled: any;
  @Input() keepDatesOutOfRules: any;
  @Input() placement: any;
  @Input() container: any;
  @Input() triggers: any;
  @Input() outsideClick = true;
  @Input() isDisabled = false;
  @Output() bsValueChange = new EventEmitter<any>();
  @Output() onShown = new EventEmitter<any>();
  @Output() onHidden = new EventEmitter<any>();

  private _selectedDate: Date | null = null;
  private viewYear = new Date().getFullYear();
  private viewMonth = new Date().getMonth();
  private viewMode: 'day' | 'month' | 'year' = 'day';
  private popupEl: HTMLElement | null = null;
  private docMouseDownUnlisten: (() => void) | null = null;
  private docKeyDownUnlisten: (() => void) | null = null;
  private windowResizeUnlisten: (() => void) | null = null;
  private windowScrollUnlisten: (() => void) | null = null;
  private cvaDisabled = false;
  private hasRawValue = false;
  private lastRawValue: any = null;
  private onChange: (value: any) => void = () => {};
  private onTouched: () => void = () => {};

  get isOpen(): boolean {
    return !!this.popupEl;
  }

  constructor(
    private element: ElementRef<HTMLInputElement>,
    private renderer: Renderer2,
    private ngZone: NgZone,
    @Inject(DOCUMENT) private document: Document,
    @Optional() private defaultConfig: BsDatepickerConfig
  ) {}

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['bsConfig']) {
      if (this.hasRawValue) {
        this._selectedDate = dpParseDate(this.lastRawValue, this.getInputFormat());
      }
      this.syncInputDisplay();
    }
    if (this.popupEl) {
      this.renderPopup();
      this.positionPopup();
    }
  }

  ngOnDestroy(): void {
    this.hide();
  }

  writeValue(value: any): void {
    this.hasRawValue = true;
    this.lastRawValue = value;
    this._selectedDate = dpParseDate(value, this.getInputFormat());
    if (this._selectedDate) {
      this.viewYear = this._selectedDate.getFullYear();
      this.viewMonth = this._selectedDate.getMonth();
    }
    this.syncInputDisplay();
    if (this.popupEl) {
      this.renderPopup();
    }
  }

  registerOnChange(fn: (value: any) => void): void {
    this.onChange = fn;
  }

  registerOnTouched(fn: () => void): void {
    this.onTouched = fn;
  }

  setDisabledState(isDisabled: boolean): void {
    this.cvaDisabled = !!isDisabled;
    this.renderer.setProperty(this.element.nativeElement, 'disabled', this.cvaDisabled);
    if (this.cvaDisabled) {
      this.hide();
    }
  }

  @HostListener('click', ['$event'])
  onHostClick(event: Event): void {
    if (event && typeof event.stopPropagation === 'function') {
      event.stopPropagation();
    }
    if (!this.isInputDisabled()) {
      this.show();
    }
  }

  @HostListener('focus')
  onHostFocus(): void {
    if (!this.isInputDisabled() && !this.isOpen) {
      this.show();
    }
  }

  @HostListener('keydown', ['$event'])
  onHostKeydown(event: KeyboardEvent): void {
    if (!event) {
      return;
    }
    if (event.key === 'Escape') {
      this.hide();
    } else if (event.key === 'ArrowDown' && !this.isInputDisabled()) {
      event.preventDefault();
      this.show();
    }
  }

  @HostListener('input', ['$event'])
  onHostInput(event: Event): void {
    const raw = (event.target as HTMLInputElement)?.value ?? '';
    const trimmed = raw.trim();
    if (!trimmed) {
      this._selectedDate = null;
      this.onChange(null);
      this.bsValueChange.emit(null);
      if (this.popupEl) {
        this.renderPopup();
      }
      return;
    }
    if (/^(\d{4}[-/]\d{2}[-/]\d{2}|\d{2}[-/]\d{2}[-/]\d{4})$/.test(trimmed)) {
      const parsed = dpParseDate(trimmed, this.getInputFormat());
      if (parsed && !this.isDateDisabled(parsed)) {
        this.commitSelection(parsed, false);
      }
    }
  }

  @HostListener('blur')
  onHostBlur(): void {
    this.onTouched();
    this.syncInputDisplay();
  }

  show(): void {
    if (this.isInputDisabled()) {
      return;
    }
    if (!this.popupEl) {
      const initial = this._selectedDate || this.getInitialViewDate();
      this.viewYear = initial.getFullYear();
      this.viewMonth = initial.getMonth();
      this.viewMode = 'day';

      const containerEl = this.document.createElement('bs-datepicker-container');
      containerEl.setAttribute('role', 'dialog');
      containerEl.setAttribute('aria-label', 'calendar');
      containerEl.className = 'bottom';
      containerEl.style.position = 'fixed';
      containerEl.style.zIndex = '2250';
      containerEl.style.display = 'block';
      containerEl.addEventListener('mousedown', (e) => e.stopPropagation());
      containerEl.addEventListener('click', (e) => e.stopPropagation());

      this.document.body.appendChild(containerEl);
      this.popupEl = containerEl;
      this.registerGlobalListeners();
      this.onShown.emit(this);
    }
    this.renderPopup();
    this.positionPopup();
  }

  hide(): void {
    this.unregisterGlobalListeners();
    if (this.popupEl) {
      if (this.popupEl.parentNode) {
        this.popupEl.parentNode.removeChild(this.popupEl);
      }
      this.popupEl = null;
      this.onHidden.emit(this);
    }
  }

  toggle(): void {
    if (this.isOpen) {
      this.hide();
    } else {
      this.show();
    }
  }

  private isInputDisabled(): boolean {
    return Boolean(this.isDisabled || this.cvaDisabled || this.element.nativeElement.disabled);
  }

  private getInputFormat(): string {
    return this.bsConfig?.dateInputFormat || this.defaultConfig?.dateInputFormat || 'YYYY-MM-DD';
  }

  private getThemeClass(): string {
    return this.bsConfig?.containerClass || this.defaultConfig?.containerClass || 'theme-green';
  }

  private getInitialViewDate(): Date {
    const today = new Date();
    const min = dpParseDate(this.minDate, this.getInputFormat());
    const max = dpParseDate(this.maxDate, this.getInputFormat());
    if (min && dpDayKey(today) < dpDayKey(min)) {
      return min;
    }
    if (max && dpDayKey(today) > dpDayKey(max)) {
      return max;
    }
    return today;
  }

  private syncInputDisplay(): void {
    const formatted = dpFormatDate(this._selectedDate, this.getInputFormat());
    if (this.element?.nativeElement && this.element.nativeElement.value !== formatted) {
      this.renderer.setProperty(this.element.nativeElement, 'value', formatted);
    }
  }

  private isDateDisabled(date: Date): boolean {
    const key = dpDayKey(date);
    const min = dpParseDate(this.minDate, this.getInputFormat());
    if (min && key < dpDayKey(min)) {
      return true;
    }
    const max = dpParseDate(this.maxDate, this.getInputFormat());
    if (max && key > dpDayKey(max)) {
      return true;
    }
    if (Array.isArray(this.daysDisabled) && this.daysDisabled.includes(date.getDay())) {
      return true;
    }
    if (Array.isArray(this.datesDisabled) && this.datesDisabled.some((d) => {
      const parsed = dpParseDate(d, this.getInputFormat());
      return parsed ? dpDayKey(parsed) === key : false;
    })) {
      return true;
    }
    if (Array.isArray(this.datesEnabled) && this.datesEnabled.length > 0 && !this.datesEnabled.some((d) => {
      const parsed = dpParseDate(d, this.getInputFormat());
      return parsed ? dpDayKey(parsed) === key : false;
    })) {
      return true;
    }
    return false;
  }

  private customClassesFor(date: Date): string[] {
    if (!Array.isArray(this.dateCustomClasses)) {
      return [];
    }
    const key = dpDayKey(date);
    const classes: string[] = [];
    for (const entry of this.dateCustomClasses) {
      const entryDate = dpParseDate(entry?.date, this.getInputFormat());
      if (entryDate && dpDayKey(entryDate) === key) {
        if (Array.isArray(entry.classes)) {
          classes.push(...entry.classes);
        } else if (typeof entry.classes === 'string') {
          classes.push(...entry.classes.split(/\s+/).filter(Boolean));
        }
      }
    }
    return classes;
  }

  private commitSelection(rawDate: Date | null, closeAfter: boolean): void {
    let chosen: Date | null = null;
    if (rawDate) {
      const now = new Date();
      if (dpIsSameDay(rawDate, now)) {
        chosen = new Date(
          rawDate.getFullYear(),
          rawDate.getMonth(),
          rawDate.getDate(),
          now.getHours(),
          now.getMinutes(),
          now.getSeconds(),
          0
        );
      } else {
        chosen = new Date(rawDate.getFullYear(), rawDate.getMonth(), rawDate.getDate(), 12, 0, 0, 0);
      }
      this.viewYear = chosen.getFullYear();
      this.viewMonth = chosen.getMonth();
    }

    this.hasRawValue = false;
    this.lastRawValue = chosen;
    this._selectedDate = chosen;
    this.syncInputDisplay();
    this.ngZone.run(() => {
      this.onChange(chosen);
      this.onTouched();
      this.bsValueChange.emit(chosen);
    });

    if (closeAfter) {
      this.hide();
    } else if (this.popupEl) {
      this.renderPopup();
    }
  }

  private renderPopup(): void {
    if (!this.popupEl) {
      return;
    }
    this.popupEl.innerHTML = '';

    const wrapper = this.document.createElement('div');
    wrapper.className = `bs-datepicker ${this.getThemeClass()}`;

    const container = this.document.createElement('div');
    container.className = 'bs-datepicker-container';

    const head = this.buildHeader();
    const body = this.buildBody();
    const footer = this.buildFooter();

    container.appendChild(head);
    container.appendChild(body);
    container.appendChild(footer);
    wrapper.appendChild(container);
    this.popupEl.appendChild(wrapper);
  }

  private buildHeader(): HTMLElement {
    const head = this.document.createElement('div');
    head.className = 'bs-datepicker-head';

    const prevBtn = this.document.createElement('button');
    prevBtn.type = 'button';
    prevBtn.className = 'previous';
    prevBtn.setAttribute('aria-label', 'Previous');
    prevBtn.innerHTML = '<span>&lsaquo;</span>';
    prevBtn.addEventListener('click', (e) => {
      e.preventDefault();
      this.stepNavigation(-1);
    });

    const centerGroup = this.document.createElement('div');
    centerGroup.style.display = 'flex';
    centerGroup.style.gap = '4px';

    if (this.viewMode === 'day') {
      const monthBtn = this.document.createElement('button');
      monthBtn.type = 'button';
      monthBtn.className = 'current';
      monthBtn.textContent = DP_MONTH_FULL[this.viewMonth];
      monthBtn.addEventListener('click', (e) => {
        e.preventDefault();
        this.viewMode = 'month';
        this.renderPopup();
        this.positionPopup();
      });

      const yearBtn = this.document.createElement('button');
      yearBtn.type = 'button';
      yearBtn.className = 'current';
      yearBtn.textContent = String(this.viewYear);
      yearBtn.addEventListener('click', (e) => {
        e.preventDefault();
        this.viewMode = 'year';
        this.renderPopup();
        this.positionPopup();
      });

      centerGroup.appendChild(monthBtn);
      centerGroup.appendChild(yearBtn);
    } else if (this.viewMode === 'month') {
      const yearBtn = this.document.createElement('button');
      yearBtn.type = 'button';
      yearBtn.className = 'current';
      yearBtn.textContent = String(this.viewYear);
      yearBtn.addEventListener('click', (e) => {
        e.preventDefault();
        this.viewMode = 'year';
        this.renderPopup();
        this.positionPopup();
      });
      centerGroup.appendChild(yearBtn);
    } else {
      const startYear = Math.floor(this.viewYear / 16) * 16;
      const rangeBtn = this.document.createElement('button');
      rangeBtn.type = 'button';
      rangeBtn.className = 'current';
      rangeBtn.textContent = `${startYear} - ${startYear + 15}`;
      rangeBtn.addEventListener('click', (e) => {
        e.preventDefault();
        this.viewMode = 'day';
        this.renderPopup();
        this.positionPopup();
      });
      centerGroup.appendChild(rangeBtn);
    }

    const nextBtn = this.document.createElement('button');
    nextBtn.type = 'button';
    nextBtn.className = 'next';
    nextBtn.setAttribute('aria-label', 'Next');
    nextBtn.innerHTML = '<span>&rsaquo;</span>';
    nextBtn.addEventListener('click', (e) => {
      e.preventDefault();
      this.stepNavigation(1);
    });

    head.appendChild(prevBtn);
    head.appendChild(centerGroup);
    head.appendChild(nextBtn);
    return head;
  }

  private stepNavigation(delta: number): void {
    if (this.viewMode === 'day') {
      const next = new Date(this.viewYear, this.viewMonth + delta, 1);
      this.viewYear = next.getFullYear();
      this.viewMonth = next.getMonth();
    } else if (this.viewMode === 'month') {
      this.viewYear += delta;
    } else {
      this.viewYear += delta * 16;
    }
    this.renderPopup();
    this.positionPopup();
  }

  private buildBody(): HTMLElement {
    const body = this.document.createElement('div');
    body.className = 'bs-datepicker-body';

    if (this.viewMode === 'day') {
      body.appendChild(this.buildDaysTable());
    } else if (this.viewMode === 'month') {
      body.appendChild(this.buildMonthsTable());
    } else {
      body.appendChild(this.buildYearsTable());
    }
    return body;
  }

  private buildDaysTable(): HTMLElement {
    const table = this.document.createElement('table');
    table.className = 'days weeks';
    table.setAttribute('role', 'grid');

    const thead = this.document.createElement('thead');
    const headRow = this.document.createElement('tr');
    for (const dayName of DP_WEEKDAYS) {
      const th = this.document.createElement('th');
      th.textContent = dayName;
      headRow.appendChild(th);
    }
    thead.appendChild(headRow);
    table.appendChild(thead);

    const tbody = this.document.createElement('tbody');
    const firstOfMonth = new Date(this.viewYear, this.viewMonth, 1);
    const startOffset = firstOfMonth.getDay();
    const gridStart = new Date(this.viewYear, this.viewMonth, 1 - startOffset, 12, 0, 0, 0);
    const today = new Date();

    for (let weekIdx = 0; weekIdx < 6; weekIdx++) {
      const tr = this.document.createElement('tr');
      for (let colIdx = 0; colIdx < 7; colIdx++) {
        const cellDate = new Date(
          gridStart.getFullYear(),
          gridStart.getMonth(),
          gridStart.getDate() + weekIdx * 7 + colIdx,
          12, 0, 0, 0
        );
        const td = this.document.createElement('td');
        td.setAttribute('role', 'gridcell');

        const span = this.document.createElement('span');
        span.textContent = String(cellDate.getDate());

        const isOtherMonth = cellDate.getMonth() !== this.viewMonth;
        const isDisabled = this.isDateDisabled(cellDate);
        const isSelected = !!(this._selectedDate && dpIsSameDay(cellDate, this._selectedDate));
        const isToday = dpIsSameDay(cellDate, today);

        if (isOtherMonth) {
          span.classList.add('is-other-month');
        }
        if (isToday) {
          span.classList.add('today');
        }
        if (isSelected) {
          span.classList.add('selected');
        }
        if (isDisabled) {
          span.classList.add('disabled');
        }
        for (const cls of this.customClassesFor(cellDate)) {
          span.classList.add(cls);
        }

        if (!isDisabled) {
          span.addEventListener('click', (e) => {
            e.preventDefault();
            e.stopPropagation();
            this.commitSelection(cellDate, true);
          });
        }

        td.appendChild(span);
        tr.appendChild(td);
      }
      tbody.appendChild(tr);
    }

    table.appendChild(tbody);
    return table;
  }

  private buildMonthsTable(): HTMLElement {
    const table = this.document.createElement('table');
    table.className = 'months';
    const tbody = this.document.createElement('tbody');

    for (let row = 0; row < 4; row++) {
      const tr = this.document.createElement('tr');
      for (let col = 0; col < 3; col++) {
        const mIdx = row * 3 + col;
        const td = this.document.createElement('td');
        const span = this.document.createElement('span');
        span.textContent = DP_MONTH_SHORT[mIdx];
        if (mIdx === this.viewMonth && this._selectedDate?.getFullYear() === this.viewYear) {
          span.classList.add('selected');
        }
        span.addEventListener('click', (e) => {
          e.preventDefault();
          e.stopPropagation();
          this.viewMonth = mIdx;
          this.viewMode = 'day';
          this.renderPopup();
          this.positionPopup();
        });
        td.appendChild(span);
        tr.appendChild(td);
      }
      tbody.appendChild(tr);
    }
    table.appendChild(tbody);
    return table;
  }

  private buildYearsTable(): HTMLElement {
    const table = this.document.createElement('table');
    table.className = 'years';
    const tbody = this.document.createElement('tbody');
    const startYear = Math.floor(this.viewYear / 16) * 16;

    for (let row = 0; row < 4; row++) {
      const tr = this.document.createElement('tr');
      for (let col = 0; col < 4; col++) {
        const y = startYear + row * 4 + col;
        const td = this.document.createElement('td');
        const span = this.document.createElement('span');
        span.textContent = String(y);
        if (y === this.viewYear) {
          span.classList.add('selected');
        }
        span.addEventListener('click', (e) => {
          e.preventDefault();
          e.stopPropagation();
          this.viewYear = y;
          this.viewMode = 'month';
          this.renderPopup();
          this.positionPopup();
        });
        td.appendChild(span);
        tr.appendChild(td);
      }
      tbody.appendChild(tr);
    }
    table.appendChild(tbody);
    return table;
  }

  private buildFooter(): HTMLElement {
    const footer = this.document.createElement('div');
    footer.className = 'bs-datepicker-footer';

    const todayBtn = this.document.createElement('button');
    todayBtn.type = 'button';
    todayBtn.textContent = 'Today';
    const now = new Date();
    const todayDisabled = this.isDateDisabled(now);
    todayBtn.disabled = todayDisabled;
    if (!todayDisabled) {
      todayBtn.addEventListener('click', (e) => {
        e.preventDefault();
        e.stopPropagation();
        this.commitSelection(new Date(), true);
      });
    }

    const clearBtn = this.document.createElement('button');
    clearBtn.type = 'button';
    clearBtn.textContent = 'Clear';
    clearBtn.addEventListener('click', (e) => {
      e.preventDefault();
      e.stopPropagation();
      this.commitSelection(null, true);
    });

    footer.appendChild(todayBtn);
    footer.appendChild(clearBtn);
    return footer;
  }

  private positionPopup(): void {
    if (!this.popupEl || !this.element?.nativeElement) {
      return;
    }
    const inputRect = this.element.nativeElement.getBoundingClientRect();
    const popupRect = this.popupEl.getBoundingClientRect();
    const popupHeight = popupRect.height || 320;
    const popupWidth = popupRect.width || 280;
    const vw = this.document.documentElement.clientWidth || window.innerWidth;
    const vh = this.document.documentElement.clientHeight || window.innerHeight;

    const spaceBelow = vh - inputRect.bottom;
    const placeAbove = spaceBelow < popupHeight + 8 && inputRect.top > popupHeight + 8;
    const top = placeAbove
      ? Math.max(8, inputRect.top - popupHeight - 4)
      : Math.min(vh - popupHeight - 8, inputRect.bottom + 4);
    const left = Math.max(8, Math.min(vw - popupWidth - 8, inputRect.left));

    this.popupEl.classList.toggle('top', placeAbove);
    this.popupEl.classList.toggle('bottom', !placeAbove);
    this.popupEl.style.top = `${top}px`;
    this.popupEl.style.left = `${left}px`;
  }

  private registerGlobalListeners(): void {
    this.unregisterGlobalListeners();
    this.ngZone.runOutsideAngular(() => {
      const onDocMouseDown = (event: MouseEvent) => {
        if (!this.outsideClick || !this.popupEl) {
          return;
        }
        const target = event.target as Node | null;
        if (target && (this.element.nativeElement.contains(target) || this.popupEl.contains(target))) {
          return;
        }
        this.ngZone.run(() => this.hide());
      };
      const onDocKeyDown = (event: KeyboardEvent) => {
        if (event.key === 'Escape' && this.popupEl) {
          this.ngZone.run(() => this.hide());
        }
      };
      const onWinChange = () => {
        if (this.popupEl) {
          this.positionPopup();
        }
      };

      this.document.addEventListener('mousedown', onDocMouseDown, true);
      this.document.addEventListener('keydown', onDocKeyDown, true);
      window.addEventListener('resize', onWinChange, true);
      window.addEventListener('scroll', onWinChange, true);

      this.docMouseDownUnlisten = () => this.document.removeEventListener('mousedown', onDocMouseDown, true);
      this.docKeyDownUnlisten = () => this.document.removeEventListener('keydown', onDocKeyDown, true);
      this.windowResizeUnlisten = () => window.removeEventListener('resize', onWinChange, true);
      this.windowScrollUnlisten = () => window.removeEventListener('scroll', onWinChange, true);
    });
  }

  private unregisterGlobalListeners(): void {
    this.docMouseDownUnlisten?.();
    this.docMouseDownUnlisten = null;
    this.docKeyDownUnlisten?.();
    this.docKeyDownUnlisten = null;
    this.windowResizeUnlisten?.();
    this.windowResizeUnlisten = null;
    this.windowScrollUnlisten?.();
    this.windowScrollUnlisten = null;
  }
}

@Directive({
  selector: '[bsDaterangepicker]',
  exportAs: 'bsDaterangepicker',
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      useExisting: forwardRef(() => BsDaterangepickerDirective),
      multi: true
    }
  ]
})
export class BsDaterangepickerDirective extends BsDatepickerDirective {}

@Component({
  selector: 'datepicker',
  template: ''
})
export class DatePickerComponent {}

@Directive({
  selector: '[typeahead]'
})
export class TypeaheadDirective {
  @Input() typeahead: any;
  @Input() typeaheadOptionField: any;
  @Input() typeaheadOptionsLimit: any;
  @Input() typeaheadMinLength: any;
  @Input() typeaheadWaitMs: any;
  @Input() typeaheadScrollable: any;
  @Input() typeaheadOptionsInScrollableView: any;
  @Input() typeaheadAsync: any;
  @Input() typeaheadLatinize: any;
  @Input() typeaheadSingleWords: any;
  @Input() typeaheadWordDelimiters: any;
  @Input() typeaheadPhraseDelimiters: any;
  @Input() typeaheadItemTemplate: any;
  @Input() typeaheadGroupField: any;
  @Input() typeaheadSelectFirstItem: any;
  @Input() typeaheadIsFirstItemActive: any;
  @Input() typeaheadBindTo: any;
  @Input() isAnimated: any;
  @Output() typeaheadOnSelect = new EventEmitter<TypeaheadMatch>();
  @Output() typeaheadNoResults = new EventEmitter<boolean>();
  @Output() typeaheadLoading = new EventEmitter<boolean>();
}

@Directive({
  selector: '[tooltip]',
  exportAs: 'bs-tooltip'
})
export class TooltipDirective {
  @Input() tooltip: any;
  @Input() placement: any;
  @Input() triggers: any;
  @Input() container: any;
  @Input() adaptivePosition: any;
  @Input() delay: any;
  @Input() isDisabled: any;
  isOpen = false;

  show(): void {
    this.isOpen = true;
  }

  hide(): void {
    this.isOpen = false;
  }

  toggle(): void {
    this.isOpen ? this.hide() : this.show();
  }
}

@Directive({
  selector: '[popover]',
  exportAs: 'bs-popover'
})
export class PopoverDirective extends TooltipDirective {
  @Input() popover: any;
  @Input() popoverTitle: any;
}

@Component({
  selector: 'alert,bs-alert',
  template: '<div class="alert" [ngClass]="type ? \'alert-\' + type : null"><ng-content></ng-content></div>'
})
export class AlertComponent {
  @Input() type: any;
  @Input() dismissible: any;
  @Input() dismissOnTimeout: any;
  @Output() onClosed = new EventEmitter<AlertComponent>();

  close(): void {
    this.onClosed.emit(this);
  }
}

@Component({
  selector: 'accordion',
  template: '<ng-content></ng-content>'
})
export class AccordionComponent {
  @Input() closeOthers: any;
  @Input() isAnimated: any;
}

@Component({
  selector: 'accordion-group',
  template: '<div class="card"><div class="card-body"><ng-content></ng-content></div></div>'
})
export class AccordionPanelComponent {
  @Input() heading: any;
  @Input() isOpen: any;
  @Input() isDisabled: any;
  @Output() isOpenChange = new EventEmitter<boolean>();
}

@Directive({
  selector: '[accordion-heading]'
})
export class AccordionHeadingDirective {}

abstract class ValueAccessorBase implements ControlValueAccessor {
  value: any;
  disabled = false;
  protected onChange: (value: any) => void = () => {};
  protected onTouched: () => void = () => {};

  writeValue(value: any): void {
    this.value = value;
  }

  registerOnChange(fn: (value: any) => void): void {
    this.onChange = fn;
  }

  registerOnTouched(fn: () => void): void {
    this.onTouched = fn;
  }

  setDisabledState(isDisabled: boolean): void {
    this.disabled = isDisabled;
  }

  protected setValue(value: any): void {
    this.value = value;
    this.onChange(value);
    this.onTouched();
  }
}

@Component({
  selector: 'timepicker',
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      useExisting: forwardRef(() => TimepickerComponent),
      multi: true
    }
  ],
  template: `
    <input
      class="form-control"
      type="time"
      [disabled]="disabled"
      [value]="value || ''"
      (input)="setFromInput($event)">
  `
})
export class TimepickerComponent extends ValueAccessorBase {
  @Input() hourStep: any;
  @Input() minuteStep: any;
  @Input() showMeridian: any;
  @Input() readonlyInput: any;
  @Input() mousewheel: any;
  @Input() arrowkeys: any;

  setFromInput(event: Event): void {
    this.setValue((event.target as HTMLInputElement).value);
  }
}

@Component({
  selector: 'pagination,pager',
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      useExisting: forwardRef(() => PaginationComponent),
      multi: true
    }
  ],
  template: `
    <ul class="pagination mb-0">
      <li class="page-item" [class.disabled]="page <= 1">
        <button class="page-link" type="button" (click)="selectPage(page - 1)">Prev</button>
      </li>
      <li class="page-item active">
        <button class="page-link" type="button">{{ page }}</button>
      </li>
      <li class="page-item">
        <button class="page-link" type="button" (click)="selectPage(page + 1)">Next</button>
      </li>
    </ul>
  `
})
export class PaginationComponent extends ValueAccessorBase {
  @Input() totalItems = 0;
  @Input() itemsPerPage = 10;
  @Input() maxSize: any;
  @Input() boundaryLinks: any;
  @Input() directionLinks: any;
  @Input() rotate: any;
  @Output() pageChanged = new EventEmitter<{ page: number; itemsPerPage: number }>();

  get page(): number {
    return Number(this.value) || 1;
  }

  selectPage(page: number): void {
    const nextPage = Math.max(1, page);
    this.setValue(nextPage);
    this.pageChanged.emit({ page: nextPage, itemsPerPage: Number(this.itemsPerPage) || 10 });
  }
}

@Directive({
  selector: '[btnRadio]',
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      useExisting: forwardRef(() => ButtonRadioDirective),
      multi: true
    }
  ]
})
export class ButtonRadioDirective extends ValueAccessorBase {
  @Input() btnRadio: any;
  @Input() uncheckable: any;

  @HostBinding('class.active') get active(): boolean {
    return this.value === this.btnRadio;
  }

  @HostListener('click')
  select(): void {
    this.setValue(this.btnRadio);
  }
}

@Directive({
  selector: '[btnCheckbox]',
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      useExisting: forwardRef(() => ButtonCheckboxDirective),
      multi: true
    }
  ]
})
export class ButtonCheckboxDirective extends ValueAccessorBase {
  @Input() btnCheckboxTrue: any = true;
  @Input() btnCheckboxFalse: any = false;

  @HostBinding('class.active') get active(): boolean {
    return this.value === this.btnCheckboxTrue || this.value === true;
  }

  @HostListener('click')
  toggle(): void {
    this.setValue(this.active ? this.btnCheckboxFalse : this.btnCheckboxTrue);
  }
}

@Directive({
  selector: '[tabHeading]'
})
export class TabHeadingDirective {}

@Component({
  selector: 'tab',
  template: '<div class="tab-pane active"><ng-content></ng-content></div>'
})
export class TabDirective {
  @Input() heading: any;
  @Input() active: any;
  @Input() disabled: any;
  @Output() selectTab = new EventEmitter<TabDirective>();
  @Output() deselect = new EventEmitter<TabDirective>();
}

@Component({
  selector: 'tabset',
  template: '<div class="tab-content"><ng-content></ng-content></div>'
})
export class TabsetComponent {
  @Input() vertical: any;
  @Input() justified: any;
  @Input() type: any;
}

@Component({
  selector: 'carousel',
  template: '<div class="carousel slide"><div class="carousel-inner"><ng-content></ng-content></div></div>'
})
export class CarouselComponent extends ValueAccessorBase {
  @Input() interval: any;
  @Input() noWrap: any;
  @Input() noPause: any;
  @Input() activeSlide: any;
  @Output() activeSlideChange = new EventEmitter<any>();
}

@Component({
  selector: 'slide',
  template: '<div class="carousel-item active"><ng-content></ng-content></div>'
})
export class SlideComponent {
  @Input() active: any;
}

@Directive({
  selector: '[collapse]'
})
export class CollapseDirective {
  @Input() collapse: any;
  @Output() collapsed = new EventEmitter<void>();
  @Output() expanded = new EventEmitter<void>();

  @HostBinding('class.collapse') collapseClass = true;
  @HostBinding('class.show') get showClass(): boolean {
    return !this.collapse;
  }
}

@Component({
  selector: 'progressbar',
  template: `
    <div
      class="progress-bar"
      role="progressbar"
      [ngClass]="type ? 'bg-' + type : null"
      [style.width.%]="percent">
      <ng-content></ng-content>
    </div>
  `
})
export class ProgressbarComponent {
  @Input() value = 0;
  @Input() max = 100;
  @Input() type: any;
  @Input() animate: any;
  @Input() striped: any;

  get percent(): number {
    const max = Number(this.max) || 100;
    return Math.max(0, Math.min(100, (Number(this.value) || 0) * 100 / max));
  }
}

const MODAL_DECLARATIONS = [ModalDirective, ModalBackdropComponent, ModalContainerComponent];
const DROPDOWN_DECLARATIONS = [BsDropdownDirective, BsDropdownToggleDirective, BsDropdownMenuDirective];
const DATEPICKER_DECLARATIONS = [BsDatepickerDirective, BsDaterangepickerDirective, DatePickerComponent];
const TOOLTIP_DECLARATIONS = [TooltipDirective];
const POPOVER_DECLARATIONS = [PopoverDirective];
const TABS_DECLARATIONS = [TabsetComponent, TabDirective, TabHeadingDirective];
const ACCORDION_DECLARATIONS = [AccordionComponent, AccordionPanelComponent, AccordionHeadingDirective];
const BUTTON_DECLARATIONS = [ButtonRadioDirective, ButtonCheckboxDirective];
const CAROUSEL_DECLARATIONS = [CarouselComponent, SlideComponent];

@NgModule({
  imports: [CommonModule],
  declarations: MODAL_DECLARATIONS,
  exports: MODAL_DECLARATIONS,
  providers: [BsModalService]
})
export class ModalModule {
  static forRoot(): ModuleWithProviders<ModalModule> {
    return withRoot(ModalModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: DROPDOWN_DECLARATIONS,
  exports: DROPDOWN_DECLARATIONS,
  providers: [BsDropdownConfig]
})
export class BsDropdownModule {
  static forRoot(): ModuleWithProviders<BsDropdownModule> {
    return withRoot(BsDropdownModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: DATEPICKER_DECLARATIONS,
  exports: DATEPICKER_DECLARATIONS,
  providers: [BsDatepickerConfig]
})
export class BsDatepickerModule {
  static forRoot(): ModuleWithProviders<BsDatepickerModule> {
    return withRoot(BsDatepickerModule);
  }
}

@NgModule({
  imports: [CommonModule, BsDatepickerModule],
  exports: [BsDatepickerModule]
})
export class DatepickerModule {
  static forRoot(): ModuleWithProviders<DatepickerModule> {
    return withRoot(DatepickerModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: [TypeaheadDirective],
  exports: [TypeaheadDirective],
  providers: [TypeaheadConfig]
})
export class TypeaheadModule {
  static forRoot(): ModuleWithProviders<TypeaheadModule> {
    return withRoot(TypeaheadModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: TOOLTIP_DECLARATIONS,
  exports: TOOLTIP_DECLARATIONS,
  providers: [TooltipConfig]
})
export class TooltipModule {
  static forRoot(): ModuleWithProviders<TooltipModule> {
    return withRoot(TooltipModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: POPOVER_DECLARATIONS,
  exports: POPOVER_DECLARATIONS,
  providers: [PopoverConfig]
})
export class PopoverModule {
  static forRoot(): ModuleWithProviders<PopoverModule> {
    return withRoot(PopoverModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: TABS_DECLARATIONS,
  exports: TABS_DECLARATIONS
})
export class TabsModule {
  static forRoot(): ModuleWithProviders<TabsModule> {
    return withRoot(TabsModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: CAROUSEL_DECLARATIONS,
  exports: CAROUSEL_DECLARATIONS,
  providers: [CarouselConfig]
})
export class CarouselModule {
  static forRoot(): ModuleWithProviders<CarouselModule> {
    return withRoot(CarouselModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: [CollapseDirective],
  exports: [CollapseDirective]
})
export class CollapseModule {
  static forRoot(): ModuleWithProviders<CollapseModule> {
    return withRoot(CollapseModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: [ProgressbarComponent],
  exports: [ProgressbarComponent]
})
export class ProgressbarModule {
  static forRoot(): ModuleWithProviders<ProgressbarModule> {
    return withRoot(ProgressbarModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: [AlertComponent],
  exports: [AlertComponent],
  providers: [AlertConfig]
})
export class AlertModule {
  static forRoot(): ModuleWithProviders<AlertModule> {
    return withRoot(AlertModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: ACCORDION_DECLARATIONS,
  exports: ACCORDION_DECLARATIONS,
  providers: [AccordionConfig]
})
export class AccordionModule {
  static forRoot(): ModuleWithProviders<AccordionModule> {
    return withRoot(AccordionModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: [TimepickerComponent],
  exports: [TimepickerComponent],
  providers: [TimepickerConfig]
})
export class TimepickerModule {
  static forRoot(): ModuleWithProviders<TimepickerModule> {
    return withRoot(TimepickerModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: [PaginationComponent],
  exports: [PaginationComponent],
  providers: [PaginationConfig]
})
export class PaginationModule {
  static forRoot(): ModuleWithProviders<PaginationModule> {
    return withRoot(PaginationModule);
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: BUTTON_DECLARATIONS,
  exports: BUTTON_DECLARATIONS
})
export class ButtonsModule {
  static forRoot(): ModuleWithProviders<ButtonsModule> {
    return withRoot(ButtonsModule);
  }
}
