
import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseListCtl } from '../base-list.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-studentlist',
  templateUrl: './studentlist.component.html',
  styleUrls: ['./studentlist.component.css']
})
export class StudentlistComponent extends BaseListCtl {

  constructor(
    locator: ServiceLocatorService,
    route: ActivatedRoute,
    httpClient: HttpClient
  ) {
    super(locator.endpoints.STUDENT, locator, route, httpClient);
  }

 
}
