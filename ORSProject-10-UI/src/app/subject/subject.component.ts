import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-subject',
  templateUrl: './subject.component.html',
  styleUrls: ['./subject.component.css']
})
export class SubjectComponent {

constructor(private httpService: HttpserviceService) { }
  
    form: any = {
      data: {},
      message: '',
    };


    save() {
    this.httpService.post('http://localhost:8080/Subject/save', this.form.data, (res: any) => {

      console.log(res);
      this.form.message = "Subject added successfully";

    });
  }
  

}



