package com.example.demo.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User>  findAll();
    Optional<User> findByEmail(String email);
    // @Query("""
    //     SELECT u FROM User u
    //     WHERE (:param IS NULL
    //         OR u.firstName LIKE %:param%
    //         OR u.name LIKE %:param%
    //         OR u.email LIKE %:param%)
    //     AND u.isAdmin = false
    //     AND u.isDriver = false
    //     AND u.isDeleted = false
    // """)
    // List<User> searchUsers(@Param("param") String param);
    @Query("""
        SELECT u FROM User u
        WHERE (:param IS NULL
            OR u.firstName LIKE %:param%
            OR u.name LIKE %:param%
            OR u.email LIKE %:param%)
        AND u.isAdmin = false
        AND u.isDriver = false
        AND u.isDeleted = false
        AND u.status = "ACCEPTED"
        ORDER BY u.name ASC, u.firstName ASC
    """)
    List<User> searchUsers(@Param("param") String param);
    @Query("""
        SELECT u FROM User u
        WHERE (:param IS NULL
            OR u.firstName LIKE %:param%
            OR u.name LIKE %:param%
            OR u.email LIKE %:param%)
        AND u.isAdmin = false
        AND u.isDriver = false
        AND u.isDeleted = false
        AND u.status = "NEW"
        ORDER BY u.name ASC, u.firstName ASC
    """)
    List<User> searchNewUsers(@Param("param") String param);

    // @Query("""
    //     SELECT u FROM User u
    //     WHERE (:param IS NULL
    //         OR u.firstName LIKE %:param%
    //         OR u.name LIKE %:param%
    //         OR u.email LIKE %:param%)
    //     AND u.isAdmin = false
    //     AND u.isDriver = true
    //     AND u.isDeleted = false
    // """)
    // List<User> searchConducteurs(@Param("param") String param);
    @Query("""
        SELECT u FROM User u
        WHERE (:param IS NULL
            OR u.firstName LIKE %:param%
            OR u.name LIKE %:param%
            OR u.email LIKE %:param%)
        AND u.isAdmin = false
        AND u.isDriver = true
        AND u.isDeleted = false
        AND u.status = "ACCEPTED"
        ORDER BY u.firstName ASC, u.email ASC
    """)
    List<User> searchConducteurs(@Param("param") String param);
    @Query("""
        SELECT u FROM User u
        WHERE (:param IS NULL
            OR u.firstName LIKE %:param%
            OR u.name LIKE %:param%
            OR u.email LIKE %:param%)
        AND u.isAdmin = false
        AND u.isDriver = true
        AND u.isDeleted = false
        AND u.status = "NEW"
        ORDER BY u.firstName ASC, u.email ASC
    """)
    List<User> searchNewConducteurs(@Param("param") String param);
    long countByIsDriverFalseAndIsDeletedFalse(); // passagers
    long countByIsDriverTrueAndIsDeletedFalse(); //conducteurs
    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.status = :status WHERE u.id = :id")
    int updateStatus(
        @Param("id") Long id,
        @Param("status") String status
    );
}