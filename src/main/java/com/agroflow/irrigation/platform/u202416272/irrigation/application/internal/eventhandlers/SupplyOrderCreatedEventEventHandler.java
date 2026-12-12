package com.agroflow.irrigation.platform.u202416272.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u202416272.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202416272.irrigation.application.commandservices.SupplyOrderCommandService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Application-layer event handler for {@link CreateSupplyOrderCommand}.
 *
 * <p>When a new profile is created in the {@code profiles} bounded context,
 * this handler automatically provisions a corresponding {@code Student} record
 * in the {@code learning} bounded context. This removes the need for
 * {@code StudentCommandServiceImpl} to directly orchestrate student creation
 * when a profile is first created.</p>
 *
 * <p>Note: this handler references {@code profiles.interfaces.events} — the
 * published language of the {@code profiles} context — never an internal
 * domain type from {@code profiles.domain}.</p>
 *
 * <p>Because Spring's {@link EventListener} dispatches events synchronously by
 * default, the student record is fully persisted before control returns to the
 * caller that triggered the profile creation.</p>
 */
@Service("SupplyOrderCreatedEventEventHandler")
@Slf4j
public class SupplyOrderCreatedEventEventHandler {
    private final SupplyOrderCommandService supplyOrderCommandService;

    /**
     * Constructor.
     *
     * @param supplyOrderCommandService the student command service
     * @see SupplyOrderCommandService
     */
    public SupplyOrderCreatedEventEventHandler(SupplyOrderCommandService supplyOrderCommandService) {
        this.supplyOrderCommandService = supplyOrderCommandService;
    }


}

