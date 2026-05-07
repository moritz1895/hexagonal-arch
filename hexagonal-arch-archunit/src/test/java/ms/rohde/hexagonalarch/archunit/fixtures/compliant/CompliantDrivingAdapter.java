package ms.rohde.hexagonalarch.archunit.fixtures.compliant;

import ms.rohde.hexagonalarch.annotations.DrivingAdapter;

@DrivingAdapter
public class CompliantDrivingAdapter {

    private final CompliantDrivingPort port;

    public CompliantDrivingAdapter(CompliantDrivingPort port) {
        this.port = port;
    }

    public void handleRequest() {
        port.execute();
    }
}
