package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.Student;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.StudentPerformanceMetricSet;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.embeddables.StudentPerformanceMetricSetEmbeddable;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;

/**
 * Static assembler between student domain and persistence representations.
 */
public final class StudentPersistenceAssembler {

    private StudentPersistenceAssembler() {
    }

    public static Student toDomainFromPersistence(SupplyOrderPersistenceEntity entity) {
        if (entity == null) return null;
        return Student.reconstitute(
                entity.getId(),
                entity.getAcmeStudentRecordId(),
                entity.getProfileId(),
                entity.getPerformanceMetricSet() == null ? new StudentPerformanceMetricSet() :
                    new StudentPerformanceMetricSet(
                            entity.getPerformanceMetricSet().getTotalCompletedCourses(),
                            entity.getPerformanceMetricSet().getTotalCompletedTutorials()));
    }

    public static SupplyOrderPersistenceEntity toPersistenceFromDomain(Student student) {
        if (student == null) return null;
        var entity = new SupplyOrderPersistenceEntity();
        // Only set ID if the student is being updated (has a non-null ID)
        // For new students, leave ID null to allow JPA to generate it
        if (student.getId() != null) {
            entity.setId(student.getId());
        }
        entity.setAcmeStudentRecordId(student.getAcmeStudentRecordId());
        entity.setProfileId(student.getProfileId());
        var metrics = student.getPerformanceMetricSet();
        entity.setPerformanceMetricSet(new StudentPerformanceMetricSetEmbeddable(
                metrics.totalCompletedCourses(), metrics.totalCompletedTutorials()));
        return entity;
    }
}

