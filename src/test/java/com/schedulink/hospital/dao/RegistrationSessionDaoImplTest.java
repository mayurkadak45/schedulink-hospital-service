package com.schedulink.hospital.dao;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.schedulink.hospital.entity.RegistrationSession;
import com.schedulink.hospital.repository.RegistrationSessionRepository;

@ExtendWith(MockitoExtension.class)
class RegistrationSessionDaoImplTest {

    @Mock
    private RegistrationSessionRepository registrationSessionRepository;

    @InjectMocks
    private RegistrationSessionDaoImpl dao;

    private RegistrationSession session;

    @BeforeEach
    void setup() {
        session = RegistrationSession.builder()
                .sessionId("SESSION-1")
                .email("test@gmail.com")
                .otp("123456")
                .build();
    }

    @Test
    void testCheckSessionExists() {
        when(registrationSessionRepository.existsById("SESSION-1")).thenReturn(true);
        boolean result = dao.checkSessionExists("SESSION-1");
        assertTrue(result);
        verify(registrationSessionRepository).existsById("SESSION-1");
    }

    @Test
    void testSaveSession() {
        when(registrationSessionRepository.save(session)).thenReturn(session);
        RegistrationSession result = dao.saveSession(session);
        assertNotNull(result);
        assertEquals("SESSION-1", result.getSessionId());
        verify(registrationSessionRepository).save(session);
    }

    @Test
    void testGetSession() {
        when(registrationSessionRepository.findById("SESSION-1"))
                .thenReturn(Optional.of(session));
        Optional<RegistrationSession> result = dao.getSession("SESSION-1");
        assertTrue(result.isPresent());
        assertEquals("SESSION-1", result.get().getSessionId());
        verify(registrationSessionRepository).findById("SESSION-1");
    }

    @Test
    void testGetSessionNotFound() {
        when(registrationSessionRepository.findById("SESSION-1"))
                .thenReturn(Optional.empty());
        Optional<RegistrationSession> result = dao.getSession("SESSION-1");
        assertFalse(result.isPresent());
        verify(registrationSessionRepository).findById("SESSION-1");
    }

    @Test
    void testUpdateSession() {
        when(registrationSessionRepository.save(session)).thenReturn(session);
        RegistrationSession result = dao.updateSession(session);
        assertNotNull(result);
        verify(registrationSessionRepository).save(session);
    }

    @Test
    void testDeleteSession() {
        doNothing().when(registrationSessionRepository).deleteById("SESSION-1");
        dao.deleteSession("SESSION-1");
        verify(registrationSessionRepository).deleteById("SESSION-1");
    }
}