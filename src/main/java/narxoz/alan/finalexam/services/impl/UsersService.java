package narxoz.alan.finalexam.services.impl;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.mappers.Impl.UsersMapper;
import narxoz.alan.finalexam.models.dtos.UsersDto;
import narxoz.alan.finalexam.models.dtos.UsersRequestDto;
import narxoz.alan.finalexam.models.dtos.UsersResponseDto;
import narxoz.alan.finalexam.models.entities.Impl.Permissions;
import narxoz.alan.finalexam.repositories.UsersRepository;
import narxoz.alan.finalexam.repositories.PermissionsRepository;
import narxoz.alan.finalexam.services.UsersServiceInterface;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UsersService implements UsersServiceInterface {
    private final UsersRepository repo;
    private final UsersMapper mapper;
    private final PasswordEncoder coder;
    private final PermissionsRepository permissionsRepository;


    @Override
    public UsersDto create(UsersDto dto) {
        if(Objects.isNull(dto)) return null;
        dto.setId(null);
        return mapper.toDto(repo.save(mapper.toEntity(dto)));
    }

    @Override
    public List<UsersDto> create(List<UsersDto> dto) {
        for (UsersDto item : dto){
            create(item);
        }
        return dto.stream().filter(Objects::nonNull).toList();
    }

    @Override
    public UsersDto create(UsersRequestDto dto) {
        if(Objects.isNull(dto)) return null;
        var entity = mapper.toEntity(dto);
        entity.setPassword(coder.encode(entity.getPassword()));
        Permissions roleUser = permissionsRepository.findByName("ROLE_USER").orElse(null);
        if (entity.getPermissions() == null) {
            entity.setPermissions(new ArrayList<>());
        }
        if (roleUser != null && entity.getPermissions().stream().noneMatch(p -> "ROLE_USER".equals(p.getName()))) {
            entity.getPermissions().add(roleUser);
        }
        return mapper.toDto(repo.saveAndFlush(entity));
    }

    @Override
    public UsersDto read(Long id) {
        return mapper.toDto(repo.findById(id).orElse(null));
    }

    @Override
    public List<UsersDto> read(int page, int number) {
        Long[] ids = new Long[number];
        for (long i = 1L + (number*(page-1L)), j = 0; j<number; i++, j++) {
            ids[(int)j] = i;
        }
        return mapper.toDto(repo.findAllById(List.of(ids)));
    }

    @Override
    public List<UsersDto> read(Iterable<Long> ids) {
        return mapper.toDto(repo.findAllById(ids));
    }

    @Override
    public UsersResponseDto read(String email) {
        return mapper.toResponse(repo.findByEmail(email).orElse(null));
    }

    @Override
    public UsersResponseDto update(Long id, UsersDto dto) {
        dto.setId(id);
        dto.setPassword(coder.encode(dto.getPassword()));
        return mapper.toResponse(repo.save(mapper.toEntity(dto)));
    }

    @Override
    public boolean delete(Long id) {
        if(Objects.isNull(repo.findById(id).orElse(null))) return false;
        repo.deleteById(id);
        return true;
    }

    @Override
    public Map<String, Boolean> delete(Iterable<Long> ids) {
        Map<String,Boolean> response = new HashMap<>();
        repo.findAllById(ids).forEach(item -> response.put(("Object " + item.getId()), delete(item.getId())));
        return response;
    }
}
