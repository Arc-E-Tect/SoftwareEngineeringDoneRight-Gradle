package com.arc_e_tect.gradle.architecture;

import org.gradle.testfixtures.ProjectBuilder;
import org.gradle.api.GradleException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.Assumptions;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermission;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("GenerateArchitectureTestsTask")
class GenerateArchitectureTestsTaskTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("generateShouldWriteHexagonalArchitectureTestFromTemplate")
    void generateShouldWriteHexagonalArchitectureTestFromTemplate() throws Exception {
        GenerateArchitectureTestsTask task = ProjectBuilder.builder()
                .withProjectDir(tempDir.toFile())
                .build()
                .getTasks()
                .create("generateArchitectureTests", GenerateArchitectureTestsTask.class);

        task.getBasePackage().set("com.example.architecture");
        task.getInPorts().set(List.of("..application.port.inbound.."));
        task.getOutPorts().set(List.of("..application.port.outbound.."));
        task.getDomainModel().set(List.of("..application.domain.model.."));
        task.getAdapters().set(List.of("..adapter..", "..adapters.."));
        task.getDomainServices().set(List.of("..application.domain.service.."));
        task.getCommonPackages().set(List.of("..application.common.."));
        task.getFailOnDuplicateRules().set(false);
        task.getUserTestsDirectory().set(tempDir.resolve("user-tests").toFile());
        task.getOutputDirectory().set(tempDir.resolve("generated").toFile());

        task.generate();

        Path generatedFile = tempDir.resolve("generated/com/arc_e_tect/gradle/architecture/generated/HexagonalArchitectureTest.java");
        assertThat(generatedFile).exists();
        String contents = Files.readString(generatedFile);
        assertThat(contents)
                .contains("@AnalyzeClasses(packages = \"com.example.architecture\")")
                .contains("domain_must_only_depend_on_domain_or_jdk_core")
                .contains("inbound_ports_reside_in_correct_package")
                .contains("core_layer_must_not_depend_on_adapters")
                .contains("inbound_adapters_must_access_application_through_inbound_ports")
                .contains("@ArchTest");
    }

        @Test
        @DisplayName("generateShouldInferBasePackageFromMainJavaLayoutWhenBlank")
        void generateShouldInferBasePackageFromMainJavaLayoutWhenBlank() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsInferBasePackage");

                Files.createDirectories(tempDir.resolve("src/main/java/com/example/inventory/application/port/in"));
                Files.createDirectories(tempDir.resolve("src/main/java/com/example/inventory/application/port/out"));
                Files.createDirectories(tempDir.resolve("src/main/java/com/example/inventory/adapter/out/persistence"));
                Files.writeString(tempDir.resolve("src/main/java/com/example/inventory/application/port/in/.gitkeep"), "");
                Files.writeString(tempDir.resolve("src/main/java/com/example/inventory/application/port/out/.gitkeep"), "");
                Files.writeString(tempDir.resolve("src/main/java/com/example/inventory/adapter/out/persistence/.gitkeep"), "");

                task.getBasePackage().set("");
                task.getInPorts().set(List.of("..application.port.inbound.."));
                task.getOutPorts().set(List.of("..application.port.outbound.."));
                task.getDomainModel().set(List.of("..application.domain.model.."));
                task.getAdapters().set(List.of("..adapter..", "..adapters.."));
                task.getDomainServices().set(List.of("..application.domain.service.."));
                task.getCommonPackages().set(List.of("..application.common.."));
                task.getFailOnDuplicateRules().set(false);
                task.getUserTestsDirectory().set(tempDir.resolve("user-tests").toFile());
                task.getMainSourceDirectory().set(tempDir.resolve("src/main/java").toFile());
                task.getOutputDirectory().set(tempDir.resolve("generated").toFile());

                task.generate();

                Path generatedFile = tempDir.resolve("generated/com/arc_e_tect/gradle/architecture/generated/HexagonalArchitectureTest.java");
                assertThat(generatedFile).exists();
                String contents = Files.readString(generatedFile);
                assertThat(contents).contains("@AnalyzeClasses(packages = \"com.example.inventory\")");
        }

        @Test
        @DisplayName("generateShouldFailWhenBasePackageCannotBeResolved")
        void generateShouldFailWhenBasePackageCannotBeResolved() {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsNoBasePackage");

                task.getBasePackage().set("");
                task.getInPorts().set(List.of("..application.port.inbound.."));
                task.getOutPorts().set(List.of("..application.port.outbound.."));
                task.getDomainModel().set(List.of("..application.domain.model.."));
                task.getAdapters().set(List.of("..adapter..", "..adapters.."));
                task.getDomainServices().set(List.of("..application.domain.service.."));
                task.getCommonPackages().set(List.of("..application.common.."));
                task.getFailOnDuplicateRules().set(false);
                task.getUserTestsDirectory().set(tempDir.resolve("user-tests").toFile());
                task.getMainSourceDirectory().set(tempDir.resolve("src/main/java").toFile());
                task.getOutputDirectory().set(tempDir.resolve("generated").toFile());

                assertThatThrownBy(task::generate)
                                .isInstanceOf(GradleException.class)
                                .hasMessageContaining("Unable to resolve architectureValidator.basePackage");
        }

    @Test
    @DisplayName("generateShouldCreateExternalRulePackSuiteWhenRulePackTestsExist")
    void generateShouldCreateExternalRulePackSuiteWhenRulePackTestsExist() throws Exception {
        GenerateArchitectureTestsTask task = ProjectBuilder.builder()
                .withProjectDir(tempDir.toFile())
                .build()
                .getTasks()
                .create("generateArchitectureTestsWithExternalRules", GenerateArchitectureTestsTask.class);

        Path fakeRulePackRoot = tempDir.resolve("rule-pack");
        Files.createDirectories(fakeRulePackRoot.resolve("com/example/rules"));
        Files.write(fakeRulePackRoot.resolve("com/example/rules/LayeredRulesTest.class"), new byte[] {0});

        task.getBasePackage().set("com.example.architecture");
        task.getInPorts().set(List.of("..application.port.inbound.."));
        task.getOutPorts().set(List.of("..application.port.outbound.."));
        task.getDomainModel().set(List.of("..application.domain.model.."));
        task.getAdapters().set(List.of("..adapter.."));
        task.getDomainServices().set(List.of("..application.domain.service.."));
        task.getCommonPackages().set(List.of("..application.common.."));
        task.getFailOnDuplicateRules().set(false);
        task.getUserTestsDirectory().set(tempDir.resolve("user-tests").toFile());
        task.getRulePackClasspath().from(fakeRulePackRoot.toFile());
        task.getOutputDirectory().set(tempDir.resolve("generated").toFile());

        task.generate();

        Path generatedSuite = tempDir.resolve("generated/com/arc_e_tect/gradle/architecture/generated/ExternalRulePackSuite.java");
        assertThat(generatedSuite).exists();
        assertThat(Files.readString(generatedSuite))
                .contains("@SelectPackages")
                .contains("com.example.rules")
                .contains("@IncludeClassNamePatterns({\".*Test\"})");
    }

        @Test
        @DisplayName("generateShouldSkipBuiltInHexagonalWhenDisabled")
        void generateShouldSkipBuiltInHexagonalWhenDisabled() {
                GenerateArchitectureTestsTask task = ProjectBuilder.builder()
                                .withProjectDir(tempDir.toFile())
                                .build()
                                .getTasks()
                                .create("generateArchitectureTestsWithoutBuiltIn", GenerateArchitectureTestsTask.class);

                task.getBasePackage().set("com.example.architecture");
                task.getInPorts().set(List.of("..application.port.inbound.."));
                task.getOutPorts().set(List.of("..application.port.outbound.."));
                task.getDomainModel().set(List.of("..application.domain.model.."));
                task.getAdapters().set(List.of("..adapter.."));
                task.getDomainServices().set(List.of("..application.domain.service.."));
                task.getCommonPackages().set(List.of("..application.common.."));
                task.getFailOnDuplicateRules().set(false);
                task.getUseBuiltInHexagonalRulePack().set(false);
                task.getUserTestsDirectory().set(tempDir.resolve("user-tests").toFile());
                task.getOutputDirectory().set(tempDir.resolve("generated").toFile());

                task.generate();

                Path generatedFile = tempDir.resolve("generated/com/arc_e_tect/gradle/architecture/generated/HexagonalArchitectureTest.java");
                assertThat(generatedFile).doesNotExist();
        }

        @Test
        @DisplayName("generateShouldCreateExternalRulePackSuiteWhenBuiltInHexagonalDisabled")
        void generateShouldCreateExternalRulePackSuiteWhenBuiltInHexagonalDisabled() throws Exception {
                GenerateArchitectureTestsTask task = ProjectBuilder.builder()
                                .withProjectDir(tempDir.toFile())
                                .build()
                                .getTasks()
                                .create("generateArchitectureTestsWithExternalRulesNoBuiltIn", GenerateArchitectureTestsTask.class);

                Path fakeRulePackRoot = tempDir.resolve("rule-pack-no-built-in");
                Files.createDirectories(fakeRulePackRoot.resolve("com/example/rules"));
                Files.write(fakeRulePackRoot.resolve("com/example/rules/LayeredRulesTest.class"), new byte[] {0});

                task.getBasePackage().set("com.example.architecture");
                task.getInPorts().set(List.of("..application.port.inbound.."));
                task.getOutPorts().set(List.of("..application.port.outbound.."));
                task.getDomainModel().set(List.of("..application.domain.model.."));
                task.getAdapters().set(List.of("..adapter.."));
                task.getDomainServices().set(List.of("..application.domain.service.."));
                task.getCommonPackages().set(List.of("..application.common.."));
                task.getFailOnDuplicateRules().set(false);
                task.getUseBuiltInHexagonalRulePack().set(false);
                task.getUserTestsDirectory().set(tempDir.resolve("user-tests").toFile());
                task.getRulePackClasspath().from(fakeRulePackRoot.toFile());
                task.getOutputDirectory().set(tempDir.resolve("generated").toFile());

                task.generate();

                Path generatedSuite = tempDir.resolve("generated/com/arc_e_tect/gradle/architecture/generated/ExternalRulePackSuite.java");
                assertThat(generatedSuite).exists();
        }

        @Test
        @DisplayName("generateShouldFailWhenDuplicateRulesDetectedAndFailOnDuplicateEnabled")
        void generateShouldFailWhenDuplicateRulesDetectedAndFailOnDuplicateEnabled() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsDuplicateFail");

                Path fakeRulePackRoot = tempDir.resolve("rule-pack-duplicates");
                Files.createDirectories(fakeRulePackRoot.resolve("com/example/rules"));
                Files.createDirectories(fakeRulePackRoot.resolve("com/other/rules"));
                Files.write(fakeRulePackRoot.resolve("com/example/rules/LayeredRulesTest.class"), new byte[] {0});
                Files.write(fakeRulePackRoot.resolve("com/other/rules/LayeredRulesTest.class"), new byte[] {0});

                configureDefaults(task, tempDir.resolve("generated"));
                task.getFailOnDuplicateRules().set(true);
                task.getRulePackClasspath().from(fakeRulePackRoot.toFile());

                assertThatThrownBy(task::generate)
                        .isInstanceOf(Exception.class)
                        .hasMessageContaining("Duplicate architecture rules discovered");
        }

        @Test
        @DisplayName("generateShouldContinueWhenDuplicateRulesDetectedAndFailOnDuplicateDisabled")
        void generateShouldContinueWhenDuplicateRulesDetectedAndFailOnDuplicateDisabled() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsDuplicateWarn");

                Path fakeRulePackRoot = tempDir.resolve("rule-pack-duplicates-warn");
                Files.createDirectories(fakeRulePackRoot.resolve("com/example/rules"));
                Files.createDirectories(fakeRulePackRoot.resolve("com/other/rules"));
                Files.write(fakeRulePackRoot.resolve("com/example/rules/LayeredRulesTest.class"), new byte[] {0});
                Files.write(fakeRulePackRoot.resolve("com/other/rules/LayeredRulesTest.class"), new byte[] {0});

                configureDefaults(task, tempDir.resolve("generated"));
                task.getFailOnDuplicateRules().set(false);
                task.getRulePackClasspath().from(fakeRulePackRoot.toFile());

                task.generate();

                Path generatedSuite = tempDir.resolve("generated/com/arc_e_tect/gradle/architecture/generated/ExternalRulePackSuite.java");
                assertThat(generatedSuite).exists();
                assertThat(Files.readString(generatedSuite)).contains("com.example.rules", "com.other.rules");
        }

        @Test
        @DisplayName("generateShouldCreateSuiteFromJarRulePack")
        void generateShouldCreateSuiteFromJarRulePack() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsFromJar");

                Path jarFile = tempDir.resolve("rule-pack.jar");
                try (JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(jarFile.toFile()))) {
                        jarOutputStream.putNextEntry(new JarEntry("com/example/rules/JarRulesTest.class"));
                        jarOutputStream.write(new byte[] {0});
                        jarOutputStream.closeEntry();

                        // Must be ignored because nested class
                        jarOutputStream.putNextEntry(new JarEntry("com/example/rules/JarRulesTest$Inner.class"));
                        jarOutputStream.write(new byte[] {0});
                        jarOutputStream.closeEntry();

                        // Must be ignored because framework package
                        jarOutputStream.putNextEntry(new JarEntry("org/junit/JunitRulesTest.class"));
                        jarOutputStream.write(new byte[] {0});
                        jarOutputStream.closeEntry();
                }

                configureDefaults(task, tempDir.resolve("generated"));
                task.getRulePackClasspath().from(jarFile.toFile());

                task.generate();

                Path generatedSuite = tempDir.resolve("generated/com/arc_e_tect/gradle/architecture/generated/ExternalRulePackSuite.java");
                assertThat(generatedSuite).exists();
                assertThat(Files.readString(generatedSuite)).contains("com.example.rules");
        }

        @Test
        @DisplayName("generateShouldNotCreateSuiteForDefaultPackageRuleTests")
        void generateShouldNotCreateSuiteForDefaultPackageRuleTests() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsDefaultPackage");

                Path fakeRulePackRoot = tempDir.resolve("rule-pack-default-package");
                Files.createDirectories(fakeRulePackRoot);
                Files.write(fakeRulePackRoot.resolve("RootLevelRulesTest.class"), new byte[] {0});

                configureDefaults(task, tempDir.resolve("generated"));
                task.getRulePackClasspath().from(fakeRulePackRoot.toFile());

                task.generate();

                Path generatedSuite = tempDir.resolve("generated/com/arc_e_tect/gradle/architecture/generated/ExternalRulePackSuite.java");
                assertThat(generatedSuite).doesNotExist();
        }

        @Test
        @DisplayName("generateShouldCleanStaleOutputBeforeRegenerating")
        void generateShouldCleanStaleOutputBeforeRegenerating() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsCleanOutput");

                Path outputRoot = tempDir.resolve("generated");
                Path staleFile = outputRoot.resolve("stale/OldFile.java");
                Files.createDirectories(staleFile.getParent());
                Files.writeString(staleFile, "stale");

                configureDefaults(task, outputRoot);

                task.generate();

                assertThat(staleFile).doesNotExist();
                Path generatedFile = outputRoot.resolve("com/arc_e_tect/gradle/architecture/generated/HexagonalArchitectureTest.java");
                assertThat(generatedFile).exists();
        }

        @Test
        @DisplayName("generateShouldCreateOutputDirectoryWhenItDoesNotExist")
        void generateShouldCreateOutputDirectoryWhenItDoesNotExist() {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsCreateOutput");

                Path outputRoot = tempDir.resolve("generated-missing-" + Instant.now().toEpochMilli());
                configureDefaults(task, outputRoot);

                task.generate();

                assertThat(outputRoot).exists().isDirectory();
                Path generatedFile = outputRoot.resolve("com/arc_e_tect/gradle/architecture/generated/HexagonalArchitectureTest.java");
                assertThat(generatedFile).exists();
        }

        @Test
        @DisplayName("generateShouldIgnoreMissingRulePackClasspathEntry")
        void generateShouldIgnoreMissingRulePackClasspathEntry() {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsMissingClasspathEntry");

                Path outputRoot = tempDir.resolve("generated-missing-classpath");
                configureDefaults(task, outputRoot);
                task.getRulePackClasspath().from(tempDir.resolve("does-not-exist").toFile());

                task.generate();

                Path generatedSuite = outputRoot.resolve("com/arc_e_tect/gradle/architecture/generated/ExternalRulePackSuite.java");
                assertThat(generatedSuite).doesNotExist();
                Path generatedHexagonal = outputRoot.resolve("com/arc_e_tect/gradle/architecture/generated/HexagonalArchitectureTest.java");
                assertThat(generatedHexagonal).exists();
        }

        @Test
        @DisplayName("generateShouldFailForBuiltInAndExternalDuplicateRuleName")
        void generateShouldFailForBuiltInAndExternalDuplicateRuleName() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsBuiltInDuplicate");

                Path fakeRulePackRoot = tempDir.resolve("rule-pack-built-in-duplicate");
                Files.createDirectories(fakeRulePackRoot.resolve("com/example/rules"));
                Files.write(fakeRulePackRoot.resolve("com/example/rules/HexagonalArchitectureTest.class"), new byte[] {0});

                configureDefaults(task, tempDir.resolve("generated"));
                task.getFailOnDuplicateRules().set(true);
                task.getRulePackClasspath().from(fakeRulePackRoot.toFile());

                assertThatThrownBy(task::generate)
                        .isInstanceOf(Exception.class)
                        .hasMessageContaining("Duplicate architecture rules discovered");
        }

        @Test
        @DisplayName("generateShouldFailWhenLocalAndExternalRulesShareSimpleName")
        void generateShouldFailWhenLocalAndExternalRulesShareSimpleName() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsLocalDuplicate");

                Path userTestsDir = tempDir.resolve("user-tests");
                Files.createDirectories(userTestsDir.resolve("com/example/local"));
                Files.writeString(userTestsDir.resolve("com/example/local/LayeredRulesTest.java"), "class LayeredRulesTest {}\n");

                Path fakeRulePackRoot = tempDir.resolve("rule-pack-local-duplicate");
                Files.createDirectories(fakeRulePackRoot.resolve("com/example/rules"));
                Files.write(fakeRulePackRoot.resolve("com/example/rules/LayeredRulesTest.class"), new byte[] {0});

                configureDefaults(task, tempDir.resolve("generated"));
                task.getUserTestsDirectory().set(userTestsDir.toFile());
                task.getFailOnDuplicateRules().set(true);
                task.getRulePackClasspath().from(fakeRulePackRoot.toFile());

                assertThatThrownBy(task::generate)
                        .isInstanceOf(Exception.class)
                        .hasMessageContaining("Duplicate architecture rules discovered");
        }

        @Test
        @DisplayName("generateShouldFailWhenUserTestsDirectoryIsUnreadable")
        void generateShouldFailWhenUserTestsDirectoryIsUnreadable() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsUnreadableUserTests");

                Path userTestsDir = tempDir.resolve("unreadable-user-tests");
                Files.createDirectories(userTestsDir);

                Assumptions.assumeTrue(Files.getFileStore(userTestsDir).supportsFileAttributeView("posix"));
                Set<PosixFilePermission> originalPermissions = Files.getPosixFilePermissions(userTestsDir);
                Files.setPosixFilePermissions(userTestsDir, Set.of());

                try {
                        configureDefaults(task, tempDir.resolve("generated"));
                        task.getUserTestsDirectory().set(userTestsDir.toFile());

                        assertThatThrownBy(task::generate)
                                .isInstanceOf(Exception.class)
                                .hasMessageContaining("Failed to inspect local architecture tests");
                } finally {
                        Files.setPosixFilePermissions(userTestsDir, originalPermissions);
                }
        }

        @Test
        @DisplayName("generateShouldFailWhenOutputDirectoryCannotBeReset")
        void generateShouldFailWhenOutputDirectoryCannotBeReset() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsUnreadableOutput");

                Path outputRoot = tempDir.resolve("unreadable-output");
                Files.createDirectories(outputRoot.resolve("nested"));
                Files.writeString(outputRoot.resolve("nested/stale.txt"), "stale");

                Assumptions.assumeTrue(Files.getFileStore(outputRoot).supportsFileAttributeView("posix"));
                Set<PosixFilePermission> originalPermissions = Files.getPosixFilePermissions(outputRoot);
                Files.setPosixFilePermissions(outputRoot, Set.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_EXECUTE));

                try {
                        configureDefaults(task, outputRoot);

                        assertThatThrownBy(task::generate)
                                .isInstanceOf(Exception.class)
                                .hasMessageContaining("Failed to reset generated architecture test directory");
                } finally {
                        Files.setPosixFilePermissions(outputRoot, originalPermissions);
                }
        }

        @Test
        @DisplayName("generateShouldReportSourceRetainedAnnotationsOutsideCoreAllowLists")
        void generateShouldReportSourceRetainedAnnotationsOutsideCoreAllowLists() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsSourceAnnotations");
                configureDefaults(task, tempDir.resolve("generated"));

                writeJavaSource("application/domain/model/Order.java", """
                                package com.example.architecture.application.domain.model;

                                import lombok.Getter;

                                @Getter
                                class Order {
                                }
                                """);
                writeJavaSource("application/domain/service/OrderService.java", """
                                package com.example.architecture.application.domain.service;

                                import lombok.Getter;

                                @Getter
                                class OrderService {
                                }
                                """);
                writeJavaSource("application/port/inbound/CreateOrderUseCase.java", """
                                package com.example.architecture.application.port.inbound;

                                import lombok.Getter;

                                @Getter
                                interface CreateOrderUseCase {
                                }
                                """);

                task.generate();

                String generatedTest = Files.readString(tempDir.resolve(
                                "generated/com/arc_e_tect/gradle/architecture/generated/SourceDependencyValidationTest.java"));
                assertThat(generatedTest)
                                .contains("domain_must_only_depend_on_domain_or_jdk_core")
                                .contains("domain_services_must_only_depend_on_domain_core_and_ports")
                                .contains("ports_must_only_depend_on_domain_ports_or_jdk_core")
                                .contains("lombok.Getter");
        }

        @Test
        @DisplayName("generateShouldReportWildcardAndFullyQualifiedSourceAnnotationsOutsideCoreAllowLists")
        void generateShouldReportWildcardAndFullyQualifiedSourceAnnotationsOutsideCoreAllowLists() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsQualifiedSourceAnnotations");
                configureDefaults(task, tempDir.resolve("generated"));

                writeJavaSource("application/domain/model/Invoice.java", """
                                package com.example.architecture.application.domain.model;

                                import lombok.*;

                                @Getter
                                class Invoice {
                                }
                                """);
                writeJavaSource("application/domain/model/Customer.java", """
                                package com.example.architecture.application.domain.model;

                                @lombok.Value
                                class Customer {
                                }
                                """);

                task.generate();

                String generatedTest = Files.readString(tempDir.resolve(
                                "generated/com/arc_e_tect/gradle/architecture/generated/SourceDependencyValidationTest.java"));
                assertThat(generatedTest)
                                .contains("lombok.Getter")
                                .contains("lombok.Value");
        }

        @Test
        @DisplayName("generateShouldOmitNamingRulesWhenNamingConventionsAreDisabled")
        void generateShouldOmitNamingRulesWhenNamingConventionsAreDisabled() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsNamingDisabled");
                configureDefaults(task, tempDir.resolve("generated"));

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .doesNotContain("inbound_ports_should_have_conventional_suffix")
                                .doesNotContain("conventionally_named_inbound_ports_reside_in_inbound_port_package")
                                .doesNotContain("domain_services_should_have_conventional_suffix")
                                .doesNotContain("conventionally_named_domain_services_reside_in_domain_service_package");
        }

        @Test
        @DisplayName("generateShouldRenderNamingRulesFromDefaultSuffixesWithTodaysDescriptions")
        void generateShouldRenderNamingRulesFromDefaultSuffixesWithTodaysDescriptions() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsNamingDefaults");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .contains("static final ArchRule inbound_ports_should_have_conventional_suffix =")
                                .contains("static final ArchRule conventionally_named_inbound_ports_reside_in_inbound_port_package =")
                                .contains("static final ArchRule domain_services_should_have_conventional_suffix =")
                                .contains("static final ArchRule conventionally_named_domain_services_reside_in_domain_service_package =")
                                .contains(".as(\"Inbound port interfaces must end with 'UseCase' or 'InputPort'\")")
                                .contains(".as(\"Domain service classes must end with 'Service' or 'Policy'\")")
                                .contains(".as(\"Classes named with the 'UseCase' or 'InputPort' suffix must reside in the \"")
                                .contains(".as(\"Classes named with the 'Service' or 'Policy' suffix must reside in the \"")
                                .doesNotContain(".or().haveSimpleNameEndingWith(");
        }

        @Test
        @DisplayName("generateShouldRestrictEverySuffixRuleToTopLevelClasses")
        void generateShouldRestrictEverySuffixRuleToTopLevelClasses() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsNamingTopLevel");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);

                task.generate();

                String generated = readGeneratedHexagonalTest();
                for (String rule : java.util.List.of(
                                "inbound_ports_should_have_conventional_suffix",
                                "domain_services_should_have_conventional_suffix",
                                "configuration_classes_should_have_conventional_suffix")) {
                        int start = generated.indexOf("static final ArchRule " + rule + " =");
                        assertThat(start).as(rule + " is generated").isNotNegative();
                        String ruleSource = generated.substring(start, generated.indexOf(".as(", start));
                        assertThat(ruleSource).as(rule).contains(".and().areTopLevelClasses()");
                }
        }

        @Test
        @DisplayName("generateShouldRestrictRoleRulesButNotDependencyRulesToTopLevelClasses")
        void generateShouldRestrictRoleRulesButNotDependencyRulesToTopLevelClasses() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsRoleRulesTopLevel");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);

                task.generate();

                String generated = readGeneratedHexagonalTest();
                for (String rule : List.of(
                                "inbound_ports_must_be_interfaces",
                                "outbound_ports_must_be_interfaces",
                                "conventionally_named_inbound_ports_reside_in_inbound_port_package",
                                "conventionally_named_domain_services_reside_in_domain_service_package",
                                "conventionally_named_configuration_classes_reside_in_configuration_package")) {
                        assertThat(ruleSource(generated, rule)).as(rule).contains(".and().areTopLevelClasses()");
                }
                int predicateStart = generated.indexOf("INBOUND_PORT_INTERFACES =");
                assertThat(generated.substring(predicateStart, generated.indexOf("};", predicateStart)))
                                .as("INBOUND_PORT_INTERFACES")
                                .contains("input.isTopLevelClass()");
                for (String rule : List.of(
                                "domain_must_only_depend_on_domain_or_jdk_core",
                                "domain_services_must_only_depend_on_domain_core_and_ports",
                                "ports_must_only_depend_on_domain_ports_or_jdk_core",
                                "core_layer_must_not_depend_on_adapters",
                                "adapters_must_not_depend_on_domain_services_directly",
                                "inbound_adapters_must_access_application_through_inbound_ports",
                                "only_configuration_may_depend_on_domain_service_implementations",
                                "core_application_layer_must_have_no_denylisted_dependencies")) {
                        assertThat(ruleSource(generated, rule)).as(rule).doesNotContain("areTopLevelClasses");
                }
        }

        private static String ruleSource(String generated, String rule) {
                int start = generated.indexOf("static final ArchRule " + rule + " =");
                assertThat(start).as(rule + " is generated").isNotNegative();
                return generated.substring(start, generated.indexOf(".as(", start));
        }

        @Test
        @DisplayName("generateShouldRenderNamingRulesFromCustomSuffixesInBothDirections")
        void generateShouldRenderNamingRulesFromCustomSuffixesInBothDirections() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsNamingCustom");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);
                task.getInboundPortSuffixes().set(List.of("Command", "Handler"));
                task.getInboundPortReservedSuffixes().set(List.of("Handler"));
                task.getDomainServiceSuffixes().set(List.of("Service", "Policy", "Calculator"));
                task.getDomainServiceReservedSuffixes().set(List.of("Calculator"));

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .contains(".as(\"Inbound port interfaces must end with 'Command' or 'Handler'\")")
                                .contains(".as(\"Domain service classes must end with 'Service', 'Policy' or 'Calculator'\")")
                                .contains(".as(\"Classes named with the 'Handler' suffix must reside in the \"")
                                .contains(".as(\"Classes named with the 'Calculator' suffix must reside in the \"")
                                .doesNotContain("\"UseCase\"")
                                .doesNotContain("\"InputPort\"");
        }

        @Test
        @DisplayName("generateShouldOmitTheReverseRuleWhenItsReservedSuffixesAreEmpty")
        void generateShouldOmitTheReverseRuleWhenItsReservedSuffixesAreEmpty() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsNamingNoReserved");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);
                task.getDomainServiceReservedSuffixes().set(List.of());

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .contains("domain_services_should_have_conventional_suffix")
                                .doesNotContain("conventionally_named_domain_services_reside_in_domain_service_package")
                                .contains("inbound_ports_should_have_conventional_suffix")
                                .contains("conventionally_named_inbound_ports_reside_in_inbound_port_package");
        }

        @Test
        @DisplayName("generateShouldDeriveTheAlwaysOnInboundPortPredicateFromReservedSuffixes")
        void generateShouldDeriveTheAlwaysOnInboundPortPredicateFromReservedSuffixes() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsInboundPortPredicate");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getInboundPortSuffixes().set(List.of("UseCase", "Handler"));
                task.getInboundPortReservedSuffixes().set(List.of("Handler"));

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .contains("inbound_ports_reside_in_correct_package")
                                .contains("\"Handler\"")
                                .doesNotContain("\"UseCase\"")
                                .doesNotContain("\"InputPort\"");
        }

        @Test
        @DisplayName("generateShouldOmitCompositionRootNamingRulesWhenNamingConventionsAreDisabled")
        void generateShouldOmitCompositionRootNamingRulesWhenNamingConventionsAreDisabled() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsCompositionRootDisabled");
                configureDefaults(task, tempDir.resolve("generated"));

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .doesNotContain("configuration_classes_should_have_conventional_suffix")
                                .doesNotContain("conventionally_named_configuration_classes_reside_in_configuration_package");
        }

        @Test
        @DisplayName("generateShouldRenderCompositionRootNamingRulesFromDefaultSuffixes")
        void generateShouldRenderCompositionRootNamingRulesFromDefaultSuffixes() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsCompositionRootDefaults");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .contains("static final ArchRule configuration_classes_should_have_conventional_suffix =")
                                .contains(".and().areTopLevelClasses()")
                                .contains(".as(\"Top-level classes in the configuration package must end with "
                                                + "'Configuration' or 'Properties'\")")
                                .contains("static final ArchRule conventionally_named_configuration_classes_reside_in_configuration_package =")
                                .contains(".as(\"Classes named with the 'Configuration' suffix must reside in the \"");
        }

        @Test
        @DisplayName("generateShouldCombineReservedConfigurationAndConfigurationPropertiesSuffixes")
        void generateShouldCombineReservedConfigurationAndConfigurationPropertiesSuffixes() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsCompositionRootCustom");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);
                task.getConfigurationSuffixes().set(List.of("Module", "Configuration"));
                task.getConfigurationReservedSuffixes().set(List.of("Module"));
                task.getConfigurationPropertiesSuffixes().set(List.of("Settings"));
                task.getConfigurationPropertiesReservedSuffixes().set(List.of("Settings"));

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .contains(".as(\"Top-level classes in the configuration package must end with "
                                                + "'Module', 'Configuration' or 'Settings'\")")
                                .contains(".as(\"Classes named with the 'Module' or 'Settings' suffix must reside in the \"")
                                .doesNotContain("\"Properties\"");
        }

        @Test
        @DisplayName("generateShouldRenderTheConfigurationReverseRuleForReservedPropertiesSuffixesOnly")
        void generateShouldRenderTheConfigurationReverseRuleForReservedPropertiesSuffixesOnly() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsCompositionRootPropertiesOnly");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);
                task.getConfigurationReservedSuffixes().set(List.of());
                task.getConfigurationPropertiesReservedSuffixes().set(List.of("Properties"));

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .contains("conventionally_named_configuration_classes_reside_in_configuration_package")
                                .contains(".as(\"Classes named with the 'Properties' suffix must reside in the \"");
        }

        @Test
        @DisplayName("generateShouldOmitTheConfigurationReverseRuleWhenNoCompositionRootSuffixIsReserved")
        void generateShouldOmitTheConfigurationReverseRuleWhenNoCompositionRootSuffixIsReserved() throws Exception {
                GenerateArchitectureTestsTask task = newTask("generateArchitectureTestsCompositionRootNoReserved");
                configureDefaults(task, tempDir.resolve("generated"));
                task.getNamingConventionsEnabled().set(true);
                task.getConfigurationReservedSuffixes().set(List.of());

                task.generate();

                assertThat(readGeneratedHexagonalTest())
                                .contains("configuration_classes_should_have_conventional_suffix")
                                .doesNotContain("conventionally_named_configuration_classes_reside_in_configuration_package");
        }

        private String readGeneratedHexagonalTest() throws Exception {
                return Files.readString(tempDir.resolve(
                                "generated/com/arc_e_tect/gradle/architecture/generated/HexagonalArchitectureTest.java"));
        }

        private GenerateArchitectureTestsTask newTask(String taskName) {
                return ProjectBuilder.builder()
                                .withProjectDir(tempDir.toFile())
                                .build()
                                .getTasks()
                                .create(taskName, GenerateArchitectureTestsTask.class);
        }

        private void writeJavaSource(String relativePath, String source) throws Exception {
                Path file = tempDir.resolve("src/main/java/com/example/architecture").resolve(relativePath);
                Files.createDirectories(file.getParent());
                Files.writeString(file, source);
        }

        private void configureDefaults(GenerateArchitectureTestsTask task, Path outputRoot) {
                task.getBasePackage().set("com.example.architecture");
                task.getInPorts().set(List.of("..application.port.inbound.."));
                task.getOutPorts().set(List.of("..application.port.outbound.."));
                task.getDomainModel().set(List.of("..application.domain.model.."));
                task.getAdapters().set(List.of("..adapter.."));
                task.getDomainServices().set(List.of("..application.domain.service.."));
                task.getCommonPackages().set(List.of("..application.common.."));
                task.getFailOnDuplicateRules().set(false);
                task.getUseBuiltInHexagonalRulePack().set(true);
                task.getUserTestsDirectory().set(tempDir.resolve("user-tests").toFile());
                task.getMainSourceDirectory().set(tempDir.resolve("src/main/java").toFile());
                task.getOutputDirectory().set(outputRoot.toFile());
        }
}