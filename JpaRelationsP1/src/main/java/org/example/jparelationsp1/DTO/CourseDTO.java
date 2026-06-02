package org.example.jparelationsp1.DTO;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseDTO {

    @NotEmpty(message = "Name must not be empty!")
    private String name;
}
