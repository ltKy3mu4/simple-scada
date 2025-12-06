package ru.mpei.scada.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@RequiredArgsConstructor
public class MeasurementsService {

    private final InmemoryMeasurementsRepo repo;
    private final InmemoryEquipmentRepo equipmentRepo;

    public void save(Measurement m){
        if (m.getValue() < 0){
            log.error("Value cannot be null and will no be saved");
            throw new RuntimeException("Bad value of measurements");
        }

        Optional<Equipment> equipment = equipmentRepo.getById(m.getEquipmentID());
        if (equipment.isEmpty()){
            log.error("cannot save measurement for non existing equipment {}", m);
            throw new ScadaException("Cannot save measurement cause equipment nof found");
        }

        repo.save(m);
    }

    public List<Measurement> getAllForEquipment(String equipmentId){
        return repo.getAllForEquipment(equipmentId);
    }

}
