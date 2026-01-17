import { ChangeDetectorRef, Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { User } from '../user';
import { Employee } from '../employee';
import { ActivatedRoute, Router } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-edit-page',
  imports: [FormsModule,CommonModule],
  templateUrl: './edit-page.html',
  styleUrl: './edit-page.css',
})
export class EditPage {

    employee={
    name:'',
    email:'',
    password:'',
    address:'',
    department:'',
    salary:0,
    gender:''
  }

  // employee:Employee=new Employee;
  // employee:any={};
  constructor(private userService:User, private cdr:ChangeDetectorRef,private route:ActivatedRoute,private router:Router)
  {
    // this.edit({});
  }


  ngOnInit()
  {
    const id=this.route.snapshot.params['id'];
      this.userService.getById(id).subscribe((res:any)=>{
      console.log("Employee Data Fetched",res);
      console.log("Employee Name",res.name);
    
      this.employee=res.Employee;  //if we use key value in backened then we must reuqired to define emplyee 
      //this.employee=res
    
      this.cdr.detectChanges();
    })

  }

  edit()
  {
   this.userService.editEmployee(this.employee).subscribe((res:any)=>{
    console.log("Empoloyee Data Updated");
   });
   this.router.navigate(['/employees']);
  }



  
}
