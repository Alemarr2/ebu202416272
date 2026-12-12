package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.ExistsByAcmeStudentRecordIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetStudentByAcmeStudentRecordIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetStudentByProfileIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.StudentQueryService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.Student;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application service that resolves `student` read queries.
 */
@Service
public class StudentQueryServiceImpl implements StudentQueryService {
    private final StudentRepository studentRepository;

    public StudentQueryServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Optional<Student> handle(GetStudentByAcmeStudentRecordIdQuery query) {
        return studentRepository.findByAcmeStudentRecordId(query.studentRecordId());
    }

    @Override
    public Optional<Student> handle(GetStudentByProfileIdQuery query) {
        return studentRepository.findByProfileId(query.profileId());
    }

    @Override
    public boolean handle(ExistsByAcmeStudentRecordIdQuery query) {
        return studentRepository.existsByAcmeStudentRecordId(query.studentRecordId());
    }
}
