package narxoz.alan.finalexam.services;

import narxoz.alan.finalexam.models.dtos.UsersDto;
import narxoz.alan.finalexam.models.dtos.UsersRequestDto;
import narxoz.alan.finalexam.models.dtos.UsersResponseDto;

import java.util.List;
import java.util.Map;

public interface UsersServiceInterface {
    UsersDto create(UsersDto dto);
    List<UsersDto> create(List<UsersDto> dto);
    UsersDto create(UsersRequestDto dto);

    UsersDto read(Long id);
    List<UsersDto> read(int page, int number);
    List<UsersDto> read(Iterable<Long> ids);
    UsersResponseDto read(String email);

    UsersResponseDto update(Long id,UsersDto dto);

    boolean delete(Long id);
    Map<String, Boolean> delete(Iterable<Long> ids);
}
