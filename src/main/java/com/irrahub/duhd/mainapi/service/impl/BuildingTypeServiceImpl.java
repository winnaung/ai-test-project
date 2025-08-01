package com.irrahub.duhd.mainapi.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.irrahub.duhd.mainapi.dto.BuildingTypeDTO;
import com.irrahub.duhd.mainapi.model.BuildingType;
import com.irrahub.duhd.mainapi.repository.BuildingTypeRepository;
import com.irrahub.duhd.mainapi.service.BuildingTypeService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class BuildingTypeServiceImpl implements BuildingTypeService {
    private final BuildingTypeRepository buildingTypeRepository;

    public Mono<BuildingTypeDTO> findById(Long id) {
        return buildingTypeRepository.findById(id)
                .map(this::convertToDTO);
    }

    public Flux<BuildingTypeDTO> findAll() {
        return buildingTypeRepository.findAll()
                .map(this::convertToDTO);
    }

    public Mono<Void> deleteById(Long id) {
        return buildingTypeRepository.deleteById(id);
    }

    public Mono<BuildingTypeDTO> save(BuildingTypeDTO dto, String username) {
        BuildingType buildingType = convertToEntity(dto);
        log.info("Saving BuildingType: {}", buildingType);
        log.info("BuildingTypeDTO: {}", dto);
        if (buildingType.getId() == null) {
            buildingType.setGuid(UUID.randomUUID().toString());
            buildingType.setCreatedBy(username); 
        } 
        else {
            buildingType.setUpdatedBy(username);
            buildingType.setUpdatedAt(LocalDateTime.now());            
        }
               
        return buildingTypeRepository.save(buildingType)
                .map(this::convertToDTO)
                .doOnNext(saved -> log.info("Saved building type: {}", saved));
    }

    public Mono<BuildingTypeDTO> findByGuid(String guid) {
        return buildingTypeRepository.findByGuid(guid)
                .map(this::convertToDTO);
    }

    public Flux<BuildingTypeDTO> findByName(String name) {
        return buildingTypeRepository.findByName(name)
                .map(this::convertToDTO);
    }

    public Flux<BuildingTypeDTO> findByStatus(Boolean status) {
        return buildingTypeRepository.findByStatus(status)
                .map(this::convertToDTO);
    }

    private BuildingTypeDTO convertToDTO(BuildingType buildingType) {
        return BuildingTypeDTO.builder()
                .id(buildingType.getId())
                .name(buildingType.getName())
                .status(buildingType.getStatus())
                .createdAt(buildingType.getCreatedAt())
                .createdBy(buildingType.getCreatedBy())
                .updatedAt(buildingType.getUpdatedAt())
                .updatedBy(buildingType.getUpdatedBy())
                .guid(buildingType.getGuid())
                .version(buildingType.getVersion())
                .sortOrder(buildingType.getSortOrder())
                .build();
    }

    private BuildingType convertToEntity(BuildingTypeDTO dto) {
        BuildingType buildingType = new BuildingType();
        buildingType.setId(dto.getId());
        buildingType.setName(dto.getName());
        Optional.ofNullable(dto.getStatus())
                .ifPresent(buildingType::setStatus);
        Optional.ofNullable(dto.getCreatedAt())
                .ifPresent(buildingType::setCreatedAt);        
        Optional.ofNullable(dto.getCreatedBy())
                .ifPresent(buildingType::setCreatedBy);
        buildingType.setUpdatedAt(dto.getUpdatedAt());
        buildingType.setUpdatedBy(dto.getUpdatedBy());
        Optional.ofNullable(dto.getGuid())
                .ifPresent(buildingType::setGuid);
        buildingType.setVersion(dto.getVersion());
        Optional.ofNullable(dto.getSortOrder())
                .ifPresent(buildingType::setSortOrder);     
        return buildingType;
    }
}
