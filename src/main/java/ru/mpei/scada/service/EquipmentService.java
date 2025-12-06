package ru.mpei.scada.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mpei.scada.model.domain.Equipment;
import ru.mpei.scada.model.domain.Measurement;
import ru.mpei.scada.model.dto.EquipmentDto;
import ru.mpei.scada.model.dto.MeasurementDto;
import ru.mpei.scada.model.exception.ScadaException;
import ru.mpei.scada.repository.PersistentEquipmentRepo;
import ru.mpei.scada.repository.PersistentMeasurementRepo;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@AllArgsConstructor
public class EquipmentService {


    private final PersistentEquipmentRepo equipmentRepo;
    private final PersistentMeasurementRepo measurementRepo;

    public EquipmentDto getWithMeasurements(Long equipmentId){

        Optional<Equipment> eqOp = equipmentRepo.findById(equipmentId);
        if(eqOp.isEmpty()){
            log.warn("Equipment with id {} not found", equipmentId);
            throw new ScadaException("Equipment this such id "+equipmentId+" not found");
        }
        List<Measurement> allForEquipment = measurementRepo.findByEquipmentId(equipmentId);

        List<MeasurementDto> mDtos = allForEquipment.stream().map(e -> new MeasurementDto(e.getId(), e.getType(), e.getValue())).toList();

        EquipmentDto dto = new EquipmentDto(eqOp.get().getId(), eqOp.get().getDescription(),mDtos );

        log.info("returned equipment with measurements: {}", dto);
        return dto;
    }

    public void save(EquipmentDto dto){
        Equipment e= new Equipment(null , dto.getDescription());
        Equipment save = equipmentRepo.save(e);
        log.info("saved: {}", save);
    }


}
