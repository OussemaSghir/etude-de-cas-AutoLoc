package tn.esprit.autoloc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.AgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final AgenceService agenceService;

    @GetMapping("/search/ville")
    public List<Agence> findByVille(@RequestParam String ville) {
        return agenceService.findByVille(ville);
    }

    @GetMapping("/search/nom-suffixe")
    public List<Agence> findByNomEndingWith(@RequestParam String suffixe) {
        return agenceService.findByNomEndingWith(suffixe);
    }

    @GetMapping("/stats/vehicules")
    public List<Object[]> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }
}
