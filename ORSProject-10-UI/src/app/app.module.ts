import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { HttpClient, HttpClientModule } from '@angular/common/http';
import { HTTP_INTERCEPTORS } from '@angular/common/http';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { WelcomeComponent } from './welcome/welcome.component';
import { CollegeComponent } from './college/college.component';
import { StudentComponent } from './student/student.component';
import { FacultyComponent } from './faculty/faculty.component';
import { CourseComponent } from './course/course.component';
import { RoleComponent } from './role/role.component';
import { MarksheetComponent } from './marksheet/marksheet.component';
import { SubjectComponent } from './subject/subject.component';
import { TimetableComponent } from './timetable/timetable.component';
import { UserComponent } from './user/user.component';
import { FormsModule } from '@angular/forms';
import { UserListComponent } from './user/userlist.component';
import { RolelistComponent } from './role/rolelist.component';
import { CollegelistComponent } from './college/collegelist.component';
import { CourselistComponent } from './course/courselist.component';
import { FacultylistComponent } from './faculty/facultylist.component';
import { MarksheetlistComponent } from './marksheet/marksheetlist.component';
import { StudentlistComponent } from './student/studentlist.component';
import { SubjectlistComponent } from './subject/subjectlist.component';
import { TimetablelistComponent } from './timetable/timetablelist.component';
import { NavbarComponent } from './navbar/navbar.component';
import { FooterComponent } from './footer/footer.component';
import { LoginComponent } from './login/login.component';
import { SignupComponent } from './login/signup.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { TranslateLoader, TranslateModule } from '@ngx-translate/core';
import { AuthServiceService } from './auth-service.service';
import { ServiceLocatorService } from './service-locator.service';
import { EndpointServiceService } from './endpoint-service.service';
import { HttpserviceService } from './httpservice.service';
import { ForgotpasswordComponent } from './login/forgotpassword.component';
import { ChangepasswordComponent } from './user/changepassword.component';
import { MyprofileComponent } from './user/myprofile.component';

export function HttpLoaderFactory(http: HttpClient) {
  return new TranslateHttpLoader(http, './assets/i18n/', '.json');
}


@NgModule({
  declarations: [
    AppComponent,
    WelcomeComponent,
    CollegeComponent,
    StudentComponent,
    FacultyComponent,
    CourseComponent,
    RoleComponent,
    MarksheetComponent,
    SubjectComponent,
    TimetableComponent,
    UserComponent,
    UserListComponent,
    RolelistComponent,
    CollegelistComponent,
    CourselistComponent,
    FacultylistComponent,
    MarksheetlistComponent,
    StudentlistComponent,
    SubjectlistComponent,
    TimetablelistComponent,
    NavbarComponent,
    FooterComponent,
    LoginComponent,
    SignupComponent,
    DashboardComponent,
    ForgotpasswordComponent,
    ChangepasswordComponent,
    MyprofileComponent,
  ],
   imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    TranslateModule.forRoot({
      loader: {
        provide: TranslateLoader,
        useFactory: HttpLoaderFactory,
        deps: [HttpClient]
      }
    }),
    FormsModule
  ],
  providers: [
    {
      provide: HTTP_INTERCEPTORS, useClass: AuthServiceService, multi: true

    },
    
    HttpserviceService,
    EndpointServiceService,
    ServiceLocatorService,
    AuthServiceService
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }