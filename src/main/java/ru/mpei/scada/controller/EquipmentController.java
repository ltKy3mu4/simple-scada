package ru.mpei.scada.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mpei.scada.model.Equipment;
import ru.mpei.scada.model.Measurement;
import ru.mpei.scada.service.EquipmentService;
import ru.mpei.scada.service.MeasurementsService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService service;

    @PostMapping(value = "/equipment/")
    public ResponseEntity<Void> save(@RequestBody Equipment dto){
        service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping(value = "/equipment/{eqId}")
    public ResponseEntity<Equipment> getForEquipment(@PathVariable("eqId") String equipmentId){
        return ResponseEntity.ok(service.getWithMeasurements(equipmentId));
    }
}
