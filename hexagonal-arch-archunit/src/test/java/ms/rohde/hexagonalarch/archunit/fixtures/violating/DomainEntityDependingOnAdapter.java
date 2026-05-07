package ms.rohde.hexagonalarch.archunit.fixtures.violating;

import ms.rohde.hexagonalarch.annotations.DomainEntity;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantInfrastructureServiceAdapter;

/**
 * Violation: domain entity depends on an infrastructure adapter implementation.
 */
@DomainEntity
public class DomainEntityDependingOnAdapter {

    private final CompliantInfrastructureServiceAdapter adapter;

    public DomainEntityDependingOnAdapter(CompliantInfrastructureServiceAdapter adapter) {
        this.adapter = adapter;
    }
}
