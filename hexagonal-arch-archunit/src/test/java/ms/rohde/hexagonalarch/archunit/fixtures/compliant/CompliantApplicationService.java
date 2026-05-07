package ms.rohde.hexagonalarch.archunit.fixtures.compliant;

import ms.rohde.hexagonalarch.annotations.ApplicationService;

@ApplicationService
public class CompliantApplicationService implements CompliantDrivingPort {

    private final CompliantInfrastructureServicePort repository;

    public CompliantApplicationService(CompliantInfrastructureServicePort repository) {
        this.repository = repository;
    }

    @Override
    public void execute() {
        repository.save();
    }
}
