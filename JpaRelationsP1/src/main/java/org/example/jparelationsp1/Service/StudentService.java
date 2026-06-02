package org.example.jparelationsp1.Service;

import lombok.RequiredArgsConstructor;
import org.example.jparelationsp1.Api.ApiException;
import org.example.jparelationsp1.DTO.StudentDTO;
import org.example.jparelationsp1.Model.Course;
import org.example.jparelationsp1.Model.Student;
import org.example.jparelationsp1.Repository.CourseRepository;
import org.example.jparelationsp1.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;


    public List<Student> getStudents(){
        List<Student> students = studentRepository.findAll();

        if(students.isEmpty()){
            throw new ApiException("No students were found!");
        }

        return students;
    }


    public void addStudent(StudentDTO studentDTO){
        Student student = new Student();
        student.setName(studentDTO.getName());
        student.setAge(studentDTO.getAge());
        student.setMajor(studentDTO.getMajor());

        studentRepository.save(student);

    }


    public void updateStudent(Integer studentId, StudentDTO studentDTO){
        Student student = studentRepository.findStudentById(studentId);

        if(student == null){
            throw new ApiException("Student was not found!");
        }

        student.setName(studentDTO.getName());
        student.setAge(studentDTO.getAge());
        student.setMajor(studentDTO.getMajor());

        studentRepository.save(student);
    }


    public void deleteStudent(Integer studentId){
        Student student = studentRepository.findStudentById(studentId);

        if(student == null){
            throw new ApiException("Student was not found!");
        }

        studentRepository.delete(student);
    }


    public void assignCoursesToStudent(Integer studentId, Integer courseId){
        Student student = studentRepository.findStudentById(studentId);
        Course course = courseRepository.findCourseById(courseId);

        if(student == null){
            throw new ApiException("Student was not found!");
        }

        if(course == null){
            throw new ApiException("Course was not found!");
        }

        student.getCourses().add(course);
        studentRepository.save(student);

        course.getStudents().add(student);
        courseRepository.save(course);

    }


    public void changeMajor(Integer studentId, String major){
        Student student = studentRepository.findStudentById(studentId);

        if(student == null){
            throw new ApiException("Student was not found!");
        }

        student.setMajor(major);

        Set<Course> enrolledCourses = new HashSet<>(student.getCourses());

        for (Course course : enrolledCourses) {
            course.getStudents().remove(student);
            courseRepository.save(course);
        }
        
        student.getCourses().clear();

        studentRepository.save(student);
    }


    public List<Student> getStudentsByCourseId(Integer courseId){
        List<Student> students = studentRepository.findAll();
        Course course = courseRepository.findCourseById(courseId);

        if(students.isEmpty()){
            throw new ApiException("No students were found!");
        }

        if(course == null){
            throw new ApiException("Course was not found!");
        }

        List<Student> studentsWithCourse = new ArrayList<>();

        for(Student student: students){
            if(student.getCourses().contains(course)){
                studentsWithCourse.add(student);
            }
        }

        if(studentsWithCourse.isEmpty()){
            throw new ApiException("No Students taking this course were found!");
        }

        return studentsWithCourse;
    }
}
