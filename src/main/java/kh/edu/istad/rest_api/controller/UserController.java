package kh.edu.istad.rest_api.controller;

import kh.edu.istad.rest_api.dto.CreateUserRequest;
import kh.edu.istad.rest_api.dto.UserCreateRequest;
import kh.edu.istad.rest_api.dto.UserResponse;
<<<<<<< Updated upstream
import kh.edu.istad.rest_api.model.User;

=======
import kh.edu.istad.rest_api.dto.UserUpdateRequest;
import kh.edu.istad.rest_api.model.User;
>>>>>>> Stashed changes
import kh.edu.istad.rest_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")

public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/paging")
    public Page<UserResponse> getAllWithPaging(
           @RequestParam(required= false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize
    ){
        return userService.getAllWithPaging(pageNumber, pageSize);

    }
    @GetMapping()
    public List<UserResponse> getAll(){
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable UUID id){
        return userService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
        public UserResponse create(@RequestBody UserCreateRequest request){
        return userService.create(request);
    }
<<<<<<< Updated upstream

=======
    @PutMapping("/{id}")
    public UserResponse updateUserById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest updateRequest
            ){
        return userService.updateById(id,updateRequest);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
>>>>>>> Stashed changes
    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable UUID id){
        userService.deleteById(id);
    }

}
