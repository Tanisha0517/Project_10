import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseListCtl } from '../base-list.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';


@Component({
  selector: 'app-collegelist',
  templateUrl: './collegelist.component.html',
  styleUrls: ['./collegelist.component.css']
})
export class CollegelistComponent extends BaseListCtl {
   constructor(locator: ServiceLocatorService, route: ActivatedRoute, httpClient: HttpClient
   ) {
    super(locator.endpoints.COLLEGE, locator, route, httpClient);
   }

    
}

  


