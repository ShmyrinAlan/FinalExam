package narxoz.alan.finalexam.mappers.Impl;

import narxoz.alan.finalexam.mappers.BaseMapper;
import narxoz.alan.finalexam.models.dtos.LogisticsDto;
import narxoz.alan.finalexam.models.entities.Impl.Logistics;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LogisticsMapper extends BaseMapper<Logistics, LogisticsDto> {
}
