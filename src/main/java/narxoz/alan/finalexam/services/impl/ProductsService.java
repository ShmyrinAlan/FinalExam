package narxoz.alan.finalexam.services.impl;

import lombok.RequiredArgsConstructor;
import narxoz.alan.finalexam.mappers.Impl.ProductsMapper;
import narxoz.alan.finalexam.models.dtos.ProductsDto;
import narxoz.alan.finalexam.repositories.ProductsRepository;
import narxoz.alan.finalexam.services.BaseServiceInterface;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProductsService implements BaseServiceInterface<ProductsDto, Long> {
    private final ProductsRepository repo;
    private final ProductsMapper mapper;

    @Override
    public ProductsDto create(ProductsDto productsDto) {
        if(Objects.isNull(productsDto)) return null;
        productsDto.setId(null);
        return mapper.toDto(repo.save(mapper.toEntity(productsDto)));
    }

    @Override
    public List<ProductsDto> create(List<ProductsDto> dto) {
        for (ProductsDto item : dto){
            create(item);
        }
        return dto.stream().filter(Objects::nonNull).toList();
    }

    @Override
    public ProductsDto read(Long aLong) {
        return mapper.toDto(repo.findById(aLong).orElse(null));
    }

    @Override
    public List<ProductsDto> read(int page, int number) {
        Long[] ids = new Long[number];
        for (long i = 1L + (number*(page-1L)), j = 0; j<number; i++, j++) {
            ids[(int)j] = i;
        }
        return mapper.toDto(repo.findAllById(List.of(ids)));
    }

    @Override
    public List<ProductsDto> read(Iterable<Long> longs) {
        return mapper.toDto(repo.findAllById(longs));
    }

    @Override
    public ProductsDto update(Long aLong, ProductsDto productsDto) {
        productsDto.setId(aLong);
        return mapper.toDto(repo.save(mapper.toEntity(productsDto)));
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
