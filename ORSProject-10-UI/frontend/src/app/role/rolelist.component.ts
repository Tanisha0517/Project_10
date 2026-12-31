import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseListCtl } from '../base-list.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';



@Component({
  selector: 'app-rolelist',
  templateUrl: './rolelist.component.html',
  styleUrls: ['./rolelist.component.css']
})
export class RolelistComponent extends BaseListCtl {

   constructor(
      locator: ServiceLocatorService,
      route: ActivatedRoute,
       httpClient: HttpClient
    ) {
      super(locator.endpoints.ROLE, locator, route,httpClient);
    }
  
    
  }
  


