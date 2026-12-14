import { CommonModule, DatePipe } from '@angular/common';
import { CUSTOM_ELEMENTS_SCHEMA, NO_ERRORS_SCHEMA } from '@angular/core';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { NoopAnimationsModule } from '@angular/platform-browser/animations';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { BsDatepickerModule } from 'ngx-bootstrap/datepicker';
import { BsDropdownModule } from 'ngx-bootstrap/dropdown';
import { ModalModule } from 'ngx-bootstrap/modal';
import { OrderModule } from 'ngx-order-pipe';
import { NgxSpinnerService } from 'ngx-spinner';
import { BehaviorSubject, of } from 'rxjs';
import { GlobalserviceService } from '../../globalservice.service';
import { caseService } from '../../services/caseService.service';
import { Loginservices } from '../../services/login.services';
import { PagefilterService } from '../../services/pagefilterservice';
import { Pm_asset_site_service } from '../../services/pm_asset_site.service';
import { CaseComponent } from './case.component';
import { SearchfiltPipe } from './searchfilt.pipe';

describe('CaseComponent header action buttons layout', () => {
  let fixture: ComponentFixture<CaseComponent>;
  let component: CaseComponent;
  let queryParams$: BehaviorSubject<Record<string, any>>;
  let params$: BehaviorSubject<Record<string, any>>;
  let rightsSpy: jasmine.Spy;

  const emptyPage = {
    content: [],
    number: 0,
    totalPages: 1,
    totalElements: 0,
    first: true,
    last: true,
    size: 20,
    numberOfElements: 0,
  };

  beforeEach(async () => {
    queryParams$ = new BehaviorSubject<Record<string, any>>({});
    params$ = new BehaviorSubject<Record<string, any>>({});
    rightsSpy = jasmine.createSpy('isUserValidFor').and.returnValue(true);

    await TestBed.configureTestingModule({
      imports: [
        CommonModule,
        FormsModule,
        ReactiveFormsModule,
        NoopAnimationsModule,
        RouterTestingModule,
        BsDropdownModule.forRoot(),
        ModalModule.forRoot(),
        BsDatepickerModule.forRoot(),
        OrderModule,
      ],
      declarations: [CaseComponent, SearchfiltPipe],
      providers: [
        DatePipe,
        {
          provide: PagefilterService,
          useValue: {
            getPagefilter: () => of([]),
          },
        },
        {
          provide: caseService,
          useValue: {
            getCase: () => of(emptyPage),
            getCaseRecord: () => of([]),
            getCaseTypeForlist: () => of([]),
            getCaseReasonAdvFORList: () => of([]),
            getCaseStatusAdvFORList: () => of([]),
            getCaseStageAdvFORList: () => of([]),
            getCaseByStatus: () => of(emptyPage),
            getCaseByStage: () => of(emptyPage),
            getDetailByCaseId: () => of({}),
          },
        },
        {
          provide: NgxSpinnerService,
          useValue: {
            show: () => {},
            hide: () => {},
          },
        },
        {
          provide: ActivatedRoute,
          useValue: {
            params: params$.asObservable(),
            queryParams: queryParams$.asObservable(),
          },
        },
        { provide: GlobalserviceService, useValue: {} },
        { provide: Pm_asset_site_service, useValue: {} },
        {
          provide: Loginservices,
          useValue: {
            isUserValidFor: rightsSpy,
          },
        },
      ],
      schemas: [NO_ERRORS_SCHEMA, CUSTOM_ELEMENTS_SCHEMA],
    }).compileComponents();
  });

  afterEach(() => {
    if (fixture) {
      fixture.destroy();
    }
    document.body.style.width = '';
  });

  function mountWithWidth(containerWidthPx: number): HTMLElement {
    fixture = TestBed.createComponent(CaseComponent);
    component = fixture.componentInstance;
    const hostEl = fixture.nativeElement as HTMLElement;
    hostEl.style.display = 'block';
    hostEl.style.width = `${containerWidthPx}px`;
    hostEl.style.maxWidth = `${containerWidthPx}px`;
    hostEl.style.boxSizing = 'border-box';
    fixture.detectChanges();
    return hostEl;
  }

  function getHeaderToolbarRow(hostEl: HTMLElement): HTMLElement {
    const header = hostEl.querySelector('.card-header') as HTMLElement;
    return header.firstElementChild as HTMLElement;
  }

  function getHeaderButtons(hostEl: HTMLElement): HTMLButtonElement[] {
    const toolbarRow = getHeaderToolbarRow(hostEl);
    return Array.from(toolbarRow.querySelectorAll('button.btn-outline-info')) as HTMLButtonElement[];
  }

  function normalizeText(el: HTMLElement): string {
    return (el.textContent || '').replace(/\u00a0/g, ' ').replace(/\s+/g, ' ').trim();
  }

  function assertButtonsFitInsideHeaderWithoutOverlap(hostEl: HTMLElement): void {
    const header = hostEl.querySelector('.card-header') as HTMLElement;
    expect(header).toBeTruthy();
    const headerRect = header.getBoundingClientRect();
    const buttons = getHeaderButtons(hostEl);
    expect(buttons.length).toBeGreaterThan(0);

    const actionContainer = hostEl.querySelector('.case-action-buttons') as HTMLElement;
    expect(actionContainer).toBeTruthy();
    const containerStyle = getComputedStyle(actionContainer);
    expect(containerStyle.display).toBe('flex');
    expect(containerStyle.flexWrap).toBe('wrap');
    expect(['flex-end', 'end', 'right', 'flow-end']).toContain(containerStyle.justifyContent);

    const actionContainerRect = actionContainer.getBoundingClientRect();
    const rects = buttons.map((btn) => ({
      label: normalizeText(btn),
      rect: btn.getBoundingClientRect(),
      style: getComputedStyle(btn),
    }));

    const maxRight = Math.max(...rects.map((r) => r.rect.right));
    expect(actionContainerRect.right - maxRight).toBeLessThanOrEqual(
      2,
      'Action buttons should stay right-aligned within .case-action-buttons'
    );

    for (const item of rects) {
      expect(item.rect.width).toBeGreaterThan(0, `${item.label} should have non-zero width`);
      expect(item.rect.height).toBeLessThanOrEqual(
        42,
        `${item.label} should stay single-line without vertical text squish`
      );
      expect(item.style.whiteSpace).toBe('nowrap');
      expect(item.rect.right).toBeLessThanOrEqual(
        headerRect.right + 1,
        `${item.label} overflows .card-header right edge (${item.rect.right} > ${headerRect.right})`
      );
      expect(item.rect.left).toBeGreaterThanOrEqual(
        headerRect.left - 1,
        `${item.label} overflows .card-header left edge`
      );
      expect(item.rect.bottom).toBeLessThanOrEqual(
        headerRect.bottom + 1,
        `${item.label} overflows .card-header bottom edge`
      );
    }

    for (let i = 0; i < rects.length; i++) {
      for (let j = i + 1; j < rects.length; j++) {
        const a = rects[i].rect;
        const b = rects[j].rect;
        const horizontalOverlap = a.left < b.right - 1 && a.right > b.left + 1;
        const verticalOverlap = a.top < b.bottom - 1 && a.bottom > b.top + 1;
        expect(horizontalOverlap && verticalOverlap).toBe(
          false,
          `${rects[i].label} overlaps ${rects[j].label}`
        );
      }
    }
  }

  it('EC-01: displays all 5 header action buttons inside 1280px card-header without right-edge clipping', () => {
    const hostEl = mountWithWidth(1280);
    const buttons = getHeaderButtons(hostEl);
    const labels = buttons.map(normalizeText);

    expect(labels).toEqual([
      'New Case',
      'Bulk Upload',
      'POD Bulk Upload',
      'Case Reject Bulk Upload',
      'Bulk Upload Site data',
    ]);
    assertButtonsFitInsideHeaderWithoutOverlap(hostEl);
  });

  it('EC-02: wraps cleanly within a narrower 900px container without right-edge clipping or overlap', () => {
    const hostEl = mountWithWidth(900);
    expect(getHeaderButtons(hostEl).length).toBe(5);
    assertButtonsFitInsideHeaderWithoutOverlap(hostEl);
  });

  it('EC-03: renders only permitted buttons and fits cleanly with partial rights', () => {
    rightsSpy.and.callFake((object: string, right: string) => {
      return object === 'PmSiteAssets' && right === 'create';
    });

    const hostEl = mountWithWidth(1000);
    const buttons = getHeaderButtons(hostEl);
    expect(buttons.map(normalizeText)).toEqual(['Bulk Upload Site data']);
    assertButtonsFitInsideHeaderWithoutOverlap(hostEl);

    const templateLinks = Array.from(
      hostEl.querySelectorAll('.card-header .case-template-links a')
    ).map((a) => normalizeText(a as HTMLElement));
    expect(templateLinks).toEqual(['Site data Template']);
  });

  it('EC-04: hides action buttons and template links when _c query param is "f"', () => {
    queryParams$.next({ _c: 'f' });
    const hostEl = mountWithWidth(1280);

    expect(getHeaderButtons(hostEl).length).toBe(0);
    expect(hostEl.querySelector('.card-header .case-template-links')).toBeNull();
    expect(normalizeText(hostEl.querySelector('.card-header') as HTMLElement)).toContain('Cases');
  });

  it('EC-05: preserves hidden file input IDs and New Case click handler', () => {
    const hostEl = mountWithWidth(1280);

    expect(hostEl.querySelector('#getFile')).toBeTruthy();
    expect(hostEl.querySelector('#podgetFile')).toBeTruthy();
    expect(hostEl.querySelector('#caseRejectgetFile')).toBeTruthy();
    expect(hostEl.querySelector('#pmassetsite')).toBeTruthy();

    const newCaseBtn = getHeaderButtons(hostEl).find((b) => normalizeText(b) === 'New Case');
    expect(newCaseBtn).toBeTruthy();
    const createSpy = spyOn(component, 'createShowModal');
    newCaseBtn!.click();
    expect(createSpy).toHaveBeenCalledTimes(1);
  });

  it('EC-06: places template links inside card-header below action buttons without overlapping card-body filters', () => {
    const hostEl = mountWithWidth(1100);
    const header = hostEl.querySelector('.card-header') as HTMLElement;
    const headerRect = header.getBoundingClientRect();
    const templateContainer = header.querySelector('.case-template-links') as HTMLElement;
    expect(templateContainer).toBeTruthy();

    const buttons = getHeaderButtons(hostEl);
    const maxButtonBottom = Math.max(...buttons.map((b) => b.getBoundingClientRect().bottom));
    const templateLinks = Array.from(templateContainer.querySelectorAll('a')) as HTMLElement[];
    expect(templateLinks.length).toBe(4);

    for (const link of templateLinks) {
      const rect = link.getBoundingClientRect();
      expect(rect.top).toBeGreaterThanOrEqual(maxButtonBottom - 1);
      expect(rect.right).toBeLessThanOrEqual(headerRect.right + 1);
      expect(rect.bottom).toBeLessThanOrEqual(headerRect.bottom + 1);
    }

    const maxTemplateBottom = Math.max(
      ...templateLinks.map((link) => link.getBoundingClientRect().bottom)
    );
    const searchInput = header.querySelector('input[placeholder*="Case Number"]') as HTMLElement;
    expect(searchInput).toBeTruthy();
    expect(searchInput.getBoundingClientRect().top).toBeGreaterThanOrEqual(maxTemplateBottom - 1);
  });
});
