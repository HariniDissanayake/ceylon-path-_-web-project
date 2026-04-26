package com.example.demo.controller;

import com.example.demo.model.Place;
import com.example.demo.service.PhaseService;
import com.example.demo.service.PlaceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/place") // All methods start with /admin/place
public class PlaceWebController {

    private final PlaceService placeService;
    private final PhaseService phaseService;

    public PlaceWebController(PlaceService placeService, PhaseService phaseService) {
        this.placeService = placeService;
        this.phaseService = phaseService;
    }

    // LIST ALL PLACES: GET /admin/place
    @GetMapping("")
    public String listPlaces(Model model) {
        model.addAttribute("places", placeService.getAllPlaces());
        return "list-places"; // Make sure your file is named list-places.html
    }

    // SHOW ADD FORM: GET /admin/place/add
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("place", new Place());
        model.addAttribute("phases", phaseService.getAllPhases());
        return "add-place"; // Make sure your file is named add-place.html
    }

    // SAVE NEW PLACE: POST /admin/place/save
    @PostMapping("/save")
    public String savePlace(@ModelAttribute("place") Place place) {
        placeService.createPlace(place); // Correctly calling your service method
        return "redirect:/admin/place";  // Redirects back to the list page
    }

    // SHOW EDIT FORM: GET /admin/place/edit/{id}
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("place", placeService.getPlaceById(id));
        model.addAttribute("phases", phaseService.getAllPhases());
        return "edit-place"; // Make sure your file is named edit-place.html
    }

    // PROCESS UPDATE: POST /admin/place/update/{id}
    @PostMapping("/update/{id}")
    public String updatePlace(@PathVariable Long id, @ModelAttribute("place") Place place) {
        placeService.updatePlace(id, place);
        return "redirect:/admin/place";
    }

    // DELETE PLACE: GET /admin/place/delete/{id}
    @GetMapping("/delete/{id}")
    public String deletePlace(@PathVariable Long id) {
        placeService.deletePlace(id);
        return "redirect:/admin/place";
    }
}