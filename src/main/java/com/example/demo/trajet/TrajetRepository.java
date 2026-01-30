package com.example.demo.trajet;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TrajetRepository extends JpaRepository<Trajet, Long> {

    long countByStatus(String status);

    List<Trajet> findByStatus(String status);

//     @Query(
//             value = """
//     SELECT * FROM trajet
//     WHERE (:depart IS NULL OR LOWER(depart) LIKE LOWER(CONCAT('%', :depart, '%')))
//       AND (:arrivee IS NULL OR LOWER(destination) LIKE LOWER(CONCAT('%', :arrivee, '%')))
//   """,
//             nativeQuery = true
//     )
//     List<Trajet> search(
//             @Param("depart") String depart,
//             @Param("arrivee") String arrivee
//     );

    @Query(
    value = """
        SELECT * FROM trajet
        WHERE (:depart IS NULL OR LOWER(depart) LIKE LOWER(CONCAT('%', :depart, '%')))
          AND (:arrivee IS NULL OR LOWER(destination) LIKE LOWER(CONCAT('%', :arrivee, '%')))
        ORDER BY date_depart DESC, depart ASC
        """,
        nativeQuery = true
        )
        List<Trajet> search(
        @Param("depart") String depart,
        @Param("arrivee") String arrivee
    );
}

