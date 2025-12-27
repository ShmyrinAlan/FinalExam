package narxoz.alan.finalexam.models.dtos.mini;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BaseMiniDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
}
