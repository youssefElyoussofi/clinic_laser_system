package backend.clinic.seed;

import backend.clinic.entities.User;
import backend.clinic.enums.UserRole;
import backend.clinic.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements ApplicationRunner {
    private final UserRepository userRepository;

    @Override
    public void run(ApplicationArguments args) {
        seed();
    }

    public void seed(){
        List<User> users = new ArrayList<>(5);
        for (int i = 1 ;i < 6;i++){
            users.add(user("donor 0" + i,LocalDate.of(2000,11,11).plusYears(i),"060606060"+ i));
        }
        userRepository.saveAll(users);
    }


    private User user(String name, LocalDate dateOfBirth,String phone){
        User user = new User();
        user.setName(name);
        user.setDateOfBirth(dateOfBirth);
        user.setPhone(phone);
        user.setRole(UserRole.PATIENT_USER);
        return user;
    }
}
