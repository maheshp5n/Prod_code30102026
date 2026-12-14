import { CommonModule } from '@angular/common';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { CUSTOM_ELEMENTS_SCHEMA, NO_ERRORS_SCHEMA } from '@angular/core';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { FormsModule } from '@angular/forms';
import { NoopAnimationsModule } from '@angular/platform-browser/animations';
import { RouterTestingModule } from '@angular/router/testing';
import { BsDropdownModule } from 'ngx-bootstrap/dropdown';
import { ModalModule } from 'ngx-bootstrap/modal';
import { NgxSpinnerService } from 'ngx-spinner';
import { of, Subject } from 'rxjs';
import { AppHeaderModule } from '../../coreui-compat/coreui-compat.module';
import { GlobalserviceService } from '../../globalservice.service';
import { RecursiveSearchModule } from '../../pipe/recursive-search.pipe.module';
import { ChangePasswordService } from '../../services/change-password.service';
import { LayoutService } from '../../services/layout.service';
import { Loginservices } from '../../services/login.services';
import { PingPoingService } from '../../services/ping.service';
import { SearchService } from '../../services/search.service';
import { WabsocketService } from '../../services/wabsocket.service';
import { LayoutComponent, formatUserDisplayName } from './layout.component';

describe('LayoutComponent profile username display', () => {
  let fixture: ComponentFixture<LayoutComponent>;
  let component: LayoutComponent;
  let customerInvSubject: Subject<any[]>;
  let notificationSubject: Subject<any>;

  beforeEach(async () => {
    localStorage.clear();
    customerInvSubject = new Subject<any[]>();
    notificationSubject = new Subject<any>();

    await TestBed.configureTestingModule({
      imports: [
        CommonModule,
        FormsModule,
        HttpClientTestingModule,
        NoopAnimationsModule,
        RouterTestingModule,
        BsDropdownModule.forRoot(),
        ModalModule.forRoot(),
        AppHeaderModule,
        RecursiveSearchModule,
      ],
      declarations: [LayoutComponent],
      providers: [
        Loginservices,
        { provide: SearchService, useValue: { searchdata: () => of([]) } },
        {
          provide: WabsocketService,
          useValue: {
            connect: () => {},
            disconnect: () => {},
            newNotification: notificationSubject.asObservable(),
          },
        },
        { provide: ChangePasswordService, useValue: { changePassword: () => of(null) } },
        {
          provide: LayoutService,
          useValue: {
            getPrevNot: () => of({ content: [] }),
            getPrevNotsById: () => of({ content: [] }),
            readAllNotification: () => of({}),
          },
        },
        { provide: NgxSpinnerService, useValue: { show: () => {}, hide: () => {} } },
        { provide: PingPoingService, useValue: { logout: () => of({}) } },
        {
          provide: GlobalserviceService,
          useValue: {
            getCustomerInvnentorydata: () => customerInvSubject.asObservable(),
            alert: () => {},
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
    localStorage.clear();
  });

  function mountLayoutWithStorage(rawLoginValue: string | null): void {
    if (rawLoginValue === null) {
      localStorage.removeItem('login');
    } else {
      localStorage.setItem('login', rawLoginValue);
    }
    fixture = TestBed.createComponent(LayoutComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  }

  function openProfileDropdown(): void {
    const toggle: HTMLElement | null =
      fixture.nativeElement.querySelector('a[dropdownToggle]');
    expect(toggle).withContext('Profile dropdown toggle should exist').not.toBeNull();
    toggle!.click();
    fixture.detectChanges();
  }

  it('EC-01: renders logged-in user firstName + lastName instead of Admin', () => {
    mountLayoutWithStorage(
      JSON.stringify({
        emailId: 'kiran.kumari@exicom.in',
        firstName: 'Kiran',
        middleName: null,
        lastName: 'Kumari',
        nav: [],
      })
    );
    openProfileDropdown();

    const nameEl: HTMLElement | null =
      fixture.nativeElement.querySelector('.user-profile-name strong');
    expect(nameEl?.textContent?.trim()).toBe('Kiran Kumari');
    expect(fixture.nativeElement.textContent).not.toContain('Admin');
  });

  it('EC-02: formats three-part names with middleName and single spaces', () => {
    expect(
      formatUserDisplayName({
        firstName: 'Sachchid',
        middleName: 'Anand',
        lastName: 'Mishra',
        emailId: 'sachchidanand.mishra@exicom.in',
      })
    ).toBe('Sachchid Anand Mishra');
  });

  it('EC-03: handles missing lastName or middleName cleanly without null text', () => {
    expect(
      formatUserDisplayName({
        firstName: 'Ramesh',
        middleName: null,
        lastName: null,
        emailId: 'ramesh@exicom.in',
      })
    ).toBe('Ramesh');
  });

  it('EC-04: falls back to trimmed emailId when all name parts are missing or blank', () => {
    expect(
      formatUserDisplayName({
        firstName: '  ',
        middleName: '',
        lastName: undefined,
        emailId: ' kiran.kumari@exicom.in ',
      })
    ).toBe('kiran.kumari@exicom.in');
  });

  it('EC-05: handles missing and malformed localStorage safely without throwing', () => {
    const loginService = TestBed.inject(Loginservices);
    localStorage.setItem('login', '{bad-json');
    expect(loginService.getLoggedInUser()).toBeNull();

    mountLayoutWithStorage(null);
    openProfileDropdown();

    const nameEl: HTMLElement | null =
      fixture.nativeElement.querySelector('.user-profile-name strong');
    expect(component.displayUserName).toBe('User');
    expect(nameEl?.textContent?.trim()).toBe('User');
  });

  it('EC-06: trims surrounding whitespace and safely escapes special characters', () => {
    mountLayoutWithStorage(
      JSON.stringify({
        firstName: '  Kiran ',
        middleName: '  ',
        lastName: ' <Kumari> ',
        emailId: 'kiran.kumari@exicom.in',
        nav: [],
      })
    );
    openProfileDropdown();

    const nameEl: HTMLElement | null =
      fixture.nativeElement.querySelector('.user-profile-name strong');
    expect(nameEl?.textContent?.trim()).toBe('Kiran <Kumari>');
  });

  it('EC-07: wraps very long user names inside profile dropdown without overflowing', () => {
    const longFirst = 'ThiruvananthapuramVenkatasubramanian';
    const longLast = 'RamaswamyKrishnamurthy';
    mountLayoutWithStorage(
      JSON.stringify({
        firstName: longFirst,
        middleName: null,
        lastName: longLast,
        emailId: 'long@exicom.in',
        nav: [],
      })
    );
    openProfileDropdown();

    const wrapper: HTMLElement | null =
      fixture.nativeElement.querySelector('.user-profile-name');
    expect(wrapper).not.toBeNull();
    expect(wrapper?.textContent?.trim()).toBe(`${longFirst} ${longLast}`);
    expect(getComputedStyle(wrapper!).whiteSpace).toBe('normal');
  });

  it('EC-08: updates displayed username when switching logged-in user across logins', () => {
    mountLayoutWithStorage(
      JSON.stringify({
        emailId: 'kiran.kumari@exicom.in',
        firstName: 'Kiran',
        lastName: 'Kumari',
        nav: [],
      })
    );
    expect(component.displayUserName).toBe('Kiran Kumari');
    fixture.destroy();

    mountLayoutWithStorage(
      JSON.stringify({
        emailId: 'admin@point5.in',
        firstName: 'Saptarishi',
        lastName: 'Mandal',
        nav: [],
      })
    );
    openProfileDropdown();

    const nameEl: HTMLElement | null =
      fixture.nativeElement.querySelector('.user-profile-name strong');
    expect(nameEl?.textContent?.trim()).toBe('Saptarishi Mandal');
  });

  it('EC-09: binds avatar alt and title dynamically instead of hardcoded email', () => {
    mountLayoutWithStorage(
      JSON.stringify({
        emailId: 'kiran.kumari@exicom.in',
        firstName: 'Kiran',
        lastName: 'Kumari',
        nav: [],
      })
    );

    const avatar: HTMLImageElement | null =
      fixture.nativeElement.querySelector('img.img-avatar');
    expect(avatar).not.toBeNull();
    expect(avatar!.alt).toBe('Kiran Kumari');
    expect(avatar!.title).toBe('Kiran Kumari (kiran.kumari@exicom.in)');
    expect(avatar!.alt).not.toContain('raushan@pratikshat.com');
  });
});
