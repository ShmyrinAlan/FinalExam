package narxoz.alan.finalexam.services.impl;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.mappers.Impl.PermissionsMapper;
import narxoz.alan.finalexam.models.dtos.PermissionsDto;
import narxoz.alan.finalexam.repositories.PermissionsRepository;
import narxoz.alan.finalexam.services.BaseServiceInterface;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PermissionsService implements BaseServiceInterface<PermissionsDto, Long> {
    private final PermissionsRepository repo;
    private final PermissionsMapper mapper;

    @Override
    public PermissionsDto create(PermissionsDto permissionsDto) {
        if(Objects.isNull(permissionsDto)) return null;
        permissionsDto.setId(null);
        return mapper.toDto(repo.save(mapper.toEntity(permissionsDto)));
    }

    @Override
    public List<PermissionsDto> create(List<PermissionsDto> dto) {
        for (PermissionsDto item : dto){
            create(item);
        }
        return dto.stream().filter(Objects::nonNull).toList();
    }

    @Override
    public PermissionsDto read(Long aLong) {
        return mapper.toDto(repo.findById(aLong).orElse(null));
    }

    @Override
    public List<PermissionsDto> read(int page, int number) {
        Long[] ids = new Long[number];
        for (long i = 1L + (number*(page-1L)), j = 0; j<number; i++, j++) {
            ids[(int)j] = i;
        }
        return mapper.toDto(repo.findAllById(List.of(ids)));
    }

    @Override
    public List<PermissionsDto> read(Iterable<Long> longs) {
        return mapper.toDto(repo.findAllById(longs));
    }

    @Override
    public PermissionsDto update(Long aLong, PermissionsDto permissionsDto) {
        permissionsDto.setId(aLong);
        return mapper.toDto(repo.save(mapper.toEntity(permissionsDto)));
    }

    @Override
    public boolean delete(Long aLong) {
        if(Objects.isNull(repo.findById(aLong).orElse(null))) return false;
        repo.deleteById(aLong);
        return true;
    }

    @Override
    public Map<String, Boolean> delete(Iterable<Long> longs) {
        Map<String,Boolean> response = new HashMap<>();
        repo.findAllById(longs).forEach(item -> response.put(("Object " + item.getId()), delete(item.getId())));
        return response;
    }
}
