package com.dsbd.project.controller;

import com.dsbd.project.dto.ReceiptDTO;
import com.dsbd.project.entity.Trip;
import com.dsbd.project.entity.User;
import com.dsbd.project.exception.InsufficientCreditException;
import com.dsbd.project.service.ProjectUserService;
import com.dsbd.project.service.TripService;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize; // Nuovo
import org.springframework.security.core.annotation.AuthenticationPrincipal; // Nuovo
import org.springframework.security.core.userdetails.UserDetails; // Nuovo
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "")
public class TripController {

    @Autowired
    private TripService tripService;

    @Autowired
    private ProjectUserService userService;

    // POST /trips - Crea una nuova corsa (SOLO ADMIN)
    @PostMapping(path = "/trips")
    @PreAuthorize("hasRole('ADMIN')") // Requisito di sicurezza: solo ADMIN
    public ResponseEntity<Trip> addTrip(@RequestBody Trip trip) {
        return new ResponseEntity<>(tripService.addTrip(trip), HttpStatus.CREATED);
    }

    // GET /trips - Elenca le corse (PUBBLICO)
    @GetMapping(path = "/trips")
    public ResponseEntity<List<Trip>> getTrips(
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) String destination) {

        List<Trip> trips = tripService.searchTrips(origin, destination);
        return ResponseEntity.ok(trips);
    }

    // POST /trips/{tripId}/buy - Acquisto corsa (AUTENTICATO)
    @PostMapping(path = "/trips/{tripId}/buy")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> buyTrip(@PathVariable Integer tripId, @AuthenticationPrincipal UserDetails userDetails) {

        // Recuperiamo l'ID dell'utente autenticato dal contesto di sicurezza
        Optional<User> optionalUser = userService.getByEmail(userDetails.getUsername());

        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Utente non autenticato o non trovato.");
        }

        Integer userId = optionalUser.get().getId();

        try {
            // Eseguiamo l'acquisto: carica la trip e scala il credito se sufficiente
            Optional<Trip> optionalTrip = tripService.findById(tripId);
            if (optionalTrip.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Corsa non trovata.");
            }

            Trip trip = optionalTrip.get();

            User user = optionalUser.get();
            BigDecimal price = trip.getPrice();
            if (user.getCredit().compareTo(price) < 0) {
                throw new InsufficientCreditException("Credito insufficiente per acquistare la corsa.");
            }

            user.setCredit(user.getCredit().subtract(price));
            userService.save(user);

            ReceiptDTO receipt = new ReceiptDTO(user.getId(), trip.getId(), price, user.getCredit());
            return ResponseEntity.ok(receipt);
        } catch (InsufficientCreditException e) {
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}