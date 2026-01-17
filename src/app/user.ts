import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class User {

  constructor(private httpclient: HttpClient)
  {

  }

  private URl="http://localhost:8080/emp"
  

  saveEmployee(emoployee:any):Observable<any>
  {
    console.log("backend data")
    console.log(emoployee)
  return this.httpclient.post(this.URl +"/save",emoployee,{
    withCredentials:true
  })
  }
  

  getAllEmp():Observable<any>{
    return this.httpclient.get(this.URl + "/all",{
      withCredentials:true    //this is for authorization it give backend login form
    })
  }


  loginUser(username:string,password:string)
  {
   var body=new HttpParams().set('username',username).set('password',password)


    console.log(username)
    console.log(password)
    return this.httpclient.post(this.URl + '/login',body,{
      withCredentials:true
    });
   
  }


  getById(id:number):Observable<any>
  {
    return this.httpclient.get(this.URl + "/byid/"+id,{
      withCredentials:true
    })
  }

  editEmployee(employee:any):Observable<any>{

    return this.httpclient.put(this.URl+ "/update",employee,{
      withCredentials:true
    })
  }

 deleteEmp(id: number) {
  console.log('Delete ID:', id);
  console.log('URL:', `${this.URl}/delete/${id}`);

  return this.httpclient.delete(
    `${this.URl}/delete/${id}`,
    { responseType: 'text' }
  );
}

}
