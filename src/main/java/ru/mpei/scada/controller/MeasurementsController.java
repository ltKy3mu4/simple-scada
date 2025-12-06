package ru.mpei.scada.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.mpei.scada.model.domain.Measurement;
import ru.mpei.scada.model.dto.MeasurementDto;
import ru.mpei.scada.service.MeasurementsService;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class MeasurementsController {

    private final MeasurementsService measurementsService;

    @PostMapping(value = "/measurements/{equipment_id}")
    public void save(@PathVariable Long equipment_id, @RequestBody MeasurementDto dto){
        measurementsService.save(equipment_id, dto);
    }

    @GetMapping(value = "/measurements/{eqId}")
    public List<MeasurementDto> getForEquipment(@PathVariable("eqId") Long equipmentId){
        return measurementsService.getAllForEquipment(equipmentId);
    }

    @GetMapping(value = "/measurements/")
    public List<MeasurementDto> getForEquipment2(@RequestParam("equipmentId") Long equipmentId){
        return measurementsService.getAllForEquipment(equipmentId);
    }

}
