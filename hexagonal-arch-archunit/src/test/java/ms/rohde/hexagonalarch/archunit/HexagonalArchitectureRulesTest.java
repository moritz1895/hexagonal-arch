package ms.rohde.hexagonalarch.archunit;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantApplicationService;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantControllerAdvice;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantDomainEntity;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantDrivingAdapter;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantDrivingPort;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantInfrastructureServiceAdapter;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantInfrastructureServicePort;
import ms.rohde.hexagonalarch.archunit.fixtures.compliant.CompliantRestController;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.AdapterBypassingPort;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.AppServiceBypassingInfraPort;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.AppServiceDependingOnDrivingAdapter;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.ControllerAdviceWithoutDrivingAdapter;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.DomainEntityDependingOnAdapter;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.DomainEntityDependingOnAppService;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.DrivingPortAsClass;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.InfrastructureServicePortAsClass;
import ms.rohde.hexagonalarch.archunit.fixtures.violating.RestControllerWithoutDrivingAdapter;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class HexagonalArchitectureRulesTest {

    // --- drivingAdaptersMustNotDependOnApplicationServices ---

    @Test
    void drivingAdaptersMustNotDependOnApplicationServices_givenBypassingAdapter_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(
                AdapterBypassingPort.class, CompliantApplicationService.class,
                CompliantInfrastructureServicePort.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.drivingAdaptersMustNotDependOnApplicationServices().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void drivingAdaptersMustNotDependOnApplicationServices_givenCompliantAdapter_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(
                CompliantDrivingAdapter.class, CompliantDrivingPort.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.drivingAdaptersMustNotDependOnApplicationServices().check(classes))
                .doesNotThrowAnyException();
    }

    // --- applicationServicesMustNotDependOnDrivingAdapters ---

    @Test
    void applicationServicesMustNotDependOnDrivingAdapters_givenViolation_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(
                AppServiceDependingOnDrivingAdapter.class, CompliantDrivingAdapter.class,
                CompliantDrivingPort.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.applicationServicesMustNotDependOnDrivingAdapters().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void applicationServicesMustNotDependOnDrivingAdapters_givenCompliantService_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(
                CompliantApplicationService.class, CompliantDrivingPort.class,
                CompliantInfrastructureServicePort.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.applicationServicesMustNotDependOnDrivingAdapters().check(classes))
                .doesNotThrowAnyException();
    }

    // --- applicationServicesMustNotDependOnInfrastructureAdapters ---

    @Test
    void applicationServicesMustNotDependOnInfrastructureAdapters_givenBypass_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(
                AppServiceBypassingInfraPort.class, CompliantInfrastructureServiceAdapter.class,
                CompliantInfrastructureServicePort.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.applicationServicesMustNotDependOnInfrastructureAdapters().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void applicationServicesMustNotDependOnInfrastructureAdapters_givenCompliantService_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(
                CompliantApplicationService.class, CompliantDrivingPort.class,
                CompliantInfrastructureServicePort.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.applicationServicesMustNotDependOnInfrastructureAdapters().check(classes))
                .doesNotThrowAnyException();
    }

    // --- domainModelMustNotDependOnApplicationServices ---

    @Test
    void domainModelMustNotDependOnApplicationServices_givenViolation_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(
                DomainEntityDependingOnAppService.class, CompliantApplicationService.class,
                CompliantDrivingPort.class, CompliantInfrastructureServicePort.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.domainModelMustNotDependOnApplicationServices().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void domainModelMustNotDependOnApplicationServices_givenCompliantEntity_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(CompliantDomainEntity.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.domainModelMustNotDependOnApplicationServices().check(classes))
                .doesNotThrowAnyException();
    }

    // --- domainModelMustNotDependOnAdapters ---

    @Test
    void domainModelMustNotDependOnAdapters_givenViolation_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(
                DomainEntityDependingOnAdapter.class, CompliantInfrastructureServiceAdapter.class,
                CompliantInfrastructureServicePort.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.domainModelMustNotDependOnAdapters().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void domainModelMustNotDependOnAdapters_givenCompliantEntity_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(CompliantDomainEntity.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.domainModelMustNotDependOnAdapters().check(classes))
                .doesNotThrowAnyException();
    }

    // --- drivingPortsMustBeInterfaces ---

    @Test
    void drivingPortsMustBeInterfaces_givenPortAsClass_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(DrivingPortAsClass.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.drivingPortsMustBeInterfaces().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void drivingPortsMustBeInterfaces_givenPortAsInterface_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(CompliantDrivingPort.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.drivingPortsMustBeInterfaces().check(classes))
                .doesNotThrowAnyException();
    }

    // --- infrastructureServicePortsMustBeInterfaces ---

    @Test
    void infrastructureServicePortsMustBeInterfaces_givenPortAsClass_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(InfrastructureServicePortAsClass.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.infrastructureServicePortsMustBeInterfaces().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void infrastructureServicePortsMustBeInterfaces_givenPortAsInterface_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(CompliantInfrastructureServicePort.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.infrastructureServicePortsMustBeInterfaces().check(classes))
                .doesNotThrowAnyException();
    }

    // --- springMvcControllersMustBeDrivingAdapters ---

    @Test
    void springMvcControllersMustBeDrivingAdapters_givenControllerWithoutDrivingAdapter_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(RestControllerWithoutDrivingAdapter.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.springMvcControllersMustBeDrivingAdapters().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void springMvcControllersMustBeDrivingAdapters_givenCompliantController_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(CompliantRestController.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.springMvcControllersMustBeDrivingAdapters().check(classes))
                .doesNotThrowAnyException();
    }

    // --- springControllerAdvicesMustBeDrivingAdapters ---

    @Test
    void springControllerAdvicesMustBeDrivingAdapters_givenAdviceWithoutDrivingAdapter_thenDetectsViolation() {
        JavaClasses classes = new ClassFileImporter().importClasses(ControllerAdviceWithoutDrivingAdapter.class);

        assertThatThrownBy(() ->
                HexagonalArchitectureRules.springControllerAdvicesMustBeDrivingAdapters().check(classes))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void springControllerAdvicesMustBeDrivingAdapters_givenCompliantAdvice_thenPasses() {
        JavaClasses classes = new ClassFileImporter().importClasses(CompliantControllerAdvice.class);

        assertThatCode(() ->
                HexagonalArchitectureRules.springControllerAdvicesMustBeDrivingAdapters().check(classes))
                .doesNotThrowAnyException();
    }
}
