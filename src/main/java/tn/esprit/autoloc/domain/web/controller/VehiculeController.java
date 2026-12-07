package tn.esprit.autoloc.domain.web.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.domain.Vehicule;
import tn.esprit.autoloc.domain.service.VehiculeService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final VehiculeService service;

    public VehiculeController(VehiculeService service) {
        this.service = service;
    }

    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getByAgence(@PathVariable Long idAgence) {
        return service.getVehiculeByAgence(idAgence);
    }

    @GetMapping("/count-by-agence")
    public List<Object[]> countByAgence() {
        return service.countVehiculesByAgence();
    }
}