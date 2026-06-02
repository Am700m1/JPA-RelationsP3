package org.example.jparelationsp1.Service;


import lombok.RequiredArgsConstructor;
import org.example.jparelationsp1.Api.ApiException;
import org.example.jparelationsp1.DTO.AddressDTO;
import org.example.jparelationsp1.Model.Teacher;
import org.example.jparelationsp1.Model.Address;
import org.example.jparelationsp1.Repository.AddressRepository;
import org.example.jparelationsp1.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;


    public List<Address> getAddresses(){
        List<Address> addresses = addressRepository.findAll();

        if(addresses.isEmpty()){
            throw new ApiException("No addresses were found!");
        }

        return addresses;
    }


    public void addAddress(Integer teacherId, AddressDTO addressDTO){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }

        Address address = new Address();

        address.setBuildingNumber(addressDTO.getBuildingNumber());
        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setTeacher(teacher);

        addressRepository.save(address);
    }


    public void updateAddress(Integer addressId, AddressDTO addressDTO){
        Teacher teacher = teacherRepository.findTeacherById(addressId);
        Address address = addressRepository.findAddressById(addressId);

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }

        if(address == null){
            throw new ApiException("Teacher profile was not found!");
        }

        address.setBuildingNumber(addressDTO.getBuildingNumber());
        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setTeacher(teacher);

        addressRepository.save(address);

    }


    public void deleteAddress(Integer teacherId){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        Address address = addressRepository.findAddressById(teacherId);

        if(teacher == null){
            throw new ApiException("Teacher was not found!");
        }

        if(address == null){
            throw new ApiException("Teacher address was not found!");
        }

        teacher.setAddress(null);
        address.setTeacher(null);
        addressRepository.delete(address);
    }
}
