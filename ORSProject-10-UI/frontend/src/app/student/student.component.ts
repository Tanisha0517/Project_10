import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseCtl } from '../base.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';


@Component({
  selector: 'app-student',
  templateUrl: './student.component.html',
  styleUrls: ['./student.component.css']
})
export class StudentComponent extends BaseCtl {

   constructor(public locator: ServiceLocatorService, route: ActivatedRoute, httpClient: HttpClient) {
    super(locator.endpoints.STUDENT, locator, route, httpClient);
  }


// constructor(private httpService: HttpserviceService) { }
  
//     form: any = {
//       data: {},
//       message: '',
//     };


//     save() {
//     this.httpService.post('http://localhost:8080/Student/save', this.form.data, (res: any) => {

//       console.log(res);
//       this.form.message = "Student added successfully";

//     });
//   }
  

}
