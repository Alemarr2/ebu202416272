package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.assemblers.CoursePersistenceAssembler;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.repositories.WaterStationPersistenceRepository;
import com.acme.center.platform.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the course domain repository port with Spring Data JPA.
 */
@Repository
public class CourseRepositoryImpl implements WaterStationRepository {

    private final WaterStationPersistenceRepository waterStationPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public CourseRepositoryImpl(
            WaterStationPersistenceRepository waterStationPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.waterStationPersistenceRepository = waterStationPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<WaterStation> findById(Long id) {
        return waterStationPersistenceRepository.findById(id).map(CoursePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<WaterStation> findAll() {
        return waterStationPersistenceRepository.findAll().stream().map(CoursePersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public Optional<WaterStation> findByTitle(String title) {
        return waterStationPersistenceRepository.findByTitle(title).map(CoursePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public WaterStation save(WaterStation waterStation) {
        var saved = waterStationPersistenceRepository.save(CoursePersistenceAssembler.toPersistenceFromDomain(waterStation));
        var savedCourse = CoursePersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(waterStation);
        return savedCourse;
    }

    @Override
    public boolean existsById(Long id) {
        return waterStationPersistenceRepository.existsById(id);
    }

    @Override
    public boolean existsByTitle(String title) {
        return waterStationPersistenceRepository.existsByTitle(title);
    }

    @Override
    public boolean existsByTitleAndIdIsNot(String title, Long id) {
        return waterStationPersistenceRepository.existsByTitleAndIdIsNot(title, id);
    }

    @Override
    public void deleteById(Long id) {
        waterStationPersistenceRepository.deleteById(id);
    }
}

