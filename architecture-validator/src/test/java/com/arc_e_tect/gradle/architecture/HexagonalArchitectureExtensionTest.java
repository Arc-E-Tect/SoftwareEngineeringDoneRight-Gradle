package com.arc_e_tect.gradle.architecture;

import org.gradle.api.InvalidUserDataException;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("HexagonalArchitectureExtension")
class HexagonalArchitectureExtensionTest {

    private static final String PREFIX = "architectureValidator.hexagonalArchitecture.";

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("namingConventionSuffixesShouldDefaultToTodaysHardCodedSuffixes")
    void namingConventionSuffixesShouldDefaultToTodaysHardCodedSuffixes() {
        HexagonalArchitectureExtension extension = newExtension();

        assertThat(extension.getInboundPortSuffixes().get()).containsExactly("UseCase", "InputPort");
        assertThat(extension.getInboundPortReservedSuffixes().get()).containsExactly("UseCase", "InputPort");
        assertThat(extension.getDomainServiceSuffixes().get()).containsExactly("Service", "Policy");
        assertThat(extension.getDomainServiceReservedSuffixes().get()).containsExactly("Service", "Policy");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldAcceptTheDefaults")
    void validateNamingConventionsShouldAcceptTheDefaults() {
        HexagonalArchitectureExtension extension = newExtension();

        assertThatCode(extension::validateNamingConventions).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("validateNamingConventionsShouldAcceptEmptyReservedSuffixes")
    void validateNamingConventionsShouldAcceptEmptyReservedSuffixes() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getInboundPortReservedSuffixes().set(List.of());
        extension.getDomainServiceReservedSuffixes().set(List.of());

        assertThatCode(extension::validateNamingConventions).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("validateNamingConventionsShouldAcceptAReservedSubsetOfCustomSuffixes")
    void validateNamingConventionsShouldAcceptAReservedSubsetOfCustomSuffixes() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getDomainServiceSuffixes().set(List.of("Service", "Policy", "Calculator"));
        extension.getDomainServiceReservedSuffixes().set(List.of("Service"));

        assertThatCode(extension::validateNamingConventions).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailWhenInboundPortSuffixesIsEmpty")
    void validateNamingConventionsShouldFailWhenInboundPortSuffixesIsEmpty() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getInboundPortSuffixes().set(List.of());
        extension.getInboundPortReservedSuffixes().set(List.of());

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "inboundPortSuffixes must not be empty");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailWhenDomainServiceSuffixesIsEmpty")
    void validateNamingConventionsShouldFailWhenDomainServiceSuffixesIsEmpty() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getDomainServiceSuffixes().set(List.of());
        extension.getDomainServiceReservedSuffixes().set(List.of());

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "domainServiceSuffixes must not be empty");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailWhenAnInboundPortReservedSuffixIsNotASuffix")
    void validateNamingConventionsShouldFailWhenAnInboundPortReservedSuffixIsNotASuffix() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getInboundPortReservedSuffixes().set(List.of("UseCase", "Handler"));

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "inboundPortReservedSuffixes contains 'Handler'")
                .hasMessageContaining("inboundPortSuffixes [UseCase, InputPort]");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailWhenADomainServiceReservedSuffixIsNotASuffix")
    void validateNamingConventionsShouldFailWhenADomainServiceReservedSuffixIsNotASuffix() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getDomainServiceReservedSuffixes().set(List.of("Manager"));

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "domainServiceReservedSuffixes contains 'Manager'")
                .hasMessageContaining("domainServiceSuffixes [Service, Policy]");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailOnABlankSuffix")
    void validateNamingConventionsShouldFailOnABlankSuffix() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getDomainServiceSuffixes().set(List.of("Service", " "));

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "domainServiceSuffixes contains a blank suffix");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailOnASuffixThatCanNeverEndAJavaClassName")
    void validateNamingConventionsShouldFailOnASuffixThatCanNeverEndAJavaClassName() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getInboundPortSuffixes().set(List.of("Use Case"));
        extension.getInboundPortReservedSuffixes().set(List.of());

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "inboundPortSuffixes contains 'Use Case'")
                .hasMessageContaining("not a valid Java identifier");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailOnAnInvalidReservedSuffix")
    void validateNamingConventionsShouldFailOnAnInvalidReservedSuffix() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getDomainServiceReservedSuffixes().set(List.of("Service", "Po-licy"));

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "domainServiceReservedSuffixes contains 'Po-licy'")
                .hasMessageContaining("not a valid Java identifier");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldRunWhileNamingConventionsAreDisabled")
    void validateNamingConventionsShouldRunWhileNamingConventionsAreDisabled() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getNamingConventionsEnabled().set(false);
        extension.getInboundPortSuffixes().set(List.of());

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class);
    }

    @Test
    @DisplayName("compositionRootSuffixesShouldDefaultToConfigurationAndUnreservedProperties")
    void compositionRootSuffixesShouldDefaultToConfigurationAndUnreservedProperties() {
        HexagonalArchitectureExtension extension = newExtension();

        assertThat(extension.getConfigurationSuffixes().get()).containsExactly("Configuration");
        assertThat(extension.getConfigurationReservedSuffixes().get()).containsExactly("Configuration");
        assertThat(extension.getConfigurationPropertiesSuffixes().get()).containsExactly("Properties");
        assertThat(extension.getConfigurationPropertiesReservedSuffixes().get()).isEmpty();
    }

    @Test
    @DisplayName("validateNamingConventionsShouldAcceptReservedConfigurationProperties")
    void validateNamingConventionsShouldAcceptReservedConfigurationProperties() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getConfigurationPropertiesReservedSuffixes().set(List.of("Properties"));

        assertThatCode(extension::validateNamingConventions).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailWhenConfigurationSuffixesIsEmpty")
    void validateNamingConventionsShouldFailWhenConfigurationSuffixesIsEmpty() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getConfigurationSuffixes().set(List.of());
        extension.getConfigurationReservedSuffixes().set(List.of());

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "configurationSuffixes must not be empty");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailWhenConfigurationPropertiesSuffixesIsEmpty")
    void validateNamingConventionsShouldFailWhenConfigurationPropertiesSuffixesIsEmpty() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getConfigurationPropertiesSuffixes().set(List.of());

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "configurationPropertiesSuffixes must not be empty");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailWhenAConfigurationReservedSuffixIsNotASuffix")
    void validateNamingConventionsShouldFailWhenAConfigurationReservedSuffixIsNotASuffix() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getConfigurationReservedSuffixes().set(List.of("Config"));

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "configurationReservedSuffixes contains 'Config'")
                .hasMessageContaining("configurationSuffixes [Configuration]");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailWhenAConfigurationPropertiesReservedSuffixIsNotASuffix")
    void validateNamingConventionsShouldFailWhenAConfigurationPropertiesReservedSuffixIsNotASuffix() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getConfigurationPropertiesReservedSuffixes().set(List.of("Settings"));

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "configurationPropertiesReservedSuffixes contains 'Settings'")
                .hasMessageContaining("configurationPropertiesSuffixes [Properties]");
    }

    @Test
    @DisplayName("validateNamingConventionsShouldFailOnAnInvalidConfigurationPropertiesSuffix")
    void validateNamingConventionsShouldFailOnAnInvalidConfigurationPropertiesSuffix() {
        HexagonalArchitectureExtension extension = newExtension();
        extension.getConfigurationPropertiesSuffixes().set(List.of("Properties", "Set.tings"));

        assertThatThrownBy(extension::validateNamingConventions)
                .isInstanceOf(InvalidUserDataException.class)
                .hasMessageContaining(PREFIX + "configurationPropertiesSuffixes contains 'Set.tings'")
                .hasMessageContaining("not a valid Java identifier");
    }

    private HexagonalArchitectureExtension newExtension() {
        return ProjectBuilder.builder()
                .withProjectDir(tempDir.toFile())
                .build()
                .getObjects()
                .newInstance(HexagonalArchitectureExtension.class);
    }
}
