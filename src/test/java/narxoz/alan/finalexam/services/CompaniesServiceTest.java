package narxoz.alan.finalexam.services;

import narxoz.alan.finalexam.config.TestConfig;
import narxoz.alan.finalexam.mappers.Impl.CompaniesMapper;
import narxoz.alan.finalexam.models.dtos.CompaniesDto;
import narxoz.alan.finalexam.models.entities.Impl.Companies;
import narxoz.alan.finalexam.repositories.CompaniesRepository;
import narxoz.alan.finalexam.services.impl.CompaniesService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;


@SpringBootTest
@ActiveProfiles("test")
class CompaniesServiceTest {

    @Autowired
    private CompaniesRepository companiesRepository;

    @Autowired
    private CompaniesMapper companiesMapper;

    @Autowired
    private CompaniesService companiesService;

    private Companies entity;
    private CompaniesDto dto;

    @BeforeEach
    void setUp() {
        entity = new Companies();
        entity.setId(1L);
        entity.setName("Test Company");

        dto = new CompaniesDto();
        dto.setId(1L);
        dto.setName("Test Company");
    }

    @Test
    void create_ShouldReturnDto_WhenInputValid() {
        when(companiesMapper.toEntity(any(CompaniesDto.class))).thenReturn(entity);
        when(companiesRepository.save(any(Companies.class))).thenReturn(entity);
        when(companiesMapper.toDto(any(Companies.class))).thenReturn(dto);

        CompaniesDto result = companiesService.create(dto);

        assertNotNull(result);
        assertEquals(dto.getName(), result.getName());
        verify(companiesRepository).save(any(Companies.class));
    }

    @Test
    void createList_ShouldFilterNulls() {
        CompaniesDto nullDto = null;
        when(companiesMapper.toEntity(any(CompaniesDto.class))).thenReturn(entity);
        when(companiesRepository.save(any(Companies.class))).thenReturn(entity);
        when(companiesMapper.toDto(any(Companies.class))).thenReturn(dto);

        List<CompaniesDto> result = companiesService.create(List.of(dto, nullDto));

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(companiesRepository, times(1)).save(any(Companies.class));
    }

    @Test
    void readById_ShouldReturnDto_WhenEntityExists() {
        when(companiesRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(companiesMapper.toDto(entity)).thenReturn(dto);

        CompaniesDto result = companiesService.read(1L);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
    }

    @Test
    void readPage_ShouldRequestExpectedIds() {
        when(companiesRepository.findAll(any(Pageable.class))).thenReturn(new PageImpl<>(Collections.singletonList(entity)));
        when(companiesMapper.toDto(any(Companies.class))).thenReturn(dto);

        List<CompaniesDto> result = companiesService.read(0, 10);

        assertEquals(1, result.size());
        verify(companiesRepository).findAll(any(Pageable.class));
    }

    @Test
    void update_ShouldPersistChanges() {
        when(companiesMapper.toEntity(any(CompaniesDto.class))).thenReturn(entity);
        when(companiesRepository.save(any(Companies.class))).thenReturn(entity);
        when(companiesMapper.toDto(entity)).thenReturn(dto);

        CompaniesDto updateRequest = new CompaniesDto();
        updateRequest.setName("Updated");

        CompaniesDto result = companiesService.update(1L, updateRequest);

        assertNotNull(result);
        ArgumentCaptor<CompaniesDto> captor = ArgumentCaptor.forClass(CompaniesDto.class);
        verify(companiesMapper).toEntity(captor.capture());
        assertEquals(1L, captor.getValue().getId());
    }

    @Test
    void delete_ShouldReturnTrue_WhenEntityExists() {
        when(companiesRepository.findById(1L)).thenReturn(Optional.of(entity));
        doNothing().when(companiesRepository).deleteById(1L);

        boolean result = companiesService.delete(1L);

        assertTrue(result);
        verify(companiesRepository).deleteById(1L);
    }

    @Test
    void delete_ShouldReturnFalse_WhenEntityMissing() {
        when(companiesRepository.findById(1L)).thenReturn(Optional.empty());

        boolean result = companiesService.delete(1L);

        assertFalse(result);
        verify(companiesRepository, never()).deleteById(anyLong());
    }

    @Test
    @SuppressWarnings("unchecked")
    void deleteMultiple_ShouldReturnStatusMap() {
        when(companiesRepository.findAllById(any(Iterable.class))).thenReturn(List.of(entity));
        when(companiesRepository.findById(1L)).thenReturn(Optional.of(entity));

        Map<String, Boolean> result = companiesService.delete(List.of(1L));

        assertNotNull(result);
        Boolean deletionStatus = result.get("Object 1");
        assertNotNull(deletionStatus);
        assertTrue(deletionStatus);
    }
}
