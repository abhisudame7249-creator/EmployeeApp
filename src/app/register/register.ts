import { ChangeDetectorRef, Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
// import { email } from '@angular/forms/signals';
import { User } from '../user';
import { CommonModule } from '@angular/common';
import { Employee } from '../employee';


@Component({
  selector: 'app-register',
  imports: [FormsModule, CommonModule],
  templateUrl: './register.html',
  styleUrl: './register.css',
})
export class Register {

 
  emoployee={
    name:'',
    email:'',
    password:'',
    address:'',
    dep:'',
    salary:0,
    gender:''
  }

  constructor(private userService:User, private cdr:ChangeDetectorRef)
  {
    
  }

  showPopup=false;
  serverErrors:any={};

  register(data:any)
  {
    console.log("Register data",data);
    // console.log(data.value)
    
    this.serverErrors={};   //clear old errors befoore submit
 
    this.userService.saveEmployee(data.value).subscribe({
      next:(res:any)=>{
      console.log("API SUCCESS",res);
      this.showPopup=true;
      this.cdr.detectChanges();    ///TO REFRESH URL 
      setTimeout(()=>{
        this.showPopup=false;
        this.cdr.detectChanges();
        },3000);
    },
    //validation error
    error:(err)=>{
      console.error("API ERROR",err);
      if(err.status===400){
        this.serverErrors=err.error;  //firls wwise errors
      this.cdr.detectChanges();
      }
    }
    }); 
  }

  
}

