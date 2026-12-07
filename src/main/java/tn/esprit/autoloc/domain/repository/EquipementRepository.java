package tn.esprit.autoloc.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.domain.Equipement;

public interface EquipementRepository extends JpaRepository<Equipement,Long> {
}
