package com.example.demo.controller;

import com.example.demo.model.Phase;
import com.example.demo.service.PhaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/phases")


public class PhaseController {

    private final PhaseService phaseService;

    public PhaseController(PhaseService phaseService) {
        this.phaseService = phaseService;
    }
    @PostMapping("/trip/{tripId}")
    public Phase createPhase(@PathVariable Long tripId, @RequestBody Phase phase) {
        return phaseService.createPhase(tripId, phase);
    }

    @GetMapping
    public List<Phase> getAllPhases() {
        return phaseService.getAllPhases();
    }

    @GetMapping("/{phaseId}")
    public Phase getPhaseById(@PathVariable Long phaseId) {
        return phaseService.getPhaseById(phaseId);
    }

    @GetMapping("/trip/{tripId}")
    public List<Phase> getPhasesByTrip(@PathVariable Long tripId) {
        return phaseService.getPhasesByTrip(tripId);
    }

    @GetMapping("/search")
    public List<Phase> getPhasesByName(@RequestParam String name) {
        return phaseService.getPhasesByName(name);
    }

    @PutMapping("/{phaseId}")
    public Phase updatePhase(@PathVariable Long phaseId, @RequestBody Phase updatedPhase) {
        return phaseService.updatePhase(phaseId, updatedPhase);
    }

    @DeleteMapping("/{phaseId}")
    public String deletePhase(@PathVariable Long phaseId) {
        phaseService.deletePhase(phaseId);
        return "Phase deleted successfully";
    }


}
