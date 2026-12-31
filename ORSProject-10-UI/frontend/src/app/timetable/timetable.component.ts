import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BaseCtl } from '../base.component';
import { ServiceLocatorService } from '../service-locator.service';
import { HttpClient } from '@angular/common/http';


@Component({
  selector: 'app-timetable',
  templateUrl: './timetable.component.html',
  styleUrls: ['./timetable.component.css']
})
export class TimetableComponent extends BaseCtl{

   constructor(public locator: ServiceLocatorService, route: ActivatedRoute, httpClient: HttpClient) {
    super(locator.endpoints.TIMETABLE, locator, route, httpClient);
  }

// constructor(private httpService: HttpserviceService) { }
  
//     form: any = {
//       data: {},
//       message: '',
//     };


//     save() {
//     this.httpService.post('http://localhost:8080/Timetable/save', this.form.data, (res: any) => {

//       console.log(res);
//       this.form.message = "Timetable added successfully";

//     });
//   }
  

}




