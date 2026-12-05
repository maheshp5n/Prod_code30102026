import { TestBed } from '@angular/core/testing';

import { CustomerpoService } from './customerpo.service';

describe('CustomerpoService', () => {
  let service: CustomerpoService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CustomerpoService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
