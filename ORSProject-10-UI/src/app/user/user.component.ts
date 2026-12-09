// import { Component } from '@angular/core';
// import { ActivatedRoute } from '@angular/router';
// import { BaseCtl } from '../base.component';
// import { ServiceLocatorService } from '../service-locator.service';

// @Component({
//   selector: 'app-user',
//   templateUrl: './user.component.html'
// })
// export class UserComponent extends BaseCtl {

//   constructor(public locator: ServiceLocatorService, route: ActivatedRoute) {
//     super(locator.endpoints.USER, locator, route);
//   }

// }



import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';
import { ServiceLocatorService } from '../service-locator.service';
import { ActivatedRoute } from '@angular/router';
import { BaseCtl } from '../base.component';


@Component({
  selector: 'app-user',
  templateUrl: './user.component.html',
  styleUrls: ['./user.component.css']
})
export class UserComponent extends BaseCtl {

  constructor(public locator: ServiceLocatorService, route: ActivatedRoute) {
     super(locator.endpoints.USER, locator, route);
   }

// constructor(private httpService: HttpserviceService) { }
  
//     form: any = {
//       data: {},
//       message: '',
//     };


//     save() {
//     this.httpService.post('http://localhost:8080/User/save', this.form.data, (res: any) => {

//       console.log(res);
//       this.form.message = "User saved successfully";

//     });
//   }
  

}


