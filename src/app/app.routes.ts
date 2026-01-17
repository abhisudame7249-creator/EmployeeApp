import { Routes } from '@angular/router';
import { Register } from './register/register';
import { Empdetails } from './empdetails/empdetails';
import { Home } from './home/home';
import { Login } from './login/login';
import { Profile } from './profile/profile';
import { EditPage } from './edit-page/edit-page';

export const routes: Routes = [


    {path:'register', component:Register},
    {path:'employees',component:Empdetails},
    {path:'',redirectTo:'home',pathMatch:'full'},
    {path:'home',component:Home},
    {path:'login',component:Login},
    {path:'profile', component:Profile},
    {path:'edit-page/:id', component:EditPage}

];
