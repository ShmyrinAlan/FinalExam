package narxoz.alan.finalexam.mappers;

import narxoz.alan.finalexam.mappers.Impl.PermissionsMapper;
import narxoz.alan.finalexam.models.dtos.PermissionsDto;
import narxoz.alan.finalexam.models.entities.Impl.Permissions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.context.ActiveProfiles;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
class PermissionsMapperTest {

    private PermissionsMapper mapper;
    private Permissions entity;
    private PermissionsDto dto;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(PermissionsMapper.class);

        entity = new Permissions();
        entity.setId(1L);
        entity.setName("ROLE_ADMIN");

        dto = new PermissionsDto();
        dto.setId(1L);
        dto.setName("ROLE_ADMIN");
    }

    @Test
    void toEntity_ShouldMapDtoToEntity() {
        Permissions result = mapper.toEntity(dto);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        assertEquals(dto.getName(), result.getName());
    }

    @Test
    void toDto_ShouldMapEntityToDto() {
        PermissionsDto result = mapper.toDto(entity);

        assertNotNull(result);
        assertEquals(entity.getId(), result.getId());
        assertEquals(entity.getName(), result.getName());
    }

    @Test
    void toDtoList_ShouldMapEntityListToDtoList() {
        List<PermissionsDto> result = mapper.toDto(Collections.singletonList(entity));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(entity.getId(), result.get(0).getId());
    }

    @Test
    void toEntityList_ShouldMapDtoListToEntityList() {
        List<Permissions> result = mapper.toEntity(Collections.singletonList(dto));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto.getId(), result.get(0).getId());
    }
}
