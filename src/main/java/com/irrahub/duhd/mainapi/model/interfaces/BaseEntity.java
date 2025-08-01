package com.irrahub.duhd.mainapi.model.interfaces;

import java.io.Serializable;
import java.time.LocalDateTime;

public interface BaseEntity <T extends Serializable>{
    T getId();
    void setId(T id);

    String getCreatedBy();
    void setCreatedBy(String createdBy);

    String getUpdatedBy();
    void setUpdatedBy(String updatedBy);

    LocalDateTime getCreatedAt();
    void setCreatedAt(LocalDateTime createdAt);

    LocalDateTime getUpdatedAt();
    void setUpdatedAt(LocalDateTime updatedAt);

    String getVersion();
    void setVersion(String version);

    String getStatus();
    void setStatus(String status);

    String getGuid();
    void setGuid(String guid);
    
    Integer getSortOrder();
    void setSortOrder(Integer sortOrder);
}
