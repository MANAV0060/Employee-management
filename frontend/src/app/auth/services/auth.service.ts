import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Ilogin } from '../models/ilogin';
import { Iregister } from '../models/iregister';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  constructor(private http: HttpClient) { }

  register(userData: Iregister): Observable<any> {
    return this.http.post('/api/users', userData);
  }

  login(credentials: Ilogin): Observable<any> {
    return this.http.post('/api/auth', credentials);
  }
}
