package ms.rohde.hexagonalarch.archunit;

import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.lang.ArchRule;
import ms.rohde.hexagonalarch.annotations.ApplicationService;
import ms.rohde.hexagonalarch.annotations.DrivingAdapter;
import ms.rohde.hexagonalarch.annotations.DrivingPort;
import ms.rohde.hexagonalarch.annotations.InfrastructureServiceAdapter;
import ms.rohde.hexagonalarch.annotations.InfrastructureServicePort;
import ms.rohde.hexagonalarch.annotations.PartOfDomainModel;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

/**
 * ArchUnit rules that enforce Hexagonal Architecture boundaries using the annotation vocabulary
 * from {@code hexagonal-arch-annotations}.
 *
 * <p>Use individual rules with {@code @ArchTest} for fine-grained control:
 *
 * <pre>{@code
 * @AnalyzeClasses(packages = "com.example.myapp")
 * class ArchitectureTest {
 *
 *     @ArchTest
 *     static final ArchRule rule =
 *         HexagonalArchitectureRules.drivingAdaptersMustNotDependOnApplicationServices();
 * }
 * }</pre>
 *
 * <p>To apply all rules at once, declare an inner class with {@code @ArchTest} fields
 * and reference it via {@code ArchRules.in()}:
 *
 * <pre>{@code
 * static final class MyHexRules {
 *     @ArchTest static final ArchRule r1 =
 *         HexagonalArchitectureRules.drivingAdaptersMustNotDependOnApplicationServices();
 *     // ... further rules
 * }
 *
 * @ArchTest
 * static final ArchRules rules = ArchRules.in(MyHexRules.class);
 * }</pre>
 */
public final class HexagonalArchitectureRules {

    private HexagonalArchitectureRules() {
    }

    /**
     * Driving adapters must not depend directly on application services.
     * All interaction with the application core must go through a driving port.
     */
    public static ArchRule drivingAdaptersMustNotDependOnApplicationServices() {
        return noClasses().that().areAnnotatedWith(DrivingAdapter.class)
                .should().dependOnClassesThat().areAnnotatedWith(ApplicationService.class)
                .because("driving adapters must interact with the application core through driving ports only");
    }

    /**
     * Application services must not depend on driving adapter implementations.
     * The dependency direction must be: driving adapter → driving port ← application service.
     */
    public static ArchRule applicationServicesMustNotDependOnDrivingAdapters() {
        return noClasses().that().areAnnotatedWith(ApplicationService.class)
                .should().dependOnClassesThat().areAnnotatedWith(DrivingAdapter.class)
                .because("application services must not depend on driving adapter implementations");
    }

    /**
     * Application services must not depend on infrastructure adapter implementations.
     * All infrastructure access must go through an infrastructure service port.
     */
    public static ArchRule applicationServicesMustNotDependOnInfrastructureAdapters() {
        return noClasses().that().areAnnotatedWith(ApplicationService.class)
                .should().dependOnClassesThat().areAnnotatedWith(InfrastructureServiceAdapter.class)
                .because("application services must interact with infrastructure through infrastructure service ports only");
    }

    /**
     * Domain model classes must not depend on application services.
     * Applies to all classes carrying {@link PartOfDomainModel} transitively.
     */
    public static ArchRule domainModelMustNotDependOnApplicationServices() {
        return noClasses().that().areMetaAnnotatedWith(PartOfDomainModel.class)
                .should().dependOnClassesThat().areAnnotatedWith(ApplicationService.class)
                .because("domain model classes must not depend on application services");
    }

    /**
     * Domain model classes must not depend on any adapter implementation.
     * Applies to all classes carrying {@link PartOfDomainModel} transitively.
     */
    public static ArchRule domainModelMustNotDependOnAdapters() {
        return noClasses().that().areMetaAnnotatedWith(PartOfDomainModel.class)
                .should().dependOnClassesThat(
                        DescribedPredicate.describe(
                                "are adapter implementations",
                                cls -> cls.isAnnotatedWith(DrivingAdapter.class)
                                        || cls.isAnnotatedWith(InfrastructureServiceAdapter.class)))
                .because("domain model classes must not depend on adapter implementations");
    }

    /**
     * Driving ports must be interfaces, not classes.
     */
    public static ArchRule drivingPortsMustBeInterfaces() {
        return classes().that().areAnnotatedWith(DrivingPort.class)
                .should().beInterfaces()
                .because("driving ports are contracts and must be interfaces");
    }

    /**
     * Infrastructure service ports must be interfaces, not classes.
     */
    public static ArchRule infrastructureServicePortsMustBeInterfaces() {
        return classes().that().areAnnotatedWith(InfrastructureServicePort.class)
                .should().beInterfaces()
                .because("infrastructure service ports are contracts and must be interfaces");
    }

    /**
     * Spring MVC controllers (classes annotated with {@code @RestController} or
     * {@code @Controller}) must also carry {@link DrivingAdapter} to make their
     * architectural role explicit.
     *
     * <p>Use this rule in projects that use Spring WebMVC so that no controller can
     * be added without declaring it as a driving adapter.
     */
    public static ArchRule springMvcControllersMustBeDrivingAdapters() {
        return classes()
                .that(areSpringMvcControllers())
                .should().beAnnotatedWith(DrivingAdapter.class)
                .because("Spring MVC controllers are inbound web adapters and must declare @DrivingAdapter");
    }

    /**
     * Spring MVC controller advice classes (annotated with {@code @ControllerAdvice} or
     * {@code @RestControllerAdvice}) must also carry {@link DrivingAdapter}.
     *
     * <p>Controller advices handle cross-cutting web concerns (e.g. exception mapping)
     * and are inbound adapters by nature.
     */
    public static ArchRule springControllerAdvicesMustBeDrivingAdapters() {
        return classes()
                .that(areSpringControllerAdvices())
                .should().beAnnotatedWith(DrivingAdapter.class)
                .because("Spring @ControllerAdvice classes are inbound web adapters and must declare @DrivingAdapter");
    }

    private static DescribedPredicate<JavaClass> areSpringMvcControllers() {
        return DescribedPredicate.describe(
                "are annotated with @RestController or @Controller",
                cls -> cls.isAnnotatedWith("org.springframework.web.bind.annotation.RestController")
                        || cls.isAnnotatedWith("org.springframework.stereotype.Controller"));
    }

    private static DescribedPredicate<JavaClass> areSpringControllerAdvices() {
        return DescribedPredicate.describe(
                "are annotated with @ControllerAdvice or @RestControllerAdvice",
                cls -> cls.isAnnotatedWith("org.springframework.web.bind.annotation.ControllerAdvice")
                        || cls.isAnnotatedWith("org.springframework.web.bind.annotation.RestControllerAdvice"));
    }
}
