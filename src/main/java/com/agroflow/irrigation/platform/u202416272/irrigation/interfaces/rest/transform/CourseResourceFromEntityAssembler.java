package com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.interfaces.rest.resources.CourseResource;

/**
 * Assembler to convert a Course entity to a CourseResource.
 */
public class CourseResourceFromEntityAssembler {
    /**
     * Converts a Course entity to a CourseResource.
     *
     * @param entity The {@link WaterStation} entity to convert.
     * @return The {@link CourseResource} resource that results from the conversion.
     */
    public static CourseResource toResourceFromEntity(WaterStation entity) {
        return new CourseResource(entity.getId(), entity.getTitle(), entity.getDescription());
    }
}
