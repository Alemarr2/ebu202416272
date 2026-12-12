package com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queries.GetSupplyOrderByIdQuery;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.queryservices.SupplyOrderQueryService;
import com.agroflow.irrigation.platform.u202416272.irrigation.domain.model.aggregates.SupplyOrder;

import java.util.Optional;

/**
 * Application service contract for `student` read queries.
 */
public interface SupplyOrderQueryService {
    /**
     * Handles retrieval of a student by profile id.
     *
     * @param query profile-id query
     * @return matching student, if found
     */
    Optional<SupplyOrder> handle(GetSupplyOrderByIdQuery query);


}

