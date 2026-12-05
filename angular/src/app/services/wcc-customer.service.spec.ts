import { TestBed } from '@angular/core/testing';

import { WccCustomerService } from './wcc-customer.service';

describe('WccCustomerService', () => {
  let service: WccCustomerService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(WccCustomerService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
