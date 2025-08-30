package com.example.hospitalqueuesystemv2.service.impl;

import com.example.hospitalqueuesystemv2.dto.DoctorScheduleRequestDTO;
import com.example.hospitalqueuesystemv2.dto.DoctorScheduleResponseDTO;
import com.example.hospitalqueuesystemv2.dto.DoctorScheduleResponseDateDTO;
import com.example.hospitalqueuesystemv2.entity.DoctorSchedule;
import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.entity.enums.Role;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.repository.DoctorScheduleRepository;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import com.example.hospitalqueuesystemv2.service.DoctorScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorScheduleServiceImpl implements DoctorScheduleService {
    private final DoctorScheduleRepository doctorScheduleRepository;
    private final UserRepository userRepository;

    private DoctorScheduleResponseDateDTO mapToDoctorScheduleResponseDateDTO(DoctorSchedule doctorSchedule) {
        LocalDate today  = LocalDate.now();
        LocalDate targetDate = today.with(TemporalAdjusters.nextOrSame(doctorSchedule.getDayOfWeek()));
        DoctorScheduleResponseDateDTO dto = new DoctorScheduleResponseDateDTO();
        dto.setId(doctorSchedule.getId());
        dto.setDate(targetDate);
        dto.setDayOfWeek(doctorSchedule.getDayOfWeek());
        dto.setStartTime(doctorSchedule.getStartTime());
        dto.setEndTime(doctorSchedule.getEndTime());
        return dto;

    };


    @Override
    public ResponseMessage save(DoctorScheduleRequestDTO doctorScheduleRequestDTO) {
        User doctor = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (doctor.getRole()!= Role.DOCTOR){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Sorry, you don't have that right")
                    .data(null).build();
        }

        if (doctorScheduleRequestDTO.getStartTime().isAfter(doctorScheduleRequestDTO.getEndTime())) {
            return ResponseMessage.builder()
                    .success(false)
                    .message("Start time cannot be after end time")
                    .data(null).build();
        }


        List<DoctorSchedule> allDoctorSchedules = doctorScheduleRepository.findAllByDoctorId(doctor.getId());
        DayOfWeek dayOfWeek = doctorScheduleRequestDTO.getDayOfWeek();

        boolean exists = allDoctorSchedules
                .stream()
                .anyMatch(doctorSchedule -> doctorSchedule.getDayOfWeek().equals(dayOfWeek));


        if (exists) {
            return ResponseMessage.builder()
                    .success(false)
                    .message("Schedule for " + dayOfWeek + " already exists")
                    .data(null).build();
        }

        DoctorSchedule doctorSchedule = new DoctorSchedule();
        doctorSchedule.setDoctor(doctor);
        doctorSchedule.setDayOfWeek(dayOfWeek);
        doctorSchedule.setStartTime(doctorScheduleRequestDTO.getStartTime());
        doctorSchedule.setEndTime(doctorScheduleRequestDTO.getEndTime());
        doctorScheduleRepository.save(doctorSchedule);

        return ResponseMessage.builder()
                .success(true)
                .message("Schedule created successfully..")
                .data(doctorScheduleRequestDTO).build();
    }


    @Override
    public ResponseMessage getDoctorSchedule(Long doctorId) {
        Optional<User> doctorOptional = userRepository.findById(doctorId);
        if (doctorOptional.isEmpty() || doctorOptional.get().getRole() != Role.DOCTOR) {
            return ResponseMessage.builder()
                    .success(false)
                    .message("Doctor not found")
                    .data(null).build();
        }

        List<DoctorSchedule> allDoctorWeekSchedules = doctorScheduleRepository.findAllByDoctorId(doctorId);

        if (allDoctorWeekSchedules.isEmpty()) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("This doctor does not have a weekly schedule..")
                    .data(null).build();
        }
        List<DoctorScheduleResponseDateDTO> responseDoctorWeeklySchedules = allDoctorWeekSchedules
                .stream()
                .map(this::mapToDoctorScheduleResponseDateDTO)
                .collect(Collectors.toList());

        return ResponseMessage
                .builder()
                .success(true)
                .message(doctorOptional.get().getFullName()+" Doctor's weekly schedule..")
                .data(responseDoctorWeeklySchedules).build();
    }
}
