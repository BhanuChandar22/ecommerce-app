import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { login } from '../contracts/login';
import { register } from '../contracts/register';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root',
})
export class AuthServiceService {
  private REG_URL: string = 'http://13.234.120.148:8080/user/auth/reqister';
  private LOGIN_URL: string = 'http://13.234.120.148:8080/user/auth/login';

  constructor(private http: HttpClient,private router: Router) {}

  loginn(loginReq: login): Observable<any> {
    return this.http.post<any>(this.LOGIN_URL, loginReq, {
      responseType: 'json',
    });
  }

  register(payload: register): Observable<any> {
    return this.http.post<any>(this.REG_URL, payload, { responseType: 'json' });
  }
  logout() {
    localStorage.removeItem('token'); // Remove the auth token
    this.router.navigate(['/login']); // Redirect to login page
  }

  isLoggedIn(): boolean {
    return !!localStorage.getItem('token');
  }
}
