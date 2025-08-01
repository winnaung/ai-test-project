package com.irrahub.duhd.mainapi.service;

import com.irrahub.duhd.mainapi.dto.BuildingTypeDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BuildingTypeService {
    Mono<BuildingTypeDTO> findById(Long id);
    Flux<BuildingTypeDTO> findAll();
    Mono<Void> deleteById(Long id);
    Mono<BuildingTypeDTO> save(BuildingTypeDTO dto, String username);
    Mono<BuildingTypeDTO> findByGuid(String guid);
    Flux<BuildingTypeDTO> findByName(String name);
    Flux<BuildingTypeDTO> findByStatus(Boolean status);
    // BuildingTypeDTO convertToDTO(BuildingType buildingType);
    // BuildingType convertToEntity(BuildingTypeDTO dto);
}
