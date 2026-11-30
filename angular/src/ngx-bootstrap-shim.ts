import { CommonModule } from '@angular/common';
import {
  Component,
  Directive,
  ElementRef,
  EventEmitter,
  forwardRef,
  HostBinding,
  HostListener,
  Injectable,
  Input,
  ModuleWithProviders,
  NgModule,
  OnInit,
  Optional,
  Output,
  Renderer2,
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
export class BsDatepickerConfig {}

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

@Directive({
  selector: '[bsDatepicker]',
  exportAs: 'bsDatepicker'
})
export class BsDatepickerDirective {
  @Input() bsConfig: any;
  @Input() bsValue: any;
  @Input() minDate: any;
  @Input() maxDate: any;
  @Input() dateCustomClasses: any;
  @Input() dateTooltipTexts: any;
  @Input() datesDisabled: any;
  @Input() datesEnabled: any;
  @Input() daysDisabled: any;
  @Input() keepDatesOutOfRules: any;
  @Input() placement: any;
  @Input() container: any;
  @Input() triggers: any;
  @Input() outsideClick: any;
  @Output() bsValueChange = new EventEmitter<any>();

  show(): void {}
  hide(): void {}
  toggle(): void {}
}

@Directive({
  selector: '[bsDaterangepicker]',
  exportAs: 'bsDaterangepicker'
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
