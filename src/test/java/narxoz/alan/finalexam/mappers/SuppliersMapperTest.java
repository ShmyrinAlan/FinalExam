package narxoz.alan.finalexam.mappers;

import narxoz.alan.finalexam.mappers.Impl.SuppliersMapper;
import narxoz.alan.finalexam.models.dtos.SuppliersDto;
import narxoz.alan.finalexam.models.entities.Impl.Suppliers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.context.ActiveProfiles;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
class SuppliersMapperTest {

    private SuppliersMapper mapper;
    private Suppliers entity;
    private SuppliersDto dto;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(SuppliersMapper.class);

        entity = new Suppliers();
        entity.setId(1L);
        entity.setName("Test Supplier");

        dto = new SuppliersDto();
        dto.setId(1L);
        dto.setName("Test Supplier");
    }

    @Test
    void toEntity_ShouldMapDtoToEntity() {
        Suppliers result = mapper.toEntity(dto);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        assertEquals(dto.getName(), result.getName());
    }

    @Test
    void toDto_ShouldMapEntityToDto() {
        SuppliersDto result = mapper.toDto(entity);

        assertNotNull(result);
        assertEquals(entity.getId(), result.getId());
        assertEquals(entity.getName(), result.getName());
    }

    @Test
    void toDtoList_ShouldMapEntityListToDtoList() {
        List<SuppliersDto> result = mapper.toDto(Collections.singletonList(entity));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(entity.getId(), result.get(0).getId());
    }

    @Test
    void toEntityList_ShouldMapDtoListToEntityList() {
        List<Suppliers> result = mapper.toEntity(Collections.singletonList(dto));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto.getName(), result.get(0).getName());
    }
}
