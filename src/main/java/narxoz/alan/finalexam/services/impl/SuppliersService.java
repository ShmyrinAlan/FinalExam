package narxoz.alan.finalexam.services.impl;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.mappers.Impl.SuppliersMapper;
import narxoz.alan.finalexam.models.dtos.CompaniesDto;
import narxoz.alan.finalexam.models.dtos.SuppliersDto;
import narxoz.alan.finalexam.repositories.SuppliersRepository;
import narxoz.alan.finalexam.services.BaseServiceInterface;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class SuppliersService implements BaseServiceInterface<SuppliersDto, Long> {
    private final SuppliersRepository repo;
    private final SuppliersMapper mapper;

    @Override
    public SuppliersDto create(SuppliersDto suppliersDto) {
        if(Objects.isNull(suppliersDto)) return null;
        suppliersDto.setId(null);
        return mapper.toDto(repo.save(mapper.toEntity(suppliersDto)));
    }

    @Override
    public List<SuppliersDto> create(List<SuppliersDto> dto) {
        for (SuppliersDto item : dto){
            create(item);
        }
        return dto.stream().filter(Objects::nonNull).toList();
    }

    @Override
    public SuppliersDto read(Long aLong) {
        return mapper.toDto(repo.findById(aLong).orElse(null));
    }

    @Override
    public List<SuppliersDto> read(int page, int number) {
        Long[] ids = new Long[number];
        for (long i = 1L + (number*(page-1L)), j = 0; j<number; i++, j++) {
            ids[(int)j] = i;
        }
        return mapper.toDto(repo.findAllById(List.of(ids)));
    }

    @Override
    public List<SuppliersDto> read(Iterable<Long> longs) {
        return mapper.toDto(repo.findAllById(longs));
    }

    @Override
    public SuppliersDto update(Long aLong, SuppliersDto suppliersDto) {
        suppliersDto.setId(aLong);
        return mapper.toDto(repo.save(mapper.toEntity(suppliersDto)));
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