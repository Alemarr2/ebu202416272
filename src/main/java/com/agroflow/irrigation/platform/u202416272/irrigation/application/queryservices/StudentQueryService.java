package com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.ExistsByAcmeStudentRecordIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetStudentByAcmeStudentRecordIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetStudentByProfileIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.Student;

import java.util.Optional;

/**
 * Application service contract for `student` read queries.
 */
public interface StudentQueryService {
    /**
     * Handles retrieval of a student by profile id.
     *
     * @param query profile-id query
     * @return matching student, if found
     * @see GetStudentByProfileIdQuery
     */
    Optional<Student> handle(GetStudentByProfileIdQuery query);

    /**
     * Handles retrieval of a student by ACME student record id.
     *
     * @param query student-record-id query
     * @return matching student, if found
     * @see GetStudentByAcmeStudentRecordIdQuery
     */
    Optional<Student> handle(GetStudentByAcmeStudentRecordIdQuery query);

    /**
     * Handles student existence verification by ACME student record id.
     *
     * @param query student-record-id query
     * @return {@code true} when student exists; otherwise {@code false}
     * @see ExistsByAcmeStudentRecordIdQuery
     */
    boolean handle(ExistsByAcmeStudentRecordIdQuery query);
}

