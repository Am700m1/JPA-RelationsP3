package org.example.jparelationsp1.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Address {

    @Id
    private Integer id;


    @Column(nullable = false)
    private String area;


    @Column(nullable = false)
    private String street;


    @Column(nullable = false)
    private String buildingNumber;


    @OneToOne
    @MapsId
    @JoinColumn(name = "teacher_id", referencedColumnName = "id")
    @JsonIgnore
    private Teacher teacher;

}
