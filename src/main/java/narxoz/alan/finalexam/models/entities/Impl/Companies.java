package narxoz.alan.finalexam.models.entities.Impl;

import jakarta.persistence.*;
import lombok.*;
import narxoz.alan.finalexam.models.entities.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import java.util.Set;

@Entity
@Data
@Builder
@DynamicUpdate
@AllArgsConstructor
@NoArgsConstructor
public class Companies extends BaseEntity {
    private String phone;
    private String email;

    @OneToMany(mappedBy = "company")
    private Set<Products> products;

    @ManyToMany(mappedBy = "companies")
    private Set<Suppliers> suppliers;
}
