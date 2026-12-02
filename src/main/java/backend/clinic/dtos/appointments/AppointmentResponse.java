package backend.clinic.dtos.appointments;

import java.time.Instant;

public record AppointmentResponse(Instant scheduled,String centerName) {
}
