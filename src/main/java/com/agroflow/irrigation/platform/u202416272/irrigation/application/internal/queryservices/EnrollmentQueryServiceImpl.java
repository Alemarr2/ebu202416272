package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.*;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.EnrollmentQueryService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.Enrollment;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service that resolves `enrollment` read queries.
 */
@Service
public class EnrollmentQueryServiceImpl implements EnrollmentQueryService {
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentQueryServiceImpl(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public List<Enrollment> handle(GetAllEnrollmentsByAcmeStudentRecordIdQuery query) {
        return enrollmentRepository.findAllByAcmeStudentRecordId(query.studentRecordId());
    }

    @Override
    public Optional<Enrollment> handle(GetEnrollmentByIdQuery query) {
        return enrollmentRepository.findById(query.enrollmentId());
    }

    @Override
    public List<Enrollment> handle(GetAllEnrollmentsQuery query) {
        return enrollmentRepository.findAll();
    }

    @Override
    public List<Enrollment> handle(GetAllEnrollmentsByCourseIdQuery query) {
        return enrollmentRepository.findAllByCourseId(query.courseId());
    }

    @Override
    public Optional<Enrollment> handle(GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery query) {
        return enrollmentRepository.findByAcmeStudentRecordIdAndCourseId(query.studentRecordId(), query.courseId());
    }
}
