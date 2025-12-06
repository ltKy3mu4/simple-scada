package ru.mpei.scada.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.mpei.scada.model.domain.Equipment;
import ru.mpei.scada.model.domain.Measurement;
import ru.mpei.scada.model.dto.MeasurementDto;
import ru.mpei.scada.model.exception.ScadaException;
import ru.mpei.scada.repository.PersistentEquipmentRepo;
import ru.mpei.scada.repository.PersistentMeasurementRepo;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class MeasurementsService {


    private final PersistentEquipmentRepo equipmentRepo;
    private final PersistentMeasurementRepo measurementRepo;

    public void save(Long equipmentId, MeasurementDto dto){
        if (dto.getValue() < 0){
            log.error("Value cannot be null and will no be saved");
            throw new RuntimeException("Bad value of measurements");
        }

        Measurement m = new Measurement(0L ,equipmentId, dto.getType(), dto.getValue());

        Measurement save = measurementRepo.save(m);
        log.info("saved : {}", save);
    }

    public List<MeasurementDto> getAllForEquipment(Long equipmentId){
        return measurementRepo.findByEquipmentId(equipmentId).stream().map(m -> new MeasurementDto(m.getId(), m.getType(), m.getValue())).toList();
    }

}
