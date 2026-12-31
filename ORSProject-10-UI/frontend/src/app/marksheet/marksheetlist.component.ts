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
     httpClient: HttpClient
  ) {
    super(locator.endpoints.MARKSHEET, locator, route,httpClient);
  }

  
}



