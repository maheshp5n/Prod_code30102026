import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class WccCustomerService {

  baseUrl='api/wcc_customer';
  
    constructor(private http: HttpClient) { }
  
    searchWccCustomer(body: any): Observable<any>{
      return this.http.post(`${this.baseUrl}/list`, body);
    }

    getSaByPoId(body: any): Observable<any>{
      return this.http.post(`${this.baseUrl}/search/sa`, body);
    }

    getWccById(id: any): Observable<any>{
      return this.http.get(`${this.baseUrl}/${id}`);
    }

    createWccCustomer(body: any): Observable<any>{
      return this.http.post(this.baseUrl, body);
    }

    updateWccCustomer(body: any): Observable<any>{
      const wccId = body.id;
      delete body.id;
      return this.http.put(`${this.baseUrl}/${wccId}`, body);
    }
}
