package com.irrahub.duhd.mainapi.repository;

import org.springframework.data.r2dbc.repository.R2dbcRepository;

import com.irrahub.duhd.mainapi.model.BuildingType;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BuildingTypeRepository extends R2dbcRepository<BuildingType, Long>  {
    Flux<BuildingType> findByName(String name);
    Flux<BuildingType> findByStatus(Boolean status);
    Mono<Void> deleteById(Long id);
    Mono<BuildingType> findByGuid(String guid);
    
    Mono<BuildingType> findById(Long id);
}

