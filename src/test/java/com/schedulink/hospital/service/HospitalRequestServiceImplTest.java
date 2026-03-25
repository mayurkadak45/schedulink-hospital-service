//package com.schedulink.hospital.service;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.eq;
//import static org.mockito.Mockito.times;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.modelmapper.ModelMapper;
//
//import com.schedulink.hospital.dao.HospitalRequestDao;
//import com.schedulink.hospital.dto.HospitalRequestResponseDto;
//import com.schedulink.hospital.dto.RequestDoctorResponseDto;
//import com.schedulink.hospital.entity.HospitalRequest;
//import com.schedulink.hospital.entity.RequestDoctor;
//
//@ExtendWith(MockitoExtension.class)
//class HospitalRequestServiceImplTest {
//
//    @Mock
//    private HospitalRequestDao hospitalRequestDao;
//
//    @Mock
//    private ModelMapper mapper;
//
//    @InjectMocks
//    private HospitalRequestServiceImpl service;
//
//    private HospitalRequest request;
//
//    @BeforeEach
//    void setup() {
//        request = new HospitalRequest();
//        request.setRequestId("REQ-1");
//        request.setEmail("hospital@gmail.com");
//        request.setName("City Hospital");
//        request.setAddress("Nagpur");
//        request.setPincode("440001");
//        request.setStatus("PENDING");
//
//        RequestDoctor doctor = new RequestDoctor();
//        doctor.setName("Dr. Sharma");
//        doctor.setQualifications(List.of("MBBS"));
//
//        request.setDoctors(List.of(doctor));
//    }
//
//    
//    @Test
//    void testIsRequestIdExists() {
//
//        when(hospitalRequestDao.isRequestExists("REQ-1")).thenReturn(true);
//
//        boolean result = service.isRequestIdExists("REQ-1");
//
//        assertTrue(result);
//        verify(hospitalRequestDao, times(1)).isRequestExists("REQ-1");
//    }
//
//    
//    @Test
//    void testSaveRequest() {
//
//        when(hospitalRequestDao.saveHospitalRequest(any(HospitalRequest.class)))
//                .thenReturn(request);
//
//        String result = service.saveRequest(request);
//
//        assertEquals("REQ-1", result);
//        verify(hospitalRequestDao, times(1)).saveHospitalRequest(request);
//    }
//
//    
//    @Test
//    void testGetRequestStatus() {
//
//        when(hospitalRequestDao.getRequestById("REQ-1"))
//                .thenReturn(Optional.of(request));
//
//        String status = service.getRequestStatus("REQ-1");
//
//        assertEquals("PENDING", status);
//        verify(hospitalRequestDao, times(1)).getRequestById("REQ-1");
//    }
//
//    
//    @Test
//    void testGetHospitalRequestById() {
//
//        when(hospitalRequestDao.getRequestById("REQ-1"))
//                .thenReturn(Optional.of(request));
//
//        when(mapper.map(any(HospitalRequest.class), eq(HospitalRequestResponseDto.class)))
//                .thenReturn(new HospitalRequestResponseDto());
//
//        when(mapper.map(any(RequestDoctor.class), eq(RequestDoctorResponseDto.class)))
//                .thenReturn(new RequestDoctorResponseDto());
//
//        HospitalRequestResponseDto response = service.getHospitalRequestById("REQ-1");
//
//        assertNotNull(response);
//        verify(hospitalRequestDao, times(1)).getRequestById("REQ-1");
//    }
//
//    
//    @Test
//    void testGetAllPendingRequests() {
//
//        when(hospitalRequestDao.getAllRequests())
//                .thenReturn(List.of(request));
//
//        when(mapper.map(any(HospitalRequest.class), eq(HospitalRequestResponseDto.class)))
//                .thenReturn(new HospitalRequestResponseDto());
//
//        when(mapper.map(any(RequestDoctor.class), eq(RequestDoctorResponseDto.class)))
//                .thenReturn(new RequestDoctorResponseDto());
//
//        List<HospitalRequestResponseDto> result = service.getAllPendingRequests();
//
//        assertEquals(1, result.size());
//        verify(hospitalRequestDao, times(1)).getAllRequests();
//    }
//}