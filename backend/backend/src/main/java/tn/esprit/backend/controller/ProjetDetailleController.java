package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;
    IProjetService projetService;

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetailleRequest request) {
        return projetDetailleService.addProjetDetaille(toProjetDetaille(request, null));
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(@RequestBody ProjetDetailleRequest request) {
        return projetDetailleService.updateProjetDetaille(toProjetDetaille(request, request.id()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }

    private ProjetDetaille toProjetDetaille(ProjetDetailleRequest request, Long id) {
        return ProjetDetaille.builder()
                .id(id)
                .description(request.description())
                .technologie(request.technologie())
                .coutProvisoire(request.coutProvisoire())
                .dateDebut(request.dateDebut())
                .projet(findProjet(request.projet()))
                .build();
    }

    private Projet findProjet(ProjetReference reference) {
        if (reference == null) {
            return null;
        }
        if (reference.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L’identifiant du projet est requis");
        }
        Projet projet = projetService.getProjetById(reference.id());
        if (projet == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Projet inconnu");
        }
        return projet;
    }

    public record ProjetDetailleRequest(
            Long id, String description, String technologie, Double coutProvisoire,
            LocalDate dateDebut, ProjetReference projet) {
    }

    public record ProjetReference(Long id) {
    }
}
