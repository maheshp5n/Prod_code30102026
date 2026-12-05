import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { WccCustComponent } from './wcc-cust.component';

describe('WccCustComponent', () => {
  let component: WccCustComponent;
  let fixture: ComponentFixture<WccCustComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ WccCustComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(WccCustComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
