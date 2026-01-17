package com.abhishek.entity.rest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.abhishek.EmployeeApplication;
import com.abhishek.entity.Employee;
import com.abhishek.entity.LoginRe;
import com.abhishek.repo.EmployeeRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/emp")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeRestcontroller {


	@Autowired
	EmployeeRepository employeeRepository;

	@Autowired
    AuthenticationManager authenticationManager;

    @PostMapping("/save")
	public ResponseEntity<?> saveEmployee(@Valid @RequestBody Employee employee, BindingResult result)
	{
    	if(result.hasErrors())
    	{
    		Map<String, String> res=new HashMap<String, String>();
    		result.getFieldErrors().forEach(error->res.put(error.getField(), error.getDefaultMessage()));
    		
    		
    		return ResponseEntity.badRequest().body(res);
    	}
		employeeRepository.save(employee);
		Map<String, String> res=new HashMap<String, String>();
		res.put("message", "Employee Registered Successfully");
		return ResponseEntity.ok(res);
	}
	
    
    
    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getallEmployees()
    {
    	List<Employee> employees = employeeRepository.findAll();
    	return new ResponseEntity<List<Employee>>(employees,HttpStatus.OK);
    }
    
    
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody LoginRe request) {
//
//        String email = request.getEmail().trim();
//        String password = request.getPassword().trim();
//
//        Employee employee = employeeRepository
//                .findByEmailAndPassword(email, password)
//                .orElse(null);
//
//        if (employee == null) {
//            return new ResponseEntity<>("Invalid email or password", HttpStatus.UNAUTHORIZED);
//        }
//
//        return new ResponseEntity<>(employee, HttpStatus.OK);
//    }
    
//    @PostMapping("/login")
//    public void login(@RequestParam String username,@RequestParam String password)
//    {
//    	System.out.println(username);
//    	System.out.println(password);
//    }
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestParam String username, @RequestParam String password )
    {
    	try {
    	org.springframework.security.core.Authentication authentication= 
    			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username,password));
    
    	SecurityContextHolder.getContext().setAuthentication(authentication);
    	
    	Map<String, String> map=new HashMap<String, String>();
    	map.put("Message", "Login Success");
    	
    	return ResponseEntity.ok(map);
    	
    	}
    	catch (Exception e) {
        	Map<String, String> map=new HashMap<String, String>();
        	map.put("Message", "Invalid Credentials");
    		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(map);
		}
    }
    
    @GetMapping("/byid/{id}")
    public ResponseEntity<Map<String, Employee>> getById(@PathVariable Integer id)
    {
    	Optional<Employee> byId = employeeRepository.findById(id);
    	
    	if(byId.isPresent())
    	{
    		Employee employee = byId.get();
    			
    		Map<String, Employee> map=new HashMap<String, Employee>();
    		map.put("Employee", employee);
    		return new ResponseEntity<Map<String, Employee>>(map,HttpStatus.OK);
    		
    	}
    	
    	throw new RuntimeException("Not Found");
    	
    }
    
    @PutMapping("/update")
    public Employee update(@RequestBody Employee employee)
    {
    Employee save = employeeRepository.save(employee);
    	return save;
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer id) {

        if (!employeeRepository.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Employee not found");
        }

        employeeRepository.deleteById(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }
}
