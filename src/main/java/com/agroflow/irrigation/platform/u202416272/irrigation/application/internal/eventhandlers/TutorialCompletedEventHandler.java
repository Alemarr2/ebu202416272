package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.UpdateStudentMetricsOnTutorialCompletedCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commandservices.StudentCommandService;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetEnrollmentByIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.EnrollmentQueryService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Event handler for the TutorialCompletedEvent.
 */
@Service
@Slf4j
public class TutorialCompletedEventHandler {
    private final StudentCommandService studentCommandService;
    private final EnrollmentQueryService enrollmentQueryService;

    /**
     * Constructor.
     *
     * @param studentCommandService the student command service
     * @param enrollmentQueryService the enrollment query service
     * @see StudentCommandService
     * @see EnrollmentQueryService
     */
    public TutorialCompletedEventHandler(StudentCommandService studentCommandService, EnrollmentQueryService enrollmentQueryService) {
        this.studentCommandService = studentCommandService;
        this.enrollmentQueryService = enrollmentQueryService;
    }

    /**
     * Handles the TutorialCompletedEvent.
     * <p>
     *     Updates the student metrics when a tutorial is completed. The student metrics are updated by the
     *     {@link UpdateStudentMetricsOnTutorialCompletedCommand}.
     * </p>
     *
     * @param event The {@link SupplyOrderCreatedEvent} event
     */
    @EventListener(SupplyOrderCreatedEvent.class)
    public void on(SupplyOrderCreatedEvent event) {
        var getEnrollmentByIdQuery = new GetEnrollmentByIdQuery(event.getEnrollmentId());
        var enrollment = enrollmentQueryService.handle(getEnrollmentByIdQuery);
        if (enrollment.isPresent()) {
            var studentEnrollment = enrollment.get();
            var updateStudentMetricsOnTutorialCompletedCommand = new UpdateStudentMetricsOnTutorialCompletedCommand(studentEnrollment.getAcmeStudentRecordId());
            var result = studentCommandService.handle(updateStudentMetricsOnTutorialCompletedCommand);

            if (result instanceof com.acme.center.platform.shared.application.result.Result.Failure(var error)) {
                log.warn("Failed to update student metrics for enrollment {}: {}",
                        studentEnrollment.getId(), error.message());
            }
        }

    }
}
