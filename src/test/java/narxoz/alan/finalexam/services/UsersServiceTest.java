package narxoz.alan.finalexam.services;

import narxoz.alan.finalexam.mappers.Impl.UsersMapper;
import narxoz.alan.finalexam.models.dtos.UsersDto;
import narxoz.alan.finalexam.models.dtos.UsersResponseDto;
import narxoz.alan.finalexam.models.entities.Impl.Permissions;
import narxoz.alan.finalexam.models.entities.Impl.Users;
import narxoz.alan.finalexam.repositories.PermissionsRepository;
import narxoz.alan.finalexam.repositories.UsersRepository;
import narxoz.alan.finalexam.services.impl.UsersService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsersServiceTest {

    @Mock
    private UsersRepository usersRepository;

    @Mock
    private UsersMapper usersMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private PermissionsRepository permissionsRepository;

    @InjectMocks
    private UsersService usersService;

    private Users user;
    private UsersDto userDto;
    private Permissions userRole;

    @BeforeEach
    void setUp() {
        userRole = new Permissions();
        userRole.setId(1L);
        userRole.setName("ROLE_USER");

        user = new Users();
        user.setId(1L);
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setPassword("encodedPassword");
        user.setPermissions(Collections.singletonList(userRole));

        userDto = new UsersDto();
        userDto.setId(1L);
        userDto.setName("Test User");
        userDto.setEmail("test@example.com");
        userDto.setPassword("password");
    }

    @Test
    void create_ShouldReturnUserDto_WhenValidInput() {
        // Arrange
        when(usersMapper.toEntity(any(UsersDto.class))).thenReturn(user);
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(permissionsRepository.findByName("ROLE_USER")).thenReturn(Optional.of(userRole));
        when(usersRepository.save(any(Users.class))).thenReturn(user);
        when(usersMapper.toDto(any(Users.class))).thenReturn(userDto);

        // Act
        UsersDto result = usersService.create(userDto);

        // Assert
        assertNotNull(result);
        assertEquals(userDto.getId(), result.getId());
        assertEquals(userDto.getName(), result.getName());
        assertEquals(userDto.getEmail(), result.getEmail());
        verify(usersRepository, times(1)).save(any(Users.class));
    }

    @Test
    void read_ShouldReturnUserDto_WhenUserExists() {
        when(usersRepository.findById(1L)).thenReturn(Optional.of(user));
        when(usersMapper.toDto(any(Users.class))).thenReturn(userDto);

        UsersDto result = usersService.read(1L);

        assertNotNull(result);
        assertEquals(userDto.getId(), result.getId());
        verify(usersRepository, times(1)).findById(1L);
    }

    @Test
    void update_ShouldReturnUpdatedUserDto_WhenUserExists() {
        when(usersRepository.findById(1L)).thenReturn(Optional.of(user));
        when(passwordEncoder.encode(anyString())).thenReturn("newEncodedPassword");
        when(usersRepository.save(any(Users.class))).thenReturn(user);
        when(usersMapper.toDto(any(Users.class))).thenReturn(userDto);

        UsersResponseDto result = usersService.update(1L, userDto);

        assertNotNull(result);
        assertEquals(userDto.getEmail(), result.getEmail());
        verify(usersRepository, times(1)).save(any(Users.class));
    }

    @Test
    void delete_ShouldReturnTrue_WhenUserExists() {
        when(usersRepository.existsById(1L)).thenReturn(true);
        doNothing().when(usersRepository).deleteById(1L);

        boolean result = usersService.delete(1L);

        assertTrue(result);
        verify(usersRepository, times(1)).deleteById(1L);
    }
}
