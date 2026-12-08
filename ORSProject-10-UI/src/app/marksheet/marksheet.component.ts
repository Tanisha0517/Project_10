import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-marksheet',
  templateUrl: './marksheet.component.html',
  styleUrls: ['./marksheet.component.css']
})
export class MarksheetComponent {

constructor(private httpService: HttpserviceService) { }
  
    form: any = {
      data: {},
      message: '',
    };


    save() {
    this.httpService.post('http://localhost:8080/Marksheet/save', this.form.data, (res: any) => {

      console.log(res);
      this.form.message = "MarkSheet added successfully";

    });
  }
  

}

