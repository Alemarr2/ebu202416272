package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.entities.LearningPathItem;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.entities.LearningPathItemPersistenceEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Static assembler between course domain and persistence representations.
 */
public final class CoursePersistenceAssembler {

    private CoursePersistenceAssembler() {
    }

    public static WaterStation toDomainFromPersistence(WaterStationPersistenceEntity entity) {
        if (entity == null) return null;

        var learningPath = new com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.LearningPath();
        var course = WaterStation.reconstitute(entity.getId(), entity.getTitle(), entity.getDescription(), learningPath);

        if (entity.getLearningPathItems() != null) {
            var domainItemsById = new HashMap<Long, LearningPathItem>();
            for (var item : entity.getLearningPathItems()) {
                var domainItem = LearningPathItem.reconstitute(item.getId(), course, item.getTutorialId(), null);
                domainItemsById.put(item.getId(), domainItem);
            }
            for (var item : entity.getLearningPathItems()) {
                var current = domainItemsById.get(item.getId());
                if (item.getNextItem() != null) {
                    current.updateNextItem(domainItemsById.get(item.getNextItem().getId()));
                }
            }

            List<LearningPathItem> orderedItems = new ArrayList<>();
            for (var item : entity.getLearningPathItems()) {
                orderedItems.add(domainItemsById.get(item.getId()));
            }
            learningPath.setLearningPathItems(orderedItems);
        }

        return course;
    }

    public static WaterStationPersistenceEntity toPersistenceFromDomain(WaterStation waterStation) {
        if (waterStation == null) return null;

        var entity = new WaterStationPersistenceEntity();
        // Only set ID if the course is being updated (has a non-null ID)
        // For new courses, leave ID null to allow JPA to generate it
        if (waterStation.getId() != null) {
            entity.setId(waterStation.getId());
        }
        entity.setTitle(waterStation.getTitle());
        entity.setDescription(waterStation.getDescription());

        var persistenceByDomain = new HashMap<LearningPathItem, LearningPathItemPersistenceEntity>();
        for (var item : waterStation.getLearningPath().getLearningPathItems()) {
            var persistenceItem = new LearningPathItemPersistenceEntity();
            // Only set ID if the item is being updated (has a non-null ID)
            // For new items, leave ID null to allow JPA to generate it
            if (item.getId() != null) {
                persistenceItem.setId(item.getId());
            }
            persistenceItem.setCourse(entity);
            persistenceItem.setTutorialId(item.getTutorialId());
            persistenceByDomain.put(item, persistenceItem);
        }
        for (var item : waterStation.getLearningPath().getLearningPathItems()) {
            var current = persistenceByDomain.get(item);
            current.setNextItem(item.getNextItem() == null ? null : persistenceByDomain.get(item.getNextItem()));
        }

        List<LearningPathItemPersistenceEntity> orderedPersistenceItems = new ArrayList<>();
        for (var item : waterStation.getLearningPath().getLearningPathItems()) {
            orderedPersistenceItems.add(persistenceByDomain.get(item));
        }
        entity.setLearningPathItems(orderedPersistenceItems);

        return entity;
    }
}
