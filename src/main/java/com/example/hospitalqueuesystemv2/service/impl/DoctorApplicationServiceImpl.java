package com.example.hospitalqueuesystemv2.service.impl;

import com.example.hospitalqueuesystemv2.dto.DoctorApplicationAddDTO;
import com.example.hospitalqueuesystemv2.dto.DoctorApplicationResponseDTO;
import com.example.hospitalqueuesystemv2.entity.DoctorApplication;
import com.example.hospitalqueuesystemv2.entity.Hospital;
import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.entity.enums.ApplicationStatus;
import com.example.hospitalqueuesystemv2.entity.enums.Role;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.repository.DoctorApplicationRepository;
import com.example.hospitalqueuesystemv2.repository.HospitalRepository;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import com.example.hospitalqueuesystemv2.service.DoctorApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorApplicationServiceImpl implements DoctorApplicationService {

    private final DoctorApplicationRepository doctorApplicationRepository;
    private  final HospitalRepository hospitalRepository;
    private final UserRepository userRepository;

    private DoctorApplicationResponseDTO getDoctorApplicationResponse(DoctorApplication doctorApplication) {
        DoctorApplicationResponseDTO doctorApplicationResponseDTO = new DoctorApplicationResponseDTO();
        doctorApplicationResponseDTO.setId(doctorApplication.getId());
        doctorApplicationResponseDTO.setDescription(doctorApplication.getDescription());
        doctorApplicationResponseDTO.setSpecialization( doctorApplication.getSpecialization());
        doctorApplicationResponseDTO.setUsername(doctorApplication.getUser().getFullName());
        doctorApplicationResponseDTO.setHospitalName(doctorApplication.getHospital().getName());
        doctorApplicationResponseDTO.setApplicationStatus(doctorApplication.getStatus());
        return doctorApplicationResponseDTO;
    }


    @Override
    public ResponseMessage applyDoctor(DoctorApplicationAddDTO doctorApplicationAddDTO) {
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (currentUser == null) {
            return ResponseMessage
                    .builder().success(false)
                    .message("Please login in first")
                    .data(null).build();
        }
        Long hospitalId = doctorApplicationAddDTO.getHospitalId();
        Optional<Hospital> hospitalOptional = hospitalRepository.findById(hospitalId);
        if (hospitalOptional.isEmpty()){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Hospital not found...")
                    .data(null).build();
        }

        DoctorApplication doctorApplication = new DoctorApplication();
        doctorApplication.setUser(currentUser);
        doctorApplication.setHospital(hospitalOptional.get());
        doctorApplication.setSpecialization(doctorApplicationAddDTO.getSpecialization());
        doctorApplication.setDescription(doctorApplicationAddDTO.getDescription());
        doctorApplication.setStatus(ApplicationStatus.PENDING);
        doctorApplicationRepository.save(doctorApplication);

        return ResponseMessage
                .builder().success(true)
                .message("Your PhD application has been successfully sent to admin...")
                .data(getDoctorApplicationResponse(doctorApplication)).build();
    }


    @Override
    public ResponseMessage getMyDoctorApply() {
        User user = (User)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Optional<DoctorApplication> doctorApplication = doctorApplicationRepository.findByUserId(user.getId());
        if (doctorApplication.isEmpty()){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("You do not have doctor applications yet")
                    .data(null).build();
        }
        return ResponseMessage.builder().success(true)
                .message("Your doctor applications.. ")
                .data(getDoctorApplicationResponse(doctorApplication.get())).build();
    }



    @Override
    public ResponseMessage getApplications() {
        List<DoctorApplication> all = doctorApplicationRepository.findAll();
        if (all.isEmpty()) {
            return ResponseMessage.builder()
                    .success(false).message("No doctor applications found..")
                    .data(null).build();
        }

        List<DoctorApplicationResponseDTO> doctorApplicationResponseDTOS = all
                .stream()
                .map(this::getDoctorApplicationResponse)
                .collect(Collectors.toList());

        return ResponseMessage.builder()
                .success(true)
                .message("All doctor applications...")
                .data(doctorApplicationResponseDTOS)
                .build();
    }

    @Override
    public ResponseMessage approvedApplication(Long applicationId) {

        Optional<DoctorApplication> applicationRepositoryById = doctorApplicationRepository.findById(applicationId);
        if (applicationRepositoryById.isEmpty()){
            return ResponseMessage.builder()
                    .success(false)
                    .message("Doctor Application not found...")
                    .data(null).build();
        }

        DoctorApplication doctorApplication = applicationRepositoryById.get();
        User user = doctorApplication.getUser();
        user.setHospital(doctorApplication.getHospital());
        user.setSpecialization(doctorApplication.getSpecialization());
        user.setRole(Role.DOCTOR);
        doctorApplication.setStatus(ApplicationStatus.APPROVED);
        doctorApplicationRepository.save(doctorApplication);
        userRepository.save(user);
        return ResponseMessage.builder()
                .success(true)
                .message("The application has been successfully approved...")
                .data(getDoctorApplicationResponse(doctorApplication)).build();
    }

    @Override
    public ResponseMessage rejectedApplication(Long applicationId) {
        Optional<DoctorApplication> applicationRepositoryById = doctorApplicationRepository.findById(applicationId);
        if (applicationRepositoryById.isEmpty()){
            return ResponseMessage.builder()
                    .success(false)
                    .message("Doctor Application not found...")
                    .data(null).build();
        }

        DoctorApplication doctorApplication = applicationRepositoryById.get();
        doctorApplication.setStatus(ApplicationStatus.REJECTED);
        doctorApplicationRepository.save(doctorApplication);
        return ResponseMessage
                .builder()
                .success(true)
                .message("The application has been successfully rejected...")
                .data(getDoctorApplicationResponse(doctorApplication))
                .build();
    }
}
