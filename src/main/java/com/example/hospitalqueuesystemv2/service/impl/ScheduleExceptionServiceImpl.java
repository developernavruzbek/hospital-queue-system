package com.example.hospitalqueuesystemv2.service.impl;

import com.example.hospitalqueuesystemv2.dto.OffDayRequestDTO;
import com.example.hospitalqueuesystemv2.dto.ScheduleExceptionResponseDTO;
import com.example.hospitalqueuesystemv2.entity.DoctorSchedule;
import com.example.hospitalqueuesystemv2.entity.ScheduleException;
import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.entity.enums.ExceptionType;
import com.example.hospitalqueuesystemv2.entity.enums.Role;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.repository.DoctorScheduleRepository;
import com.example.hospitalqueuesystemv2.repository.ScheduleExceptionRepository;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import com.example.hospitalqueuesystemv2.service.ScheduleExceptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ScheduleExceptionServiceImpl implements ScheduleExceptionService {
    private final ScheduleExceptionRepository scheduleExceptionRepository;
    private final DoctorScheduleRepository doctorScheduleRepository;
    private final UserRepository userRepository;

    private ScheduleExceptionResponseDTO mapToScheduleExceptionResponseDTO(ScheduleException scheduleException) {

        ScheduleExceptionResponseDTO scheduleExceptionResponseDTO = new ScheduleExceptionResponseDTO();

        scheduleExceptionResponseDTO.setId(scheduleException.getId());
        scheduleExceptionResponseDTO.setDoctorName(scheduleException.getDoctor().getFullName());
        scheduleExceptionResponseDTO.setDate(scheduleException.getDate());
        scheduleExceptionResponseDTO.setDayOfWeek(scheduleException.getDate().getDayOfWeek());
        scheduleExceptionResponseDTO.setType(scheduleException.getType());
        return scheduleExceptionResponseDTO;
    }


    @Override
    public ResponseMessage addOffDay(OffDayRequestDTO offDayRequestDTO) {
        User doctor = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (doctor.getRole()!= Role.DOCTOR) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Sorry, you don't have that right")
                    .data(null).build();
        }

        LocalDate date = offDayRequestDTO.getDate();


        if (!date.isAfter(LocalDate.now())) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("You can only add OFF_DAY for future dates...")
                    .data(null).build();
        }

        List<DoctorSchedule> allDoctorSchedules = doctorScheduleRepository.findAllByDoctorId(doctor.getId());

        if (allDoctorSchedules.isEmpty()) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("You don't have a weekly schedule..")
                    .data(null).build();
        }

        boolean alreadyExists = scheduleExceptionRepository
                .existsByDoctorIdAndDateAndType(doctor.getId(), offDayRequestDTO.getDate(), ExceptionType.OFF_DAY);

        if (alreadyExists) {
            return ResponseMessage.builder()
                    .success(false)
                    .message("This date is already marked as OFF_DAY")
                    .data(null).build();
        }

        DayOfWeek requestDay = offDayRequestDTO.getDate().getDayOfWeek();
        boolean worksThatDay = allDoctorSchedules.stream()
                .anyMatch(schedule -> schedule.getDayOfWeek().equals(requestDay));

        if (!worksThatDay) {
            return ResponseMessage.builder()
                    .success(false)
                    .message("You don't work on this day of the week")
                    .data(null).build();
        }


        ScheduleException exception = new ScheduleException();
        exception.setDoctor(doctor);
        exception.setDate(offDayRequestDTO.getDate());
        exception.setType(ExceptionType.OFF_DAY);

        scheduleExceptionRepository.save(exception);

        return ResponseMessage.builder()
                .success(true)
                .message("OFF_DAY added successfully")
                .data(exception)
                .build();

    }


    @Override
    public ResponseMessage getAllOfDay(Long id) {
        Optional<User> doctor = userRepository.findById(id);
        if (doctor.isEmpty() || doctor.get().getRole() != Role.DOCTOR) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Doctor not found")
                    .data(null).build();
        }

        List<ScheduleException> doctorOffDays = scheduleExceptionRepository.findAllByDoctorId(doctor.get().getId());
        if (doctorOffDays.isEmpty()) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Doctor's schedule exceptions are not available")
                    .data(null).build();
        }

        List<ScheduleExceptionResponseDTO> responseScheduleExceptions = doctorOffDays
                .stream()
                .map(this::mapToScheduleExceptionResponseDTO)
                .collect(Collectors.toList());


        return ResponseMessage
                .builder()
                .success(true)
                .message("Doctors off days..")
                .data(responseScheduleExceptions).build();
    }
}
