package org.example.table.repository;

import org.example.table.model.DetailReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailReservationRepository extends JpaRepository<DetailReservation, Long> {
}
