
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { RoleComponent } from './role/role.component';
import { UserComponent } from './user/user.component';
import { CollegeComponent } from './college/college.component';
import { StudentComponent } from './student/student.component';
import { MarksheetComponent } from './marksheet/marksheet.component';
import { CourseComponent } from './course/course.component';
import { SubjectComponent } from './subject/subject.component';
import { TimetableComponent } from './timetable/timetable.component';
import { FacultyComponent } from './faculty/faculty.component';
import { UserListComponent } from './user/userlist.component';
import { RolelistComponent } from './role/rolelist.component';
import { CollegelistComponent } from './college/collegelist.component';
import { CourselistComponent } from './course/courselist.component';
import { FacultylistComponent } from './faculty/facultylist.component';
import { SubjectlistComponent } from './subject/subjectlist.component';
import { StudentlistComponent } from './student/studentlist.component';
import { MarksheetlistComponent } from './marksheet/marksheetlist.component';
import { TimetablelistComponent } from './timetable/timetablelist.component';
import { NavbarComponent } from './navbar/navbar.component';
import { FooterComponent } from './footer/footer.component';
import { LoginComponent } from './login/login.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { SignupComponent } from './login/signup.component';
import { ChangepasswordComponent } from './user/changepassword.component';
import { ForgotpasswordComponent } from './login/forgotpassword.component';
import { MyprofileComponent } from './user/myprofile.component';



const routes: Routes = [
 
   {
    path: '',
    pathMatch: 'full',
    redirectTo: 'dashboard'
  },
  { 
    path: 'role', 
    component: RoleComponent 
  },
  { 
    path: 'role/:id', 
    component: RoleComponent 
  },
  { 
    path: 'user', 
    component: UserComponent 
  },
  { 
    path: 'user/:id', 
    component: UserComponent 
  },
  { 
    path: 'college', 
    component: CollegeComponent 
  },
  { 
    path: 'college/:id', 
    component: CollegeComponent 
  },
  { 
    path: 'student', 
    component: StudentComponent 
  },
  { 
    path: 'student/:id', 
    component: StudentComponent 
  },
  { 
    path: 'marksheet', 
    component: MarksheetComponent 
  },
  { 
    path: 'marksheet/:id', 
    component: MarksheetComponent 
  },
  { 
    path: 'course', 
    component: CourseComponent 
  },
  { 
    path: 'course/:id', 
    component: CourseComponent 
  },
  { 
    path: 'subject', 
    component: SubjectComponent 
  },
  { 
    path: 'subject/:id', 
    component: SubjectComponent 
  },
  { 
    path: 'timetable', 
    component: TimetableComponent 
  },
  { 
    path: 'timetable/:id', 
    component: TimetableComponent 
  },
  { 
    path: 'faculty', 
    component: FacultyComponent 
  },
  { 
    path: 'faculty/:id', 
    component: FacultyComponent 
  },
  { 
    path: 'userlist',
     component: UserListComponent 
    },
  { 
    path: 'rolelist', 
    component: RolelistComponent 
  },
  { 
    path: 'collegelist', 
    component: CollegelistComponent 
  },
  { 
    path: 'courselist', 
    component: CourselistComponent 
  },
  { 
    path: 'facultylist', 
    component: FacultylistComponent 
  },
  { 
    path: 'subjectlist', 
    component: SubjectlistComponent 
  },
  { 
    path: 'marksheetlist', 
    component: MarksheetlistComponent 
  },
  { 
    path: 'studentlist', 
    component: StudentlistComponent 
  },
  { 
    path: 'timetablelist', 
    component: TimetablelistComponent 
  },
  { 
    path: 'navbar', 
    component: NavbarComponent 
  },
  { 
    path: 'footer', 
    component: FooterComponent 
  },
  {
    path: 'login',
    component: LoginComponent
  },
  {
    path: 'dashboard',
    component: DashboardComponent
  },
  {
    path: 'signup',
    component: SignupComponent
  },
   {
    path: 'forgotpassword',
    component: ForgotpasswordComponent
  },
  {
    path: 'myprofile',
    component: MyprofileComponent
  },
  {
    path: 'myprofile/:id',
    component: MyprofileComponent
  },
  {
    path: 'changepassword',
    component: ChangepasswordComponent
  }
  
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
