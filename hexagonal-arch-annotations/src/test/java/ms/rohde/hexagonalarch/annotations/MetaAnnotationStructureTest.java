package ms.rohde.hexagonalarch.annotations;

import org.junit.jupiter.api.Test;

import java.lang.annotation.Annotation;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies that all concrete arch annotations carry the correct meta-annotations,
 * and that the meta-annotation hierarchy itself is correctly structured.
 */
class MetaAnnotationStructureTest {

    @Test
    void archType_isAnnotationTypeTarget() {
        assertThat(ArchType.class.isAnnotation()).isTrue();
        assertThat(retentionOf(ArchType.class)).isEqualTo(java.lang.annotation.RetentionPolicy.RUNTIME);
    }

    @Test
    void archComponent_isAnnotationTypeTarget() {
        assertThat(ArchComponent.class.isAnnotation()).isTrue();
        assertThat(retentionOf(ArchComponent.class)).isEqualTo(java.lang.annotation.RetentionPolicy.RUNTIME);
    }

    @Test
    void partOfDomainModel_isAnnotationTypeTarget() {
        assertThat(PartOfDomainModel.class.isAnnotation()).isTrue();
        assertThat(retentionOf(PartOfDomainModel.class)).isEqualTo(java.lang.annotation.RetentionPolicy.RUNTIME);
    }

    // --- DomainEntity ---

    @Test
    void domainEntity_isAnnotatedWithArchType() {
        assertThat(DomainEntity.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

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
    void domainValueObject_isAnnotatedWithArchType() {
        assertThat(DomainValueObject.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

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
    void domainService_isAnnotatedWithArchType() {
        assertThat(DomainService.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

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
    void applicationService_isAnnotatedWithArchType() {
        assertThat(ApplicationService.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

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
    void drivingAdapter_isAnnotatedWithArchType() {
        assertThat(DrivingAdapter.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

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
    void infrastructureServiceAdapter_isAnnotatedWithArchType() {
        assertThat(InfrastructureServiceAdapter.class.isAnnotationPresent(ArchType.class)).isTrue();
    }

    @Test
    void infrastructureServiceAdapter_isAnnotatedWithArchComponent() {
        assertThat(InfrastructureServiceAdapter.class.isAnnotationPresent(ArchComponent.class)).isTrue();
    }

    private java.lang.annotation.RetentionPolicy retentionOf(Class<? extends Annotation> annotation) {
        var retention = annotation.getAnnotation(java.lang.annotation.Retention.class);
        assertThat(retention).as("@Retention missing on %s", annotation.getSimpleName()).isNotNull();
        return retention.value();
    }
}
