package ms.rohde.hexagonalarch.annotations;

import org.junit.jupiter.api.Test;

import java.lang.annotation.Annotation;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies that the meta-annotation hierarchy is correctly structured and that
 * all concrete arch annotations carry the correct meta-annotations.
 *
 * <p>Note: {@code @ArchType} is carried transitively via {@code @ArchComponent}
 * and {@code @PartOfDomainModel}. Tests verify the direct composition, from which
 * transitivity follows.
 */
class MetaAnnotationStructureTest {

    // --- Meta-annotation retention ---

    @Test
    void archType_hasRuntimeRetention() {
        assertRuntimeRetention(ArchType.class);
    }

    @Test
    void archComponent_hasRuntimeRetention() {
        assertRuntimeRetention(ArchComponent.class);
    }

    @Test
    void partOfDomainModel_hasRuntimeRetention() {
        assertRuntimeRetention(PartOfDomainModel.class);
    }

    // --- @ArchComponent and @PartOfDomainModel carry @ArchType ---

    @Test
    void archComponent_isAnnotatedWithArchType() {
        assertThat(ArchComponent.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

    @Test
    void partOfDomainModel_isAnnotatedWithArchType() {
        assertThat(PartOfDomainModel.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

    // --- DomainEntity ---

    @Test
    void domainEntity_isAnnotatedWithPartOfDomainModel() {
        assertThat(DomainEntity.class.isAnnotationPresent(PartOfDomainModel.class)).isTrue();
    }

    @Test
    void domainEntity_isNotAnnotatedWithArchComponent() {
        assertThat(DomainEntity.class.isAnnotationPresent(ArchComponent.class)).isFalse();
    }

    // --- DomainValueObject ---

    @Test
    void domainValueObject_isAnnotatedWithPartOfDomainModel() {
        assertThat(DomainValueObject.class.isAnnotationPresent(PartOfDomainModel.class)).isTrue();
    }

    @Test
    void domainValueObject_isNotAnnotatedWithArchComponent() {
        assertThat(DomainValueObject.class.isAnnotationPresent(ArchComponent.class)).isFalse();
    }

    // --- DomainService ---

    @Test
    void domainService_isAnnotatedWithPartOfDomainModel() {
        assertThat(DomainService.class.isAnnotationPresent(PartOfDomainModel.class)).isTrue();
    }

    @Test
    void domainService_isAnnotatedWithArchComponent() {
        assertThat(DomainService.class.isAnnotationPresent(ArchComponent.class)).isTrue();
    }

    // --- ApplicationService ---

    @Test
    void applicationService_isAnnotatedWithArchComponent() {
        assertThat(ApplicationService.class.isAnnotationPresent(ArchComponent.class)).isTrue();
    }

    @Test
    void applicationService_isNotAnnotatedWithPartOfDomainModel() {
        assertThat(ApplicationService.class.isAnnotationPresent(PartOfDomainModel.class)).isFalse();
    }

    // --- DrivingPort ---

    @Test
    void drivingPort_isAnnotatedWithArchType() {
        assertThat(DrivingPort.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

    @Test
    void drivingPort_isNotAnnotatedWithArchComponent() {
        assertThat(DrivingPort.class.isAnnotationPresent(ArchComponent.class)).isFalse();
    }

    // --- DrivingAdapter ---

    @Test
    void drivingAdapter_isAnnotatedWithArchComponent() {
        assertThat(DrivingAdapter.class.isAnnotationPresent(ArchComponent.class)).isTrue();
    }

    // --- InfrastructureServicePort ---

    @Test
    void infrastructureServicePort_isAnnotatedWithArchType() {
        assertThat(InfrastructureServicePort.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

    @Test
    void infrastructureServicePort_isNotAnnotatedWithArchComponent() {
        assertThat(InfrastructureServicePort.class.isAnnotationPresent(ArchComponent.class)).isFalse();
    }

    // --- InfrastructureServiceAdapter ---

    @Test
    void infrastructureServiceAdapter_isAnnotatedWithArchComponent() {
        assertThat(InfrastructureServiceAdapter.class.isAnnotationPresent(ArchComponent.class)).isTrue();
    }

    private void assertRuntimeRetention(Class<? extends Annotation> annotation) {
        var retention = annotation.getAnnotation(java.lang.annotation.Retention.class);
        assertThat(retention).as("@Retention missing on %s", annotation.getSimpleName()).isNotNull();
        assertThat(retention.value()).isEqualTo(java.lang.annotation.RetentionPolicy.RUNTIME);
    }
}
