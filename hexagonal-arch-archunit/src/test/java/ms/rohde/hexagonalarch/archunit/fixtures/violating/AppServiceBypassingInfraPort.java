package ms.rohde.hexagonalarch.archunit.fixtures.violating;

import ms.rohde.hexagonalarch.annotations.ApplicationService;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantInfrastructureServiceAdapter;

/**
 * Violation: application service depends directly on an infrastructure adapter
 * instead of going through the infrastructure service port.
 */
@ApplicationService
public class AppServiceBypassingInfraPort {

    private final CompliantInfrastructureServiceAdapter adapter;

    public AppServiceBypassingInfraPort(CompliantInfrastructureServiceAdapter adapter) {
        this.adapter = adapter;
    }
}
