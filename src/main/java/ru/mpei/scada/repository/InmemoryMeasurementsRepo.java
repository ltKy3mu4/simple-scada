package ru.mpei.scada.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import ru.mpei.scada.model.Measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//@Repository
public class InmemoryMeasurementsRepo {

    Logger log = LoggerFactory.getLogger(InmemoryMeasurementsRepo.class);

    private final Map<String, List<Measurement>> store = new HashMap<>();

    public void save(Measurement m){
        if (!store.containsKey(m.getEquipmentID())){
            store.put(m.getEquipmentID(), new ArrayList<>());
        }
        store.get(m.getEquipmentID()).add(m);
    }

    public List<Measurement> getAllForEquipment(String equipmentId){
        List<Measurement> result = store.get(equipmentId);
        if (result == null){
            return new ArrayList<>();
        } else {
            return result;
        }
    }

    public void initialize(){
        log.info("Measurements repo configured");
    }
}
