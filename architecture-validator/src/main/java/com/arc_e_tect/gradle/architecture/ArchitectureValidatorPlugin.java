package com.arc_e_tect.gradle.architecture;

import org.gradle.api.GradleException;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.plugins.JavaPluginExtension;
import org.gradle.api.tasks.SourceSet;
import org.gradle.api.plugins.jvm.JvmTestSuite;
import org.gradle.api.provider.Provider;
import org.gradle.api.tasks.testing.Test;
import org.gradle.api.tasks.testing.TestDescriptor;
import org.gradle.api.tasks.testing.TestListener;
import org.gradle.api.tasks.testing.TestResult;
import org.gradle.api.tasks.testing.logging.TestExceptionFormat;
import org.gradle.testing.base.TestingExtension;

import com.arc_e_tect.sedr.utils.jacoco.marker.ExcludeFromJacocoGeneratedCodeCoverage;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Gradle plugin that registers the {@code testArchitecture} JVM test suite, the
 * {@code generateArchitectureTests} and {@code updateArchitectureValidatorDSL} tasks, and wires
 * the {@code architectureValidator} DSL extension into the project.
 */
@ExcludeFromJacocoGeneratedCodeCoverage(justification = "Gradle plugin wiring — requires GradleTestKit to exercise")
public class ArchitectureValidatorPlugin implements Plugin<Project> {

    /** Name of the JVM test suite registered by this plugin. */
    public static final String TEST_ARCHITECTURE_TASK_NAME = "testArchitecture";

    /** Name of the test-generating Gradle task registered by this plugin. */
    public static final String GENERATE_ARCHITECTURE_TESTS_TASK_NAME = "generateArchitectureTests";

    /** Name of the DSL-updating task registered by this plugin. */
    public static final String UPDATE_DSL_TASK_NAME = "updateArchitectureValidatorDSL";

    /** Creates a new plugin instance. Instantiated by Gradle infrastructure. */
    public ArchitectureValidatorPlugin() {
    }

    @Override
    public void apply(Project project) {
        project.getPluginManager().apply("java");

        ArchitectureValidatorExtension extension = project.getExtensions().create(
                ArchitectureValidatorExtension.NAME,
                ArchitectureValidatorExtension.class,
                project.getObjects(),
                project.getLayout());

        Provider<String> defaultBasePackage = project.provider(() -> {
            Object group = project.getGroup();
            return group == null || "unspecified".equals(group.toString()) ? "" : group.toString();
        });
        extension.getBasePackage().convention(defaultBasePackage);

        var generateTask = project.getTasks().register(
                GENERATE_ARCHITECTURE_TESTS_TASK_NAME,
                GenerateArchitectureTestsTask.class,
                task -> {
                    task.getBasePackage().set(extension.getBasePackage());
                    task.getFallbackBasePackage().set(defaultBasePackage);
                    task.getInPorts().set(extension.getHexagonalArchitecture().getInPorts());
                    task.getOutPorts().set(extension.getHexagonalArchitecture().getOutPorts());
                    task.getDomainModel().set(extension.getHexagonalArchitecture().getDomainModel());
                    task.getDomainServices().set(extension.getHexagonalArchitecture().getDomainServices());
                    task.getAdapters().set(extension.getHexagonalArchitecture().getAdapters());
                    task.getInboundAdapters().set(extension.getHexagonalArchitecture().getInboundAdapters());
                    task.getOutboundAdapters().set(extension.getHexagonalArchitecture().getOutboundAdapters());
                    task.getConfigurationPackages().set(extension.getHexagonalArchitecture().getConfigurationPackages());
                    task.getPortDataTypePackages().set(extension.getHexagonalArchitecture().getPortDataTypePackages());
                    task.getCommonPackages().set(extension.getHexagonalArchitecture().getCommonPackages());
                    task.getDomainAllowedPackages().set(extension.getHexagonalArchitecture().getDomainAllowedPackages());
                    task.getFrameworkDenylistPackages().set(extension.getHexagonalArchitecture().getFrameworkDenylistPackages());
                    task.getInboundAdapterDenylistPackages().set(extension.getHexagonalArchitecture().getInboundAdapterDenylistPackages());
                    task.getNamingConventionsEnabled().set(extension.getHexagonalArchitecture().getNamingConventionsEnabled());
                    task.getInboundPortSuffixes().set(extension.getHexagonalArchitecture().getInboundPortSuffixes());
                    task.getInboundPortReservedSuffixes().set(extension.getHexagonalArchitecture().getInboundPortReservedSuffixes());
                    task.getDomainServiceSuffixes().set(extension.getHexagonalArchitecture().getDomainServiceSuffixes());
                    task.getDomainServiceReservedSuffixes().set(extension.getHexagonalArchitecture().getDomainServiceReservedSuffixes());
                    task.getConfigurationSuffixes().set(extension.getHexagonalArchitecture().getConfigurationSuffixes());
                    task.getConfigurationReservedSuffixes().set(extension.getHexagonalArchitecture().getConfigurationReservedSuffixes());
                    task.getConfigurationPropertiesSuffixes().set(extension.getHexagonalArchitecture().getConfigurationPropertiesSuffixes());
                    task.getConfigurationPropertiesReservedSuffixes().set(extension.getHexagonalArchitecture().getConfigurationPropertiesReservedSuffixes());
                    task.getDtoNamingRulesEnabled().set(extension.getHexagonalArchitecture().getDtoNamingRulesEnabled());
                    task.getDtoAllowedPackages().set(extension.getHexagonalArchitecture().getDtoAllowedPackages());
                    task.getFailOnDuplicateRules().set(extension.getFailOnDuplicateRules());
                    task.getUseBuiltInHexagonalRulePack().set(extension.getUseBuiltInHexagonalRulePack());
                    task.getUserTestsDirectory().set(extension.getTestDirectory());
                    task.getMainSourceDirectory().set(project.getLayout().getProjectDirectory().dir("src/main/java"));
                    task.getOutputDirectory().set(project.getLayout().getBuildDirectory().dir("generated/testArchitecture/java"));
                });

        TestingExtension testing = project.getExtensions().getByType(TestingExtension.class);
        var suiteProvider = testing.getSuites().register(TEST_ARCHITECTURE_TASK_NAME, JvmTestSuite.class, suite -> {
            suite.getSources().getJava().srcDir(extension.getTestDirectory());
            suite.getSources().getJava().srcDir(generateTask.flatMap(GenerateArchitectureTestsTask::getOutputDirectory));
        });

        project.afterEvaluate(ignored -> {
            extension.getHexagonalArchitecture().validateNamingConventions();

            String resolvedJunitVersion = extension.getJunitVersion().get();
            String resolvedPlatformVersion = resolvePlatformVersion(resolvedJunitVersion);

            suiteProvider.configure(suite -> suite.useJUnitJupiter(resolvedJunitVersion));

            project.getDependencies().add(
                TEST_ARCHITECTURE_TASK_NAME + "Implementation",
                project.getDependencies().enforcedPlatform("org.junit:junit-bom:" + resolvedJunitVersion));
            project.getDependencies().add(TEST_ARCHITECTURE_TASK_NAME + "Implementation", "com.tngtech.archunit:archunit-junit5:1.4.1");
            project.getDependencies().add(
                TEST_ARCHITECTURE_TASK_NAME + "Implementation",
                "org.junit.platform:junit-platform-suite-api:" + resolvedPlatformVersion);
            project.getDependencies().add(
                TEST_ARCHITECTURE_TASK_NAME + "RuntimeOnly",
                "org.junit.platform:junit-platform-suite-engine:" + resolvedPlatformVersion);
        });

        JavaPluginExtension javaExtension = project.getExtensions().getByType(JavaPluginExtension.class);
        SourceSet mainSourceSet = javaExtension.getSourceSets().getByName(SourceSet.MAIN_SOURCE_SET_NAME);
        project.getDependencies().add(
            TEST_ARCHITECTURE_TASK_NAME + "Implementation",
            project.getDependencies().create(mainSourceSet.getOutput()));

        generateTask.configure(task -> task.getRulePackClasspath().from(project.getConfigurations().named(TEST_ARCHITECTURE_TASK_NAME + "CompileClasspath")));

        project.getTasks().named("compileTestArchitectureJava").configure(task -> task.dependsOn(generateTask));

        suiteProvider.configure(suite -> suite.getTargets().all(target -> target.getTestTask().configure(testTask -> {
            configureArchitectureTestTask(project, extension, testTask);
        })));

        project.getTasks().named("check").configure(task -> task.dependsOn(TEST_ARCHITECTURE_TASK_NAME));

        project.getTasks().register(UPDATE_DSL_TASK_NAME, UpdateArchitectureValidatorDslTask.class, task ->
                task.getBuildFile().set(project.getLayout().file(project.provider(project::getBuildFile))));
    }

    private static String resolvePlatformVersion(String junitVersion) {
        if (junitVersion.startsWith("5.")) {
            return "1." + junitVersion.substring(2);
        }
        return junitVersion;
    }

    private void configureArchitectureTestTask(
            Project project,
            ArchitectureValidatorExtension extension,
            Test testTask
    ) {
        AtomicLong failedTests = new AtomicLong();

        testTask.useJUnitPlatform();
        testTask.setIgnoreFailures(true);
        testTask.getTestLogging().setShowStackTraces(false);
        testTask.getTestLogging().setExceptionFormat(TestExceptionFormat.SHORT);
        testTask.systemProperty("architectureValidator.basePackage", extension.getBasePackage().getOrElse(""));
        testTask.systemProperty("architectureValidator.inPorts", String.join(",", extension.getHexagonalArchitecture().getInPorts().get()));
        testTask.systemProperty("architectureValidator.outPorts", String.join(",", extension.getHexagonalArchitecture().getOutPorts().get()));
        testTask.systemProperty("architectureValidator.domainModel", String.join(",", extension.getHexagonalArchitecture().getDomainModel().get()));
        testTask.systemProperty("architectureValidator.adapters", String.join(",", extension.getHexagonalArchitecture().getAdapters().get()));
        testTask.systemProperty("architectureValidator.inboundAdapters", String.join(",", extension.getHexagonalArchitecture().getInboundAdapters().get()));
        testTask.systemProperty("architectureValidator.outboundAdapters", String.join(",", extension.getHexagonalArchitecture().getOutboundAdapters().get()));
        testTask.systemProperty("architectureValidator.domainServices", String.join(",", extension.getHexagonalArchitecture().getDomainServices().get()));
        testTask.systemProperty("architectureValidator.configurationPackages", String.join(",", extension.getHexagonalArchitecture().getConfigurationPackages().get()));
        testTask.systemProperty("architectureValidator.portDataTypePackages", String.join(",", extension.getHexagonalArchitecture().getPortDataTypePackages().get()));
        testTask.systemProperty("architectureValidator.commonPackages", String.join(",", extension.getHexagonalArchitecture().getCommonPackages().get()));
        testTask.systemProperty("architectureValidator.domainAllowedPackages", String.join(",", extension.getHexagonalArchitecture().getDomainAllowedPackages().get()));
        testTask.systemProperty("architectureValidator.frameworkDenylistPackages", String.join(",", extension.getHexagonalArchitecture().getFrameworkDenylistPackages().get()));
        testTask.systemProperty("architectureValidator.inboundAdapterDenylistPackages", String.join(",", extension.getHexagonalArchitecture().getInboundAdapterDenylistPackages().get()));
        testTask.systemProperty("architectureValidator.rules.disabled", String.join(",", extension.getRulesDisabled().get()));
        testTask.systemProperty("architectureValidator.namingConventions.enabled", String.valueOf(extension.getHexagonalArchitecture().getNamingConventionsEnabled().get()));
        testTask.systemProperty("architectureValidator.namingConventions.inboundPortSuffixes", String.join(",", extension.getHexagonalArchitecture().getInboundPortSuffixes().get()));
        testTask.systemProperty("architectureValidator.namingConventions.inboundPortReservedSuffixes", String.join(",", extension.getHexagonalArchitecture().getInboundPortReservedSuffixes().get()));
        testTask.systemProperty("architectureValidator.namingConventions.domainServiceSuffixes", String.join(",", extension.getHexagonalArchitecture().getDomainServiceSuffixes().get()));
        testTask.systemProperty("architectureValidator.namingConventions.domainServiceReservedSuffixes", String.join(",", extension.getHexagonalArchitecture().getDomainServiceReservedSuffixes().get()));
        testTask.systemProperty("architectureValidator.namingConventions.configurationSuffixes", String.join(",", extension.getHexagonalArchitecture().getConfigurationSuffixes().get()));
        testTask.systemProperty("architectureValidator.namingConventions.configurationReservedSuffixes", String.join(",", extension.getHexagonalArchitecture().getConfigurationReservedSuffixes().get()));
        testTask.systemProperty("architectureValidator.namingConventions.configurationPropertiesSuffixes", String.join(",", extension.getHexagonalArchitecture().getConfigurationPropertiesSuffixes().get()));
        testTask.systemProperty("architectureValidator.namingConventions.configurationPropertiesReservedSuffixes", String.join(",", extension.getHexagonalArchitecture().getConfigurationPropertiesReservedSuffixes().get()));
        testTask.getReports().getHtml().getOutputLocation().set(project.getLayout().getBuildDirectory().dir("reports/architecture-validator/html"));
        testTask.getReports().getJunitXml().getOutputLocation().set(project.getLayout().getBuildDirectory().dir("reports/architecture-validator/xml"));

        testTask.addTestListener(new ArchitectureValidationTestListener(failedTests));

        testTask.doLast(task -> {
            if (extension.getIgnoreFailures().getOrElse(false) || !extension.getFailOnViolation().getOrElse(true)) {
                return;
            }
            long maxAllowedViolations = extension.getMaxAllowedViolations().getOrElse(0);
            if (failedTests.get() > maxAllowedViolations) {
                throw new GradleException(
                        "Architecture validation failed with " + failedTests.get()
                                + " failing rule(s); maxAllowedViolations=" + maxAllowedViolations);
            }
        });
    }

    static final class ArchitectureValidationTestListener implements TestListener {
        private final AtomicLong failedTests;

        ArchitectureValidationTestListener(AtomicLong failedTests) {
            this.failedTests = failedTests;
        }

        @Override
        public void beforeSuite(TestDescriptor suite) {
        }

        @Override
        public void afterSuite(TestDescriptor suite, TestResult result) {
            if (suite.getParent() == null) {
                failedTests.set(result.getFailedTestCount());
            }
        }

        @Override
        public void beforeTest(TestDescriptor testDescriptor) {
        }

        @Override
        public void afterTest(TestDescriptor testDescriptor, TestResult result) {
        }
    }
}