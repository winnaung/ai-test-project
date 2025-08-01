package com.irrahub.duhd.mainapi.initialize;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.irrahub.duhd.mainapi.model.BuildingType;
import com.irrahub.duhd.mainapi.repository.BuildingTypeRepository;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;

@Component
@Profile("!test")
@Slf4j
public class BuildingTypeInitializer implements CommandLineRunner {

    @Autowired
    private BuildingTypeRepository buildingTypeRepository;

    public void run(String... args) {
        initialDataSetup();
    }

    public List<BuildingType> getBuildingTypes() {
        return List.of(
            new BuildingType("Residential", null, 3),
            new BuildingType( "Commercial", null,3),
            new BuildingType("Industrial", null, 3)
        );
    }

    private void initialDataSetup() {
        buildingTypeRepository.deleteAll()
            .thenMany(Flux.fromIterable(getBuildingTypes()))
            .flatMap(buildingTypeRepository::save)
            .thenMany(buildingTypeRepository.findAll())
            .subscribe(buildingType -> {
                log.info("Building Type Inserted from CommandLineRunner " + buildingType);
            });
    }
}

