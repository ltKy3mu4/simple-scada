package ru.mpei.scada.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.mpei.scada.model.domain.Equipment;

@Repository
public interface PersistentEquipmentRepo extends JpaRepository<Equipment, Long> {
}
