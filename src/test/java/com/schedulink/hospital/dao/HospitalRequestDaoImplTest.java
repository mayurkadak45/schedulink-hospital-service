package com.schedulink.hospital.dao;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.schedulink.hospital.entity.HospitalRequest;
import com.schedulink.hospital.repository.HospitalRequestRepository;

@ExtendWith(MockitoExtension.class)
class HospitalRequestDaoImplTest {

    @Mock
    private HospitalRequestRepository hospitalRequestRepository;

    @InjectMocks
    private HospitalRequestDaoImpl dao;

    private HospitalRequest request;

    @BeforeEach
    void setup() {
        request = new HospitalRequest();
        request.setRequestId("REQ-1");
        request.setEmail("hospital@gmail.com");
        request.setName("City Hospital");
        request.setAddress("Nagpur");
        request.setPincode("440001");
        request.setStatus("PENDING");
    }

    @Test
    void testIsRequestExists() {
        when(hospitalRequestRepository.existsById("REQ-1")).thenReturn(true);
        boolean result = dao.isRequestExists("REQ-1");
        assertTrue(result);
        verify(hospitalRequestRepository).existsById("REQ-1");
    }

    @Test
    void testSaveHospitalRequest() {
        when(hospitalRequestRepository.save(request)).thenReturn(request);
        HospitalRequest result = dao.saveHospitalRequest(request);
        assertNotNull(result);
        assertEquals("REQ-1", result.getRequestId());
        verify(hospitalRequestRepository).save(request);
    }

    @Test
    void testGetRequestById() {
        when(hospitalRequestRepository.findById("REQ-1"))
                .thenReturn(Optional.of(request));
        Optional<HospitalRequest> result = dao.getRequestById("REQ-1");
        assertTrue(result.isPresent());
        assertEquals("REQ-1", result.get().getRequestId());
        verify(hospitalRequestRepository).findById("REQ-1");
    }

    @Test
    void testGetRequestByIdNotFound() {
        when(hospitalRequestRepository.findById("REQ-1"))
                .thenReturn(Optional.empty());
        Optional<HospitalRequest> result = dao.getRequestById("REQ-1");
        assertFalse(result.isPresent());
        verify(hospitalRequestRepository).findById("REQ-1");
    }

    @Test
    void testUpdateHospitalRequest() {
        when(hospitalRequestRepository.save(request)).thenReturn(request);
        HospitalRequest result = dao.updateHospitalRequest(request);
        assertNotNull(result);
        verify(hospitalRequestRepository).save(request);
    }

    @Test
    void testDeleteHospitalRequest() {
        doNothing().when(hospitalRequestRepository).deleteById("REQ-1");
        dao.deleteHospitalRequest("REQ-1");
        verify(hospitalRequestRepository).deleteById("REQ-1");
    }

    @Test
    void testGetAllRequests() {
        when(hospitalRequestRepository.findAll()).thenReturn(List.of(request));
        List<HospitalRequest> result = dao.getAllRequests();
        assertEquals(1, result.size());
        verify(hospitalRequestRepository).findAll();
    }
}