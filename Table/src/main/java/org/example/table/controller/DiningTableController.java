package org.example.table.controller;

import org.example.table.model.DiningTable;
import org.example.table.service.DiningTableService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class DiningTableController {

    private final DiningTableService diningTableService;
    public DiningTableController(DiningTableService diningTableService) {
        this.diningTableService = diningTableService;
    }

    @GetMapping
    public List<DiningTable> findAll(){
        return diningTableService.findAll();
    }
    @GetMapping("/diningTable/{id}")
    public DiningTable getById(@PathVariable Long id){
        return diningTableService.findById(id);
    }

    @PostMapping("/detailReservation/{detailReservationId}/diningTables")
    public DiningTable create(@PathVariable Long detailReservationId,@RequestBody DiningTable diningTable){
        return diningTableService.create(detailReservationId,diningTable);
    }
    @PutMapping("/diningTable/{id}")
    public DiningTable update(@PathVariable Long id, @RequestBody DiningTable diningTableEntity){
        return diningTableService.update(id, diningTableEntity);
    }

    @DeleteMapping("/diningTable/{id}")
    public String deleteById(@PathVariable Long id){
        diningTableService.delete(id);
        return "delete table with " + id;
    }

}
