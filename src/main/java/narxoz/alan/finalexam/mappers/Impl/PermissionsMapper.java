package narxoz.alan.finalexam.mappers.Impl;

import narxoz.alan.finalexam.mappers.BaseMapper;
import narxoz.alan.finalexam.models.dtos.PermissionsDto;
import narxoz.alan.finalexam.models.entities.Impl.Permissions;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionsMapper extends BaseMapper<Permissions, PermissionsDto> {
}
