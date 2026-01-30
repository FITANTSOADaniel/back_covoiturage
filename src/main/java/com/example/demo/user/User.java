package com.example.demo.user;

import com.example.demo.trajet.Trajet;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String firstName;
    private String password;
    private String email;
    private String phone;
    private Boolean isDriver;
    private Boolean isAdmin;
    private Boolean isDeleted;
    private String status;

    @OneToMany(mappedBy = "driver")
    private List<Trajet> trajets;

    public User() {
    }

    public User(Long id, String name, String firstName, String password, String email, String phone, Boolean isDriver, Boolean isAdmin, Boolean isDeleted, String status) {
        this.id = id;
        this.name = name;
        this.firstName = firstName;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.isDriver = isDriver;
        this.isAdmin = isAdmin;
        this.isDeleted = isDeleted;
        this.status = status;
    }

    public User(String name, String firstName, String password, String email, String phone, Boolean isDriver,Boolean isAdmin, Boolean isDeleted, String status
    ) {
        this.name = name;
        this.firstName = firstName;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.isDriver = isDriver;
        this.isAdmin = isAdmin;
        this.isDeleted = isDeleted;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Boolean getisDriver() {
        return isDriver;
    }

    public void setisDriver(Boolean isdriver) {
        isDriver = isdriver;
    }
    public Boolean getisAdmin() {
        return isAdmin;
    }

    public void setisAdmin(Boolean isadmin) {
        isAdmin = isadmin;
    }

    public Boolean getisDeleted() {
        return isDeleted;
    }
    public void setisDeleted(Boolean isdeleted) {
        isDeleted = isdeleted;
    }
}
