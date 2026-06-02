package org.example.jparelationsp1.Service;


import lombok.RequiredArgsConstructor;
import org.example.jparelationsp1.Api.ApiException;
import org.example.jparelationsp1.DTO.CourseDTO;
import org.example.jparelationsp1.Model.Course;
import org.example.jparelationsp1.Model.Student;
import org.example.jparelationsp1.Model.Teacher;
import org.example.jparelationsp1.Repository.CourseRepository;
import org.example.jparelationsp1.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;


    public List<Course> getCourses(){
        List<Course> courses = courseRepository.findAll();

        if(courses.isEmpty()){
            throw new ApiException("No courses exists yet!");
        }

        return courses;
    }


    public void addCourse(Integer teacherId, CourseDTO courseDTO){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }

        Course course = new Course();
        course.setName(courseDTO.getName());
        course.setTeacher(teacher);

        courseRepository.save(course);
    }


    public void updateCourse(Integer courseId, CourseDTO courseDTO){
        Course course = courseRepository.findCourseById(courseId);

        if(course == null){
            throw new ApiException("Course was not found!");
        }

        course.setName(courseDTO.getName());
        courseRepository.save(course);
    }


    public void deleteCourse(Integer courseId){
        Course course = courseRepository.findCourseById(courseId);

        if(course == null){
            throw new ApiException("Course was not found!");
        }

        Teacher teacher = teacherRepository.findTeacherById(course.getTeacher().getId());

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }

        course.setTeacher(null);

        List<Course> courses = teacher.getCourses();
        courses.remove(course);
        teacherRepository.save(teacher);
        courseRepository.delete(course);

    }

    public String getTeacherByCourseId(Integer courseId){
        Course course = courseRepository.findCourseById(courseId);

        if(course == null){
            throw new ApiException("Course was not found!");
        }

        Teacher teacher = course.getTeacher();

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }
        return teacher.getName();
    }

}
