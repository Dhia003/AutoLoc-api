package tn.esprit.autoloc.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Client;

import java.util.List;
import java.util.Optional;

public interface IClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByNomAndPrenom(String nom, String prenom);

    @Query("SELECT c FROM Client c LEFT JOIN c.reservations r GROUP BY c ORDER BY COUNT(r) DESC")
    List<Client> findTopClientsByReservationCount(Pageable pageable);
}