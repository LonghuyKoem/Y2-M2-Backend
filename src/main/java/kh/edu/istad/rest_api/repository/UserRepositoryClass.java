package kh.edu.istad.rest_api.repository;


import kh.edu.istad.rest_api.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepositoryClass {
    private List<User> users;

    public UserRepositoryClass(){
        users = new ArrayList<>();

    }
    public List<User> selectAll(){
        return users;
    }
    public Optional<User> selectById(UUID id){
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public User insert(User user){
        user.setId(UUID.randomUUID());
        user.setIsActive(true);
        users.add(user);
        return user;
    }

    public boolean deleteById(UUID id){
        return users.removeIf(user -> user.getId().equals(id));
    }
}
