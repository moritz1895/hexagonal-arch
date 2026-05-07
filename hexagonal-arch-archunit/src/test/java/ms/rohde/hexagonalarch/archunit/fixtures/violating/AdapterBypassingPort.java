package ms.rohde.hexagonalarch.archunit.fixtures.violating;

import ms.rohde.hexagonalarch.annotations.DrivingAdapter;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantApplicationService;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantInfrastructureServicePort;

/**
 * Violation: driving adapter depends directly on an application service,
 * bypassing the driving port.
 */
@DrivingAdapter
public class AdapterBypassingPort {

    private final CompliantApplicationService service;

    public AdapterBypassingPort(CompliantApplicationService service,
                                CompliantInfrastructureServicePort port) {
        this.service = service;
    }
}
