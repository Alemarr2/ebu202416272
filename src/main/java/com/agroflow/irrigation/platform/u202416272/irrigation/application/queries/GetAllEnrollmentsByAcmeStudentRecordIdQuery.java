package com.agroflow.irrigation.platform.u202416272.irrigation.application.queries;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.AcmeStudentRecordId;

/**
 * Query to get all enrollments by Acme student record id.
 * @param studentRecordId Acme student record id.
 */
public record GetAllEnrollmentsByAcmeStudentRecordIdQuery(AcmeStudentRecordId studentRecordId) {
    public GetAllEnrollmentsByAcmeStudentRecordIdQuery {
        if (studentRecordId == null || studentRecordId.studentRecordId() == null || studentRecordId.studentRecordId().isBlank())
            throw new IllegalArgumentException("Student record id is required.");
    }
}
