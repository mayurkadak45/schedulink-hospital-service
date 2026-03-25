//package com.schedulink.hospital.service;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.modelmapper.ModelMapper;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import com.schedulink.hospital.dao.RegistrationSessionDao;
//import com.schedulink.hospital.dto.HospitalInfoDto;
//import com.schedulink.hospital.dto.SessionDoctorDto;
//import com.schedulink.hospital.entity.HospitalRequest;
//import com.schedulink.hospital.entity.RegistrationSession;
//import com.schedulink.hospital.entity.RequestDoctor;
//import com.schedulink.hospital.entity.SessionDoctor;
//
//@ExtendWith(MockitoExtension.class)
//class RegistrationSessionServiceImplTest {
//
//    @Mock
//    private RegistrationSessionDao registrationSessionDao;
//
//    @Mock
//    private ModelMapper mapper;
//
//    @Mock
//    private HospitalRequestService hospitalRequestService;
//
//    @InjectMocks
//    private RegistrationSessionServiceImpl service;
//
//    private RegistrationSession session;
//
//    @BeforeEach
//    void setup() {
//        session = RegistrationSession.builder()
//                .sessionId("SESSION-1")
//                .email("test@gmail.com")
//                .otp("123456")
//                .expiryDeadline(LocalDateTime.now().plusMinutes(5))
//                .build();
//    }
//
//    @Test
//    void testCreateSession() {
//        String sessionId = service.createSession("test@gmail.com");
//        assertNotNull(sessionId);
//        verify(registrationSessionDao).saveSession(any());
//    }
//
//    @Test
//    void testVerifyOtpSuccess() {
//        when(registrationSessionDao.getSession("SESSION-1"))
//                .thenReturn(Optional.of(session));
//        boolean result = service.verifyOtp("SESSION-1", "123456");
//        assertTrue(result);
//    }
//
//    @Test
//    void testVerifyOtpWrongOtp() {
//        when(registrationSessionDao.getSession("SESSION-1"))
//                .thenReturn(Optional.of(session));
//        boolean result = service.verifyOtp("SESSION-1", "000000");
//        assertFalse(result);
//    }
//
//    @Test
//    void testVerifyOtpExpired() {
//        session.setExpiryDeadline(LocalDateTime.now().minusMinutes(1));
//        when(registrationSessionDao.getSession("SESSION-1"))
//                .thenReturn(Optional.of(session));
//        boolean result = service.verifyOtp("SESSION-1", "123456");
//        assertFalse(result);
//    }
//
//    @Test
//    void testVerifyOtpSessionNotFound() {
//        when(registrationSessionDao.getSession("SESSION-1"))
//                .thenReturn(Optional.empty());
//        boolean result = service.verifyOtp("SESSION-1", "123456");
//        assertFalse(result);
//    }
//
//    @Test
//    void testSaveInfoInSession() {
//        HospitalInfoDto dto = new HospitalInfoDto();
//        when(registrationSessionDao.getSession("SESSION-1"))
//                .thenReturn(Optional.of(session));
//        boolean result = service.saveInfoInSession("SESSION-1", dto);
//        assertTrue(result);
//        verify(mapper).map(dto, session);
//        verify(registrationSessionDao).updateSession(session);
//    }
//
//    @Test
//    void testSaveInfoInSessionNotFound() {
//        when(registrationSessionDao.getSession("SESSION-1"))
//                .thenReturn(Optional.empty());
//        boolean result = service.saveInfoInSession("SESSION-1", new HospitalInfoDto());
//        assertFalse(result);
//    }
//
//    @Test
//    void testSaveDoctorsInSession() {
//        SessionDoctorDto dto = new SessionDoctorDto();
//
//        when(registrationSessionDao.getSession("SESSION-1"))
//                .thenReturn(Optional.of(session));
//
//        when(mapper.map(any(SessionDoctorDto.class), eq(SessionDoctor.class)))
//                .thenReturn(new SessionDoctor());
//
//        when(mapper.map(any(SessionDoctor.class), eq(RequestDoctor.class)))
//                .thenReturn(new RequestDoctor());
//
//        when(mapper.map(any(), eq(HospitalRequest.class)))
//                .thenReturn(new HospitalRequest());
//
//        when(hospitalRequestService.saveRequest(any()))
//                .thenReturn("REQ-1");
//
//        service.saveDoctorsInSession("SESSION-1", List.of(dto));
//
//        verify(registrationSessionDao).saveSession(session);
//        verify(hospitalRequestService).saveRequest(any());
//    }
//}