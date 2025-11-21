package org.example.table.controller;


import org.example.table.model.DetailReservation;
import org.example.table.service.DetailReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DetailReservationController {
    private final DetailReservationService detailReservationService;

    public DetailReservationController(DetailReservationService detailReservationService) {
        this.detailReservationService = detailReservationService;
    }

    @GetMapping("/detailReservation")
    public List<DetailReservation> findAll() {
        return detailReservationService.findAll();
    }

    @GetMapping("/detailReservation/{id}")
    public DetailReservation findById(@PathVariable Long id) {
        return detailReservationService.findById(id);
    }

    @PostMapping("/reservation/{reservationId}/detailReservations")
    public DetailReservation save(@PathVariable Long reservationId,@RequestBody DetailReservation detailReservation) {
        return detailReservationService.create(reservationId,detailReservation);
    }



    @DeleteMapping("/detailReservation/{id}")
    public void deleteById(@PathVariable Long id) {
        detailReservationService.delete(id);
    }
}
