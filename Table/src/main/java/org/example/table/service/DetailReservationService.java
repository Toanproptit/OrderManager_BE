package org.example.table.service;

import org.example.table.model.DetailReservation;
import org.example.table.model.Reservation;
import org.example.table.repository.DetailReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetailReservationService {
    private final DetailReservationRepository detailReservationRepository;
    private final ReservationService reservationService;
    public DetailReservationService(DetailReservationRepository detailReservationRepository,ReservationService reservationService) {
        this.detailReservationRepository = detailReservationRepository;
        this.reservationService = reservationService;
    }

    public List<DetailReservation> findAll(){
        return detailReservationRepository.findAll();
    }
    public DetailReservation findById(Long id){
        return detailReservationRepository.findById(id).orElse(null);
    }
    public DetailReservation create(Long reservation_id,DetailReservation detailReservation){
        Reservation reservation = reservationService.findById(reservation_id);
        reservation.addDetaiReservations(detailReservation);
        detailReservation.setReservation(reservation);
        return detailReservationRepository.save(detailReservation);
    }
    public DetailReservation update(Long id, DetailReservation detailReservation){
        DetailReservation oldDetailReservation = findById(id);
        return detailReservationRepository.save(oldDetailReservation);
    }
    public void delete(Long id){
        detailReservationRepository.deleteById(id);
    }
}
