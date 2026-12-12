package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202416272.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202416272.shared.application.result.Result;
import org.springframework.stereotype.Service;

/**
 * Application service that executes course commands.
 */
@Service
public class SupplyOrderCommandServiceImpl implements SupplyOrderCommandService {
    private final SupplyOrderRepository supplyOrderRepository;

    public SupplyOrderCommandServiceImpl(SupplyOrderRepository supplyOrderRepository) {
        this.supplyOrderRepository = supplyOrderRepository;
    }

    @Override
    public Result<Long, ApplicationError> handle(CreateSupplyOrderCommand command) {
        if (supplyOrderRepository.existsById(command.stationId())
            return Result.failure(ApplicationError.conflict("Course", "Title '%s' already exists".formatted(command.title())));
        var supplyOrder = new SupplyOrder(command.title(), command.description());
        try {
            supplyOrder = supplyOrderRepository.save(supplyOrder);
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-course", e.getMessage()));
        }
        return Result.success(supplyOrder.getId());
    }
}
