package tn.esprit.autoloc.domain.web.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.domain.Reservation;
import tn.esprit.autoloc.domain.service.ReservataionService;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservataionService service;

    public ReservationController(ReservataionService service) {
        this.service = service;
    }

    @GetMapping("/client/{idClient}")
    public List<Reservation> getByClient(@PathVariable Long idClient) {
        return service.getReservationsByClient(idClient);
    }

    @GetMapping("/count-by-client")
    public List<Object[]> countByClient() {
        return service.countReservationsByClient();
    }
}