package ru.mpei.scada.service;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.mpei.scada.model.Measurement;
import ru.mpei.scada.repository.InmemoryMeasurementsRepo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MeasurementsService {

    Logger log = LoggerFactory.getLogger(MeasurementsService.class);

    @Autowired
    public MeasurementsService(InmemoryMeasurementsRepo repo) {
        this.repo = repo;
    }

    private final InmemoryMeasurementsRepo repo;

    public void save(Measurement m){
        if (m.getValue() < 0){
            log.error("Value cannot be null and will no be saved");
            throw new RuntimeException("Bad value of measurements");
        }
        repo.save(m);
    }

    public List<Measurement> getAllForEquipment(String equipmentId){
        return repo.getAllForEquipment(equipmentId);
    }

}
