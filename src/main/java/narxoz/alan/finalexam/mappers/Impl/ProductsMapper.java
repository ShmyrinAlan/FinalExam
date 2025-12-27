package narxoz.alan.finalexam.mappers.Impl;

import narxoz.alan.finalexam.mappers.BaseMapper;
import narxoz.alan.finalexam.models.dtos.ProductsDto;
import narxoz.alan.finalexam.models.entities.Impl.Products;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductsMapper extends BaseMapper<Products, ProductsDto> {
}
