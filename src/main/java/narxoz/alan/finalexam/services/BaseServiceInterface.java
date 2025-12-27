package narxoz.alan.finalexam.services;

import java.util.List;
import java.util.Map;

public interface BaseServiceInterface<DTO, ID> {
    DTO create(DTO dto);
    List<DTO> create(List<DTO> dto);

    DTO read(ID id);
    List<DTO> read(int page, int number);
    List<DTO> read(Iterable<ID> ids);

    DTO update(ID id,DTO dto);

    boolean delete(ID id);
    Map<String, Boolean> delete(Iterable<ID> ids);
}
