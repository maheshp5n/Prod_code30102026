import { CommonModule, DOCUMENT } from '@angular/common';
import {
  Component,
  Directive,
  ElementRef,
  HostBinding,
  HostListener,
  Inject,
  Input,
  ModuleWithProviders,
  NgModule,
  OnDestroy,
  OnInit,
  Renderer2
} from '@angular/core';
import { NavigationEnd, Router, RouterModule } from '@angular/router';
import { Subscription } from 'rxjs';

function isEnabled(value: any): boolean {
  return value !== false && value !== 'false' && value !== null && value !== undefined;
}

function asClassList(value: any): string | string[] | Set<string> | { [klass: string]: any } {
  return value || '';
}

@Directive({
  selector: '[appHtmlAttr]'
})
export class HtmlAttributesDirective {
  @Input() set appHtmlAttr(attributes: { [key: string]: any }) {
    if (!attributes) {
      return;
    }

    Object.keys(attributes).forEach((name) => {
      const value = attributes[name];

      if (name === 'class') {
        String(value).split(/\s+/).filter(Boolean).forEach((className) => {
          this.renderer.addClass(this.element.nativeElement, className);
        });
        return;
      }

      if (name === 'style' && typeof value === 'object') {
        Object.keys(value).forEach((styleName) => {
          this.renderer.setStyle(this.element.nativeElement, styleName, value[styleName]);
        });
        return;
      }

      if (value !== null && value !== undefined) {
        this.renderer.setAttribute(this.element.nativeElement, name, String(value));
      }
    });
  }

  constructor(private renderer: Renderer2, private element: ElementRef) {}
}

@Directive({
  selector: '[appSidebarToggler]'
})
export class SidebarToggleDirective {
  @Input('appSidebarToggler') breakpoint: any;

  constructor(@Inject(DOCUMENT) private document: Document) {}

  @HostListener('click', ['$event'])
  toggle(event: Event): void {
    event.preventDefault();
    this.document.body.classList.toggle('sidebar-show');
    this.document.body.classList.toggle('sidebar-lg-show');
  }
}

@Directive({
  selector: '[appMobileSidebarToggler]'
})
export class MobileSidebarToggleDirective {
  constructor(@Inject(DOCUMENT) private document: Document) {}

  @HostListener('click', ['$event'])
  toggle(event: Event): void {
    event.preventDefault();
    this.document.body.classList.toggle('sidebar-show');
  }
}

@Directive({
  selector: '[appAsideMenuToggler]'
})
export class AsideToggleDirective {
  @Input('appAsideMenuToggler') breakpoint: any;

  constructor(@Inject(DOCUMENT) private document: Document) {}

  @HostListener('click', ['$event'])
  toggle(event: Event): void {
    event.preventDefault();
    this.document.body.classList.toggle('aside-menu-show');
  }
}

@Directive({
  selector: '[appSidebarMinimizer]'
})
export class SidebarMinimizeDirective {
  constructor(@Inject(DOCUMENT) private document: Document) {}

  @HostListener('click', ['$event'])
  toggle(event: Event): void {
    event.preventDefault();
    this.document.body.classList.toggle('sidebar-minimized');
  }
}

@Directive({
  selector: '[appSidebarClose]'
})
export class SidebarCloseDirective {
  constructor(@Inject(DOCUMENT) private document: Document) {}

  @HostListener('click')
  close(): void {
    this.document.body.classList.remove('sidebar-show', 'sidebar-lg-show');
  }
}

@Directive({
  selector: '[appBrandMinimizer]'
})
export class BrandMinimizeDirective {
  constructor(@Inject(DOCUMENT) private document: Document) {}

  @HostListener('click', ['$event'])
  toggle(event: Event): void {
    event.preventDefault();
    this.document.body.classList.toggle('brand-minimized');
  }
}

@Directive({
  selector: '[appNavDropdown]'
})
export class NavDropdownDirective {
  constructor(private element: ElementRef) {}

  toggle(): void {
    this.element.nativeElement.classList.toggle('open');
  }
}

@Directive({
  selector: '[appNavDropdownToggle]'
})
export class NavDropdownToggleDirective {
  constructor(private dropdown: NavDropdownDirective) {}

  @HostListener('click', ['$event'])
  toggle(event: Event): void {
    event.preventDefault();
    this.dropdown.toggle();
  }
}

const LAYOUT_DIRECTIVES = [
  HtmlAttributesDirective,
  SidebarToggleDirective,
  MobileSidebarToggleDirective,
  AsideToggleDirective,
  SidebarMinimizeDirective,
  SidebarCloseDirective,
  BrandMinimizeDirective,
  NavDropdownDirective,
  NavDropdownToggleDirective
];

@Component({
  selector: 'app-header',
  host: {
    class: 'app-header navbar',
    '[class.fixed-top]': 'isFixed'
  },
  template: `
    <button
      *ngIf="isVisible(mobileSidebarToggler)"
      class="navbar-toggler d-lg-none"
      type="button"
      appMobileSidebarToggler>
      <span class="navbar-toggler-icon"></span>
    </button>

    <a
      *ngIf="hasBrand"
      class="navbar-brand"
      [routerLink]="navbarBrandRouterLink || null"
      [attr.href]="navbarBrandRouterLink ? null : (navbarBrandHref || '#')">
      <img
        *ngIf="navbarBrandFull?.src"
        class="navbar-brand-full"
        [src]="navbarBrandFull.src"
        [attr.width]="navbarBrandFull.width"
        [attr.height]="navbarBrandFull.height"
        [attr.alt]="navbarBrandFull.alt || ''">
      <img
        *ngIf="navbarBrandMinimized?.src"
        class="navbar-brand-minimized"
        [src]="navbarBrandMinimized.src"
        [attr.width]="navbarBrandMinimized.width"
        [attr.height]="navbarBrandMinimized.height"
        [attr.alt]="navbarBrandMinimized.alt || ''">
      <span *ngIf="navbarBrandText">{{ navbarBrandText }}</span>
    </a>

    <button
      *ngIf="isVisible(sidebarToggler)"
      class="navbar-toggler sidebar-toggler d-md-down-none"
      type="button"
      [appSidebarToggler]="sidebarToggler">
      <span class="navbar-toggler-icon"></span>
    </button>

    <ng-content></ng-content>

    <button
      *ngIf="isVisible(asideMenuToggler)"
      class="navbar-toggler aside-menu-toggler d-md-down-none"
      type="button"
      [appAsideMenuToggler]="asideMenuToggler">
      <span class="navbar-toggler-icon"></span>
    </button>
  `
})
export class AppHeaderComponent implements OnInit, OnDestroy {
  @Input() fixed: any;
  @Input() navbarBrand: any;
  @Input() navbarBrandFull: any;
  @Input() navbarBrandMinimized: any;
  @Input() navbarBrandText: any;
  @Input() navbarBrandHref: any;
  @Input() navbarBrandRouterLink: any;
  @Input() sidebarToggler: any = false;
  @Input() mobileSidebarToggler: any = true;
  @Input() asideMenuToggler: any = false;
  @Input() mobileAsideMenuToggler: any = false;

  isFixed = false;

  constructor(@Inject(DOCUMENT) private document: Document) {}

  get hasBrand(): boolean {
    return !!(this.navbarBrand || this.navbarBrandFull || this.navbarBrandMinimized || this.navbarBrandText);
  }

  ngOnInit(): void {
    this.isFixed = isEnabled(this.fixed);
    if (this.isFixed) {
      this.document.body.classList.add('header-fixed');
    }
  }

  ngOnDestroy(): void {
    this.document.body.classList.remove('header-fixed');
  }

  isVisible(value: any): boolean {
    return isEnabled(value);
  }
}

@Component({
  selector: 'app-footer',
  host: {
    class: 'app-footer'
  },
  template: '<ng-content></ng-content>'
})
export class AppFooterComponent {}

@Component({
  selector: 'app-aside, cui-aside',
  host: {
    class: 'aside-menu'
  },
  template: '<ng-content></ng-content>'
})
export class AppAsideComponent implements OnInit, OnDestroy {
  @Input() display: any;
  @Input() fixed: any;
  @Input() offCanvas: any;

  constructor(@Inject(DOCUMENT) private document: Document) {}

  ngOnInit(): void {
    if (isEnabled(this.fixed)) {
      this.document.body.classList.add('aside-menu-fixed');
    }
  }

  ngOnDestroy(): void {
    this.document.body.classList.remove('aside-menu-fixed');
  }
}

@Component({
  selector: 'app-breadcrumb',
  template: ''
})
export class AppBreadcrumbComponent {
  @Input() fixed: any;
}

@Component({
  selector: 'cui-breadcrumb',
  template: '<ol class="breadcrumb"><ng-content></ng-content></ol>'
})
export class CuiBreadcrumbComponent {
  @Input() fixed: any;
}

@Component({
  selector: 'app-sidebar',
  host: {
    class: 'sidebar'
  },
  template: '<ng-content></ng-content>'
})
export class AppSidebarComponent implements OnInit, OnDestroy {
  @Input() compact: any;
  @Input() display: any;
  @Input() fixed: any;
  @Input() minimized: any;
  @Input() offCanvas: any;

  constructor(@Inject(DOCUMENT) private document: Document) {}

  ngOnInit(): void {
    if (isEnabled(this.fixed)) {
      this.document.body.classList.add('sidebar-fixed');
    }
    if (isEnabled(this.minimized)) {
      this.document.body.classList.add('sidebar-minimized');
    }
  }

  ngOnDestroy(): void {
    this.document.body.classList.remove('sidebar-fixed');
  }
}

@Component({
  selector: 'app-sidebar-minimizer',
  host: {
    class: 'sidebar-minimizer'
  },
  template: ''
})
export class AppSidebarMinimizerComponent {
  constructor(@Inject(DOCUMENT) private document: Document) {}

  @HostListener('click', ['$event'])
  toggle(event: Event): void {
    event.preventDefault();
    this.document.body.classList.toggle('sidebar-minimized');
  }
}

@Component({
  selector: 'app-sidebar-header',
  template: '<ng-content></ng-content>'
})
export class AppSidebarHeaderComponent {}

@Component({
  selector: 'app-sidebar-footer',
  template: '<ng-content></ng-content>'
})
export class AppSidebarFooterComponent {}

@Component({
  selector: 'app-sidebar-form',
  template: '<ng-content></ng-content>'
})
export class AppSidebarFormComponent {}

@Component({
  selector: 'app-sidebar-nav',
  host: {
    class: 'sidebar-nav',
    role: 'navigation'
  },
  template: `
    <ul class="nav">
      <ng-container *ngFor="let item of navItems || []">
        <ng-container [ngTemplateOutlet]="navItem" [ngTemplateOutletContext]="{ $implicit: item }"></ng-container>
      </ng-container>
    </ul>

    <ng-template #navItem let-item>
      <li
        *ngIf="item?.divider"
        class="nav-divider"
        [ngClass]="item?.class"
        [appHtmlAttr]="item?.attributes">
      </li>

      <li
        *ngIf="item?.title"
        class="nav-title"
        [ngClass]="item?.class"
        [appHtmlAttr]="item?.attributes">
        {{ item?.name }}
      </li>

      <li
        *ngIf="!item?.divider && !item?.title && item?.children?.length"
        class="nav-item nav-dropdown"
        [class.open]="isOpen(item)"
        [ngClass]="item?.class"
        [appHtmlAttr]="item?.attributes">
        <a
          class="nav-link nav-dropdown-toggle"
          href="javascript:void(0)"
          role="button"
          [attr.aria-expanded]="isOpen(item)"
          (click)="toggleDropdown($event, item)">
          <i *ngIf="item?.icon" [ngClass]="item.icon"></i>
          <span>{{ item?.name }}</span>
          <span *ngIf="item?.badge" class="badge" [ngClass]="badgeClass(item)">{{ item.badge.text }}</span>
        </a>
        <ul class="nav-dropdown-items">
          <ng-container *ngFor="let child of item.children">
            <ng-container [ngTemplateOutlet]="navItem" [ngTemplateOutletContext]="{ $implicit: child }"></ng-container>
          </ng-container>
        </ul>
      </li>

      <li
        *ngIf="!item?.divider && !item?.title && !item?.children?.length"
        class="nav-item"
        [ngClass]="item?.class">
        <a
          *ngIf="isExternal(item?.url); else internalLink"
          class="nav-link"
          [href]="item?.url || '#'"
          [appHtmlAttr]="item?.attributes">
          <i *ngIf="item?.icon" [ngClass]="item.icon"></i>
          <span>{{ item?.name }}</span>
          <span *ngIf="item?.badge" class="badge" [ngClass]="badgeClass(item)">{{ item.badge.text }}</span>
        </a>
        <ng-template #internalLink>
          <a
            class="nav-link"
            [class.active]="isActive(item)"
            [attr.href]="linkHref(item)"
            (click)="navigate($event, item)"
            [appHtmlAttr]="item?.attributes">
            <i *ngIf="item?.icon" [ngClass]="item.icon"></i>
            <span>{{ item?.name }}</span>
            <span *ngIf="item?.badge" class="badge" [ngClass]="badgeClass(item)">{{ item.badge.text }}</span>
          </a>
        </ng-template>
      </li>
    </ng-template>
  `
})
export class AppSidebarNavComponent implements OnDestroy {
  @Input() navItems: Array<any> = [];
  @Input() perfectScrollbar: any;
  @Input() disabled: any;

  private dropdownStates = new Map<string, boolean>();
  private routerSub: Subscription;
  private lastUrl: string;

  constructor(private router: Router) {
    this.lastUrl = this.stripUrl(this.router.url);
    this.routerSub = this.router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        const nextUrl = this.stripUrl(event.urlAfterRedirects || event.url);
        if (nextUrl !== this.lastUrl) {
          this.lastUrl = nextUrl;
          this.dropdownStates.clear();
        }
      }
    });
  }

  ngOnDestroy(): void {
    this.routerSub?.unsubscribe();
  }

  private itemKey(item: any): string {
    return `${item?.id ?? ''}|${item?.orderId ?? ''}|${item?.name ?? ''}|${this.linkFor(item)}`;
  }

  private stripUrl(rawUrl: any): string {
    return String(rawUrl || '').split(/[?#]/)[0];
  }

  toggleDropdown(event: Event, item: any): void {
    event.preventDefault();
    event.stopPropagation();
    const key = this.itemKey(item);
    this.dropdownStates.set(key, !this.isOpen(item));
  }

  isOpen(item: any): boolean {
    const key = this.itemKey(item);
    if (this.dropdownStates.has(key)) {
      return this.dropdownStates.get(key)!;
    }
    return this.hasActiveChild(item);
  }

  hasActiveChild(item: any): boolean {
    return !!item?.children?.some((child: any) => this.isActive(child) || this.hasActiveChild(child));
  }

  isActive(item: any): boolean {
    const url = this.linkFor(item);
    if (!url || this.isExternal(url)) {
      return false;
    }
    const currentPath = this.stripUrl(this.router.url);
    return currentPath === url || currentPath.startsWith(`${url}/`);
  }

  isExternal(url: any): boolean {
    return typeof url === 'string' && /^(https?:|mailto:|tel:)/.test(url);
  }

  navigate(event: Event, item: any): void {
    const url = this.linkFor(item);
    if (!url || this.isExternal(url)) {
      return;
    }

    event.preventDefault();
    this.router.navigateByUrl(url);
  }

  linkHref(item: any): string {
    const url = this.linkFor(item);
    return url ? `#${url}` : '#';
  }

  linkFor(item: any): string {
    const rawUrl = item?.url || item?.defaultUrl || item?.route || item?.path || '';
    return this.normalizeUrl(rawUrl);
  }

  normalizeUrl(rawUrl: any): string {
    if (rawUrl === null || rawUrl === undefined) {
      return '';
    }

    let url = String(rawUrl).trim();
    if (!url || url === '#') {
      return '';
    }

    if (this.isExternal(url)) {
      return url;
    }

    url = url.replace(/^https?:\/\/[^/]+/i, '');
    url = url.replace(/^\/?#\/?/, '/');

    if (!url.startsWith('/')) {
      url = `/${url}`;
    }

    return url.replace(/\/{2,}/g, '/');
  }

  badgeClass(item: any): string {
    const variant = item?.badge?.variant;
    return variant ? `badge-${variant}` : '';
  }

  asClassList(value: any): string | string[] | Set<string> | { [klass: string]: any } {
    return asClassList(value);
  }
}

const SIDEBAR_COMPONENTS = [
  AppSidebarComponent,
  AppSidebarHeaderComponent,
  AppSidebarFooterComponent,
  AppSidebarFormComponent,
  AppSidebarMinimizerComponent,
  AppSidebarNavComponent
];

@NgModule({
  imports: [CommonModule],
  declarations: LAYOUT_DIRECTIVES,
  exports: LAYOUT_DIRECTIVES
})
export class LayoutCoreModule {}

@NgModule({
  imports: [CommonModule, RouterModule, LayoutCoreModule],
  declarations: [AppAsideComponent],
  exports: [AppAsideComponent, LayoutCoreModule]
})
export class AppAsideModule {}

@NgModule({
  imports: [CommonModule, RouterModule],
  declarations: [AppBreadcrumbComponent, CuiBreadcrumbComponent],
  exports: [AppBreadcrumbComponent, CuiBreadcrumbComponent]
})
export class AppBreadcrumbModule {
  static forRoot(config?: any): ModuleWithProviders<AppBreadcrumbModule> {
    return {
      ngModule: AppBreadcrumbModule,
      providers: []
    };
  }
}

@NgModule({
  imports: [CommonModule],
  declarations: [AppFooterComponent],
  exports: [AppFooterComponent]
})
export class AppFooterModule {}

@NgModule({
  imports: [CommonModule, RouterModule, LayoutCoreModule],
  declarations: [AppHeaderComponent],
  exports: [AppHeaderComponent, LayoutCoreModule]
})
export class AppHeaderModule {}

@NgModule({
  imports: [CommonModule, RouterModule, LayoutCoreModule],
  declarations: SIDEBAR_COMPONENTS,
  exports: [...SIDEBAR_COMPONENTS, LayoutCoreModule]
})
export class AppSidebarModule {}
