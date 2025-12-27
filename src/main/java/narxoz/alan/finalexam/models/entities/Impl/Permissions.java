package narxoz.alan.finalexam.models.entities.Impl;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import narxoz.alan.finalexam.models.entities.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Builder
@DynamicUpdate
@AllArgsConstructor
public class Permissions extends BaseEntity implements GrantedAuthority {

    @Override
    public @Nullable String getAuthority() {
        return getName();
    }
}
