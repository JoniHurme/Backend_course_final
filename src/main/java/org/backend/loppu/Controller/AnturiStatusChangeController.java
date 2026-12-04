package org.backend.loppu.Controller;

import org.backend.loppu.Model.DTO.StatusChangeDTO;
import org.backend.loppu.Service.AnturiStatusChangeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/status")
public class AnturiStatusChangeController {

    private final AnturiStatusChangeService anturiStatusChangeService;

    public AnturiStatusChangeController(AnturiStatusChangeService anturiStatusChangeService) {
        this.anturiStatusChangeService = anturiStatusChangeService;
    }

    @GetMapping("/{id}")
    public List<StatusChangeDTO> getLogs(@PathVariable Long id) {
        return anturiStatusChangeService.getStatusChanges(id);
    }


}
