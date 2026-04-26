package com.example.demo.controller;

import com.example.demo.model.Accommodation;
import com.example.demo.service.AccommodationService;
import com.example.demo.service.PhaseService;
import com.example.demo.service.PlaceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/accommodation")
public class AccommodationWebController {

    private final AccommodationService accommodationService;
    private final PhaseService phaseService; // Inject PhaseService

    public AccommodationWebController(AccommodationService accommodationService, PhaseService phaseService) {
        this.accommodationService = accommodationService;
        this.phaseService = phaseService;
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("accommodation", new Accommodation());
        // Pass the phases to the dropdown
        model.addAttribute("phases", phaseService.getAllPhases());
        return "add-accommodation";
    }
    // Handles form submission
    @PostMapping("/save")
    public String saveAccommodation(@ModelAttribute("accommodation") Accommodation accommodation) {
        accommodationService.createAccommodation(accommodation);
        return "redirect:/admin/accommodation"; // Adjust to your listing route
    }
    // 1. Show the List View
    @GetMapping
    public String listAccommodations(Model model) {
        model.addAttribute("accommodations", accommodationService.getAllAccommodations());
        return "list-accommodations"; // This points to list-accommodations.html
    }

    // 2. Handle Deletion
    @GetMapping("/delete/{id}")
    public String deleteAccommodation(@PathVariable Long id) {
        accommodationService.deleteAccommodation(id);
        return "redirect:/admin/accommodation"; // Redirect back to list
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("accommodation", accommodationService.getAccommodationById(id));
        model.addAttribute("phases", phaseService.getAllPhases());
        return "edit-accommodation";
    }

    // 2. Process the Update
    @PostMapping("/update/{id}")
    public String updateAccommodation(@PathVariable Long id, @ModelAttribute("accommodation") Accommodation accommodation) {
        accommodationService.updateAccommodation(id, accommodation);
        return "redirect:/admin/accommodation";
    }
}