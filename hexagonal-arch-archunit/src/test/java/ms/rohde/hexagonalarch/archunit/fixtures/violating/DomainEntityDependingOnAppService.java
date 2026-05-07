package ms.rohde.hexagonalarch.archunit.fixtures.violating;

import ms.rohde.hexagonalarch.annotations.DomainEntity;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantApplicationService;

/**
 * Violation: domain entity depends on an application service.
 */
@DomainEntity
public class DomainEntityDependingOnAppService {

    private final CompliantApplicationService service;

    public DomainEntityDependingOnAppService(CompliantApplicationService service) {
        this.service = service;
    }
}
