import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

import { AnagramCheckResponse, AnagramMatchesResponse } from '../models';

@Injectable({ providedIn: 'root' })
export class AnagramApiService {
  private readonly httpClient = inject(HttpClient);
  private readonly baseUrl = 'http://localhost:8080/api/anagrams';

  checkAnagram(firstText: string, secondText: string): Observable<AnagramCheckResponse> {
    return this.httpClient.post<AnagramCheckResponse>(`${this.baseUrl}/check`, { firstText, secondText });
  }

  findMatches(text: string): Observable<AnagramMatchesResponse> {
    const params = new HttpParams().set('text', text);
    return this.httpClient.get<AnagramMatchesResponse>(`${this.baseUrl}/matches`, { params });
  }
}
