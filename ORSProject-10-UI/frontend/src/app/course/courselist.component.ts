import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseListCtl } from '../base-list.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';


@Component({
  selector: 'app-courselist',
  templateUrl: './courselist.component.html',
  styleUrls: ['./courselist.component.css']
})
export class CourselistComponent extends BaseListCtl {
 constructor(locator: ServiceLocatorService, route: ActivatedRoute, httpClient: HttpClient
 ) {
    super(locator.endpoints.COURSE, locator, route, httpClient);
  }
}


