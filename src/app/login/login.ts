import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { email } from '@angular/forms/signals';
import { Router } from '@angular/router';
import { User } from '../user';

@Component({
  selector: 'app-login',
  imports: [FormsModule,CommonModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {

  username=''
  password=''

  constructor(private userService:User, private router:Router ){}
    serverErrors:any={};

  login()
  {
    this.userService.loginUser(this.username,this.password).subscribe(data=>{
      console.log(this.username);
      console.log(this.password);

      console.log(data)  //login success

      this.router.navigate(['/employees']);

    //    error:(err)=>{
    //   console.error("API ERROR",err);
    //   if(err.status===400){
    //     this.serverErrors=err.error;  //firls wwise errors
    //   this.cdr.detectChanges();
    //   }
    // }
    
    });
  }
  



}
