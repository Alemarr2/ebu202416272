package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.assemblers.WaterStationPersistenceAssembler;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.repositories.WaterStationPersistenceRepository;
import com.agroflow.irrigation.platform.u202416272.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the course domain repository port with Spring Data JPA.
 */
@Repository
public class WaterStationRepositoryImpl implements WaterStationRepository {

    private final WaterStationPersistenceRepository waterStationPersistenceRepository;
    //private final DomainEventPublisher domainEventPublisher;

    public WaterStationRepositoryImpl(
            WaterStationPersistenceRepository waterStationPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.waterStationPersistenceRepository = waterStationPersistenceRepository;
        //this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<WaterStation> findById(Long id) {
        return waterStationPersistenceRepository.findById(id).map(WaterStationPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<WaterStation> findAll() {
        return waterStationPersistenceRepository.findAll().stream().map(WaterStationPersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public WaterStation save(WaterStation waterStation) {
        var saved = waterStationPersistenceRepository.save(WaterStationPersistenceAssembler.toPersistenceFromDomain(waterStation));
        var savedWaterStation = WaterStationPersistenceAssembler.toDomainFromPersistence(saved);
        //domainEventPublisher.publishAndClearEvents(waterStation);
        return savedWaterStation;
    }

    @Override
    public boolean existsById(Long id) {
        return waterStationPersistenceRepository.existsById(id);
    }

}

