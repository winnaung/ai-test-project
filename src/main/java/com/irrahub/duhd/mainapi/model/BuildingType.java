package com.irrahub.duhd.mainapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "building_type")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class BuildingType extends AbstractBaseEntity<Long> {    
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "other_option")
    private String otherOption;

    @Column
    private Integer figureFor;
}
