package tech.binaryphoenix.SpringBoot_Basics.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import tech.binaryphoenix.SpringBoot_Basics.ApiResponse;
import tech.binaryphoenix.SpringBoot_Basics.Student;
import tech.binaryphoenix.SpringBoot_Basics.service.DemoService;
import tech.binaryphoenix.SpringBoot_Basics.service.impl.DemoServiceImpl;

import org.springframework.web.bind.annotation.PutMapping;

@RestController // springboot please check this class for api's
public class DemoController { // this class consist of apis how spring boot will know (@RestController) that
                              // this class is a controller class and it will handle the requests from the
                              // client and send the response back to the client.

    // previously we were calling methods with object but in spring boot we can call
    // method with url as well.
    // to create get api we have one annotation called @GetMapping which is used to
    // create get api's in spring boot.

    Student stud = new Student("John Doe", 20, 1);

    ArrayList<Student> studentData = new ArrayList<>(List.of(stud,
            new Student("Sam", 20, 2),
            new Student("Ram", 20, 3),
            new Student("Sham", 20, 4)));

    // value will be given by springboot by using annotation 
    @Autowired
    DemoService service; // field inject 

    // springboot -> check IOC container -> no object of DemoService found -> error
    // @component -> mark class object get store in IOC container 

    @GetMapping("/good-morning") // http://localhost:8080/good-morning?name=John
    String goodMorning(@RequestParam String name) {
        return "Good Morning, " + name + "!";
    }

    @GetMapping("/good-afternoon/{name}") // http://localhost:8080/good-afternoon/John
    String goodAfternoon(@PathVariable String name) {
        return "Good Afternoon, " + name + "!";
    }

    @GetMapping("/student") // http://localhost:8080/student
    public Student getStudent() {
        // return new Student("John Doe", 20); // object will be converted to json and
        // sent to the client as response.
        return stud;
    }

    @PostMapping("/student") // http://localhost:8080/student
    public Student createStudent(@RequestBody Student student) { // @RequestBody is used to take json input from the
                                                                 // client and convert it to java object. (json to java
                                                                 // object)
        stud = student;
        return student; // For demonstration, we are just returning the same student object back as a
                        // response.
    }

    @GetMapping("/findstudent")
    public ResponseEntity<ApiResponse> searchStudent(@RequestParam Integer roll) {

        Optional<Student> result = studentData.stream()
                .filter(s -> s.getRoll() == (int) roll)
                .findFirst();

        if (result.isPresent()) {
            return new ResponseEntity(
                    new ApiResponse<Student>(HttpStatus.OK, "Student Data fetch successfully", result.get()),
                    HttpStatus.OK);
        } else
            return new ResponseEntity(
                    new ApiResponse<>(HttpStatus.NOT_FOUND, "Unable to found student with given roll number", null),
                    HttpStatus.NOT_FOUND);
    }

    // 3 get all/ age roll/ age/ roll
    // 3 post create(roll)/age(roll)up/age(roll, name)
    // @PutMapping("path/{id}")
    // public String putMethodName(@PathVariable String id, @RequestBody String
    // entity) {
    // //TODO: process PUT request

    // return entity;
    // }

    // responseEntity is a class that represents the whole HTTP response: status
    // code, headers, and body. As a result, we can use it to fully configure the
    // HTTP response.

    // Core HTTP Methods (CRUD Operations)
    // GET: Retrieves a data representation from the server without modifying
    // anything.
    // can't use request body (browser can hit this api directly)
    // POST: Submits new data to the server to create a new resource or initiate
    // processing.
    // PUT: Replaces all current representations of the target resource with the
    // uploaded data payload.
    // PATCH: Applies partial modifications or updates to an existing resource on
    // the server.
    // DELETE: Permanently removes the specified resource or file from the web
    // server.

    @PutMapping("/update-student")
    public ResponseEntity<ApiResponse> updateStudent(@RequestBody Student request){  // id // reference // hashcode 
    
        // DemoServiceImpl service = new DemoServiceImpl(); // wrong abstraction 
        // DemoService service = new DemoServiceImpl();  // tightly couple // lose coupling ( factory )
        //  in springboot generally we don't create objects 
        // single object can be used multiple time's (singleton) // springboot will create object and manage it (IOC) // dependency injection
        // IOC (Inversion of Control) is a design principle in which the control of object creation and dependency management is inverted from the application code to a container or framework. In Spring Boot, the Spring Framework acts as the IoC container, managing the lifecycle and dependencies of beans (objects) in the application. This allows for better modularity, testability, and maintainability of the code.
        // return new ResponseEntity(service.updateStudent(request), HttpStatus);
        // spring -> object -> IOC 
        //  before creating object -> check IOC container -> if exists use that else create 
       ApiResponse response = service.updateStudent(request);
       return new ResponseEntity(response, response.getStatus());
        
    }

    @GetMapping("/getAllStudent")
    public ResponseEntity<ApiResponse> getAllStudents() {
        return new ResponseEntity(
            new ApiResponse<List<Student>>(HttpStatus.OK, "Students Data fetch successfully", studentData),
            HttpStatus.OK
        );

    }

    




}
