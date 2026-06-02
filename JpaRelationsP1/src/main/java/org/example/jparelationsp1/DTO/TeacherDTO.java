package org.example.jparelationsp1.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class TeacherDTO {

    @NotEmpty(message = "name must be not empty")
    private String name;


    @NotNull(message = "Age must be included!")
    @Positive(message = "Age must be a positive number!")
    @Min(value = 25, message = "Age must be at least 25!")
    private Integer age;


    @Email(message = "email must have @")
    private String email;


    @NotNull(message = "salary must be included!")
    @Positive(message = "salary must be a positive number!")
    private Integer salary;
}
