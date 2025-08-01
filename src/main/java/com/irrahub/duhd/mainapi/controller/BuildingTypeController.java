package com.irrahub.duhd.mainapi.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.irrahub.duhd.mainapi.dto.BuildingTypeDTO;
import com.irrahub.duhd.mainapi.service.impl.BuildingTypeServiceImpl;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/building-types")
@RequiredArgsConstructor
public class BuildingTypeController {
    private final BuildingTypeServiceImpl buildingTypeService;

    @GetMapping("/{id}")
    public Mono<ResponseEntity<BuildingTypeDTO>> findById(@PathVariable Long id) {
        log.debug("Fetching BuildingType with id: {}", id);
        return buildingTypeService.findById(id)
            .map(ResponseEntity::ok)
            .switchIfEmpty(Mono.just(ResponseEntity.notFound().build()))
            .doOnSubscribe(s -> log.debug("Fetching building type {}", id, s))
            .doOnError(e -> log.error("Failed to fetch building type {}", id, e));
    }

    @GetMapping
    public Flux<BuildingTypeDTO> findAll() {
        //return buildingTypeService.findAll();
        return buildingTypeService.findAll()
            .doOnSubscribe(sub -> log.debug("Starting to fetch all BuildingTypes {}", sub))
            .doOnNext(dto -> log.debug("Processing BuildingType: {}", dto.getId()))
            .doOnComplete(() -> log.debug("Completed fetching all BuildingTypes"))
            .doOnError(e -> log.error("Error fetching BuildingTypes: {}", e.getMessage()))
            .onErrorResume(e -> {
                log.error("Failed to retrieve BuildingTypes", e);
                return Flux.error(new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, 
                    "Failed to retrieve building types", 
                    e
                ));
            });
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ResponseEntity<BuildingTypeDTO>> create(@RequestBody BuildingTypeDTO dto, 
                                      @RequestHeader("X-Username") String username) {
        log.info("Creating BuildingType with type: {}", dto.getName());
        return buildingTypeService.save(dto, username)
                .map(createdDto -> ResponseEntity
                    .created(URI.create("/building-types/" + createdDto.getId()))
                    .body(createdDto));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<BuildingTypeDTO>> update(@PathVariable Long id, 
                                      @RequestBody BuildingTypeDTO dto,
                                      @RequestHeader("X-Username") String username) {
        dto.setId(id);
        //return buildingTypeService.save(dto, username);
        return buildingTypeService.save(dto, username)
                .map(createdDto -> ResponseEntity
                    .created(URI.create("/api/v1/building-types/" + createdDto.getId()))
                    .body(createdDto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return buildingTypeService.deleteById(id);
    }

    @GetMapping("/guid/{guid}")
    public Mono<BuildingTypeDTO> findByGuid(@PathVariable String guid) {
        return buildingTypeService.findByGuid(guid);
    }

    @GetMapping("/search")
    public Flux<BuildingTypeDTO> findByName(@RequestParam String name) {
        return buildingTypeService.findByName(name);
    }

    @GetMapping("/status/{status}")
    public Flux<BuildingTypeDTO> findByStatus(@PathVariable Boolean status) {
        return buildingTypeService.findByStatus(status);
    }
}
