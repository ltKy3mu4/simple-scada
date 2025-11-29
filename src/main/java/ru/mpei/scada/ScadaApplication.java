package ru.mpei.scada;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import ru.mpei.scada.service.MeasurementsService;

@SpringBootApplication
public class ScadaApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(ScadaApplication.class, args);
		MeasurementsService bean = run.getBean(MeasurementsService.class);
		System.out.println();
	}

}
