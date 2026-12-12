package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetSupplyOrderByIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.SupplyOrderQueryService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.SupplyOrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service that resolves `student` read queries.
 */
@Service
public class SupplyOrderQueryServiceImpl implements SupplyOrderQueryService {
    private final SupplyOrderRepository supplyOrderRepository;

    public SupplyOrderQueryServiceImpl(SupplyOrderRepository supplyOrderRepository) {
        this.supplyOrderRepository = supplyOrderRepository;
    }

    @Override
    public Optional<SupplyOrder> handle(GetSupplyOrderByIdQuery query) {
        return supplyOrderRepository.findById(query.supplyOrderId());
    }


}
