package tn.esprit.autoloc.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

      List<Reservation> findByDataDebutAfter(LocalDate date);
      List<Reservation> findByDateFinBefore(LocalDate date);

      List<Reservation> findByClient_IdClient(Long idClient);

      @Query("SELECT r.client.idClient, COUNT(r) FROM Reservation r GROUP BY r.clinet.idClient")
      List<Object[]> countReservationByClient();

      List<Object[]> countReservationsByClient();
}
