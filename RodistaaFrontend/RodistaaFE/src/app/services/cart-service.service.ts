import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { cart } from '../contracts/cart';

@Injectable({
  providedIn: 'root',
})
export class CartServiceService {
  constructor(private http: HttpClient) {}

  getCartDetilsById(id: number): Observable<cart[]> {
    return this.http.get<cart[]>(`http://13.234.120.148:8080/api/cart/${id}`, {
      responseType: 'json',
    });
  }

  addToCart(payload: any): Observable<any> {
    return this.http.post<any>(
      'http://13.234.120.148:8080/api/cart/add',
      payload,
      { responseType: 'text' as 'json' }
    );
  }

  removeItemById(cartId: number): Observable<string> {
    return this.http.delete(
      `http://13.234.120.148:8080/api/cart/remove/${cartId}`,
      { responseType: 'text' }
    );
  }
}
