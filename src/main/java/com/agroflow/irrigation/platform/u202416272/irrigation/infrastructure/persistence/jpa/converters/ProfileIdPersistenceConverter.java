package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.converters;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.ProfileId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts profile IDs between the domain model and persistence column values.
 */
@Converter(autoApply = false)
public class ProfileIdPersistenceConverter implements AttributeConverter<ProfileId, Long> {

    @Override
    public Long convertToDatabaseColumn(ProfileId attribute) {
        return attribute == null ? null : attribute.profileId();
    }

    @Override
    public ProfileId convertToEntityAttribute(Long dbData) {

        return dbData == null ? null : new ProfileId(dbData);
    }
}

