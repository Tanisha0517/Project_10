import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-faculty',
  templateUrl: './faculty.component.html',
  styleUrls: ['./faculty.component.css']
})
export class FacultyComponent {

constructor(private httpService: HttpserviceService) { }
  
    form: any = {
      data: {},
      message: '',
    };


    save() {
    this.httpService.post('http://localhost:8080/Faculty/save', this.form.data, (res: any) => {

      console.log(res);
      this.form.message = "Faculty added successfully";

    });
  }
  

}





