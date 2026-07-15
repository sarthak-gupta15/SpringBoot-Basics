package tech.binaryphoenix.SpringBoot_Basics.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import tech.binaryphoenix.SpringBoot_Basics.ApiResponse;
import tech.binaryphoenix.SpringBoot_Basics.Student;
import tech.binaryphoenix.SpringBoot_Basics.service.DemoService;

@Service 
public class DemoServiceImpl implements DemoService {

    Student stud = new Student("John Doe", 20, 1);

    ArrayList<Student> studentData = new ArrayList<>(List.of(stud,
            new Student("Sam", 20, 2),
            new Student("Ram", 20, 3),
            new Student("Sham", 20, 4)));

    @Override
    public ApiResponse updateStudent(Student request) {

        Optional<Student> result = studentData.stream().filter(i -> i.getRoll() == request.getRoll())
                .map(s -> s = request).findFirst(); // i = 6, b = 5 i = b;
        // s -> {s.setname(r.get.Name))} ideal 
        if (result.isPresent())
            return new ApiResponse<Student>(HttpStatus.OK, "Student Data Update successfully", result.get());

        else
            return new ApiResponse<>(HttpStatus.NOT_FOUND, "Unable to found student with given roll number", null);
    }

}
