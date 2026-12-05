import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CreateWccCustComponent } from './create-wcc-cust.component';

describe('CreateWccCustComponent', () => {
  let component: CreateWccCustComponent;
  let fixture: ComponentFixture<CreateWccCustComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CreateWccCustComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CreateWccCustComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
