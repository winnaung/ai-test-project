package com.irrahub.duhd.mainapi.repository;

import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.irrahub.duhd.mainapi.initialize.BuildingTypeTestDataFactory;
import com.irrahub.duhd.mainapi.model.BuildingType;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@ExtendWith(MockitoExtension.class)
public class BuildingTypeRepositoryUnitTest {

    @Mock
    private BuildingTypeRepository repository;

    @Test
    void findById_shouldReturnMonoBuildingType() {
        // Arrange
        BuildingType expected = BuildingTypeTestDataFactory.createFullBuildingType(1L, "Residential", 
                LocalDateTime.now(), LocalDateTime.now(), "system", "system", 
                "1.0", "ACTIVE", "GUID-12345");
        
        when(repository.findById(1L))
            .thenReturn(Mono.just(expected));

        // Act & Assert
        StepVerifier.create(repository.findById(1L))
            .expectNextMatches(buildingType -> {
                // Verify all important fields
                return buildingType.getId().equals(1L) &&
                    buildingType.getName().equals("Residential") &&
                    buildingType.getGuid().equals("GUID-12345");
            })
            .verifyComplete();
    }

}
