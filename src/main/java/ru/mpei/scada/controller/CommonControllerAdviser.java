package ru.mpei.scada.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.mpei.scada.model.exception.ScadaException;

@Slf4j
@RestControllerAdvice
public class CommonControllerAdviser {

    @ExceptionHandler(ScadaException.class)
    public ResponseEntity<Void> handleScadaException(ScadaException e){
        log.warn("Exception occurred ",e);
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Void> handleScadaException(Exception e){
        log.error("Unhandled Exception occurred ",e);
        return ResponseEntity.internalServerError().build();
    }

}
