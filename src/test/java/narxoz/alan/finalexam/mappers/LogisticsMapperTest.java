package narxoz.alan.finalexam.mappers;

import narxoz.alan.finalexam.mappers.Impl.LogisticsMapper;
import narxoz.alan.finalexam.models.dtos.LogisticsDto;
import narxoz.alan.finalexam.models.entities.Impl.Logistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.context.ActiveProfiles;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
class LogisticsMapperTest {

    private LogisticsMapper logisticsMapper;
    private Logistics logistics;
    private LogisticsDto logisticsDto;

    @BeforeEach
    void setUp() {
        logisticsMapper = Mappers.getMapper(LogisticsMapper.class);
        
        logistics = new Logistics();
        logistics.setId(1L);
        logistics.setName("Test Logistics");
        
        logisticsDto = new LogisticsDto();
        logisticsDto.setId(1L);
        logisticsDto.setName("Test Logistics");
    }

    @Test
    void toEntity_ShouldMapDtoToEntity() {
        Logistics result = logisticsMapper.toEntity(logisticsDto);

        assertNotNull(result);
        assertEquals(logisticsDto.getId(), result.getId());
        assertEquals(logisticsDto.getName(), result.getName());
    }

    @Test
    void toDto_ShouldMapEntityToDto() {
        LogisticsDto result = logisticsMapper.toDto(logistics);

        assertNotNull(result);
        assertEquals(logistics.getId(), result.getId());
        assertEquals(logistics.getName(), result.getName());
    }

    @Test
    void toDtoList_ShouldMapEntityListToDtoList() {
        List<Logistics> logisticsList = Collections.singletonList(logistics);
        List<LogisticsDto> result = logisticsMapper.toDto(logisticsList);

        // Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals(logistics.getId(), result.get(0).getId());
    }

    @Test
    void toEntityList_ShouldMapDtoListToEntityList() {
        List<LogisticsDto> dtoList = Collections.singletonList(logisticsDto);
        List<Logistics> result = logisticsMapper.toEntity(dtoList);

        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals(logisticsDto.getName(), result.get(0).getName());
    }
}
