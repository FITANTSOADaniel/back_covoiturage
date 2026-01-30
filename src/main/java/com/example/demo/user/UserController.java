package com.example.demo.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping(path = "api/users")
@CrossOrigin("*")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getUsers(){
        return userService.getUsers();
    }

    @GetMapping(path="{userId}")
    public Optional<User> getUser(@PathVariable("userId") Long userId){
        return userService.getUser(userId);
    }

    @PostMapping
    public void register(@RequestBody User user){
        userService.addNewUser(user);
    }

    @DeleteMapping(path = "{userId}")
    public void supprimerUser(@PathVariable("userId") Long userId){
        userService.deleteUser(userId);
    }

    @PutMapping(path = "{userId}")
    public void updateUser(@PathVariable("userId") Long userId, @RequestBody User user){
        userService.updateUser(userId, user);
    }

    @PostMapping("/search")
    public Map<String, Object> searchUser(@RequestBody SearchRequest request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String key = request.getKey();
            int offset = request.getOffset();
            int limit = request.getLimit();

            List<User> users = userService.searchUsers(key, offset, limit);
            int count = userService.countUsers(key);

            response.put("users", users);
            response.put("userCount", count);

            return response;

        } catch (Exception e) {
            response.put("error", e.getMessage());
            return response;
        }
    }

    @PostMapping("/searchConducteur")
    public Map<String, Object> searchConducteur(@RequestBody SearchRequest request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String key = request.getKey();
            int offset = request.getOffset();
            int limit = request.getLimit();

            List<User> users = userService.searchConducteurs(key, offset, limit);
            int count = userService.countConducteurs(key);

            response.put("users", users);
            response.put("userCount", count);

            return response;

        } catch (Exception e) {
            response.put("error", e.getMessage());
            return response;
        }
    }
    @PostMapping("/searchNew")
    public Map<String, Object> searchNewUser(@RequestBody SearchRequest request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String key = request.getKey();
            int offset = request.getOffset();
            int limit = request.getLimit();

            List<User> users = userService.searchNewUsers(key, offset, limit);
            int count = userService.countNewUsers(key);

            response.put("users", users);
            response.put("userCount", count);

            return response;

        } catch (Exception e) {
            response.put("error", e.getMessage());
            return response;
        }
    }

    @PostMapping("/searchNewConducteur")
    public Map<String, Object> searchNewConducteur(@RequestBody SearchRequest request) {
        Map<String, Object> response = new HashMap<>();

        try {
            String key = request.getKey();
            int offset = request.getOffset();
            int limit = request.getLimit();

            List<User> users = userService.searchNewConducteurs(key, offset, limit);
            int count = userService.countNewConducteurs(key);

            response.put("users", users);
            response.put("userCount", count);

            return response;

        } catch (Exception e) {
            response.put("error", e.getMessage());
            return response;
        }
    }

    @GetMapping("/nbPassagers")
    public Long nbPassagers(){
        return userService.nbPassagers();
    }
    @GetMapping("/nbConducteurs")
    public Long nbConducteurs(){
        return userService.nbConducteurs();
    }
    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<Void> updateStatus(
        @PathVariable Long id,
        @PathVariable String status
    ) {
        userService.updateStatus(id, status);
        return ResponseEntity.noContent().build();
    }
}
