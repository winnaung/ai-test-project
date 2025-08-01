package com.irrahub.duhd.mainapi;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication
public class DuhdApplication {

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(DuhdApplication.class);
		Environment env = app.run(args).getEnvironment();
        log.info("Running with profiles: {}", Arrays.toString(env.getActiveProfiles()));
	}

}
