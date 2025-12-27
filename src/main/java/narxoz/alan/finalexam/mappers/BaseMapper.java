package narxoz.alan.finalexam.mappers;

import org.mapstruct.Mapper;

import java.util.List;
import java.util.Set;


public interface BaseMapper<ENTITY, DTO> {
    ENTITY toEntity(DTO dto);
    List<ENTITY> toEntity(List<DTO> dtoList);
    Set<ENTITY> toEntity(Set<DTO> dtoSet);
    DTO toDto(ENTITY entity);
    List<DTO> toDto(List<ENTITY> entityList);
    Set<DTO> toDto(Set<ENTITY> entitySet);
}
