package narxoz.alan.finalexam.models.entities.Impl;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import narxoz.alan.finalexam.models.entities.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;

import java.util.List;
import java.util.Set;

@Entity
@Data
@Builder
@DynamicUpdate
@AllArgsConstructor
@NoArgsConstructor
public class Suppliers extends BaseEntity {

    private String phone;
    private String email;

    @ManyToMany(mappedBy = "suppliers")
    private List<Products> products;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "suppliers_companies", joinColumns = @JoinColumn(name = "suppliers_id"), inverseJoinColumns = @JoinColumn(name = "company_id"))
    private Set<Companies> companies;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "suppliers_logistics", joinColumns = @JoinColumn(name = "suppliers_id"), inverseJoinColumns = @JoinColumn(name = "logistic_id"))
    private Set<Logistics> logistics;
}
