package com.example.hospitalqueuesystemv2.service.impl;

import com.example.hospitalqueuesystemv2.dto.HospitalAddDTO;
import com.example.hospitalqueuesystemv2.dto.HospitalDoctorsResponseDTO;
import com.example.hospitalqueuesystemv2.dto.HospitalResponseDTO;
import com.example.hospitalqueuesystemv2.entity.Hospital;
import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.repository.HospitalRepository;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import com.example.hospitalqueuesystemv2.service.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HospitalServiceImpl  implements HospitalService {
    private final HospitalRepository hospitalRepository;
    private final UserRepository userRepository;



    private HospitalResponseDTO getHospitalResponseDTO(Hospital hospital) {

        HospitalResponseDTO hospitalResponseDTO = new HospitalResponseDTO();
        hospitalResponseDTO.setId(hospital.getId());
        hospitalResponseDTO.setName(hospital.getName());
        hospitalResponseDTO.setAddress(hospital.getAddress());
        hospitalResponseDTO.setPhone(hospital.getPhone());
        return hospitalResponseDTO;

    }

    private HospitalDoctorsResponseDTO mapToHospitalDoctorsResponseDTO(User user) {

        HospitalDoctorsResponseDTO hospitalDoctorsResponseDTO = new HospitalDoctorsResponseDTO();

        hospitalDoctorsResponseDTO.setId(user.getHospital().getId());
        hospitalDoctorsResponseDTO.setDoctorFullName(user.getFullName());
        hospitalDoctorsResponseDTO.setSpecialization(user.getSpecialization());
        hospitalDoctorsResponseDTO.setAllowedVisitTypes(user.getAllowedVisitTypes());

        return hospitalDoctorsResponseDTO;
    }


    @Override
    public ResponseMessage getAllHospitals() {
        List<Hospital> all = hospitalRepository.findAll();

        if (all.isEmpty()) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Hospitals are not available yet...")
                    .data(null).build();
        }

        List<HospitalResponseDTO> allHospitals = all.stream()
                .map(this::getHospitalResponseDTO)
                .collect(Collectors.toList());

        return ResponseMessage
                .builder()
                .success(true)
                .message("All hospitals...")
                .data(allHospitals).build();
    }


    @Override
    public ResponseMessage createHospital(HospitalAddDTO hospitalAddDTO) {
        Hospital hospital = new Hospital();
        hospital.setName(hospitalAddDTO.getName());
        hospital.setAddress(hospitalAddDTO.getAddress());
        hospital.setPhone(hospitalAddDTO.getPhone());
        hospitalRepository.save(hospital);
        return ResponseMessage.builder()
                .success(true)
                .message("Hospital created successfully")
                .data(getHospitalResponseDTO(hospital)).build();
    }

    @Override
    public ResponseMessage updateHospital(Long hospitalID, HospitalAddDTO hospitalAddDTO) {
        Optional<Hospital> hospitalOptional = hospitalRepository.findById(hospitalID);
        if (hospitalOptional.isEmpty()){
            return ResponseMessage.builder()
                    .success(false)
                    .message("Hospital not found..")
                    .data(null).build();
        }
        Hospital hospital = hospitalOptional.get();
        int count = 0;
        if (hospitalAddDTO.getName() != null && !hospitalAddDTO.getName().isEmpty()){
            hospital.setName(hospitalAddDTO.getName());
            count++;
        }
        if (hospitalAddDTO.getAddress() != null && !hospitalAddDTO.getAddress().isEmpty()){
            hospital.setAddress(hospitalAddDTO.getAddress());
            count++;
        }
        if (hospitalAddDTO.getPhone() != null && !hospitalAddDTO.getPhone().isEmpty()){
            hospital.setPhone(hospitalAddDTO.getPhone());
            count++;
        }
        hospitalRepository.save(hospital);
        if (count == 0){
          return   ResponseMessage.builder()
                  .success(false)
                  .message("Please enter the values you want to update correctly..")
                  .data(null).build();
        }

        return ResponseMessage.builder()
                .success(true).message("Hospital updated successfully..").data(getHospitalResponseDTO(hospital)).build();
    }


    @Override
    public ResponseMessage removeHospital(Long hospitalID) {

        Optional<Hospital> byId = hospitalRepository.findById(hospitalID);
        if(byId.isEmpty()){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Hospital not found")
                    .data(null).build();
        }
        hospitalRepository.deleteById(hospitalID);
        return ResponseMessage.builder()
                .success(true)
                .message("Hospital deleted successfully...")
                .data(getHospitalResponseDTO(byId.get())).build();
    }


    @Override
    public ResponseMessage getHospital(Long hospitalID) {
        Optional<Hospital> hospital = hospitalRepository.findById(hospitalID);
        if (hospital.isEmpty()){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Hospital not found...")
                    .data(null).build();
        }

        return ResponseMessage
                .builder()
                .success(true)
                .message("Hospital found successfully...")
                .data(getHospitalResponseDTO(hospital.get())).build();
    }


    @Override
    public ResponseMessage getDoctors(Long id) {

        List<User> hospitalDoctors = userRepository.findAllByHospital_Id(id);

        List<HospitalDoctorsResponseDTO> responseDoctors = hospitalDoctors
                .stream()
                .map(this::mapToHospitalDoctorsResponseDTO)
                .collect(Collectors.toList());

        return ResponseMessage
                .builder()
                .success(true)
                .message("Hospital doctors..")
                .data(responseDoctors).build();
    }
}
