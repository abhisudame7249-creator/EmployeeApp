import { ChangeDetectorRef, Component } from '@angular/core';
import { Employee } from '../employee';
import { User } from '../user';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-empdetails',
  imports: [FormsModule, CommonModule],
  templateUrl: './empdetails.html',
  styleUrl: './empdetails.css',
})
export class Empdetails {

  constructor(private userService:User, private cdr:ChangeDetectorRef,private router:Router){
    this.getAllEmp();
  }

  emoployees:Employee[]=[];

  //this another method for show all data other wise define in constuctor
  // ngOnInit():void{
  //   this.getAllEmp();
  // }
  

 getAllEmp() {
    this.userService.getAllEmp().subscribe({
      next: (data: Employee[]) => {
        console.log('EMP DATA:', data);
        this.emoployees = data;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error('API ERROR:', err);
      }
    });
  }


  edit(id:number){
    console.log("called")
    this.router.navigate(['/edit-page',id])

  }
  
  delete(id: number) {
  if (confirm('Are you sure you want to delete this employee?')) {
    this.userService.deleteEmp(id).subscribe({
      next: (res) => {
        alert(res);
        this.getAllEmp();
      },
      error: (err) => {
        console.error('DELETE ERROR:', err);
        alert('Delete failed');
      }
    });
  }
}

}
