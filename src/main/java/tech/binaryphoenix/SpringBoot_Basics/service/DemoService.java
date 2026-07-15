package tech.binaryphoenix.SpringBoot_Basics.service;

import tech.binaryphoenix.SpringBoot_Basics.ApiResponse;
import tech.binaryphoenix.SpringBoot_Basics.Student;

public interface DemoService {
   public ApiResponse updateStudent(Student request);
}