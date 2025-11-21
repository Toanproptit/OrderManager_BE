package org.example.table.service;


import org.example.table.model.DetailReservation;
import org.example.table.model.DiningTable;
import org.example.table.repository.DiningTableRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiningTableService {

    private final DiningTableRepository repositoryTable;
    private final DetailReservationService detailReservationService;
    public DiningTableService(DiningTableRepository repositoryTable, DetailReservationService detailReservationService) {
        this.repositoryTable = repositoryTable;
        this.detailReservationService = detailReservationService;
    }

    public List<DiningTable> findAll() {
        return repositoryTable.findAll();
    }
    public DiningTable findById(Long id) {
        return repositoryTable.findById(id).orElse(null);
    }
    public DiningTable create(Long id,DiningTable diningTableEntity) {
        DetailReservation detailReservation = detailReservationService.findById(id);
        detailReservation.addDiningTable( diningTableEntity );
        diningTableEntity.setDetailReservation( detailReservation );
        return repositoryTable.save(diningTableEntity);
    }
    public DiningTable update(Long id, DiningTable newDiningTable) {
        DiningTable oldDiningTableEntity = findById(id);

        oldDiningTableEntity.setName(newDiningTable.getName());
        oldDiningTableEntity.setDescription(newDiningTable.getDescription());
        oldDiningTableEntity.setMaxGuests(newDiningTable.getMaxGuests());

        return repositoryTable.save(oldDiningTableEntity);
    }
    public void delete(Long id) {
        repositoryTable.deleteById(id);
    }

}
