package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeService;

import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import java.math.BigDecimal;
import tn.esprit.autoloc.domain.StatutVehicule;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final VehiculeService vehiculeService;

    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeService.create(vehicule));
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        vehiculeService.delete(id);
    }

    @GetMapping("/search/marque")
    public List<Vehicule> findByMarque(@RequestParam String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/search/categorie")
    public List<Vehicule> findByCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    @GetMapping("/search/disponibles")
    public List<Vehicule> findDisponibles() {
        return vehiculeService.findDisponibles();
    }

    @GetMapping("/search/marque-contient")
    public List<Vehicule> findByMarqueContaining(@RequestParam String marque) {
        return vehiculeService.findByMarqueContaining(marque);
    }

    @GetMapping("/search/modele-prefixe")
    public List<Vehicule> findByModeleStartingWith(@RequestParam String modele) {
        return vehiculeService.findByModeleStartingWith(modele);
    }

    @GetMapping("/search/tarif-superieur")
    public List<Vehicule> findByTarifSuperieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifSuperieur(tarif);
    }

    @GetMapping("/search/tarif-inferieur")
    public List<Vehicule> findByTarifInferieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifInferieur(tarif);
    }

    @GetMapping("/search/tarif-minimum")
    public List<Vehicule> findByTarifMinimum(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifMinimum(tarif);
    }

    @GetMapping("/search/marque-et-statut")
    public List<Vehicule> findByMarqueAndStatut(@RequestParam String marque,
                                                @RequestParam StatutVehicule statut) {
        return vehiculeService.findByMarqueAndStatut(marque, statut);
    }

    @GetMapping("/search/categories")
    public List<Vehicule> findByCategories(@RequestParam List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @GetMapping("/search/marque-et-tarif-max")
    public List<Vehicule> findByMarqueAndTarifInferieur(@RequestParam String marque,
                                                        @RequestParam BigDecimal tarif) {
        return vehiculeService.findByMarqueAndTarifInferieur(marque, tarif);
    }

    @GetMapping("/search/disponibles-par-tarif")
    public List<Vehicule> findDisponiblesParTarifCroissant() {
        return vehiculeService.findDisponiblesParTarifCroissant();
    }

    @GetMapping("/search/tarif-decroissant")
    public List<Vehicule> findAllByTarifDecroissant() {
        return vehiculeService.findAllByTarifDecroissant();
    }

    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}
