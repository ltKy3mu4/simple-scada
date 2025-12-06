package ru.mpei.scada.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.mpei.scada.model.domain.Measurement;

import java.util.List;

@Repository
public interface PersistentMeasurementRepo extends JpaRepository<Measurement, Long> {

    @Query("select m from Measurement m where m.equipmentId = :eqId")
    List<Measurement> findByEquipmentId(@Param("eqId") Long equipmentId);

    //получить измерение для заднного equipmentId и type


}
