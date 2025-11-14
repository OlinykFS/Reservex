package dev.olinykfs.reservation.services;

import dev.olinykfs.reservation.dto.reservation.ReservationCreateDTO;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {

    public String getReservationById(String reservationId) {
        return "Reservation";
    }

    public ReservationCreateDTO createReservation() {
        return new ReservationCreateDTO("", "");
    }
}
