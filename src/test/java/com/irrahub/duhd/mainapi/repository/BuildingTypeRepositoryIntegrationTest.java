package com.irrahub.duhd.mainapi.repository;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.autoconfigure.data.r2dbc.DataR2dbcTest;

@DataR2dbcTest
class BuildingTypeRepositoryIntegrationTest {

    // @Autowired
    // private BuildingTypeRepository repository;

    @BeforeEach
    public void setup() {
        // This method is used to set up the repository before each test
        // It can be used to initialize any required data or mock behaviors
    }

    // @Test
    // void findById_shouldReturnMonoBuildingType() {
    //     // Arrange
    //     // BuildingType type1 = BuildingTypeTestDataFactory.createBuildingType("Residential");
    //     // BuildingType type2 = BuildingTypeTestDataFactory.createBuildingType("Hospital");
    //     // repository.saveAll(Flux.just(type1, type2))
    //     //         .thenMany(repository.findById(1L))
    //     //         .as(StepVerifier::create)
    //     //         .expectNextCount(1)
    //     //         .verifyComplete();

    // }
}
