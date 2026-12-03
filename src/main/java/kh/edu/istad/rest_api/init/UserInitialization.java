package kh.edu.istad.rest_api.init;


import jakarta.annotation.PostConstruct;
import kh.edu.istad.rest_api.model.User;
import kh.edu.istad.rest_api.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j


public class UserInitialization {
    private final UserRepository userRepository;

    public UserInitialization(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    void init(){

        log.info("User Initializing....");
        log.info("Waiting a bit ....");

        User user1 = new User();
        user1.setName("Steve");
        user1.setUsername("steve");
        user1.setPassword("password123");
        user1.setIsActive(true);

        User user2 = new User();
        user2.setName("Alex");
        user2.setUsername("alex");
        user2.setPassword("password456");
        user2.setIsActive(true);

        User user3 = new User();
        user3.setName("Bob");
        user3.setUsername("bob");
        user3.setPassword("password789");
        user3.setIsActive(false);

        if(userRepository.count() == 0){
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);
        }

    }

}
