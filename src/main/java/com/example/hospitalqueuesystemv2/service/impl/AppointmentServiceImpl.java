package com.example.hospitalqueuesystemv2.service.impl;

import com.example.hospitalqueuesystemv2.dto.AppointmentRequestDTO;
import com.example.hospitalqueuesystemv2.dto.AppointmentResponseDTO;
import com.example.hospitalqueuesystemv2.entity.Appointment;
import com.example.hospitalqueuesystemv2.entity.DoctorSchedule;
import com.example.hospitalqueuesystemv2.entity.ScheduleException;
import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.entity.enums.AppointmentStatus;
import com.example.hospitalqueuesystemv2.entity.enums.Role;
import com.example.hospitalqueuesystemv2.entity.enums.VisitType;
import com.example.hospitalqueuesystemv2.message.ResponseMessage;
import com.example.hospitalqueuesystemv2.repository.AppointmentRepository;
import com.example.hospitalqueuesystemv2.repository.DoctorScheduleRepository;
import com.example.hospitalqueuesystemv2.repository.ScheduleExceptionRepository;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import com.example.hospitalqueuesystemv2.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final DoctorScheduleRepository  doctorScheduleRepository;
    private final ScheduleExceptionRepository  scheduleExceptionRepository;


    private AppointmentResponseDTO mapToAppointmentResponseDTO(Appointment appointment) {

        AppointmentResponseDTO appointmentResponseDTO = new AppointmentResponseDTO();
        appointmentResponseDTO.setId(appointment.getId());
        appointmentResponseDTO.setUsername(appointment.getUser().getFullName());
        appointmentResponseDTO.setDoctorName(appointment.getDoctor().getFullName());
        appointmentResponseDTO.setDate(appointment.getDate());
        appointmentResponseDTO.setStartTime(appointment.getStartTime());
        appointmentResponseDTO.setEndTime(appointment.getEndTime());
        appointmentResponseDTO.setVisitType(appointment.getVisitType());
        appointmentResponseDTO.setStatus(appointment.getStatus());
        return appointmentResponseDTO;
    }


    @Override
    public ResponseMessage getAllAppointments() {
        List<Appointment> all = appointmentRepository.findAll();
        if (all.isEmpty()) {
            return ResponseMessage.builder()
                    .success(false).message("No appointments found")
                    .data(null).build();
        }
        List<AppointmentResponseDTO> collect = all.stream()
                .map(this::mapToAppointmentResponseDTO)
                .collect(Collectors.toList());

        return ResponseMessage
                .builder().success(true)
                .message("All appointments")
                .data(collect).build();
    }


    @Override
    public ResponseMessage appointment(AppointmentRequestDTO appointmentRequestDTO) {

        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Long doctorId = appointmentRequestDTO.getDoctorId();

       //Doctor bor yoki yo'qligi tekshiruvi
        Optional<User> doctor = userRepository.findById(doctorId);
        if (doctor.isEmpty() || doctor.get().getRole()!= Role.DOCTOR){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .data(null)
                    .message("Sorry doctor not found").build();
        }

        VisitType visitType = appointmentRequestDTO.getVisitType();

        //VisitType mosligi tekshiruvi
        List<VisitType> allowedVisitTypes = doctor.get().getAllowedVisitTypes();
        if (!allowedVisitTypes.contains(visitType)){
            return ResponseMessage
                    .builder().success(false)
                    .message("Sorry, this visit type is not available in your selected doctor...")
                    .data(null).build();
        }

        LocalDate date = appointmentRequestDTO.getDate();
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        List<DoctorSchedule> doctorWeekSchedule = doctorScheduleRepository.findAllByDoctorId(doctorId);

        //Doctorni haftalik jadvali bor yoki yoqligi tekshiruvi
        if (doctorWeekSchedule.isEmpty()){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Doctor's weekly schedule is not available...")
                    .data(null).build();
        }


        Optional<DoctorSchedule> scheduleForDay = doctorWeekSchedule.stream()
                .filter(schedule -> schedule.getDayOfWeek().equals(dayOfWeek))
                .findFirst();

        // hafta kuniga mos emas
        if (scheduleForDay.isEmpty()){
            return ResponseMessage.builder()
                    .success(false)
                    .message("Doctor does not work on " + date)
                    .data(null)
                    .build();
        }

        //Ish kunini closed qilgan bolsa
        Optional<ScheduleException> scheduleExceptionOptional = scheduleExceptionRepository.findByDoctorIdAndDate(appointmentRequestDTO.getDoctorId(), date);
        if (scheduleExceptionOptional.isPresent()){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Sorry, the doctor will not be able to go to work on  " + date+ " for some reasons")
                    .data(null).build();

        }

        DoctorSchedule doctorSchedule = scheduleForDay.get();



        LocalTime newStartTime = appointmentRequestDTO.getStartTime();

       // start time doctorni ish vaqtidami
        if(newStartTime.isBefore(doctorSchedule.getStartTime()) || newStartTime.isAfter(doctorSchedule.getEndTime())){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message(newStartTime+" is not doctor's working time..")
                    .data(null).build();

        }

        int durationMinutes = visitType.getDurationMinutes();
        LocalTime newEndTime = newStartTime.plusMinutes(durationMinutes);
       //end tiem doctorning ish vaqtidami
        if (newEndTime.isAfter(doctorSchedule.getEndTime())) {
            return ResponseMessage.builder()
                    .success(false)
                    .message("Appointment ends outside doctor's working hours")
                    .data(null).build();
        }


        List<Appointment> activeAppointment = appointmentRepository.findAllByDateAndDoctorIdAndStatus(date, doctorId, AppointmentStatus.APPROVED);

        boolean hasConflict = false;

        if (!activeAppointment.isEmpty()){

            for (Appointment appointment : activeAppointment){
                LocalTime activeStartTime = appointment.getStartTime();
                LocalTime activeEndTime = appointment.getEndTime();
                if (newStartTime.isBefore(activeEndTime) && newEndTime.isAfter(activeStartTime)){
                    hasConflict = true;
                    break;
                }
            }

            if (hasConflict){
                return ResponseMessage
                        .builder()
                        .success(false)
                        .message("Sorry, the doctor is busy at the time you selected...")
                        .data(null).build();
            }

        }

        Appointment appointment = new Appointment();

        appointment.setUser(currentUser);
        appointment.setDoctor(doctor.get());
        appointment.setDate(appointmentRequestDTO.getDate());
        appointment.setStartTime(appointmentRequestDTO.getStartTime());
        appointment.setEndTime(newEndTime);
        appointment.setVisitType(appointmentRequestDTO.getVisitType());
        appointment.setStatus(AppointmentStatus.PENDING);

        appointmentRepository.save(appointment);

        return ResponseMessage
                .builder()
                .success(true)
                .message("Your queue request has been successfully received. Please wait for doctor's approval...")
                .data(mapToAppointmentResponseDTO(appointment)).build();
    }


    @Override
    public ResponseMessage getAppointments() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<Appointment> myAppointment = appointmentRepository.findAllByUserId(user.getId());

        if (myAppointment.isEmpty()){
            return ResponseMessage.builder()
                    .success(false)
                    .message("You do not have any Appointments...")
                    .data(null).build();
        }
        List<AppointmentResponseDTO> responseAppointments = myAppointment.stream()
                .map(this::mapToAppointmentResponseDTO)
                .collect(Collectors.toList());

        return ResponseMessage
                .builder()
                .success(true)
                .message("Your appointments..")
                .data(responseAppointments).build();
    }


    @Override
    public ResponseMessage getAppointmentsPending() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<Appointment> appointmentsPending = appointmentRepository.findAllByDoctorIdAndStatus(user.getId(), AppointmentStatus.PENDING);
        if(appointmentsPending.isEmpty()){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Appointments not found...")
                    .data(null).build();
        }
        List<AppointmentResponseDTO> responseAppointments = appointmentsPending
                .stream()
                .map(this::mapToAppointmentResponseDTO)
                .collect(Collectors.toList());

        return ResponseMessage
                .builder()
                .success(true)
                .message("Your pending appointments...")
                .data(responseAppointments).build();
    }


    @Override
    public ResponseMessage approveAppointment(Long appointmentId) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Optional<Appointment> appointment = appointmentRepository.findById(appointmentId);
        if(appointment.isEmpty()){
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Appointment not found...")
                    .data(null).build();
        }

        Appointment appointmentPending = appointment.get();
        if (appointmentPending.getStatus()==AppointmentStatus.APPROVED) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("You have already confirmed this appointment..")
                    .data(null).build();
        }

        User doctor = appointmentPending.getDoctor();
        if (!doctor.getId().equals(user.getId())) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("You do not have permission to confirm this meeting...")
                    .data(null).build();
        }

        List<Appointment> activeAppointments = appointmentRepository.findAllByDateAndDoctorIdAndStatus(appointmentPending.getDate(), user.getId(), AppointmentStatus.APPROVED);

        boolean hasConflict = false;

        LocalTime startTimePending = appointmentPending.getStartTime();
        LocalTime endTimePending = appointmentPending.getEndTime();


        for (Appointment appointment1 : activeAppointments) {
            LocalTime startTime = appointment1.getStartTime();
            LocalTime endTime = appointment1.getEndTime();
            if (startTimePending.isBefore(endTime) && endTimePending.isAfter(startTime) ) {
                hasConflict = true;
                break;
            }
        }
        if (hasConflict) {
            return ResponseMessage
                    .builder()
                    .success(false)
                    .message("Sorry, you have an appointment at "+startTimePending)
                    .data(null).build();
        }
        appointmentPending.setStatus(AppointmentStatus.APPROVED);
        appointmentRepository.save(appointmentPending);

        return ResponseMessage
                .builder()
                .success(true)
                .message("The appointment was successfully confirmed")
                .data(mapToAppointmentResponseDTO(appointmentPending)).build();
    }


    @Override
    public ResponseMessage getAppointmentsApproved() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<Appointment> appointments = appointmentRepository.findAllByDoctorIdAndStatus(user.getId(), AppointmentStatus.APPROVED);
        if(appointments.isEmpty()){
            return  ResponseMessage
                    .builder()
                    .success(false)
                    .message("Approved appointments not found...")
                    .data(null).build();
        }
        List<AppointmentResponseDTO> responseAppointments = appointments
                .stream()
                .map(this::mapToAppointmentResponseDTO)
                .collect(Collectors.toList());

        return ResponseMessage
                .builder()
                .success(true)
                .message("Your approved appointments...")
                .data(responseAppointments).build();
    }
}
