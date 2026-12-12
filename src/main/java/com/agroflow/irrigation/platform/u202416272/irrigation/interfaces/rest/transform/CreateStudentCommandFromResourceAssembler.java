package com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.CreateStudentCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest.resources.CreateStudentResource;

/**
 * Assembler to convert a CreateStudentResource to a CreateStudentCommand.
 */
public class CreateStudentCommandFromResourceAssembler {
    /**
     * Converts a CreateStudentResource to a CreateStudentCommand.
     *
     * @param resource The {@link CreateStudentResource} resource to convert.
     * @return The {@link CreateStudentCommand} command that results from the conversion.
     */
    public static CreateStudentCommand toCommandFromResource(CreateStudentResource resource) {
        return new CreateStudentCommand(
                resource.firstName(),
                resource.lastName(),
                resource.email(),
                resource.street(),
                resource.number(),
                resource.city(),
                resource.postalCode(),
                resource.country());
    }
}
