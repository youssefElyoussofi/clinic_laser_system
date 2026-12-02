package backend.clinic.services;

import backend.clinic.entities.CenterStaff;
import backend.clinic.repositories.CenterStaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CenterStaffService {
    private final CenterStaffRepository centerStaffRepository;

    public CenterStaff getEntity(UUID staffId){
        return centerStaffRepository.findById(staffId).orElseThrow(() -> new RuntimeException("staff not exist"));
    }
}
