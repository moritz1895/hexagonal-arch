package ms.rohde.hexagonalarch.archunit.fixtures.compliant;

import ms.rohde.hexagonalarch.annotations.InfrastructureServicePort;

@InfrastructureServicePort
public interface CompliantInfrastructureServicePort {
    void save();
}
