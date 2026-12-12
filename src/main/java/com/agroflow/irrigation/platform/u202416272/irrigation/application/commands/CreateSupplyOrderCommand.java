package com.agroflow.irrigation.platform.u202416272.irrigation.application.commands;

/**
 * Command to create a course.
 *
 * @param title The title of the course. Cannot be null or blank.
 * @param description The description of the course. Cannot be null or blank.
 */
public record CreateSupplyOrderCommand(String title, String description) {
    /**
     * Compact constructor for CreateCourseCommand.
     * Validates that title and description are not null or blank.
     * @throws IllegalArgumentException if the title or description is null or blank.
     */
    public CreateSupplyOrderCommand {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title cannot be null or blank");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description cannot be null or blank");
        }
    }
}
