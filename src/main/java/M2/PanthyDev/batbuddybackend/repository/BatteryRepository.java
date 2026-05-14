package M2.PanthyDev.batbuddybackend.repository;

import M2.PanthyDev.batbuddybackend.model.BatteryRow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BatteryRepository extends JpaRepository<BatteryRow, Long> {
}