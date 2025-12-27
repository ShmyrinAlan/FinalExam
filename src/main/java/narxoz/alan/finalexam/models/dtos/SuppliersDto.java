package narxoz.alan.finalexam.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import narxoz.alan.finalexam.models.dtos.mini.BaseMiniDto;


import java.util.List;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SuppliersDto {
    private Long id;
    private String name;
    private String email;
    private String phone;

    private List<BaseMiniDto> products;
    private Set<BaseMiniDto> companies;
    private Set<BaseMiniDto> logistics;
}
