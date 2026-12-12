package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.converters;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.WaterVolume;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts ACME student record IDs between the domain model and persistence column values.
 */
@Converter(autoApply = false)
public class WaterVolumePersistenceConverter implements AttributeConverter<WaterVolume, Double> {

    @Override
        public Double convertToDatabaseColumn(WaterVolume attribute) {
        return attribute == null ? null : attribute.amount();
    }

    @Override
    public WaterVolume convertToEntityAttribute(Double dbData) {
        return dbData == null ? null : new WaterVolume(dbData);
    }
}

