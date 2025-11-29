package ru.mpei.scada.config;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.mpei.scada.repository.InmemoryMeasurementsRepo;

@Configuration
public class AppConfig {

    @Bean
    public InmemoryMeasurementsRepo repo(){
        InmemoryMeasurementsRepo r = new InmemoryMeasurementsRepo();
        r.initialize();
        return r;
    }

    @Bean
    public ObjectMapper mapper(){
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return mapper;
    }
}
