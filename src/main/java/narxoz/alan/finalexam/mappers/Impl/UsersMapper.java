package narxoz.alan.finalexam.mappers.Impl;

import narxoz.alan.finalexam.mappers.BaseMapper;
import narxoz.alan.finalexam.models.dtos.UsersDto;
import narxoz.alan.finalexam.models.dtos.UsersRequestDto;
import narxoz.alan.finalexam.models.dtos.UsersResponseDto;
import narxoz.alan.finalexam.models.entities.Impl.Users;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {PermissionsMapper.class})
public interface UsersMapper extends BaseMapper<Users, UsersDto> {
    Users toEntity(UsersRequestDto dto);
    UsersResponseDto toResponse(UsersDto dto);
    UsersResponseDto toResponse(Users entity);
}
