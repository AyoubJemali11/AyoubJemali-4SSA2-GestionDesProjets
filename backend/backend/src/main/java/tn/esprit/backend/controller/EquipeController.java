package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
public class EquipeController {

    IEquipeService equipeService;
    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public Equipe addEquipe(@RequestBody EquipeRequest request) {
        return equipeService.addEquipe(toEquipe(request, null));
    }

    @PutMapping("/update")
    public Equipe updateEquipe(@RequestBody EquipeRequest request) {
        return equipeService.updateEquipe(toEquipe(request, request.id()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public Equipe getEquipeById(@PathVariable Long id) {
        return equipeService.getEquipeById(id);
    }

    @GetMapping("/all")
    public List<Equipe> getAllEquipes() {
        return equipeService.getAllEquipes();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<Equipe> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId);
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public Equipe assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return equipeService.assignEquipeToEntreprise(equipeId, entrepriseId);
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public Equipe assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return equipeService.assignEquipeToProjet(equipeId, projetId);
    }

    private Equipe toEquipe(EquipeRequest request, Long id) {
        return Equipe.builder()
                .id(id)
                .nom(request.nom())
                .specialite(request.specialite())
                .entreprise(findEntreprise(request.entreprise()))
                .build();
    }

    private Entreprise findEntreprise(EntrepriseReference reference) {
        if (reference == null) {
            return null;
        }
        if (reference.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L’identifiant de l’entreprise est requis");
        }
        Entreprise entreprise = entrepriseService.getEntrepriseById(reference.id());
        if (entreprise == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Entreprise inconnue");
        }
        return entreprise;
    }

    public record EquipeRequest(Long id, String nom, String specialite, EntrepriseReference entreprise) {
    }

    public record EntrepriseReference(Long id) {
    }
}
