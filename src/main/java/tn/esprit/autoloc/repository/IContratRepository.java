
package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Contrat;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface IContratRepository extends JpaRepository<Contrat, Long> {
    Optional<Contrat> findFirstByDateSignature(LocalDate dateSignature);
    List<Contrat> findByDateSignatureBetween(LocalDate start, LocalDate end);

    List<Contrat> findByReservationClientNomAndReservationClientPrenom(String nom, String prenom);

    @Query("SELECT c FROM Contrat c WHERE c.reservation.dateFin BETWEEN :startDate AND :endDate")
    List<Contrat> findContratsExpiringBetween(@Param("startDate") LocalDate startDate,
                                             @Param("endDate") LocalDate endDate);
}
