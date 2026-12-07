package tn.esprit.autoloc.domain.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.domain.Reservation;
import tn.esprit.autoloc.domain.repository.ReservationRepository;

import java.util.List;

@Service
public class ReservataionService {

    private final ReservationRepository repository;

    public ReservataionService(ReservationRepository repository) {
        this.repository = repository;
    }

    public List<Reservation> getReservationsByClient(Long idClient) {
        return repository.findByClient_IdClient(idClient);
    }

    public List<Object[]> countReservationsByClient() {
        return repository.countReservationsByClient();
    }
}