package narxoz.alan.finalexam.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import narxoz.alan.finalexam.models.dtos.mini.BaseMiniDto;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductsDto {
    private Long id;
    private String name;
    private String description;

   private List<BaseMiniDto> suppliers;
   private BaseMiniDto company;
}
