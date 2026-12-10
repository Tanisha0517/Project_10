import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseCtl } from '../base.component';
import { ServiceLocatorService } from '../service-locator.service';

@Component({
  selector: 'app-subject',
  templateUrl: './subject.component.html',
  styleUrls: ['./subject.component.css']
})
export class SubjectComponent extends BaseCtl {
  constructor(public locator: ServiceLocatorService, route: ActivatedRoute) {
    super(locator.endpoints.SUBJECT, locator, route);
  }

// constructor(private httpService: HttpserviceService) { }
  
//     form: any = {
//       data: {},
//       message: '',
//     };


//     save() {
//     this.httpService.post('http://localhost:8080/Subject/save', this.form.data, (res: any) => {

//       console.log(res);
//       this.form.message = "Subject added successfully";

//     });
//   }
  

}



