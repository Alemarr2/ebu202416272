package com.agroflow.irrigation.platform.u202416272.irrigation.application.commandservices;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202416272.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202416272.shared.application.result.Result;

/**
 * Application service contract for commands over the {@link SupplyOrder} aggregate.
 */
public interface SupplyOrderCommandService {
    /**
     * Handles course creation.
     *
     * @param command command containing initial course data
     * @return created course identifier or an application error
     * @see CreateSupplyOrderCommand
     */
    Result<Long, ApplicationError> handle(CreateSupplyOrderCommand command);

}

