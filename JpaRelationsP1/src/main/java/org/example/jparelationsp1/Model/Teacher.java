package org.example.jparelationsp1.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String name;


    @Column(columnDefinition = "int", nullable = false)
    private Integer age;


    @Column(columnDefinition = "varchar(40)", nullable = false, unique = true)
    private String email;


    @Column(columnDefinition = "int", nullable = false)
    private Integer salary;


    @OneToOne(mappedBy = "teacher", cascade = CascadeType.ALL)
    private Address address;


    @OneToMany(mappedBy = "teacher")
    List<Course> courses;
}
