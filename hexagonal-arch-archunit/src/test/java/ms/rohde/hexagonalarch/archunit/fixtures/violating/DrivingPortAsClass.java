package ms.rohde.hexagonalarch.archunit.fixtures.violating;

import ms.rohde.hexagonalarch.annotations.DrivingPort;

/**
 * Violation: @DrivingPort applied to a class instead of an interface.
 */
@DrivingPort
public class DrivingPortAsClass {
}
