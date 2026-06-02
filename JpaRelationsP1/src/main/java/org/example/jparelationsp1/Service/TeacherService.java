package org.example.jparelationsp1.Service;


import lombok.RequiredArgsConstructor;
import org.example.jparelationsp1.Api.ApiException;
import org.example.jparelationsp1.DTO.TeacherDTO;
import org.example.jparelationsp1.Model.Teacher;
import org.example.jparelationsp1.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;


    public List<Teacher> getTeachers(){
        List<Teacher> teachers = teacherRepository.findAll();

        if(teachers.isEmpty()){
            throw new ApiException("No teachers were found!");
        }

        return teachers;
    }


    public void addTeacher(TeacherDTO teacherDTO){
        Teacher teacher = new Teacher();

        teacher.setName(teacherDTO.getName());
        teacher.setAge(teacherDTO.getAge());
        teacher.setEmail(teacherDTO.getEmail());
        teacher.setSalary(teacherDTO.getSalary());

        teacherRepository.save(teacher);
    }


    public void updateTeacher(Integer id, TeacherDTO teacherDTO){
        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }


        teacher.setName(teacherDTO.getName());
        teacher.setAge(teacherDTO.getAge());
        teacher.setEmail(teacherDTO.getEmail());
        teacher.setSalary(teacherDTO.getSalary());

        teacherRepository.save(teacher);
    }


    public void deleteTeacher(Integer id){
        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }

        teacherRepository.delete(teacher);
    }


    public Teacher getTeachById(Integer teacherId){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }

        return teacher;
    }
}
