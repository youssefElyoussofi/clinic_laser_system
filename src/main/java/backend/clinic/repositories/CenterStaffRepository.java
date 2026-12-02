package backend.clinic.repositories;

import backend.clinic.entities.CenterStaff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CenterStaffRepository extends JpaRepository<CenterStaff, UUID> {
}
