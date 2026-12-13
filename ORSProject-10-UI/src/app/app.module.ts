import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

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
import { HttpClientModule } from '@angular/common/http';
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
    FooterComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    HttpClientModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
