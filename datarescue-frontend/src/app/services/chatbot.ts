import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface ChatResponse {
  answer: string;
}

export interface DatasetInfo {
  id: number;
  fileName?: string;
  filename?: string;
  name?: string;
  totalRows?: number;
  totalColumns?: number;
  missingValues?: number;
  duplicateRows?: number;
  qualityScore?: number;
}

@Injectable({
  providedIn: 'root'
})
export class Chatbot {
  private readonly apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  askDatasetQuestion(
    datasetId: number,
    message: string
  ): Observable<ChatResponse> {
    return this.http.post<ChatResponse>(
      `${this.apiUrl}/chat/dataset/${datasetId}`,
      { message }
    );
  }

  getDatasets(): Observable<DatasetInfo[]> {
    return this.http.get<DatasetInfo[]>(
      `${this.apiUrl}/datasets`
    );
  }
}
