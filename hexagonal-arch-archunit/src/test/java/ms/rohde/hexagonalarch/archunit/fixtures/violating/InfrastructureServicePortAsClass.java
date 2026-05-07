package ms.rohde.hexagonalarch.archunit.fixtures.violating;

import ms.rohde.hexagonalarch.annotations.InfrastructureServicePort;

/**
 * Violation: @InfrastructureServicePort applied to a class instead of an interface.
 */
@InfrastructureServicePort
public class InfrastructureServicePortAsClass {
}
