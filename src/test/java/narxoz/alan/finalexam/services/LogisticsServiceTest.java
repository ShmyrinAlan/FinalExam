package narxoz.alan.finalexam.services;

import jakarta.persistence.EntityNotFoundException;
import narxoz.alan.finalexam.config.TestConfig;
import narxoz.alan.finalexam.mappers.Impl.LogisticsMapper;
import narxoz.alan.finalexam.models.dtos.LogisticsDto;
import narxoz.alan.finalexam.models.entities.Impl.Logistics;
import narxoz.alan.finalexam.repositories.LogisticsRepository;
import narxoz.alan.finalexam.services.impl.LogisticsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@Import(TestConfig.class)
@ActiveProfiles("test")
class LogisticsServiceTest {

    @Mock
    private LogisticsRepository logisticsRepository;

    @Mock
    private LogisticsMapper logisticsMapper;

    @InjectMocks
    private LogisticsService logisticsService;

    private Logistics logistics;
    private LogisticsDto logisticsDto;

    @BeforeEach
    void setUp() {
        logistics = new Logistics();
        logistics.setId(1L);
        logistics.setName("Test Logistics");

        logisticsDto = new LogisticsDto();
        logisticsDto.setId(1L);
        logisticsDto.setName("Test Logistics");
    }

    @Test
    void create_ShouldReturnLogisticsDto_WhenValidInput() {
        // Arrange
        when(logisticsMapper.toEntity(any(LogisticsDto.class))).thenReturn(logistics);
        when(logisticsRepository.save(any(Logistics.class))).thenReturn(logistics);
        when(logisticsMapper.toDto(any(Logistics.class))).thenReturn(logisticsDto);

        // Act
        LogisticsDto result = logisticsService.create(logisticsDto);

        // Assert
        assertNotNull(result);
        assertEquals(logisticsDto.getId(), result.getId());
        verify(logisticsRepository, times(1)).save(any(Logistics.class));
    }

    @Test
    void read_ShouldReturnLogisticsDto_WhenLogisticsExists() {
        // Arrange
        when(logisticsRepository.findById(1L)).thenReturn(Optional.of(logistics));
        when(logisticsMapper.toDto(any(Logistics.class))).thenReturn(logisticsDto);

        // Act
        LogisticsDto result = logisticsService.read(1L);

        // Assert
        assertNotNull(result);
        assertEquals(logisticsDto.getId(), result.getId());
        verify(logisticsRepository, times(1)).findById(1L);
    }

    @Test
    void read_ShouldThrowException_WhenLogisticsNotFound() {
        // Arrange
        when(logisticsRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> logisticsService.read(1L));
        verify(logisticsRepository, times(1)).findById(1L);
    }

    @Test
    void readPage_ShouldReturnPageOfLogistics() {
        // Given
        int page = 0;
        int size = 10;
        Pageable pageable = PageRequest.of(page, size);
        when(logisticsRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(logistics)));
        when(logisticsMapper.toDto(any(Logistics.class))).thenReturn(logisticsDto);

        // When
        List<LogisticsDto> result = logisticsService.read(page, size);

        // Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        verify(logisticsRepository).findAll(any(Pageable.class));
    }

    @Test
    void update_ShouldReturnUpdatedLogisticsDto_WhenLogisticsExists() {
        // Arrange
        when(logisticsRepository.findById(1L)).thenReturn(Optional.of(logistics));
        when(logisticsRepository.save(any(Logistics.class))).thenReturn(logistics);
        when(logisticsMapper.toDto(any(Logistics.class))).thenReturn(logisticsDto);

        // Act
        LogisticsDto result = logisticsService.update(1L, logisticsDto);

        // Assert
        assertNotNull(result);
        assertEquals(logisticsDto.getId(), result.getId());
        verify(logisticsRepository, times(1)).save(any(Logistics.class));
    }

    @Test
    void delete_ShouldReturnTrue_WhenLogisticsExists() {
        // Arrange
        when(logisticsRepository.existsById(1L)).thenReturn(true);
        doNothing().when(logisticsRepository).deleteById(1L);

        // Act
        boolean result = logisticsService.delete(1L);

        // Assert
        assertTrue(result);
        verify(logisticsRepository, times(1)).deleteById(1L);
    }

    @Test
    void delete_ShouldReturnFalse_WhenLogisticsDoesNotExist() {
        // Arrange
        when(logisticsRepository.existsById(1L)).thenReturn(false);

        // Act
        boolean result = logisticsService.delete(1L);

        // Assert
        assertFalse(result);
        verify(logisticsRepository, never()).deleteById(anyLong());
    }
}
