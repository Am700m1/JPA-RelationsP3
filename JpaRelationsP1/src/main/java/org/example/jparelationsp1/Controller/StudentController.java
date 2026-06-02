package org.example.jparelationsp1.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jparelationsp1.Api.ApiResponse;
import org.example.jparelationsp1.DTO.StudentDTO;
import org.example.jparelationsp1.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor

public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid StudentDTO studentDTO){
        studentService.addStudent(studentDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Student was added successfully"));
    }


    @PutMapping("/update/{studentId}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer studentId, @RequestBody @Valid StudentDTO studentDTO){
        studentService.updateStudent(studentId, studentDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Student was updated successfully"));
    }


    @DeleteMapping("/delete/{studentId}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer studentId){
        studentService.deleteStudent(studentId);
        return ResponseEntity.status(200).body(new ApiResponse("Student was deleted successfully"));
    }


    @PutMapping("/{studentId}/assign/{courseId}")
    public ResponseEntity<?> assignCoursesToStudent(@PathVariable Integer studentId, @PathVariable Integer courseId) {
        studentService.assignCoursesToStudent(studentId, courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Course assigned to student successfully"));
    }

    @PutMapping("/change-major/{studentId}/{major}")
    public ResponseEntity<?> changeMajor(@PathVariable Integer studentId, @PathVariable String major) {
        studentService.changeMajor(studentId, major);
        return ResponseEntity.status(200).body(new ApiResponse("Student major changed successfully"));
    }

    @GetMapping("/get-by-course/{courseId}")
    public ResponseEntity<?> getStudentsByCourseId(@PathVariable Integer courseId) {
        return ResponseEntity.status(200).body(studentService.getStudentsByCourseId(courseId));
    }
}
