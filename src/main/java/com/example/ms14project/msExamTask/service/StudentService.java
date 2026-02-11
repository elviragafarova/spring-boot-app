package com.example.ms14project.msExamTask.service;

import com.example.ms14project.msExamTask.StudentDto.StudentDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    public List<StudentDto> studentDtoList = new ArrayList<>();

    public List<StudentDto> getAllStudents(){
        StudentDto studentDto = new StudentDto(123, "elvish", 21L, "elviraqafarova@gmail.com");
        StudentDto studentDto2 = new StudentDto(124, "aytac", 21L, "aytachuseynzade@gmail.com");
        studentDtoList.add(studentDto);
        studentDtoList.add(studentDto2);
        return studentDtoList;
    }

    public StudentDto getStudentById(Integer id){
        return studentDtoList.get(id);
    }

    public void addStudent(StudentDto studentDto){
        studentDtoList.add(studentDto);
    }

    public void updateStudent(Integer id, StudentDto studentDto){
        var student = studentDtoList.get(id);
        System.out.println(student);
        System.out.println(studentDto);
        student.setName(studentDto.getName());
        student.setAge(studentDto.getAge());
    }

    public void deleteStudent(Integer id){
        studentDtoList.remove(id);
    }
}
