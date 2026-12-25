package com.arc_e_tect.gradle.architecture;

import org.gradle.testkit.runner.BuildResult;
import org.gradle.testkit.runner.GradleRunner;
import org.gradle.testkit.runner.TaskOutcome;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("ArchitectureValidatorIntegration")
class ArchitectureValidatorIntegrationTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("should fail build when architecture tests violate rules")
    void shouldFailBuildWhenArchitectureViolationsExist() throws IOException {
        Path projectDir = createProjectWithFailingArchitectureTest("fail-on-violation", false);

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput()).contains("Architecture validation failed with");
        assertThat(result.getOutput()).contains("failing rule");
    }

    @Test
    @DisplayName("should report violations and pass when ignoreFailures is true")
    void shouldReportViolationsAndPassWhenIgnoreFailuresIsTrue() throws IOException {
        Path projectDir = createProjectWithFailingArchitectureTest("ignore-failures", true);

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).contains("FAILED");

        Path xmlReportDir = projectDir.resolve("build/reports/architecture-validator/xml");
        assertThat(xmlReportDir).isDirectory();
        String mergedXml = readAllXml(xmlReportDir);
        assertThat(mergedXml).contains("failures=");
        assertThat(mergedXml).doesNotContain("failures=\"0\"");
    }

    @Test
    @DisplayName("should pass for empty hexagonal package structure")
    void shouldPassForEmptyHexagonalPackageStructure() throws IOException {
        Path projectDir = createProjectWithEmptyHexagonalPackageStructure("empty-hexagonal-packages");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).doesNotContain("outbound_ports_reside_in_correct_package FAILED");
    }

    @Test
    @DisplayName("should fail when port interfaces are outside configured port packages")
    void shouldFailWhenPortInterfacesAreOutsideConfiguredPortPackages() throws IOException {
        Path projectDir = createProjectWithMisplacedPortInterfaces("misplaced-port-interfaces");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput()).contains("inbound_ports_reside_in_correct_package FAILED");
    }

    @Test
    @DisplayName("should allow adapters to implement outbound ports that use domain objects")
    void shouldAllowAdaptersToImplementOutboundPortsThatUseDomainObjects() throws IOException {
        Path projectDir = createProjectWithAdapterUsingDomainObjectsThroughPort("adapter-uses-domain-through-port");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).doesNotContain("FAILED");
    }

    @Test
    @DisplayName("should allow inbound ports to use command and query data types")
    void shouldAllowInboundPortsToUseCommandAndQueryDataTypes() throws IOException {
        Path projectDir = createProjectWithInboundPortUsingCommandAndQuery("inbound-port-uses-command-and-query");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).doesNotContain("inbound_ports_must_be_interfaces FAILED");
    }

    @Test
    @DisplayName("should forward generic and hexagonal rule pack properties to the architecture test JVM")
    void shouldForwardGenericAndHexagonalRulePackPropertiesToArchitectureTestJvm() throws IOException {
        Path projectDir = createProjectWithRulePackPropertyForwarding("rule-pack-property-forwarding");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).contains("FAILED");

        Path xmlReportDir = projectDir.resolve("build/reports/architecture-validator/xml");
        assertThat(xmlReportDir).isDirectory();
        String mergedXml = readAllXml(xmlReportDir);
        assertThat(mergedXml).contains("rulesDisabled=SomeClass.someMethod");
        assertThat(mergedXml).contains("namingConventionsEnabled=true");
    }

    @Test
    @DisplayName("should forward the naming-convention suffixes to the architecture test JVM")
    void shouldForwardNamingConventionSuffixesToArchitectureTestJvm() throws IOException {
        Path projectDir = createProjectWithNamingConventionSuffixForwarding("naming-convention-suffix-forwarding");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml)
                .contains("inboundPortSuffixes=[UseCase,Handler]")
                .contains("inboundPortReservedSuffixes=[Handler]")
                .contains("domainServiceSuffixes=[Service,Policy]")
                .contains("domainServiceReservedSuffixes=[]")
                .contains("configurationSuffixes=[Configuration,Module]")
                .contains("configurationReservedSuffixes=[Configuration]")
                .contains("configurationPropertiesSuffixes=[Properties]")
                .contains("configurationPropertiesReservedSuffixes=[Properties]");
    }

    @Test
    @DisplayName("should enforce the default composition-root naming conventions")
    void shouldEnforceDefaultCompositionRootNamingConventions() throws IOException {
        Path projectDir = createHexagonalProject("composition-root-naming-defaults", """
                        namingConventionsEnabled = true
                """);
        writeArchtestSource(projectDir, "configuration/ApplicationConfiguration.java", "public class ApplicationConfiguration {}");
        writeArchtestSource(projectDir, "configuration/MailProperties.java",
                "public record MailProperties(String host, Retry retry) { public record Retry(int attempts) {} }");
        writeArchtestSource(projectDir, "configuration/package-info.java", "");
        writeArchtestSource(projectDir, "configuration/OrderWiring.java", "public class OrderWiring {}");
        writeArchtestSource(projectDir, "adapter/outbound/mail/MailConfiguration.java", "public class MailConfiguration {}");
        writeArchtestSource(projectDir, "application/domain/model/ProductProperties.java", "public class ProductProperties {}");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("configuration_classes_should_have_conventional_suffix FAILED")
                .contains("conventionally_named_configuration_classes_reside_in_configuration_package FAILED");
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml)
                .contains("Top-level classes in the configuration package must end with 'Configuration' or 'Properties'")
                .contains("Classes named with the 'Configuration' suffix")
                .contains("configuration.OrderWiring does not have simple name ending with 'Configuration' or 'Properties'")
                .contains("adapter.outbound.mail.MailConfiguration")
                .doesNotContain("ApplicationConfiguration")
                .doesNotContain("MailProperties")
                .doesNotContain("package-info")
                .doesNotContain("ProductProperties");
    }

    @Test
    @DisplayName("should claim the Properties suffix only when it is reserved")
    void shouldClaimThePropertiesSuffixOnlyWhenItIsReserved() throws IOException {
        Path projectDir = createHexagonalProject("composition-root-naming-reserved-properties", """
                        namingConventionsEnabled = true
                        configurationPropertiesReservedSuffixes = ['Properties']
                """);
        writeArchtestSource(projectDir, "configuration/MailProperties.java", "public record MailProperties(String host) {}");
        writeArchtestSource(projectDir, "application/domain/model/ProductProperties.java", "public class ProductProperties {}");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("conventionally_named_configuration_classes_reside_in_configuration_package FAILED")
                .doesNotContain("configuration_classes_should_have_conventional_suffix FAILED");
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml)
                .contains("Classes named with the 'Configuration' or 'Properties' suffix")
                .contains("application.domain.model.ProductProperties")
                .doesNotContain("MailProperties");
    }

    @Test
    @DisplayName("should enforce custom composition-root naming conventions")
    void shouldEnforceCustomCompositionRootNamingConventions() throws IOException {
        Path projectDir = createHexagonalProject("composition-root-naming-custom", """
                        namingConventionsEnabled = true
                        configurationSuffixes = ['Module']
                        configurationReservedSuffixes = ['Module']
                        configurationPropertiesSuffixes = ['Settings']
                """);
        writeArchtestSource(projectDir, "configuration/ApplicationModule.java", "public class ApplicationModule {}");
        writeArchtestSource(projectDir, "configuration/MailSettings.java", "public record MailSettings(String host) {}");
        writeArchtestSource(projectDir, "configuration/ApplicationConfiguration.java", "public class ApplicationConfiguration {}");
        writeArchtestSource(projectDir, "adapter/outbound/mail/MailModule.java", "public class MailModule {}");
        writeArchtestSource(projectDir, "adapter/outbound/mail/MailConfiguration.java", "public class MailConfiguration {}");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("configuration_classes_should_have_conventional_suffix FAILED")
                .contains("conventionally_named_configuration_classes_reside_in_configuration_package FAILED");
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml)
                .contains("Top-level classes in the configuration package must end with 'Module' or 'Settings'")
                .contains("Classes named with the 'Module' suffix")
                .contains("configuration.ApplicationConfiguration")
                .contains("adapter.outbound.mail.MailModule")
                .doesNotContain("ApplicationModule")
                .doesNotContain("MailSettings")
                .doesNotContain("MailConfiguration");
    }

    @Test
    @DisplayName("should enforce the default naming-convention suffixes in both directions")
    void shouldEnforceDefaultNamingConventionSuffixesInBothDirections() throws IOException {
        Path projectDir = createHexagonalProject("naming-convention-defaults", """
                        namingConventionsEnabled = true
                """);
        writeArchtestSource(projectDir, "application/port/inbound/PlaceOrderUseCase.java", "public interface PlaceOrderUseCase {}");
        writeArchtestSource(projectDir, "application/port/inbound/CancelOrderInputPort.java", "public interface CancelOrderInputPort {}");
        writeArchtestSource(projectDir, "application/port/inbound/OrderPlacer.java", "public interface OrderPlacer {}");
        writeArchtestSource(projectDir, "application/domain/service/PricingService.java", "public class PricingService {}");
        writeArchtestSource(projectDir, "application/domain/service/DiscountPolicy.java", "public class DiscountPolicy {}");
        writeArchtestSource(projectDir, "application/domain/service/PriceCalculator.java", "public class PriceCalculator {}");
        writeArchtestSource(projectDir, "application/domain/model/CancellationPolicy.java", "public class CancellationPolicy {}");
        writeArchtestSource(projectDir, "adapter/inbound/web/CheckoutInputPort.java", "public class CheckoutInputPort {}");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("inbound_ports_should_have_conventional_suffix FAILED")
                .contains("conventionally_named_inbound_ports_reside_in_inbound_port_package FAILED")
                .contains("domain_services_should_have_conventional_suffix FAILED")
                .contains("conventionally_named_domain_services_reside_in_domain_service_package FAILED")
                .doesNotContain("inbound_ports_reside_in_correct_package FAILED");
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml)
                .contains("Inbound port interfaces must end with 'UseCase' or 'InputPort'")
                .contains("Domain service classes must end with 'Service' or 'Policy'")
                .contains("application.port.inbound.OrderPlacer does not have simple name ending with 'UseCase' or 'InputPort'")
                .contains("application.domain.service.PriceCalculator does not have simple name ending with 'Service' or 'Policy'")
                .contains("application.domain.model.CancellationPolicy")
                .contains("adapter.inbound.web.CheckoutInputPort")
                .doesNotContain("PlaceOrderUseCase")
                .doesNotContain("CancelOrderInputPort")
                .doesNotContain("PricingService")
                .doesNotContain("DiscountPolicy");
    }

    @Test
    @DisplayName("should enforce custom naming-convention suffixes in both directions")
    void shouldEnforceCustomNamingConventionSuffixesInBothDirections() throws IOException {
        Path projectDir = createHexagonalProject("naming-convention-custom", """
                        namingConventionsEnabled = true
                        inboundPortSuffixes = ['UseCase', 'Handler']
                        inboundPortReservedSuffixes = ['Handler']
                        domainServiceSuffixes = ['Service', 'Calculator']
                        domainServiceReservedSuffixes = ['Calculator']
                """);
        writeArchtestSource(projectDir, "application/port/inbound/PlaceOrderHandler.java", "public interface PlaceOrderHandler {}");
        writeArchtestSource(projectDir, "application/port/inbound/CancelOrderUseCase.java", "public interface CancelOrderUseCase {}");
        writeArchtestSource(projectDir, "application/port/inbound/OrderPlacer.java", "public interface OrderPlacer {}");
        writeArchtestSource(projectDir, "application/domain/service/PriceCalculator.java", "public class PriceCalculator {}");
        writeArchtestSource(projectDir, "application/domain/service/DiscountPolicy.java", "public class DiscountPolicy {}");
        writeArchtestSource(projectDir, "application/domain/model/TaxCalculator.java", "public class TaxCalculator {}");
        writeArchtestSource(projectDir, "application/domain/model/CustomerService.java", "public class CustomerService {}");
        writeArchtestSource(projectDir, "adapter/inbound/web/WebHandler.java", "public class WebHandler {}");
        writeArchtestSource(projectDir, "adapter/inbound/web/CheckoutUseCase.java", "public class CheckoutUseCase {}");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("inbound_ports_should_have_conventional_suffix FAILED")
                .contains("conventionally_named_inbound_ports_reside_in_inbound_port_package FAILED")
                .contains("domain_services_should_have_conventional_suffix FAILED")
                .contains("conventionally_named_domain_services_reside_in_domain_service_package FAILED");
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml)
                .contains("Inbound port interfaces must end with 'UseCase' or 'Handler'")
                .contains("Domain service classes must end with 'Service' or 'Calculator'")
                .contains("Classes named with the 'Handler' suffix")
                .contains("Classes named with the 'Calculator' suffix")
                .contains("application.port.inbound.OrderPlacer")
                .contains("application.domain.service.DiscountPolicy")
                .contains("application.domain.model.TaxCalculator")
                .contains("adapter.inbound.web.WebHandler")
                .doesNotContain("PlaceOrderHandler")
                .doesNotContain("CancelOrderUseCase")
                .doesNotContain("PriceCalculator")
                .doesNotContain("CustomerService")
                .doesNotContain("CheckoutUseCase");
    }

    @Test
    @DisplayName("should not claim a suffix for the whole code base when it is not reserved")
    void shouldNotClaimASuffixWhenItIsNotReserved() throws IOException {
        Path projectDir = createHexagonalProject("naming-convention-unreserved-policy", """
                        namingConventionsEnabled = true
                        domainServiceReservedSuffixes = ['Service']
                """);
        writeArchtestSource(projectDir, "application/port/inbound/PlaceOrderUseCase.java", "public interface PlaceOrderUseCase {}");
        writeArchtestSource(projectDir, "application/domain/service/DiscountPolicy.java", "public class DiscountPolicy {}");
        writeArchtestSource(projectDir, "application/domain/model/CancellationPolicy.java", "public class CancellationPolicy {}");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).doesNotContain("FAILED");
    }

    @Test
    @DisplayName("should exempt nested and synthetic classes from the inbound port and domain service suffix rules")
    void shouldExemptNestedAndSyntheticClassesFromInboundPortAndDomainServiceSuffixRules() throws IOException {
        Path projectDir = createHexagonalProject("naming-convention-top-level-classes", """
                        namingConventionsEnabled = true
                """);
        writeArchtestSource(projectDir, "application/port/inbound/PlaceOrderUseCase.java",
                "public interface PlaceOrderUseCase { interface Callback {} record Receipt(String orderId) {} }");
        writeArchtestSource(projectDir, "application/domain/model/DeliverySpeed.java",
                "public enum DeliverySpeed { FAST, SLOW }");
        // A switch on an enum of another class compiles into a synthetic ShippingService$1.
        writeArchtestSource(projectDir, "application/domain/service/ShippingService.java", """
                import com.example.archtest.application.domain.model.DeliverySpeed;

                public class ShippingService {
                    public record Quote(int days) {}

                    private record Leg(int days) {}

                    public Quote quote(DeliverySpeed speed) {
                        return new Quote(switch (speed) {
                            case FAST -> 1;
                            case SLOW -> 5;
                        });
                    }
                }""");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).doesNotContain("FAILED");
        assertThat(projectDir.resolve("build/classes/java/main/com/example/archtest/application/domain/service/ShippingService$1.class"))
                .as("the enum switch must compile into the synthetic class this test is about")
                .exists();
    }

    @Test
    @DisplayName("should not report the nested records of a sealed outbound port as port contracts")
    void shouldNotReportNestedRecordsOfSealedOutboundPortAsPortContracts() throws IOException {
        Path projectDir = createHexagonalProject("sealed-outbound-port-with-nested-records", "");
        writeArchtestSource(projectDir, "application/port/outbound/FieldDataLookup.java", """
                import java.util.List;

                public sealed interface FieldDataLookup {
                    record Found(List<String> fieldData) implements FieldDataLookup {}
                    record NotFound(String fieldName) implements FieldDataLookup {}
                }""");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).doesNotContain("FAILED");
    }

    @Test
    @DisplayName("should not report a record nested in a use case interface as an inbound port contract")
    void shouldNotReportRecordNestedInUseCaseAsInboundPortContract() throws IOException {
        Path projectDir = createHexagonalProject("use-case-with-nested-record", "");
        writeArchtestSource(projectDir, "application/port/inbound/PlaceOrderUseCase.java", """
                public interface PlaceOrderUseCase {
                    record Receipt(String orderId) {}

                    Receipt place(String productId);
                }""");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).doesNotContain("FAILED");
    }

    @Test
    @DisplayName("should not claim nested types with a reserved suffix for the role's packages")
    void shouldNotClaimNestedTypesWithReservedSuffixForRolePackages() throws IOException {
        Path projectDir = createHexagonalProject("nested-types-with-reserved-suffixes", """
                        namingConventionsEnabled = true
                """);
        writeArchtestSource(projectDir, "adapter/inbound/web/CheckoutController.java",
                "public class CheckoutController { public interface CallbackInputPort {} }");
        writeArchtestSource(projectDir, "application/domain/model/Order.java",
                "public class Order { public enum CancellationPolicy { FREE, PAID } }");
        writeArchtestSource(projectDir, "adapter/outbound/mail/MailClient.java",
                "public class MailClient { record RetryConfiguration(int attempts) {} }");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(result.task(":testArchitecture").getOutcome()).isEqualTo(TaskOutcome.SUCCESS);
        assertThat(result.getOutput()).doesNotContain("FAILED");
    }

    @Test
    @DisplayName("should still report a concrete top-level class in a port package, but not its nested records")
    void shouldStillReportConcreteTopLevelClassInPortPackage() throws IOException {
        Path projectDir = createHexagonalProject("concrete-class-in-outbound-port-package", "");
        writeArchtestSource(projectDir, "application/port/outbound/FieldDataLookup.java",
                "public class FieldDataLookup { public record Found(String value) {} }");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput()).contains("outbound_ports_must_be_interfaces FAILED");
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml)
                .contains("application.port.outbound.FieldDataLookup> is no interface")
                .doesNotContain("FieldDataLookup$Found");
    }

    @Test
    @DisplayName("should still report a forbidden dependency of a type nested in a port")
    void shouldStillReportForbiddenDependencyOfTypeNestedInPort() throws IOException {
        Path projectDir = createHexagonalProject("nested-port-type-with-forbidden-dependency", "");
        writeArchtestSource(projectDir, "application/port/outbound/DocumentStore.java", """
                import java.net.URI;

                public interface DocumentStore {
                    record Location(URI uri) {}
                }""");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("ports_must_only_depend_on_domain_ports_or_jdk_core FAILED")
                .doesNotContain("outbound_ports_must_be_interfaces FAILED");
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml).contains("application.port.outbound.DocumentStore$Location");
    }

    @Test
    @DisplayName("should derive the always-on inbound port package rule from the reserved inbound port suffixes")
    void shouldDeriveInboundPortPackageRuleFromReservedSuffixes() throws IOException {
        Path projectDir = createHexagonalProject("inbound-port-package-rule-reserved-suffixes", """
                        inboundPortSuffixes = ['UseCase', 'Handler']
                        inboundPortReservedSuffixes = ['Handler']
                """);
        writeArchtestSource(projectDir, "adapter/inbound/web/WebHandler.java", "public interface WebHandler {}");
        writeArchtestSource(projectDir, "adapter/inbound/web/LegacyUseCase.java", "public interface LegacyUseCase {}");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput()).contains("inbound_ports_reside_in_correct_package FAILED");
        String mergedXml = readReportText(projectDir);
        assertThat(mergedXml)
                .contains("adapter.inbound.web.WebHandler")
                .doesNotContain("LegacyUseCase");
    }

    @Test
    @DisplayName("should fail at configuration time on an invalid naming-convention suffix configuration")
    void shouldFailAtConfigurationTimeOnInvalidNamingConventionSuffixes() throws IOException {
        Path projectDir = createHexagonalProject("naming-convention-invalid-reserved-suffix", """
                        domainServiceReservedSuffixes = ['Service', 'Manager']
                """);

        BuildResult result = createRunner(projectDir)
                .withArguments("help", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("architectureValidator.hexagonalArchitecture.domainServiceReservedSuffixes contains 'Manager'");
    }

    @Test
    @DisplayName("should fail when inbound adapters depend on service implementations directly")
    void shouldFailWhenInboundAdaptersDependOnServiceImplementationsDirectly() throws IOException {
        Path projectDir = createProjectWithAdapterDependingOnServiceImplementation("adapter-depends-on-service");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput()).contains("adapters_must_not_depend_on_domain_services_directly FAILED");
    }

    @Test
    @DisplayName("should fail when inbound adapters depend directly on domain model classes")
    void shouldFailWhenInboundAdaptersDependOnDomainModelClasses() throws IOException {
        Path projectDir = createProjectWithInboundAdapterDependingOnDomainModel("inbound-adapter-depends-on-domain");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("inbound_adapters_must_access_application_through_inbound_ports FAILED");
    }

    @Test
    @DisplayName("should fail when inbound adapters depend on configured denylisted packages")
    void shouldFailWhenInboundAdaptersDependOnConfiguredDenylistedPackages() throws IOException {
        Path projectDir = createProjectWithInboundAdapterDependingOnDenylistedPackage(
                "inbound-adapter-depends-on-denylisted-package");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("inbound_adapters_must_access_application_through_inbound_ports FAILED");
    }

    @Test
    @DisplayName("should fail when a domain model uses a source-retained annotation outside its allow-list")
    void shouldFailWhenDomainModelUsesSourceRetainedAnnotationOutsideAllowList() throws IOException {
        Path projectDir = createProjectWithSourceRetainedDomainAnnotation("source-retained-domain-annotation");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput()).contains("source_annotation_dependencies_must_obey_core_allow_lists");
        String mergedXml = readAllXml(projectDir.resolve("build/reports/architecture-validator/xml"));
        assertThat(mergedXml)
                .contains("domain_must_only_depend_on_domain_or_jdk_core")
                .contains("lombok.Getter");
    }

    @Test
    @DisplayName("should fail when an outbound adapter depends on an inbound port or on one of its messages")
    void shouldFailWhenOutboundAdaptersDependOnInboundPorts() throws IOException {
        Path projectDir = createHexagonalProject("outbound-adapter-to-inbound-port", "");
        writeAdapterDirectionSources(projectDir, "application/port/inbound", "adapter/outbound");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("outbound_adapters_must_not_depend_on_inbound_ports FAILED")
                .contains("Architecture validation failed with 1 failing rule(s)");
        assertThat(readReportText(projectDir))
                .contains("Outbound adapters are called by the application core")
                .contains("adapter.outbound.persistence.ReenteringAdapter")
                .contains("adapter.outbound.messaging.CommandReadingAdapter")
                .doesNotContain("StoringAdapter")
                .doesNotContain("HttpCallingAdapter");
    }

    @Test
    @DisplayName("should recognise outbound adapters and inbound ports by the configured packages")
    void shouldApplyTheAdapterDirectionRuleToConfiguredPackages() throws IOException {
        Path projectDir = createHexagonalProject("outbound-adapter-to-custom-inbound-port", """
                        inPorts = ['..api..']
                        outboundAdapters = ['..driven..']
                """);
        writeAdapterDirectionSources(projectDir, "api", "driven");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput()).contains("outbound_adapters_must_not_depend_on_inbound_ports FAILED");
        assertThat(readReportText(projectDir))
                .contains("driven.persistence.ReenteringAdapter")
                .contains("driven.messaging.CommandReadingAdapter")
                .doesNotContain("StoringAdapter")
                .doesNotContain("HttpCallingAdapter");
    }

    @Test
    @DisplayName("should fail when an inbound adapter depends on an outbound port")
    void shouldFailWhenInboundAdaptersDependOnOutboundPorts() throws IOException {
        Path projectDir = createHexagonalProject("inbound-adapter-to-outbound-port", "");
        writeArchtestSource(projectDir, "application/port/outbound/OrderRepository.java",
                "public interface OrderRepository { void remove(String id); }");
        writeArchtestSource(projectDir, "adapter/inbound/web/OrderController.java",
                "public class OrderController { private com.example.archtest.application.port.outbound.OrderRepository orders; }");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("inbound_adapters_must_access_application_through_inbound_ports FAILED")
                .contains("Architecture validation failed with 1 failing rule(s)");
    }

    /**
     * Two outbound adapters that reach back into the core through an inbound port, and two that do
     * not: one stores domain objects, the other calls an API from the outside, over HTTP.
     */
    private void writeAdapterDirectionSources(Path projectDir, String inPorts, String outboundAdapters) throws IOException {
        String inPortsPackage = "com.example.archtest." + inPorts.replace('/', '.');
        writeArchtestSource(projectDir, "application/domain/model/Order.java", "public record Order(String id) {}");
        writeArchtestSource(projectDir, "application/port/outbound/OrderRepository.java",
                "public interface OrderRepository { void store(com.example.archtest.application.domain.model.Order order); }");
        writeArchtestSource(projectDir, inPorts + "/NotifyCustomerUseCase.java",
                "public interface NotifyCustomerUseCase { void notifyCustomer(" + inPortsPackage
                        + ".command.NotifyCustomerCommand command); }");
        writeArchtestSource(projectDir, inPorts + "/command/NotifyCustomerCommand.java",
                "public record NotifyCustomerCommand(String orderId) {}");
        writeArchtestSource(projectDir, outboundAdapters + "/persistence/ReenteringAdapter.java",
                "public class ReenteringAdapter { private " + inPortsPackage + ".NotifyCustomerUseCase notifyCustomer; }");
        writeArchtestSource(projectDir, outboundAdapters + "/messaging/CommandReadingAdapter.java",
                "public class CommandReadingAdapter { void send(" + inPortsPackage
                        + ".command.NotifyCustomerCommand command) {} }");
        writeArchtestSource(projectDir, outboundAdapters + "/persistence/StoringAdapter.java", """
                public class StoringAdapter implements com.example.archtest.application.port.outbound.OrderRepository {
                    public void store(com.example.archtest.application.domain.model.Order order) {}
                }""");
        writeArchtestSource(projectDir, outboundAdapters + "/rest/HttpCallingAdapter.java",
                "public class HttpCallingAdapter { private java.net.http.HttpClient client; }");
    }

    @Test
    @DisplayName("should reject the word DTO in class, field, method and package names by default")
    void shouldRejectDtoInNamesByDefault() throws IOException {
        Path projectDir = createHexagonalProject("dto-names-rejected", "");
        writeArchtestSource(projectDir, "adapter/inbound/web/CustomerDTO.java", "public record CustomerDTO(String id) {}");
        writeArchtestSource(projectDir, "adapter/inbound/web/CustomerDtoMapper.java",
                "public class CustomerDtoMapper { static class AddressDTOs {} }");
        writeArchtestSource(projectDir, "adapter/inbound/web/FieldHolder.java",
                "public class FieldHolder { String customerDto; String dtoList; static final String USER_DTO = \"\"; String user_dto; }");
        writeArchtestSource(projectDir, "adapter/inbound/web/ComponentHolder.java",
                "public record ComponentHolder(String orderDto) {}");
        writeArchtestSource(projectDir, "adapter/inbound/web/MethodHolder.java", """
                public class MethodHolder {
                    String toDto() { Runnable later = () -> System.out.println("later"); later.run(); return ""; }
                }""");
        writeArchtestSource(projectDir, "adapter/inbound/web/dto/PackagedRequest.java", "public class PackagedRequest {}");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("classes_must_not_be_named_dto FAILED")
                .contains("fields_must_not_be_named_dto FAILED")
                .contains("methods_must_not_be_named_dto FAILED")
                .contains("packages_must_not_be_named_dto FAILED")
                .contains("Architecture validation failed with 4 failing rule(s)");
        assertThat(readReportText(projectDir))
                .contains("DTO is not a role in a hexagonal architecture")
                .contains("Command, Query or Result at an inbound port")
                .contains("web.CustomerDTO> ")
                .contains("web.CustomerDtoMapper> ")
                .contains("web.CustomerDtoMapper$AddressDTOs> ")
                .contains("FieldHolder.customerDto> ")
                .contains("FieldHolder.dtoList> ")
                .contains("FieldHolder.USER_DTO> ")
                .contains("FieldHolder.user_dto> ")
                .contains("ComponentHolder.orderDto> ")
                .contains("MethodHolder.toDto()> ")
                .contains("web.dto.PackagedRequest> ")
                // The accessor repeats the record component, and the compiler named the lambda.
                .doesNotContain("ComponentHolder.orderDto()")
                .doesNotContain("lambda$toDto");
    }

    @Test
    @DisplayName("should accept names in which dto is not a word")
    void shouldAcceptNamesInWhichDtoIsNotAWord() throws IOException {
        Path projectDir = createHexagonalProject("dto-not-a-word", "");
        writeArchtestSource(projectDir, "adapter/inbound/web/AddToCart.java", """
                public class AddToCart {
                    String assignedTo; String boundTo; String idToken;
                    java.time.Instant truncatedTo() { return null; }
                    void addToCart() {}
                }""");
        writeArchtestSource(projectDir, "adapter/inbound/web/Dtorak.java", "public class Dtorak {}");
        writeArchtestSource(projectDir, "adapter/inbound/web/relatedto/Link.java", "public class Link {}");

        createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(readReportText(projectDir)).contains("testcase name=\"classes_must_not_be_named_dto\"");
    }

    @Test
    @DisplayName("should accept the word DTO in outbound adapters by default")
    void shouldAcceptDtoInOutboundAdaptersByDefault() throws IOException {
        Path projectDir = createHexagonalProject("dto-in-outbound-adapter", "");
        writeDtoSourcesTo(projectDir, "adapter/outbound/crm");

        createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(readReportText(projectDir)).contains("testcase name=\"classes_must_not_be_named_dto\"");
    }

    @Test
    @DisplayName("should follow the configured outbound adapters when dtoAllowedPackages is not set")
    void shouldFollowConfiguredOutboundAdapters() throws IOException {
        Path projectDir = createHexagonalProject("dto-in-configured-outbound-adapter", """
                        outboundAdapters = ['..driven..']
                """);
        writeDtoSourcesTo(projectDir, "driven/crm");

        createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(readReportText(projectDir)).contains("testcase name=\"classes_must_not_be_named_dto\"");
    }

    @Test
    @DisplayName("should accept the word DTO nowhere when dtoAllowedPackages is empty")
    void shouldAcceptDtoNowhereWhenNoPackageIsAllowed() throws IOException {
        Path projectDir = createHexagonalProject("dto-nowhere", """
                        dtoAllowedPackages = []
                """);
        writeDtoSourcesTo(projectDir, "adapter/outbound/crm");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput()).contains("Architecture validation failed with 4 failing rule(s)");
    }

    @Test
    @DisplayName("should reject dependencies on DTO types from outside the base package, unless their package is allowed")
    void shouldRejectDependenciesOnExternalDtoTypes() throws IOException {
        Path projectDir = createHexagonalProject("dto-dependencies", """
                        dtoAllowedPackages = ['..generated..']
                """);
        write(projectDir.resolve("src/main/java/org/vendor/shared/PartnerDTO.java"),
                "package org.vendor.shared;\n\npublic class PartnerDTO {}\n");
        write(projectDir.resolve("src/main/java/org/vendor/generated/InvoiceDTO.java"),
                "package org.vendor.generated;\n\npublic class InvoiceDTO {}\n");
        writeArchtestSource(projectDir, "adapter/inbound/web/SharedController.java",
                "public class SharedController { void handle(org.vendor.shared.PartnerDTO partner) {} }");
        writeArchtestSource(projectDir, "adapter/inbound/web/ArrayController.java",
                "public class ArrayController { private org.vendor.shared.PartnerDTO[] partners; }");
        writeArchtestSource(projectDir, "adapter/inbound/web/GeneratedController.java",
                "public class GeneratedController { void handle(org.vendor.generated.InvoiceDTO invoice) {} }");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("classes_must_not_depend_on_dto_types FAILED")
                .contains("Architecture validation failed with 1 failing rule(s)");
        assertThat(readReportText(projectDir))
                .contains("SharedController")
                .contains("ArrayController")
                .doesNotContain("GeneratedController");
    }

    @Test
    @DisplayName("should not report the users of a project class that is itself named DTO")
    void shouldReportAProjectClassNamedDtoOnlyOnce() throws IOException {
        Path projectDir = createHexagonalProject("dto-reported-once", "");
        writeArchtestSource(projectDir, "adapter/inbound/web/CustomerDTO.java", "public class CustomerDTO {}");
        writeArchtestSource(projectDir, "adapter/inbound/web/CustomerController.java",
                "public class CustomerController { void handle(CustomerDTO customer) {} }");

        BuildResult result = createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(result.getOutput())
                .contains("classes_must_not_be_named_dto FAILED")
                .contains("Architecture validation failed with 1 failing rule(s)");
    }

    @Test
    @DisplayName("should not generate the DTO rules when they are switched off")
    void shouldNotCheckDtoNamesWhenSwitchedOff() throws IOException {
        Path projectDir = createHexagonalProject("dto-rules-off", """
                        dtoNamingRulesEnabled = false
                """);
        writeDtoSourcesTo(projectDir, "adapter/inbound/web");

        createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(readReportText(projectDir)).doesNotContain("named_dto").doesNotContain("dto_types");
    }

    @Test
    @DisplayName("should report a handwritten architecture test named DTO by default")
    void shouldReportHandwrittenArchitectureTestNamedDto() throws IOException {
        Path projectDir = createHexagonalProject("dto-handwritten-test-reported", "");
        writeHandwrittenDtoTest(projectDir);

        createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .buildAndFail();

        assertThat(readReportText(projectDir)).contains("architecture.PartnerDtoTest> is named DTO");
    }

    @Test
    @DisplayName("should accept a handwritten architecture test named DTO when its package is allowed")
    void shouldAcceptHandwrittenArchitectureTestNamedDtoInAllowedPackage() throws IOException {
        Path projectDir = createHexagonalProject("dto-handwritten-test-allowed", """
                        dtoAllowedPackages = ['..adapter.outbound..', 'com.example.archtest.architecture..']
                """);
        writeHandwrittenDtoTest(projectDir);

        createRunner(projectDir)
                .withArguments("testArchitecture", "--stacktrace")
                .build();

        assertThat(readReportText(projectDir))
                .contains("testcase name=\"classes_must_not_be_named_dto\"")
                .contains("PartnerDtoTest");
    }

    private void writeHandwrittenDtoTest(Path projectDir) throws IOException {
        write(projectDir.resolve("src/testArchitecture/java/com/example/archtest/architecture/PartnerDtoTest.java"), """
                package com.example.archtest.architecture;

                import org.junit.jupiter.api.Test;

                class PartnerDtoTest {
                    @Test
                    void shouldRun() {}
                }
                """);
    }

    /** One violation of each DTO naming rule: a class, a field, a method and a package. */
    private void writeDtoSourcesTo(Path projectDir, String directory) throws IOException {
        writeArchtestSource(projectDir, directory + "/dto/CustomerDTO.java",
                "public class CustomerDTO { String addressDto; Object toDto() { return null; } }");
    }

    private Path createProjectWithFailingArchitectureTest(String projectName, boolean ignoreFailures) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    useBuiltInHexagonalRulePack = false
                    ignoreFailures = %s
                }
                """.formatted(ignoreFailures));

        write(projectDir.resolve("src/main/java/com/example/archtest/Dummy.java"), """
                package com.example.archtest;

                public class Dummy {
                }
                """);

        write(projectDir.resolve("src/testArchitecture/java/com/example/archtest/ManualArchitectureTest.java"), """
                package com.example.archtest;

                import org.junit.jupiter.api.Test;
                import static org.junit.jupiter.api.Assertions.fail;

                class ManualArchitectureTest {
                    @Test
                    void shouldFlagArchitectureViolation() {
                        fail("Intentional architecture rule violation for smoke test");
                    }
                }
                """);

        return projectDir;
    }

    private Path createProjectWithSourceRetainedDomainAnnotation(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                }
                """);

        write(projectDir.resolve("src/main/java/lombok/Getter.java"), """
                package lombok;

                import java.lang.annotation.ElementType;
                import java.lang.annotation.Retention;
                import java.lang.annotation.RetentionPolicy;
                import java.lang.annotation.Target;

                @Retention(RetentionPolicy.SOURCE)
                @Target(ElementType.TYPE)
                public @interface Getter {
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/domain/model/Order.java"), """
                package com.example.archtest.application.domain.model;

                import lombok.Getter;

                @Getter
                public record Order(String id) {
                }
                """);

        return projectDir;
    }

    private Path createProjectWithEmptyHexagonalPackageStructure(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    useBuiltInHexagonalRulePack = true
                    ignoreFailures = false
                    hexagonalArchitecture {
                        outboundAdapters = ['..adapter.outbound..']
                    }
                }
                """);

        Files.createDirectories(projectDir.resolve("src/main/java/com/example/archtest/application/port/inbound"));
        Files.createDirectories(projectDir.resolve("src/main/java/com/example/archtest/application/port/outbound"));
        Files.createDirectories(projectDir.resolve("src/main/java/com/example/archtest/application/domain"));
        Files.createDirectories(projectDir.resolve("src/main/java/com/example/archtest/application/service"));
        Files.createDirectories(projectDir.resolve("src/main/java/com/example/archtest/adapter/inbound"));
        Files.createDirectories(projectDir.resolve("src/main/java/com/example/archtest/adapter/outbound"));
        Files.createDirectories(projectDir.resolve("src/main/java/com/example/archtest/application/common"));

        return projectDir;
    }

    private Path createProjectWithInboundPortUsingCommandAndQuery(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    hexagonalArchitecture {
                        inPorts = ['..application.port.in..']
                    }
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/port/in/command/CreateOrderCommand.java"), """
                package com.example.archtest.application.port.in.command;

                public record CreateOrderCommand(String customerId) {
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/port/in/query/FindOrderQuery.java"), """
                package com.example.archtest.application.port.in.query;

                public record FindOrderQuery(String orderId) {
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/port/in/OrderUseCase.java"), """
                package com.example.archtest.application.port.in;

                import com.example.archtest.application.port.in.command.CreateOrderCommand;
                import com.example.archtest.application.port.in.query.FindOrderQuery;

                public interface OrderUseCase {
                    void create(CreateOrderCommand command);
                    String find(FindOrderQuery query);
                }
                """);

        return projectDir;
    }

    private Path createProjectWithRulePackPropertyForwarding(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    ignoreFailures = true
                    failOnViolation = false
                    rulesDisabled = ['SomeClass.someMethod']
                    hexagonalArchitecture {
                        namingConventionsEnabled = true
                    }
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/Dummy.java"), """
                package com.example.archtest;

                public class Dummy {
                }
                """);

        write(projectDir.resolve("src/testArchitecture/java/com/example/archtest/PropertyForwardingArchitectureTest.java"), """
                package com.example.archtest;

                import org.junit.jupiter.api.Test;

                import static org.junit.jupiter.api.Assertions.fail;

                class PropertyForwardingArchitectureTest {
                    @Test
                    void shouldExposeConfiguredProperties() {
                        String rulesDisabled = System.getProperty("architectureValidator.rules.disabled");
                        String namingConventionsEnabled = System.getProperty("architectureValidator.namingConventions.enabled");

                        if (!"SomeClass.someMethod".equals(rulesDisabled)
                                || !"true".equals(namingConventionsEnabled)) {
                            fail("rulesDisabled=" + rulesDisabled
                                    + "; namingConventionsEnabled=" + namingConventionsEnabled);
                        }

                        fail("rulesDisabled=" + rulesDisabled
                                + "; namingConventionsEnabled=" + namingConventionsEnabled);
                    }
                }
                """);

        return projectDir;
    }

    private Path createProjectWithMisplacedPortInterfaces(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    useBuiltInHexagonalRulePack = true
                    ignoreFailures = false
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/CreateOrderUseCase.java"), """
                package com.example.archtest.application;

                public interface CreateOrderUseCase {
                    void execute();
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/OrderRepository.java"), """
                package com.example.archtest.application;

                public interface OrderRepository {
                    void save(String orderId);
                }
                """);

        return projectDir;
    }

    private Path createProjectWithAdapterUsingDomainObjectsThroughPort(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    useBuiltInHexagonalRulePack = true
                    ignoreFailures = false
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/domain/model/Order.java"), """
                package com.example.archtest.application.domain.model;

                public record Order(String id) {
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/port/outbound/OrderRepository.java"), """
            package com.example.archtest.application.port.outbound;

                import com.example.archtest.application.domain.model.Order;

                public interface OrderRepository {
                    void save(Order order);
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/service/OrderApplicationService.java"), """
                package com.example.archtest.application.service;

                import com.example.archtest.application.domain.model.Order;
                import com.example.archtest.application.port.outbound.OrderRepository;

                public class OrderApplicationService {
                    private final OrderRepository orderRepository;

                    public OrderApplicationService(OrderRepository orderRepository) {
                        this.orderRepository = orderRepository;
                    }

                    public void createOrder(String id) {
                        orderRepository.save(new Order(id));
                    }
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/adapter/outbound/persistence/DatabaseAdapter.java"), """
                package com.example.archtest.adapter.outbound.persistence;

                import com.example.archtest.application.domain.model.Order;
                import com.example.archtest.application.port.outbound.OrderRepository;

                public class DatabaseAdapter implements OrderRepository {
                    @Override
                    public void save(Order order) {
                        // adapter-specific persistence mapping
                    }
                }
                """);

        return projectDir;
    }

    private Path createProjectWithAdapterDependingOnServiceImplementation(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    useBuiltInHexagonalRulePack = true
                    ignoreFailures = false
                    hexagonalArchitecture {
                        inboundAdapters = ['..adapter.inbound..']
                    }
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/domain/service/OrderDomainService.java"), """
                package com.example.archtest.application.domain.service;

                public class OrderDomainService {
                    public String loadOrder(String id) {
                        return id;
                    }
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/adapter/inbound/web/OrderController.java"), """
                package com.example.archtest.adapter.inbound.web;

                import com.example.archtest.application.domain.service.OrderDomainService;

                public class OrderController {
                    private final OrderDomainService orderDomainService = new OrderDomainService();

                    public String getOrder(String id) {
                        return orderDomainService.loadOrder(id);
                    }
                }
                """);

        return projectDir;
    }

    private Path createProjectWithInboundAdapterDependingOnDomainModel(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    useBuiltInHexagonalRulePack = true
                    ignoreFailures = false
                    hexagonalArchitecture {
                        inboundAdapters = ['..adapter.inbound..']
                    }
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/application/domain/model/Order.java"), """
                package com.example.archtest.application.domain.model;

                public record Order(String id) {
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/adapter/inbound/web/OrderController.java"), """
                package com.example.archtest.adapter.inbound.web;

                import com.example.archtest.application.domain.model.Order;

                public class OrderController {
                    public Order getOrder(String id) {
                        return new Order(id);
                    }
                }
                """);

        return projectDir;
    }

    private Path createProjectWithInboundAdapterDependingOnDenylistedPackage(String projectName) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    useBuiltInHexagonalRulePack = true
                    ignoreFailures = false
                    hexagonalArchitecture {
                        inboundAdapters = ['..adapter.inbound..']
                        inboundAdapterDenylistPackages = ['..legacy..']
                    }
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/legacy/LegacyClient.java"), """
                package com.example.archtest.legacy;

                public class LegacyClient {
                }
                """);

        write(projectDir.resolve("src/main/java/com/example/archtest/adapter/inbound/web/OrderController.java"), """
                package com.example.archtest.adapter.inbound.web;

                import com.example.archtest.legacy.LegacyClient;

                public class OrderController {
                    private final LegacyClient legacyClient = new LegacyClient();
                }
                """);

        return projectDir;
    }

    private Path createHexagonalProject(String projectName, String hexagonalArchitectureBlock) throws IOException {
        Path projectDir = tempDir.resolve(projectName);
        Files.createDirectories(projectDir);

        write(projectDir.resolve("settings.gradle"), """
                pluginManagement {
                    repositories {
                        gradlePluginPortal()
                    }
                }

                rootProject.name = '%s'
                """.formatted(projectName));

        write(projectDir.resolve("build.gradle"), """
                plugins {
                    id 'java'
                    id 'com.arc-e-tect.architecture-validator'
                }

                group = 'com.example.archtest'
                version = '0.0.1'

                repositories {
                    mavenCentral()
                }

                architectureValidator {
                    basePackage = 'com.example.archtest'
                    ignoreFailures = false
                    hexagonalArchitecture {
                %s    }
                }
                """.formatted(hexagonalArchitectureBlock));

        writeArchtestSource(projectDir, "Dummy.java", "public class Dummy {}");

        return projectDir;
    }

    private Path createProjectWithNamingConventionSuffixForwarding(String projectName) throws IOException {
        Path projectDir = createHexagonalProject(projectName, """
                        inboundPortSuffixes = ['UseCase', 'Handler']
                        inboundPortReservedSuffixes = ['Handler']
                        domainServiceReservedSuffixes = []
                        configurationSuffixes = ['Configuration', 'Module']
                        configurationPropertiesReservedSuffixes = ['Properties']
                """);
        write(projectDir.resolve("build.gradle"), Files.readString(projectDir.resolve("build.gradle"))
                .replace("ignoreFailures = false", "ignoreFailures = true\n    failOnViolation = false"));

        write(projectDir.resolve("src/testArchitecture/java/com/example/archtest/SuffixForwardingArchitectureTest.java"), """
                package com.example.archtest;

                import org.junit.jupiter.api.Test;

                import static org.junit.jupiter.api.Assertions.fail;

                class SuffixForwardingArchitectureTest {
                    @Test
                    void shouldExposeConfiguredSuffixes() {
                        fail("inboundPortSuffixes=[" + property("inboundPortSuffixes") + "]"
                                + "; inboundPortReservedSuffixes=[" + property("inboundPortReservedSuffixes") + "]"
                                + "; domainServiceSuffixes=[" + property("domainServiceSuffixes") + "]"
                                + "; domainServiceReservedSuffixes=[" + property("domainServiceReservedSuffixes") + "]"
                                + "; configurationSuffixes=[" + property("configurationSuffixes") + "]"
                                + "; configurationReservedSuffixes=[" + property("configurationReservedSuffixes") + "]"
                                + "; configurationPropertiesSuffixes=[" + property("configurationPropertiesSuffixes") + "]"
                                + "; configurationPropertiesReservedSuffixes=["
                                + property("configurationPropertiesReservedSuffixes") + "]");
                    }

                    private static String property(String name) {
                        return System.getProperty("architectureValidator.namingConventions." + name);
                    }
                }
                """);

        return projectDir;
    }

    /**
     * The merged JUnit XML report with XML-escaped apostrophes restored, so assertions can quote
     * ArchUnit rule descriptions such as {@code 'UseCase' or 'InputPort'} verbatim.
     */
    private String readReportText(Path projectDir) throws IOException {
        return readAllXml(projectDir.resolve("build/reports/architecture-validator/xml"))
                .replace("&apos;", "'")
                .replace("&#39;", "'")
                .replace("&lt;", "<")
                .replace("&gt;", ">");
    }

    private void writeArchtestSource(Path projectDir, String relativePath, String typeDeclaration) throws IOException {
        Path file = projectDir.resolve("src/main/java/com/example/archtest").resolve(relativePath);
        String relativePackage = Path.of(relativePath).getParent() == null
                ? ""
                : "." + Path.of(relativePath).getParent().toString().replace('/', '.');
        write(file, "package com.example.archtest" + relativePackage + ";\n\n" + typeDeclaration + "\n");
    }

    private GradleRunner createRunner(Path projectDir) {
        return GradleRunner.create()
                .withProjectDir(projectDir.toFile())
                .withPluginClasspath()
                .forwardOutput()
                .withArguments("--no-daemon", "--max-workers=1");
    }

    private String readAllXml(Path xmlReportDir) throws IOException {
        try (Stream<Path> files = Files.walk(xmlReportDir)) {
            return files
                    .filter(path -> path.getFileName().toString().endsWith(".xml"))
                    .map(path -> {
                        try {
                            return Files.readString(path, StandardCharsets.UTF_8);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .reduce("", (left, right) -> left + "\n" + right);
        }
    }

    private void write(Path file, String contents) throws IOException {
        Files.createDirectories(file.getParent());
        Files.writeString(file, contents, StandardCharsets.UTF_8);
    }
}