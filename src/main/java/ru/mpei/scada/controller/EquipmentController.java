package ru.mpei.scada.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mpei.scada.model.domain.Equipment;
import ru.mpei.scada.model.dto.EquipmentDto;
import ru.mpei.scada.service.EquipmentService;

@RestController
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService service;

    @PostMapping(value = "/equipment/")
    public ResponseEntity<Void> save(@RequestBody EquipmentDto dto){
        service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping(value = "/equipment/{eqId}")
    public ResponseEntity<EquipmentDto> getForEquipment(@PathVariable("eqId") Long equipmentId){
        return ResponseEntity.ok(service.getWithMeasurements(equipmentId));
    }
}
