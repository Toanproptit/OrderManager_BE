package org.example.table.service;

import org.example.table.model.Customer;
import org.example.table.model.Reservation;
import org.example.table.repository.CustomerRepository;
import org.example.table.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final CustomerService customerService;
    public ReservationService(ReservationRepository reservationRepository ,CustomerService customerService) {
        this.reservationRepository = reservationRepository;
        this.customerService = customerService;
    }
    public List<Reservation> findAll(){
        return reservationRepository.findAll();
    }
    public Reservation findById(Long id){
        return reservationRepository.findById(id).orElse(null);
    }
    public Reservation create(Long customerId,Reservation reservation){
        Customer customer = customerService.findById(customerId);
        reservation.setCustomer(customer);
        customer.addReservation(reservation);
        return reservationRepository.save(reservation);
    }
    public Reservation update(Long id,Reservation reservation){
        Reservation oldReservation = findById(id);
        oldReservation.setEndTime(reservation.getEndTime());
        oldReservation.setStartTime(reservation.getStartTime());
        return reservationRepository.save(oldReservation);
    }
    public void deleteById(Long id){
        reservationRepository.deleteById(id);
    }
}
