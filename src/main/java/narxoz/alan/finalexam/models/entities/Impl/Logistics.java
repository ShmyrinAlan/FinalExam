package narxoz.alan.finalexam.models.entities.Impl;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.servlet.Registration;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import narxoz.alan.finalexam.models.entities.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import java.util.Set;

@Entity
@Data
@Builder
@DynamicUpdate
@AllArgsConstructor
@NoArgsConstructor
public class Logistics extends BaseEntity {
    private String phone;
    private String email;
    @ManyToMany(mappedBy = "logistics")
    private Set<Suppliers> suppliers;
}
