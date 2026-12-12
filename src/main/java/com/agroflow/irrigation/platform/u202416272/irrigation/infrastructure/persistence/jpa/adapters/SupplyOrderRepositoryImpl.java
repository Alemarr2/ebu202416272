package com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.assemblers.CoursePersistenceAssembler;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.repositories.SupplyOrderPersistenceRepository;
import com.agroflow.irrigation.platform.u202416272.irrigation.infrastructure.persistence.jpa.repositories.WaterStationPersistenceRepository;
import com.agroflow.irrigation.platform.u202416272.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the course domain repository port with Spring Data JPA.
 */
@Repository
public class SupplyOrderRepositoryImpl implements SupplyOrderRepository {

    private final SupplyOrderPersistenceRepository supplyOrderPersistenceRepository;
    //private final DomainEventPublisher domainEventPublisher;

    public SupplyOrderRepositoryImpl(
            SupplyOrderPersistenceRepository supplyOrderPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.supplyOrderPersistenceRepository = supplyOrderPersistenceRepository;
        //this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<SupplyOrder> findById(Long id) {
        return supplyOrderPersistenceRepository.findById(id).map(CoursePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<SupplyOrder> findAll() {
        return supplyOrderPersistenceRepository.findAll().stream().map(CoursePersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public SupplyOrder save(SupplyOrder supplyOrder) {
        var saved = supplyOrderPersistenceRepository.save(CoursePersistenceAssembler.toPersistenceFromDomain(waterStation));
        var savedSupplyOrder = CoursePersistenceAssembler.toDomainFromPersistence(saved);
        //domainEventPublisher.publishAndClearEvents(waterStation);
        return savedSupplyOrder;
    }

    @Override
    public boolean existsById(Long id) {
        return supplyOrderPersistenceRepository.existsById(id);
    }

}

