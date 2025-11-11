package org.project.msachat.web;

import org.project.msachat.entities.Achat;
import org.project.msachat.services.AchatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/achats")
public class AchatController {

    private final AchatService achatService;

    public AchatController(AchatService achatService) {
        this.achatService = achatService;
    }

    @GetMapping("/{id}")
    public Achat getAchatById(@PathVariable long id) {
        return achatService.getAchat(id);
    }

    @GetMapping("/achats")
    public List<Achat> getAll() {
        return achatService.getAllAchats();
    }

    @PostMapping("/add")
    public Achat addAchat(@RequestBody Achat achat) {
        return achatService.saveAchat(achat);
    }

}






