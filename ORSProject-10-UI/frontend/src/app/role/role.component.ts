import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseCtl } from '../base.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';


@Component({
  selector: 'app-role',
  templateUrl: './role.component.html',
  styleUrls: ['./role.component.css']
})
export class RoleComponent extends BaseCtl {


   constructor(public locator: ServiceLocatorService, route: ActivatedRoute, httpClient: HttpClient
   ) {
    super(locator.endpoints.ROLE, locator, route, httpClient);
  }


  // constructor(private httpService: HttpserviceService) { }

  // form: any = {
  //   data: {},
  //   message: '',
  // };

  // save() {
  //   this.httpService.post('http://localhost:8080/Role/save', this.form.data, (res: any) => {

  //     console.log(res);
  //     this.form.message = "Role saved successfully";

  //   });
  // }

}