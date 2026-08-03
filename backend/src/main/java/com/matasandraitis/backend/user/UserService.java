package com.matasandraitis.backend.user;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService { // business logic (tsg naudoja repository situ atveju)

    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO createUser(UserDTO dto){
        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        user.setAge(dto.getAge());

        userRepository.create(user);
        dto.setId(user.getId());
        return dto;
    }

    public void deleteById(Long id){
        userRepository.deleteById(id);
    }

    @Transactional
    public void update(UserDTO dto) {
        if(dto.getId() == null) {
            return;
        }
        UserEntity user = userRepository.findById(dto.getId());
        if (user == null) {
            return;
        }
        user.setUsername(dto.getUsername());
        user.setAge(dto.getAge());
    }

    public UserDTO findById(Long id){
        UserEntity user = userRepository.findById(id);
        UserDTO dto = new UserDTO();

        dto.setUsername(user.getUsername());
        dto.setAge(user.getAge());

        return dto;
    }

    public List<UserDTO> findAll(){
        List<UserEntity> users = userRepository.findAll();
        List<UserDTO> dtos = new ArrayList<>();

        for (UserEntity user : users) {
            UserDTO dto = new UserDTO();

            dto.setId(user.getId());
            dto.setUsername(user.getUsername());
            dto.setAge(user.getAge());

            dtos.add(dto);
        }
        return dtos;
    }
}
