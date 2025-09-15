import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { product } from '../contracts/product';

@Injectable({
  providedIn: 'root',
})
export class ProductServiceService {
  private ALL_PRODUCTS: string = 'http://13.234.120.148:8080/api/products/';

  constructor(private http: HttpClient) {}

  public fetchAllProducts(): Observable<product[]> {
    return this.http.get<product[]>(this.ALL_PRODUCTS);
  }
}
