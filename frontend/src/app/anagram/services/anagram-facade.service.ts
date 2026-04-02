import { HttpErrorResponse } from '@angular/common/http';
import { Injectable, signal } from '@angular/core';

import { AnagramCheckResponse, AnagramMatchesResponse, ApiErrorResponse } from '../models';
import { AnagramApiService } from './anagram-api.service';

@Injectable({ providedIn: 'root' })
export class AnagramFacadeService {
  readonly checkResult = signal<AnagramCheckResponse | null>(null);
  readonly matchesResult = signal<AnagramMatchesResponse | null>(null);
  readonly errorMessage = signal('');

  constructor(private readonly anagramApiService: AnagramApiService) {}

  checkAnagram(firstText: string, secondText: string): void {
    this.errorMessage.set('');

    this.anagramApiService.checkAnagram(firstText, secondText).subscribe({
      next: (response) => {
        this.checkResult.set(response);
      },
      error: (error: HttpErrorResponse) => {
        this.errorMessage.set(this.extractErrorMessage(error));
      }
    });
  }

  findMatches(text: string): void {
    this.errorMessage.set('');

    this.anagramApiService.findMatches(text).subscribe({
      next: (response) => {
        this.matchesResult.set(response);
      },
      error: (error: HttpErrorResponse) => {
        this.errorMessage.set(this.extractErrorMessage(error));
      }
    });
  }

  private extractErrorMessage(error: HttpErrorResponse): string {
    const apiError = error.error as ApiErrorResponse | null;
    return apiError?.message ?? 'Request failed';
  }
}
