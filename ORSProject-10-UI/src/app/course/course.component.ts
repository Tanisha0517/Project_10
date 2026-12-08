import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-course',
  templateUrl: './course.component.html',
  styleUrls: ['./course.component.css']
})
export class CourseComponent {

constructor(private httpService: HttpserviceService) { }
  
    form: any = {
      data: {},
      message: '',
    };


    save() {
    this.httpService.post('http://localhost:8080/Course/save', this.form.data, (res: any) => {

      console.log(res);
      this.form.message = "Course added successfully";

    });
  }
  

}


