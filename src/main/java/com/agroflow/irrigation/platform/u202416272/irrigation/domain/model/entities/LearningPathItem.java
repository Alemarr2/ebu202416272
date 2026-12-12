package com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.entities;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.valueobjects.TutorialId;
import lombok.Getter;

/**
 * LearningPathItem domain entity.
 *
 * <p>
 * Represents a single item in a course's learning path.
 * Each item links a course to a tutorial and optionally points to the next item in the sequence.
 * </p>
 */
@Getter
public class LearningPathItem {
    /**
     * The unique identifier for the learning path item.
     */
    private Long id;

    /**
     * The course this learning path item belongs to.
     */
    private WaterStation waterStation;

    /**
     * The ID of the tutorial associated with this item.
     */
    private TutorialId tutorialId;

    /**
     * The next item in the learning path sequence.
     */
    private LearningPathItem nextItem;

    /**
     * Constructor for LearningPathItem.
     * @param waterStation The course this item belongs to.
     * @param tutorialId The tutorial ID.
     * @param nextItem The next item in the sequence.
     */
    public LearningPathItem(WaterStation waterStation, TutorialId tutorialId, LearningPathItem nextItem) {
        this.waterStation = waterStation;
        this.tutorialId = tutorialId;
        this.nextItem = nextItem;
    }

    /**
     * Reconstitutes an existing LearningPathItem from persistence.
     *
     * @param id The unique identifier.
     * @param waterStation The associated course.
     * @param tutorialId The tutorial ID.
     * @param nextItem The next item in the sequence.
     * @return The reconstituted LearningPathItem.
     */
    public static LearningPathItem reconstitute(Long id, WaterStation waterStation, TutorialId tutorialId, LearningPathItem nextItem) {
        var item = new LearningPathItem(waterStation, tutorialId, nextItem);
        item.id = id;
        return item;
    }

    /**
     * Default constructor for LearningPathItem.
     * Initializes with a default TutorialId and no next item.
     */
    public LearningPathItem() {
        this.tutorialId = new TutorialId(0L);
        this.nextItem = null;
    }

    /**
     * Updates the next item in the learning path sequence.
     * @param nextItem The next LearningPathItem.
     */
    public void updateNextItem(LearningPathItem nextItem) {
        this.nextItem = nextItem;
    }
}
