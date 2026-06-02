package org.example.jparelationsp1.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressDTO {


    @NotEmpty(message = "area must be not empty!")
    private String area;


    @NotEmpty(message = "street must not be empty!")
    private String street;


    @NotEmpty(message = "building number must be included!")
    private String buildingNumber;
}
