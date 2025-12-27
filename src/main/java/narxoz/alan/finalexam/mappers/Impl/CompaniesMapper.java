package narxoz.alan.finalexam.mappers.Impl;

import narxoz.alan.finalexam.mappers.BaseMapper;
import narxoz.alan.finalexam.models.dtos.CompaniesDto;
import narxoz.alan.finalexam.models.entities.Impl.Companies;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompaniesMapper extends BaseMapper<Companies, CompaniesDto> {
}
