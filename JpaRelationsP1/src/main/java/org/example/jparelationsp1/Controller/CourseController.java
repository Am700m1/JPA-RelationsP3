package org.example.jparelationsp1.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jparelationsp1.Api.ApiResponse;
import org.example.jparelationsp1.DTO.CourseDTO;
import org.example.jparelationsp1.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.status(200).body(courseService.getCourses());
    }


    @PostMapping("/add/{TeacherId}")
    public ResponseEntity<?> addCourse(@PathVariable Integer TeacherId, @RequestBody @Valid CourseDTO courseDTO){
        courseService.addCourse(TeacherId, courseDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Course was added successfully"));
    }


    @PutMapping("/update/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer courseId, @RequestBody @Valid CourseDTO courseDTO){
        courseService.updateCourse(courseId, courseDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Course was updated successfully"));
    }


    @DeleteMapping("/delete/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer courseId){
        courseService.deleteCourse(courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Course was deleted successfully"));
    }


    @GetMapping("/get-teacher/{courseId}")
    public ResponseEntity<?> getTeacherByCourseId(@PathVariable Integer courseId) {
        String teacherName = courseService.getTeacherByCourseId(courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher name: " + teacherName));
    }

}
