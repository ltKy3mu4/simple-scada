package ru.mpei.scada.model.exception;

public class ScadaException extends RuntimeException {
    public ScadaException(String message) {
        super(message);
    }
}
