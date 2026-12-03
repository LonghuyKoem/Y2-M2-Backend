package kh.edu.istad.rest_api.init;


import jakarta.annotation.PostConstruct;
import kh.edu.istad.rest_api.model.User;
import kh.edu.istad.rest_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;



@Component
@Slf4j
@RequiredArgsConstructor
public class UserInitialization {
    Scanner scanner = new Scanner(System.in);
    private final UserRepository userRepository;

    @PostConstruct
    void init() {

        log.info("User Initializing....");
        log.info("Waiting a bit ....");

        if (userRepository.count() == 0) {
            userRepository.saveAll(List.of(
                    User.builder().name("Steve").username("steve").password("password123").isActive(true).build(),
                    User.builder().name("Bob").username("Bob").password("password456").isActive(true).build(),
                    User.builder().name("Alex").username("alex").password("password789").isActive(false).build()
            ));
        }


    }
}