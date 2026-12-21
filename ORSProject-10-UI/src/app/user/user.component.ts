import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ServiceLocatorService } from '../service-locator.service';
import { BaseCtl } from '../base.component';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-user',
  templateUrl: './user.component.html',
  styleUrls: ['./user.component.css']
})
export class UserComponent extends BaseCtl {

  fileToUpload: any = null;

  constructor(public locator: ServiceLocatorService, route: ActivatedRoute, public httpClient: HttpClient) {
    super(locator.endpoints.USER, locator, route);
  }


  onFileSelect(event: any) {
    this.fileToUpload = event.target.files.item(0);
    console.log(this.fileToUpload);
  }


  override submit() {
    this.httpClient.post('http://localhost:8080/User/save', this.form.data).subscribe((res: any) => {
      console.log('res => ', res)

      this.form.message = '';
      this.form.inputerror = {};

      if (res.result.message) {
        this.form.message = res.result.message;
      }

      if (!res.success) {
        this.form.inputerror = res.result.inputerror;
      }

      this.form.data.id = res.result.data.id;

      this.myFile();
    });
  }

  myFile() {

    const formData = new FormData();
    formData.append('file', this.fileToUpload);
    return this.httpClient.post("http://localhost:8080/User/profilePic/" + this.form.data.id, formData).subscribe((res: any) => {
      console.log(this.fileToUpload);
    }, error => {
      console.log(error);
    });
  }

}


// export class UserComponent {
//   form:any = {
//     data: {},
//     message: ''
//   }
//   constructor(private httpservice: HttpserviceService) { }

//   save() {
//     console.log('Save button clicked');
//     this.httpservice.post('http://localhost:8080/User/save', this.form.data, (response: any) => {
//       console.log('Response from server:', response);
//       this.form.message = response.result.message;
//     });
//   }