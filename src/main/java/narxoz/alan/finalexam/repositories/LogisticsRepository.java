package narxoz.alan.finalexam.repositories;

import jakarta.transaction.Transactional;
import narxoz.alan.finalexam.models.entities.Impl.Logistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface LogisticsRepository extends JpaRepository<Logistics, Long> {
}
