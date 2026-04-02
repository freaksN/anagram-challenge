export interface AnagramCheckResponse {
  firstText: string;
  secondText: string;
  anagram: boolean;
}

export interface AnagramMatchesResponse {
  inputText: string;
  matches: string[];
}

export interface ApiErrorResponse {
  timestamp?: string;
  status?: number;
  error?: string;
  message?: string;
  path?: string;
}
