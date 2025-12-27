package narxoz.alan.finalexam.mappers;

import narxoz.alan.finalexam.mappers.Impl.ProductsMapper;
import narxoz.alan.finalexam.models.dtos.ProductsDto;
import narxoz.alan.finalexam.models.entities.Impl.Products;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.context.ActiveProfiles;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
class ProductsMapperTest {

    private ProductsMapper mapper;
    private Products entity;
    private ProductsDto dto;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(ProductsMapper.class);

        entity = new Products();
        entity.setId(1L);
        entity.setName("Test Product");
        entity.setDescription("Test Description");

        dto = new ProductsDto();
        dto.setId(1L);
        dto.setName("Test Product");
        dto.setDescription("Test Description");
    }

    @Test
    void toEntity_ShouldMapDtoToEntity() {
        Products result = mapper.toEntity(dto);

        assertNotNull(result);
        assertEquals(dto.getId(), result.getId());
        assertEquals(dto.getName(), result.getName());
        assertEquals(dto.getDescription(), result.getDescription());
    }

    @Test
    void toDto_ShouldMapEntityToDto() {
        ProductsDto result = mapper.toDto(entity);

        assertNotNull(result);
        assertEquals(entity.getId(), result.getId());
        assertEquals(entity.getName(), result.getName());
        assertEquals(entity.getDescription(), result.getDescription());
    }

    @Test
    void toDtoList_ShouldMapEntityListToDtoList() {
        List<ProductsDto> result = mapper.toDto(Collections.singletonList(entity));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(entity.getId(), result.get(0).getId());
    }

    @Test
    void toEntityList_ShouldMapDtoListToEntityList() {
        List<Products> result = mapper.toEntity(Collections.singletonList(dto));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto.getId(), result.get(0).getId());
    }
}
