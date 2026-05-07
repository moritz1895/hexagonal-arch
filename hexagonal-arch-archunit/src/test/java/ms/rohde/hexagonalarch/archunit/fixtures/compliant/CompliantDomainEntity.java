package ms.rohde.hexagonalarch.archunit.fixtures.compliant;

import ms.rohde.hexagonalarch.annotations.DomainEntity;

@DomainEntity
public class CompliantDomainEntity {
    private final String id;

    public CompliantDomainEntity(String id) {
        this.id = id;
    }
}
