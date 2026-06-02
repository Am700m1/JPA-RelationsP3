package org.example.jparelationsp1.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentDTO {

    @NotEmpty(message = "Name must be included!")
    @Size(max = 20, message = "Name must not be longer than 20 letters!")
    private String name;


    @NotNull(message = "Age must be included!")
    @Positive(message = "Age must be a positive number!")
    private Integer age;



    @NotEmpty(message = "Major must be included!")
    @Size(max = 20, message = "Major must not be longer than 20 letters!")
    private String major;
}
