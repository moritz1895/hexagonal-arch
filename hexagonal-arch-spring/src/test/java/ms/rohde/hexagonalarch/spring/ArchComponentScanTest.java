package ms.rohde.hexagonalarch.spring;

import ms.rohde.hexagonalarch.spring.fixtures.AComponent;
import ms.rohde.hexagonalarch.spring.fixtures.ADomainEntity;
import ms.rohde.hexagonalarch.spring.fixtures.ADomainService;
import ms.rohde.hexagonalarch.spring.fixtures.ADomainValueObject;
import ms.rohde.hexagonalarch.spring.fixtures.ADrivingAdapter;
import ms.rohde.hexagonalarch.spring.fixtures.AnInfrastructureServiceAdapter;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;


import static org.assertj.core.api.Assertions.assertThat;

class ArchComponentScanTest {

    private AnnotationConfigApplicationContext context;

    @BeforeEach
    void setUp() {
        context = new AnnotationConfigApplicationContext(ScanConfig.class);
    }

    @AfterEach
    void tearDown() {
        context.close();
    }

    @Test
    void scan_givenApplicationService_thenRegisteredAsBean() {
        assertThat(context.containsBean(beanName(AComponent.class))).isTrue();
    }

    @Test
    void scan_givenDomainService_thenRegisteredAsBean() {
        assertThat(context.containsBean(beanName(ADomainService.class))).isTrue();
    }

    @Test
    void scan_givenDrivingAdapter_thenRegisteredAsBean() {
        assertThat(context.containsBean(beanName(ADrivingAdapter.class))).isTrue();
    }

    @Test
    void scan_givenInfrastructureServiceAdapter_thenRegisteredAsBean() {
        assertThat(context.containsBean(beanName(AnInfrastructureServiceAdapter.class))).isTrue();
    }

    @Test
    void scan_givenDomainEntity_thenNotRegisteredAsBean() {
        assertThat(context.containsBean(beanName(ADomainEntity.class))).isFalse();
    }

    @Test
    void scan_givenDomainValueObject_thenNotRegisteredAsBean() {
        assertThat(context.containsBean(beanName(ADomainValueObject.class))).isFalse();
    }

    @Test
    void scan_givenApplicationService_thenSingleton() {
        var first = context.getBean(AComponent.class);
        var second = context.getBean(AComponent.class);
        assertThat(first).isSameAs(second);
    }

    /**
     * Mirrors Spring's bean name derivation (AnnotationBeanNameGenerator → Introspector.decapitalize):
     * if the first two characters are both uppercase, the name is left as-is.
     */
    private String beanName(Class<?> clazz) {
        String name = clazz.getSimpleName();
        if (name.length() >= 2 && Character.isUpperCase(name.charAt(0)) && Character.isUpperCase(name.charAt(1))) {
            return name;
        }
        return Character.toLowerCase(name.charAt(0)) + name.substring(1);
    }

    @Configuration
    @ArchComponentScan("ms.rohde.hexagonalarch.spring.fixtures")
    static class ScanConfig {
    }
}
