package ru.mpei.scada.repository;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import ru.mpei.scada.model.Equipment;
import ru.mpei.scada.model.Measurement;

import java.util.*;

@Slf4j
@Repository
public class InmemoryEquipmentRepo {

    private final Map<String, Equipment> store = new HashMap<>();

    public void save(Equipment e){
        if (!store.containsKey(e.getId())){
            store.put(e.getId(), e);
            log.info("saved new equipment {}",e);
        } else {
            //implement update logic
            log.info("updated equipment {}", e);
            Equipment equipment = store.get(e.getId());
            equipment.setDescription(e.getDescription());
        }
    }

    public Optional<Equipment> getById(String equipmentId){
        return Optional.ofNullable(store.get(equipmentId));
    }

    public boolean delete(String equipmentId){
        Equipment remove = store.remove(equipmentId);
        return remove != null;
    }

}
