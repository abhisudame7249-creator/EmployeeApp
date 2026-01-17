import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  selector: 'app-profile',
  imports: [CommonModule],
  templateUrl: './profile.html',
  styleUrl: './profile.css',
})
export class Profile {

  user:any;

  ngOnInit(){
    const  data=localStorage.getItem('user');

      if(data){
        this.user=JSON.parse(data);
      }
  }

}
