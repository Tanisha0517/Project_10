import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseListCtl } from '../base-list.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';


@Component({
  selector: 'app-facultylist',
  templateUrl: './facultylist.component.html'
})
export class FacultylistComponent extends BaseListCtl {

  constructor(locator: ServiceLocatorService, route: ActivatedRoute, httpClient: HttpClient
) {
    super(locator.endpoints.FACULTY, locator, route, httpClient);
  }


   
}


