package narxoz.alan.finalexam.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import narxoz.alan.finalexam.models.dtos.mini.BaseMiniDto;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CompaniesDto {
    private Long id;
    private String name;
    private String phone;
    private String email;

    private Set<BaseMiniDto> products;
    private Set<BaseMiniDto> suppliers;
}
