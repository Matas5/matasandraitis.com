package com.matasandraitis.backend.user;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // this class is going to accept requests and return responses
@RequestMapping("/api/users") // prides visiem verbs toki path
//@CrossOrigin(origins = "http://localhost:8081", maxAge = 3600) // cia kad leistume angular pasiimt endpoint musu ?
@CrossOrigin
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //we need to provide endpoints for different HTTP verbs

    @GetMapping // kai siunciame GET http://localhost:8080/ jis returnina Hello World
    public List<UserDTO> getUsers() { // returninant Java object ar list - auto convertuojasi i json
        return userService.findAll();
    }

    @PostMapping
    public UserDTO createUser(@RequestBody UserDTO dto) {
        return userService.createUser(dto);
    }

    @DeleteMapping("/{id}")
    public Long deleteUser(@PathVariable Long id) {
        userService.deleteById(id);
        return id;
    }
}
