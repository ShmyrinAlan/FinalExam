package narxoz.alan.finalexam.repositories;

import jakarta.transaction.Transactional;
import narxoz.alan.finalexam.models.entities.Impl.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Transactional
public interface UsersRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByEmail(String email);
}
