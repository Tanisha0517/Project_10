import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-timetable',
  templateUrl: './timetable.component.html',
  styleUrls: ['./timetable.component.css']
})
export class TimetableComponent {

constructor(private httpService: HttpserviceService) { }
  
    form: any = {
      data: {},
      message: '',
    };


    save() {
    this.httpService.post('http://localhost:8080/Timetable/save', this.form.data, (res: any) => {

      console.log(res);
      this.form.message = "Timetable added successfully";

    });
  }
  

}




