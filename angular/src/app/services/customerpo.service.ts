import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CustomerpoService {
  
  baseUrl='api/customerpo';

  constructor(private http: HttpClient) { }

  getCustomerPoById(id: string): Observable<any>{
    return this.http.get(`${this.baseUrl}/${id}`);
  }
}
