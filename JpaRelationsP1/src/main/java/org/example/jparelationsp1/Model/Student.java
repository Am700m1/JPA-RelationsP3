package org.example.jparelationsp1.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String name;


    @Column(columnDefinition = "int", nullable = false)
    private Integer age;


    @Column(columnDefinition = "varchar(20)", nullable = false)
    private String major;


    @ManyToMany(mappedBy = "students")
    private Set<Course> courses;
}
