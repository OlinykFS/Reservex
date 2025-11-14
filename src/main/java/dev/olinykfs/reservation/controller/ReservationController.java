package dev.olinykfs.reservation.controller;

import dev.olinykfs.reservation.services.ReservationService;
import dev.olinykfs.reservation.dto.reservation.ReservationCreateDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/{reservationId}")
    public String getReservationById(@PathVariable String reservationId) {
        System.out.printf("getReservationById %s\n", reservationId);
        return reservationService.getReservationById(reservationId);
    }

    @PostMapping("/create-reservation")
    public ReservationCreateDTO createReservation() {
        return reservationService.createReservation();
    }
}
