package com.agroflow.irrigation.platform.u202416272.irrigation.domain.exceptions;

/**
 * Exception thrown when an enrollment is not found.
 * @summary
 * This exception is thrown when an enrollment is not found in the database.
 * @see RuntimeException
 */
public class EnrollmentNotFoundException extends RuntimeException {
    /**
     * Constructor for the exception.
     * @param enrollmentId The ID of the enrollment that was not found.
     */
    public EnrollmentNotFoundException(Long enrollmentId) {
        super(String.format("Enrollment with ID %s not found.", enrollmentId));
    }
}
