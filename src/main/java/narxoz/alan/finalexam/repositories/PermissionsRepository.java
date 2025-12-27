package narxoz.alan.finalexam.repositories;

import jakarta.transaction.Transactional;
import narxoz.alan.finalexam.models.entities.Impl.Permissions;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface PermissionsRepository extends JpaRepository<Permissions, Long> {
    Optional<Permissions> findByName(String name);
}
