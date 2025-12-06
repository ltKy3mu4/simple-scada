package ru.mpei.scada.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.mpei.scada.model.Equipment;
import ru.mpei.scada.model.Measurement;
import ru.mpei.scada.model.exception.ScadaException;
import ru.mpei.scada.repository.InmemoryEquipmentRepo;
import ru.mpei.scada.repository.InmemoryMeasurementsRepo;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@AllArgsConstructor
public class EquipmentService {

    private final InmemoryEquipmentRepo equipmentRepo;
    private final InmemoryMeasurementsRepo measRepo;

    public Equipment getWithMeasurements(String equipmentId){

        Optional<Equipment> eqOp = equipmentRepo.getById(equipmentId);
        if(eqOp.isEmpty()){
            log.warn("Equipment with id {} not found", equipmentId);
            throw new ScadaException("Equipment this such id "+equipmentId+" not found");
        }
        List<Measurement> allForEquipment = measRepo.getAllForEquipment(equipmentId);
        Equipment equipment = eqOp.get();
        equipment.setMeasurements(allForEquipment);
        log.info("returned equipment with measurements: {}", equipment);
        return equipment;
    }

    public void save(Equipment e){
        equipmentRepo.save(e);
    }


}
