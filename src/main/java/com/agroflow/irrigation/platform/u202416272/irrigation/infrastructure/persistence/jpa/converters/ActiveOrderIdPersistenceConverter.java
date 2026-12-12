package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.converters;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.ActiveOrderId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts profile IDs between the domain model and persistence column values.
 */
@Converter(autoApply = false)
public class ActiveOrderIdPersistenceConverter implements AttributeConverter<ActiveOrderId, Long> {

    @Override
    public Long convertToDatabaseColumn(ActiveOrderId attribute) {
        return attribute == null ? null : attribute.activeOrderId();
    }

    @Override
    public ActiveOrderId convertToEntityAttribute(Long dbData) {

        return dbData == null ? null : new ActiveOrderId(dbData);
    }
}

