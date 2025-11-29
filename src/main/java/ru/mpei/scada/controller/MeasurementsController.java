package ru.mpei.scada.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.mpei.scada.model.Measurement;
import ru.mpei.scada.service.MeasurementsService;

import java.util.List;

@RestController
public class MeasurementsController {

    @Autowired
    public MeasurementsController(MeasurementsService service) {
        this.measurementsService = service;
    }

    private final MeasurementsService measurementsService;

    @PostMapping(value = "/measurements/")
    public void save(@RequestBody Measurement dto, @RequestHeader("Lol-Auth") String header){
        measurementsService.save(dto);
    }

    @GetMapping(value = "/measurements/{eqId}")
    public List<Measurement> getForEquipment(@PathVariable("eqId") String equipmentId){
        return measurementsService.getAllForEquipment(equipmentId);
    }

    @GetMapping(value = "/measurements/")
    public List<Measurement> getForEquipment2(@RequestParam("equipmentId") String equipmentId){
        return measurementsService.getAllForEquipment(equipmentId);
    }

}
