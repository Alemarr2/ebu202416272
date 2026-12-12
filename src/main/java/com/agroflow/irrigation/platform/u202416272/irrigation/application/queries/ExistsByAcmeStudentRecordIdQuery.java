package com.agroflow.irrigation.platform.u202416272.irrigation.application.queries;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.AcmeStudentRecordId;

/**
 * ExistByAcmeStudentRecordIdQuery
 * <p>Query used to check if a student exists by its Acme student record id.</p>
 * @param studentRecordId The {@link AcmeStudentRecordId} student record id.
 */
public record ExistsByAcmeStudentRecordIdQuery(AcmeStudentRecordId studentRecordId) {
}
