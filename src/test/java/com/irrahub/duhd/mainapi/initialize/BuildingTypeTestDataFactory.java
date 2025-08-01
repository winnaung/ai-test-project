package com.irrahub.duhd.mainapi.initialize;

import java.time.LocalDateTime;

import com.irrahub.duhd.mainapi.model.BuildingType;

public class BuildingTypeTestDataFactory {
    public static BuildingType createBuildingType(String name) {
        BuildingType buildingType = new BuildingType();
        buildingType.setName(name);
        return buildingType;
    }

    public static BuildingType createFullBuildingType(Long id, String name, LocalDateTime createdAt, 
                LocalDateTime updatedAt, String createdBy, String updatedBy, String version, 
                String status, String GUID) {
        BuildingType buildingType = new BuildingType();
        buildingType.setId(id);
        buildingType.setName(name);
        buildingType.setCreatedAt(createdAt);
        buildingType.setUpdatedAt(updatedAt);
        buildingType.setCreatedBy(createdBy);
        buildingType.setUpdatedBy(updatedBy);
        buildingType.setVersion(version);     
        buildingType.setStatus(status);
        buildingType.setGuid(GUID);

        return buildingType;
    }
}
