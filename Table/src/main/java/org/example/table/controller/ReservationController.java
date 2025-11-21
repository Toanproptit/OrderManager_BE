package org.example.table.controller;

import org.example.table.model.Customer;
import org.example.table.model.Reservation;
import org.example.table.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReservationController {
    private final ReservationService reservationService;
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }
    @GetMapping("/reservations")
    public List<Reservation> findAll(){
        return reservationService.findAll();
    }
    @GetMapping("/reservations/{id}")
    public Reservation findById(@PathVariable Long id){
        return reservationService.findById(id);
    }


//    @PostMapping("/customers/{customerId}/reservations")
//    public ResponseEntity<Reservation> create(
//            @PathVariable Long customerId,
//            @RequestBody Reservation reservation) {
//
//        // Gọi Service để tạo Reservation và kết nối nó với CustomerID
//        Reservation savedReservation = reservationService.create(customerId, reservation);
//
//        // Trả về đối tượng đã tạo cùng trạng thái 201 CREATED
//        return new ResponseEntity<>(savedReservation, HttpStatus.CREATED);
//    }
    @PostMapping("/customers/{customerId}/reservations")
    public Reservation create(
            @PathVariable Long customerId,
            @RequestBody Reservation reservation) {
        return   reservationService.create(customerId, reservation);
    }

    @PutMapping("/reservations/{id}")
    public Reservation update(@PathVariable Long id, @RequestBody Reservation reservation){
        return reservationService.update(id, reservation);
    }
    @DeleteMapping("/reservations/{id}")
    public void delete(@PathVariable Long id){
        reservationService.deleteById(id);
    }
}
