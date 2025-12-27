package narxoz.alan.finalexam.mappers;

import narxoz.alan.finalexam.mappers.Impl.CompaniesMapper;
import narxoz.alan.finalexam.models.dtos.CompaniesDto;
import narxoz.alan.finalexam.models.entities.Impl.Companies;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.context.ActiveProfiles;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
class CompaniesMapperTest {

    private CompaniesMapper mapper;
    private Companies entity;
    private CompaniesDto dto;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(CompaniesMapper.class);

        entity = new Companies();
        entity.setId(1L);
        entity.setName("Test Company");

        dto = new CompaniesDto();
        dto.setId(1L);
        dto.setName("Test Company");
    }

    @Test
    void toEntity_ShouldMapDtoToEntity() {
        Companies result = mapper.toEntity(dto);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        assertEquals(dto.getName(), result.getName());
    }

    @Test
    void toDto_ShouldMapEntityToDto() {
        CompaniesDto result = mapper.toDto(entity);

        assertNotNull(result);
        assertEquals(entity.getId(), result.getId());
        assertEquals(entity.getName(), result.getName());
    }

    @Test
    void toDtoList_ShouldMapEntityListToDtoList() {
        List<CompaniesDto> result = mapper.toDto(Collections.singletonList(entity));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(entity.getId(), result.get(0).getId());
    }

    @Test
    void toEntityList_ShouldMapDtoListToEntityList() {
        List<Companies> result = mapper.toEntity(Collections.singletonList(dto));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto.getId(), result.get(0).getId());
    }
}
