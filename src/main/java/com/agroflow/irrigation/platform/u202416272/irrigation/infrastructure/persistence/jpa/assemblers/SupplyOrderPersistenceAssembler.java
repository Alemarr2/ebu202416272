package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.Student;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.StudentPerformanceMetricSet;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.embeddables.StudentPerformanceMetricSetEmbeddable;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;

import java.time.LocalDateTime;

/**
 * Static assembler between student domain and persistence representations.
 */
public final class SupplyOrderPersistenceAssembler {

    private SupplyOrderPersistenceAssembler() {
    }

    public static SupplyOrder toDomainFromPersistence(SupplyOrderPersistenceEntity entity) {
        if (entity == null) return null;
        return SupplyOrder;
    }

    public static SupplyOrderPersistenceEntity toPersistenceFromDomain(SupplyOrder student) {
        if (student == null) return null;
        var entity = new SupplyOrderPersistenceEntity();
        // Only set ID if the student is being updated (has a non-null ID)
        // For new students, leave ID null to allow JPA to generate it
        if (student.getId() != null) {
            entity.setId(student.getId());
        }
        return entity;
    }
}

