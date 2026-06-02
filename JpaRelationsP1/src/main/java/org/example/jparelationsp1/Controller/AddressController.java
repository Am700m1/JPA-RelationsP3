package org.example.jparelationsp1.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jparelationsp1.Api.ApiResponse;
import org.example.jparelationsp1.DTO.AddressDTO;
import org.example.jparelationsp1.Model.Address;
import org.example.jparelationsp1.Service.AddressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;


    @GetMapping("/get")
    public ResponseEntity<?> getAddresses(){
        return ResponseEntity.status(200).body(addressService.getAddresses());
    }


    @PostMapping("/add/{TeacherId}")
    public ResponseEntity<?> addAddress(@PathVariable Integer TeacherId, @RequestBody @Valid AddressDTO addressDTO){
        addressService.addAddress(TeacherId, addressDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Address was added successfully"));
    }


    @PutMapping("/update/{TeacherId}")
    public ResponseEntity<?> updateAddress(@PathVariable Integer TeacherId, @RequestBody @Valid AddressDTO addressDTO){
        addressService.updateAddress(TeacherId, addressDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Address was updated successfully"));
    }


    @DeleteMapping("/delete/{TeacherId}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer TeacherId){
        addressService.deleteAddress(TeacherId);
        return ResponseEntity.status(200).body(new ApiResponse("Address was deleted successfully"));
    }

}
