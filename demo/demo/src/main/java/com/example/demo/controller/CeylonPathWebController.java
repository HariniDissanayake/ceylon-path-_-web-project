package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import com.example.demo.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.hibernate.annotations.Check;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class CeylonPathWebController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AccommodationRepository accommodationRepository;
    @Autowired
    private PlaceRepository placeRepository;
    @Autowired
    private RestaurantRepository restaurantRepository;
    @Autowired
    private RestaurantSelectRepository restaurantSelectRepository;
    @Autowired
    private PlaceSelectRepository placeSelectRepository;
    @Autowired
    private TripRepository tripRepository;
    @Autowired
    private AccommodationSelectRepository accommodationSelectRepository;
    @Autowired
    private PhaseRepository phaseRepository;

    // --- STATIC DATA RANGES ---

    private static final Map<String, long[]> CITY_RANGES = new HashMap<>();
    private static final Map<String, long[]> RESTAURANT_RANGES = new HashMap<>();
    private static final Map<String, long[]> PLACE_RANGES = new HashMap<>();

    static {
        long[][] ranges = {
                {11L, 19L}, {21L, 29L}, {31L, 39L}, {41L, 49L}, {51L, 59L}, {61L, 69L},
                {71L, 79L}, {81L, 89L}, {91L, 99L}, {101L, 109L}, {111L, 119L}, {121L, 129L},
                {131L, 139L}, {141L, 149L}, {151L, 159L}, {161L, 169L}
        };
        String[] cities = {
                "jaffna", "anuradhapura", "polonnaruwa", "matale", "kandy", "nuwara-eliya",
                "trincomalee", "batticaloa", "monaragala", "yala", "mulkirigala", "galle",
                "matara", "ella", "colombo", "kegalle"
        };

        for (int i = 0; i < cities.length; i++) {
            CITY_RANGES.put(cities[i], ranges[i]);
            RESTAURANT_RANGES.put(cities[i], ranges[i]);
            PLACE_RANGES.put(cities[i], ranges[i]);
        }
    }

    // --- AUTHENTICATION ---

    @GetMapping("/")
    public String index() { return "home"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
        try {
            User user = userService.login(email, password);
            session.setAttribute("loggedInUser", user);
            return "redirect:/trip";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "Invalid email or password.");
            return "login";
        }
    }

    @GetMapping("/register")
    public String register() { return "register"; }

    @PostMapping("/register")
    public String handleRegistration(@RequestParam String username, @RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            model.addAttribute("error", "Please fill in all fields.");
            return "register";
        }
        try {
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setEmail(email);
            newUser.setPassword(password);
            User savedUser = userService.register(newUser);
            model.addAttribute("success", "Registration successful!");
            model.addAttribute("generatedId", savedUser.getUserId());
            session.setAttribute("loggedInUser", savedUser);
            return "register";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // --- TRIP & PHASE MANAGEMENT ---

    @GetMapping("/trip")
    public String showTripPage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "trip";
    }

    @PostMapping("/trip/create")
    public String createTrip(@RequestParam String tripName,
                             @RequestParam String tripDescription,
                             @RequestParam String startDate,
                             @RequestParam String endDate,
                             HttpSession session, Model model) {
        try {
            User sessionUser = (User) session.getAttribute("loggedInUser");
            if (sessionUser == null) return "redirect:/login";

            User managedUser = userService.getUserById(sessionUser.getUserId());
            if (managedUser == null) return "redirect:/login?error=userNotFound";

            Trip newTrip = new Trip();
            newTrip.setTripName(tripName);
            newTrip.setTripDescription(tripDescription);
            newTrip.setStartDate(java.time.LocalDate.parse(startDate));
            newTrip.setEndDate(java.time.LocalDate.parse(endDate));
            newTrip.setUser(managedUser);

            Trip savedTrip = tripRepository.save(newTrip);
            session.setAttribute("currentTripId", savedTrip.getTripId());

            return "redirect:/map_test";
        } catch (Exception e) {
            // This will print the error in your IntelliJ console
            System.err.println("DATABASE ERROR: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Could not create trip. Database error.");
            return "trip"; // Go back to the trip page instead of the error page
        }
    }

    @GetMapping("/map_test")
    public String showMapPage(HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        model.addAttribute("tripId", session.getAttribute("currentTripId"));
        return "map_test";
    }

    // --- API ENDPOINTS (Combined from your inner RestController) ---

    @PostMapping("/api/phases/add")
    @ResponseBody
    public ResponseEntity<?> addPhase(@RequestBody Phase phase, HttpSession session) {
        // 1. Get current trip ID from session
        Long currentTripId = (Long) session.getAttribute("currentTripId");

        if (currentTripId == null) {
            return ResponseEntity.status(401).body("Error: No active trip found. Please create a trip first.");
        }

        // 2. Find the trip in the database
        Optional<Trip> tripOpt = tripRepository.findById(currentTripId);

        if (tripOpt.isPresent()) {
            // Link the phase to the trip
            phase.setTrip(tripOpt.get());

            // Save and return the phase
            Phase savedPhase = phaseRepository.save(phase);
            return ResponseEntity.ok(savedPhase);
        } else {
            return ResponseEntity.status(404).body("Error: Trip ID " + currentTripId + " not found in database.");
        }
    }
    @GetMapping("/api/phases/all")
    @ResponseBody
    public List<Phase> getAllPhases() {
        return phaseRepository.findAll();

    }

    @GetMapping("/cities/{cityName}")
    public String getCityPage(@PathVariable String cityName,
                              @RequestParam(required = false) Long phaseId,
                              Model model) {
        // Add phaseId to model so the city template (e.g., anuradhapura.html) can use it
        model.addAttribute("phaseId", phaseId);
        return "cities/" + cityName;
    }

    // --- CITY CONTENT VIEWS ---


    @GetMapping("/{cityName}/accommodations")
    public String showCityAccommodations(@PathVariable String cityName,
                                         @RequestParam(required = false) Long phaseId, // Make optional to prevent 400 error
                                         Model model) {
        // If phaseId is missing, you might want to redirect to map or show an error message
        if (phaseId == null) {
            return "redirect:/map_test";
        }

        String key = cityName.toLowerCase();
        if (CITY_RANGES.containsKey(key)) {
            long[] range = CITY_RANGES.get(key);
            List<Accommodation> places = accommodationRepository.findByAccommodationIdBetween(range[0], range[1]);

            model.addAttribute("places", places);
            model.addAttribute("phaseId", phaseId); // This ensures it's available in the HTML
            model.addAttribute("cityName", cityName.substring(0, 1).toUpperCase() + cityName.substring(1));

            return "accommodations_show";
        }
        return "redirect:/";
    }


    @GetMapping("/{cityName}/restaurants")
    public String showCityRestaurants(@PathVariable String cityName,
                                      @RequestParam Long phaseId, // Add this
                                      Model model) {
        String key = cityName.toLowerCase();
        if (RESTAURANT_RANGES.containsKey(key)) {
            long[] range = RESTAURANT_RANGES.get(key);
            List<Restaurant> restaurants = restaurantRepository.findByRestaurantIdBetween(range[0], range[1]);

            model.addAttribute("restaurants", restaurants);
            model.addAttribute("phaseId", phaseId); // Add this
            model.addAttribute("cityName", cityName.substring(0, 1).toUpperCase() + cityName.substring(1).replace("-", " "));
            return "restaurants_show";
        }
        return "redirect:/";
    }

    @GetMapping("/{cityName}/destinations")
    public String showCityDestinations(@PathVariable String cityName,
                                       @RequestParam Long phaseId, // Add this line
                                       Model model) {
        String key = cityName.toLowerCase();
        if (PLACE_RANGES.containsKey(key)) {
            long[] range = PLACE_RANGES.get(key);
            List<Place> places = placeRepository.findByPlaceIdBetween(range[0], range[1]);

            model.addAttribute("destinations", places);
            model.addAttribute("phaseId", phaseId); // Add this line
            model.addAttribute("cityName", cityName.substring(0, 1).toUpperCase() + cityName.substring(1).replace("-", " "));

            return "destinations_show";
        }
        return "redirect:/";
    }

    // --- BOOKING LOGIC ---


    @GetMapping("/accommodation/book")
    public String showBookingForm(@RequestParam Long accId, @RequestParam Long phaseId, Model model) {
        // 1. Fetch the specific hotel details from the DB using the ID
        Accommodation acc = accommodationRepository.findById(accId)
                .orElseThrow(() -> new RuntimeException("Accommodation not found"));

        // 2. Pass these to the booking page
        model.addAttribute("accommodationId", accId);
        model.addAttribute("phaseId", phaseId);
        model.addAttribute("accommodationName", acc.getAccommodationName());

        // 3. Return the booking form HTML
        return "accommodation_book";
    }
    @PostMapping("/accommodation/save")
    public String saveBooking(@RequestParam Long accommodationId,
                              @RequestParam Long phaseId,
                              @RequestParam String accommodationStartTime,
                              @RequestParam String accommodationEndTime) {
        try {
            // 1. Create a new selection object
            AccommodationSelect selection = new AccommodationSelect();

            // 2. Parse the datetime strings from the HTML form
            selection.setAccommodationStartTime(LocalDateTime.parse(accommodationStartTime));
            selection.setAccommodationEndTime(LocalDateTime.parse(accommodationEndTime));

            // 3. Associate with the correct Phase and Accommodation objects
            selection.setPhase(phaseRepository.findById(phaseId)
                    .orElseThrow(() -> new RuntimeException("Phase not found")));
            selection.setAccommodation(accommodationRepository.findById(accommodationId)
                    .orElseThrow(() -> new RuntimeException("Accommodation not found")));

            // 4. Save to the accommodation_select table
            accommodationSelectRepository.save(selection);

            // 5. Redirect back to the summary or planner page
            return "redirect:/trip/summary/" + selection.getPhase().getTrip().getTripId();
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/error";
        }
    }





    // --- DESTINATION BOOKING LOGIC ---

    @GetMapping("/place/book")
    public String showPlaceBookingForm(@RequestParam Long placeId,
                                       @RequestParam Long phaseId,
                                       Model model) {
        // 1. Fetch the specific destination details
        Place place = placeRepository.findById(placeId)
                .orElseThrow(() -> new RuntimeException("Destination not found"));

        // 2. Pass details to the booking page
        model.addAttribute("placeId", placeId);
        model.addAttribute("phaseId", phaseId);
        model.addAttribute("placeName", place.getPlaceName());

        // 3. Return the destination booking HTML
        return "place_book";
    }

    @PostMapping("/place/save")
    public String savePlaceBooking(@RequestParam Long placeId,
                                   @RequestParam Long phaseId,
                                   @RequestParam String startDate,
                                   @RequestParam String endDate) {
        try {
            PlaceSelect selection = new PlaceSelect();

            // Link the specific Place and Phase objects
            selection.setPlace(placeRepository.findById(placeId)
                    .orElseThrow(() -> new RuntimeException("Place not found")));
            selection.setPhase(phaseRepository.findById(phaseId)
                    .orElseThrow(() -> new RuntimeException("Phase not found")));

            // Parse the dates (Since your model uses LocalDate, we parse accordingly)
            // If your HTML uses datetime-local, use LocalDateTime.parse(..).toLocalDate()
            selection.setStartDate(java.time.LocalDateTime.parse(startDate).toLocalDate());
            selection.setEndDate(java.time.LocalDateTime.parse(endDate).toLocalDate());

            placeSelectRepository.save(selection);

            // Redirect to the trip summary
            return "redirect:/trip/summary/" + selection.getPhase().getTrip().getTripId();
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/error";
        }
    }
    // --- RESTAURANT BOOKING LOGIC ---

    @GetMapping("/restaurant/book")
    public String showRestaurantBookingForm(@RequestParam Long resId,
                                            @RequestParam Long phaseId,
                                            Model model) {
        // 1. Fetch restaurant details
        Restaurant restaurant = restaurantRepository.findById(resId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        // 2. Prepare data for the form
        model.addAttribute("restaurantId", resId);
        model.addAttribute("phaseId", phaseId);
        model.addAttribute("restaurantName", restaurant.getRestaurantName());

        return "restaurant_book"; // This matches your first HTML file name
    }

    @PostMapping("/restaurant/save")
    public String saveRestaurantBooking(@RequestParam Long restaurantId,
                                        @RequestParam Long phaseId,
                                        @RequestParam String cameTime,
                                        @RequestParam String endTime) {
        try {
            RestaurantSelect selection = new RestaurantSelect();

            // Find entities
            Restaurant restaurant = restaurantRepository.findById(restaurantId)
                    .orElseThrow(() -> new RuntimeException("Restaurant not found"));
            Phase phase = phaseRepository.findById(phaseId)
                    .orElseThrow(() -> new RuntimeException("Phase not found"));

            selection.setRestaurant(restaurant);
            selection.setPhase(phase);

            // Convert the HTML datetime-local strings to LocalDateTime
            selection.setCameTime(java.time.LocalDateTime.parse(cameTime));
            selection.setEndTime(java.time.LocalDateTime.parse(endTime));

            restaurantSelectRepository.save(selection);

            // Redirect back to the trip summary
            return "redirect:/trip/summary/" + phase.getTrip().getTripId();
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/error";
        }
    }

    @GetMapping("/trip/summary/{tripId}")
    public String showFullPlan(@PathVariable Long tripId, Model model, HttpSession session) {
        // Check login
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";

        Trip trip = tripRepository.findById(tripId).orElse(null);

        if (trip == null) {
            return "redirect:/trip?error=TripNotFound";
        }

        model.addAttribute("trip", trip);
        model.addAttribute("phases", trip.getPhases()); // This lists all phases linked to trip

        return "plan";
    }
    // --- DELETE LOGIC ---

    @PostMapping("/phase/delete")
    public String deletePhase(@RequestParam Long phaseId, @RequestParam Long tripId) {
        phaseRepository.deleteById(phaseId);
        return "redirect:/trip/summary/" + tripId;
    }

    @PostMapping("/accommodation/delete")
    public String deleteAccommodationItem(@RequestParam Long accSelectId, @RequestParam Long tripId) {
        accommodationSelectRepository.deleteById(accSelectId);
        return "redirect:/trip/summary/" + tripId;
    }

    @PostMapping("/place/delete-item")
    public String deletePlaceItem(@RequestParam Long placeSelectId, @RequestParam Long tripId) {
        placeSelectRepository.deleteById(placeSelectId);
        return "redirect:/trip/summary/" + tripId;
    }

    @PostMapping("/restaurant/delete-item")
    public String deleteRestaurantItem(@RequestParam Long restaurantSelectId, @RequestParam Long tripId) {
        restaurantSelectRepository.deleteById(restaurantSelectId);
        return "redirect:/trip/summary/" + tripId;
    }
}