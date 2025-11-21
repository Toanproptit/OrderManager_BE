package org.example.table.model;


import jakarta.persistence.*;

@Entity
@jakarta.persistence.Table(name = "tables")
public class DiningTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private int maxGuests;

    public DiningTable() {
    }
    public DiningTable(String name, String description, int maxGuests) {
        this.name = name;
        this.description = description;
        this.maxGuests = maxGuests;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMaxGuests() {
        return maxGuests;
    }

    public void setMaxGuests(int maxGuests) {
        this.maxGuests = maxGuests;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "detail_reservation_id", nullable = false)
    private  DetailReservation detailReservation;

    public void setDetailReservation(DetailReservation detailReservation) {
        this.detailReservation = detailReservation;
    }
}
