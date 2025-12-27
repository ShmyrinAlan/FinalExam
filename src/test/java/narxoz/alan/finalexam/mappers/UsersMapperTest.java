package narxoz.alan.finalexam.mappers;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.mappers.Impl.PermissionsMapper;
import narxoz.alan.finalexam.mappers.Impl.UsersMapper;
import narxoz.alan.finalexam.models.dtos.UsersDto;
import narxoz.alan.finalexam.models.dtos.UsersRequestDto;
import narxoz.alan.finalexam.models.entities.Impl.Users;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class UsersMapperTest {
    @Autowired
    private UsersMapper usersMapper;
    @Autowired
    private PermissionsMapper permissionsMapper;


    @Test
    void testToEntity_WithUsersDto() {
        UsersDto dto = new UsersDto();
        dto.setId(1L);
        dto.setName("Test User");
        dto.setEmail("test@example.com");
        dto.setPassword("password");

        Users entity = usersMapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(dto.getId(), entity.getId());
        assertEquals(dto.getName(), entity.getName());
        assertEquals(dto.getEmail(), entity.getEmail());
        assertEquals(dto.getPassword(), entity.getPassword());
    }

    @Test
    void testToDto_WithUsersEntity() {
        // Given
        Users entity = new Users();
        entity.setId(1L);
        entity.setName("Test User");
        entity.setEmail("test@example.com");
        entity.setPassword("password");

        // When
        UsersDto dto = usersMapper.toDto(entity);

        // Then
        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getName(), dto.getName());
        assertEquals(entity.getEmail(), dto.getEmail());
        assertEquals(entity.getPassword(), dto.getPassword());
    }

    @Test
    void testToEntity_WithUsersRequestDto() {
        UsersRequestDto requestDto = new UsersRequestDto();
        requestDto.setEmail("test@example.com");
        requestDto.setPassword("password");

        Users entity = ((UsersMapper) usersMapper).toEntity(requestDto);
        assertNotNull(entity);
        assertEquals(requestDto.getEmail(), entity.getEmail());
        assertEquals(requestDto.getPassword(), entity.getPassword());
    }
}
