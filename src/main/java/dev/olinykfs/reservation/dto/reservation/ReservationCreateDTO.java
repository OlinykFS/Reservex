package dev.olinykfs.reservation.dto.reservation;

public record ReservationCreateDTO(
        String reservationName,
        String reservationDate
) {
}
