package com.irrahub.duhd.mainapi.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuildingTypeDTO {
    private Long id;
    private String name;
    private String status;
    private LocalDateTime createdAt;
    private String createdBy;
    private LocalDateTime updatedAt;
    private String updatedBy;
    private String guid;
    private String version;
    private Integer sortOrder;
    private String otherOption;
    private Integer figureFor;
}
