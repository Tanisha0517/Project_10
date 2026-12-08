import { Component } from '@angular/core';
import { HttpserviceService } from '../httpservice.service';

@Component({
  selector: 'app-role',
  templateUrl: './role.component.html',
  styleUrls: ['./role.component.css']
})
export class RoleComponent {

  constructor(private httpService: HttpserviceService) { }

  form: any = {
    data: {},
    message: '',
  };

  save() {
    this.httpService.post('http://localhost:8080/Role/save', this.form.data, (res: any) => {

      console.log(res);
      this.form.message = "Role saved successfully";

    });
  }

}