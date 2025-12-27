package narxoz.alan.finalexam.mappers.Impl;

import narxoz.alan.finalexam.mappers.BaseMapper;
import narxoz.alan.finalexam.models.dtos.SuppliersDto;
import narxoz.alan.finalexam.models.entities.Impl.Suppliers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SuppliersMapper extends BaseMapper<Suppliers, SuppliersDto> {
}
