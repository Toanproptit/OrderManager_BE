package org.example.table.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "detail_reservations")
public class DetailReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    @OneToMany(
            mappedBy = "detailReservation",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonIgnore
    private Set<DiningTable> diningTables = new HashSet<>();

    public void addDiningTable(DiningTable diningTable) {
        diningTables.add(diningTable);
        diningTable.setDetailReservation(this);
    }

    public void removeDiningTable(DiningTable diningTable) {
        diningTables.remove(diningTable);
        diningTable.setDetailReservation(null);
    }
}
