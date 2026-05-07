package ms.rohde.hexagonalarch.archunit.fixtures.violating;

import ms.rohde.hexagonalarch.annotations.ApplicationService;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantDrivingAdapter;

/**
 * Violation: application service depends on a driving adapter implementation.
 */
@ApplicationService
public class AppServiceDependingOnDrivingAdapter {

    private final CompliantDrivingAdapter adapter;

    public AppServiceDependingOnDrivingAdapter(CompliantDrivingAdapter adapter) {
        this.adapter = adapter;
    }
}
