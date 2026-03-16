package com.pilotes.pilotes_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pilotes.pilotes_app.dto.UserDTO;
import com.pilotes.pilotes_app.resquest.SaveOrderRequest;
import com.pilotes.pilotes_app.service.PilotesServiceImpl;

import jakarta.validation.Valid;

/**
 * REST controller that exposes the Pilotes API endpoints.
 *
 * <p>All routes are prefixed with {@code /api/pilotes}.</p>
 *
 * @author Pilotes Team
 */
@RestController
@RequestMapping("/api/pilotes")
public class PilotesController {

    /** Service layer that contains the business logic for pilotes operations. */
    @Autowired
    private PilotesServiceImpl pilotesServiceImpl;

    /**
     * Returns all registered users together with their orders.
     *
     * @return HTTP 200 with a list of {@link UserDTO}
     */
    @GetMapping("/getAll")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(pilotesServiceImpl.getAllUsers());
    }

    /**
     * Creates a new order for the given user.
     *
     * <p>The order total is calculated automatically based on the number of pilotes.
     * The order status is set to {@code true} and reverted to {@code false} after 15 seconds.</p>
     *
     * @param saveOrderRequest validated request body containing userId, deliveryAddress
     *                         and numberOfPilotes
     * @return HTTP 200 with no body
     */
    @PostMapping("/saveOrder")
    public ResponseEntity<?> saveOrder(@Valid @RequestBody SaveOrderRequest saveOrderRequest) {
        pilotesServiceImpl.saveOrder(saveOrderRequest);
        return ResponseEntity.ok(null);
    }

    /**
     * Returns all users whose name contains the given substring (case-sensitive).
     *
     * @param name substring to search for inside user names
     * @return HTTP 200 with a list of matching {@link UserDTO}
     */
    @GetMapping("/containsName/{name}")
    public ResponseEntity<List<UserDTO>> findByNameContains(@PathVariable String name) {
        return ResponseEntity.ok(pilotesServiceImpl.findByNameContains(name));
    }

    /**
     * Returns all users whose name starts with the given prefix (case-sensitive).
     *
     * @param name prefix to match at the beginning of user names
     * @return HTTP 200 with a list of matching {@link UserDTO}
     */
    @GetMapping("/startsWithName/{name}")
    public ResponseEntity<List<UserDTO>> findByNameStartWith(@PathVariable String name) {
        return ResponseEntity.ok(pilotesServiceImpl.findByNameStarsWith(name));
    }
}
