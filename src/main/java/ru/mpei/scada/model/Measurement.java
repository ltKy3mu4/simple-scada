package ru.mpei.scada.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class Measurement {

    private String equipmentID;
    private MeasurementType type;
    private double value;

    public Measurement(String equipmentID, MeasurementType type, double value) {
        this.equipmentID = equipmentID;
        this.type = type;
        this.value = value;
    }

    public Measurement() {
    }

    public String getEquipmentID() {
        return equipmentID;
    }

    public void setEquipmentID(String equipmentID) {
        this.equipmentID = equipmentID;
    }

    public MeasurementType getType() {
        return type;
    }

    public void setType(MeasurementType type) {
        this.type = type;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }
}
