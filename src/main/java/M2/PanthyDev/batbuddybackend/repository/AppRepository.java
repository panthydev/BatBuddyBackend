package M2.PanthyDev.batbuddybackend.repository;

import M2.PanthyDev.batbuddybackend.model.AppRow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppRepository extends JpaRepository<AppRow, Long> {
}