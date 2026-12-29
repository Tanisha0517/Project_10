import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseListCtl } from '../base-list.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';


@Component({
  selector: 'app-marksheetlist',
  templateUrl: './marksheetlist.component.html',
  styleUrls: ['./marksheetlist.component.css']
})
export class MarksheetlistComponent extends BaseListCtl {

  constructor(locator: ServiceLocatorService, route: ActivatedRoute,
    private httpClient: HttpClient
  ) {
    super(locator.endpoints.MARKSHEET, locator, route);
  }

  generateReport(type: string) {

    this.httpClient.post(
      'http://localhost:8080/Marksheet/report?type=' + type,
      this.form,
      {
        responseType: 'blob',
        withCredentials: true
      }
    ).subscribe(
      (response: Blob) => {

        const fileName = 'MarksheetReport.' + type;

        const blob = new Blob([response], {
          type: type === 'pdf'
            ? 'application/pdf'
            : 'application/vnd.openxmlformats-officedocument.wordprocessingml.document'
        });

        const url = window.URL.createObjectURL(blob);

        // const link = document.createElement('a');
        // link.href = url;
        // link.download = fileName;
        // link.click();

        if (type === 'pdf') {
          window.open(url, '_blank');
        } else {
          // DOCX will continue to download
          const link = document.createElement('a');
          link.href = url;
          link.download = fileName;
          link.click();
        }

        // window.URL.revokeObjectURL(url);
        setTimeout(() => {
          window.URL.revokeObjectURL(url);
        }, 10000);
      },
      (error) => {
        console.log('Report generation failed', error);
      }
    );
  }
}



