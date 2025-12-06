package ru.mpei.scada.model.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mpei.scada.model.MeasurementType;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MeasurementDto {
    private Long id;
    private MeasurementType type;
    private double value;
}
