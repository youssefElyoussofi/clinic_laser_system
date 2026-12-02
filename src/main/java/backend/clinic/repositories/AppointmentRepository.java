package backend.clinic.repositories;


import backend.clinic.entities.Appointment;
import backend.clinic.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

}
