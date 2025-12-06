package ru.mpei.scada.model.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EquipmentDto {
    private Long id;
    private String description;
    private List<MeasurementDto> measurements;
}
