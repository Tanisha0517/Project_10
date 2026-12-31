import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseListCtl } from '../base-list.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';


@Component({
  selector: 'app-timetablelist',
  templateUrl: './timetablelist.component.html'
})
export class TimetablelistComponent extends BaseListCtl {

  constructor(locator: ServiceLocatorService, route: ActivatedRoute,  httpClient: HttpClient
) {
    super(locator.endpoints.TIMETABLE, locator, route, httpClient);
  }

  }


