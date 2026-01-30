package com.example.demo.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public Optional<User> getUser(Long userId) {
        return userRepository.findById(userId);
    }

    public void addNewUser(User user) {
        userRepository.save(user);
    }

    public void deleteUser(Long userId) {
        if(!userRepository.existsById(userId)){
            throw new IllegalStateException("user doesn't exists");
        }
        userRepository.deleteById(userId);
    }

    public void updateUser(Long userId, User user) {
        user.setId(userId);
        userRepository.save(user);
    }

    public List<User> searchUsers(String key, int offset, int limit) {
        List<User> users = userRepository.searchUsers(key);

        int end = Math.min(offset + limit, users.size());
        return users.subList(offset, end);
    }
    public List<User> searchConducteurs(String key, int offset, int limit) {
        List<User> users = userRepository.searchConducteurs(key);

        int end = Math.min(offset + limit, users.size());
        return users.subList(offset, end);
    }
    public List<User> searchNewUsers(String key, int offset, int limit) {
        List<User> users = userRepository.searchNewUsers(key);

        int end = Math.min(offset + limit, users.size());
        return users.subList(offset, end);
    }
    public List<User> searchNewConducteurs(String key, int offset, int limit) {
        List<User> users = userRepository.searchNewConducteurs(key);

        int end = Math.min(offset + limit, users.size());
        return users.subList(offset, end);
    }

    public int countUsers(String key) {
        return userRepository.searchUsers(key).size();
    }

    public int countConducteurs(String key) {
        return userRepository.searchConducteurs(key).size();
    }
    public int countNewUsers(String key) {
        return userRepository.searchNewUsers(key).size();
    }

    public int countNewConducteurs(String key) {
        return userRepository.searchNewConducteurs(key).size();
    }

    public Long nbPassagers(){ return userRepository.countByIsDriverFalseAndIsDeletedFalse(); }
    public Long nbConducteurs(){
        return userRepository.countByIsDriverTrueAndIsDeletedFalse();
    }
    private static final List<String> ALLOWED_STATUS = List.of("ACCEPTED", "NEW");
    public void updateStatus(Long id, String status) {

        if (!ALLOWED_STATUS.contains(status)) {
            throw new IllegalArgumentException("Statut invalide");
        }

        int updated = userRepository.updateStatus(id, status);

        if (updated == 0) {
            throw new RuntimeException("Utilisateur introuvable");
        }
    }
}