# [6.0.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v5.0.2...architecture-validator-v6.0.0) (2026-12-25)

### ✨ New and updated features

* **architecture-validator:** outbound adapters stay off inbound ports, and DTO stays out of names ([#327](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/327)) ([94c2d2d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/94c2d2d8755705305e08d783c2a9773ab49b047f)), references [#327](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/327)

### 🔧 Misc

* update dependencies for architecture-validator ([#314](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/314)) ([d1dcfef](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/d1dcfefe4030b40fbb57bbb3efca7b292d91536b)), references [#314](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/314)

### BREAKING CHANGE

* **architecture-validator:** a project that uses DTO in a name outside its outbound adapters now fails testArchitecture.
* **architecture-validator:** a project with an outbound adapter that depends on an inbound port now fails testArchitecture.

## [5.0.2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v5.0.1...architecture-validator-v5.0.2) (2026-12-08)


### 🐛 Bug Fixes

* **architecture-validator:** apply role rules to top-level types only ([#312](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/312)) ([f64f8ee](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f64f8ee1bdfaf6aff018f0dc9c7412d65f25a9aa)), closes [#312](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/312) [#307](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/307)

## [5.0.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v5.0.0...architecture-validator-v5.0.1) (2026-12-08)


### 🐛 Bug Fixes

* **architecture-validator:** naming rules check only top-level classes and report a missing suffix correctly ([#311](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/311)) ([5b8c30a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/5b8c30a60783583c610df08acbb1ce1323cdcb24)), closes [#311](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/311)

# [5.0.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v4.2.0...architecture-validator-v5.0.0) (2026-12-07)


### ✨ New and updated features

* **architecture-validator:** add composition-root naming conventions ([#310](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/310)) ([1baac59](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/1baac59ecb78b41b9aec98d822696677392799d9)), closes [#310](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/310)


### BREAKING CHANGE

* **architecture-validator:** projects with namingConventionsEnabled = true get two new
rules, configuration_classes_should_have_conventional_suffix and
conventionally_named_configuration_classes_reside_in_configuration_package.
A top-level class in configurationPackages without a Configuration or
Properties suffix, or a *Configuration class outside configurationPackages,
now fails the build. Rename the class, adjust the suffix lists, or set
configurationReservedSuffixes = [] to drop the reverse rule.

# [4.2.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v4.1.1...architecture-validator-v4.2.0) (2026-12-07)


### ✨ New and updated features

* **architecture-validator:** make naming-convention suffixes configurable ([#309](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/309)) ([8b9a8f1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/8b9a8f184800fdd590439f2df1bfd2db2b48ed0f)), closes [#309](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/309)

## [4.1.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v4.1.0...architecture-validator-v4.1.1) (2026-12-03)


### 🔧 Misc

* dependency updates for Gradle plugin repository ([#295](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/295)) ([a0d591b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/a0d591bf2135d4efe384df75330e4fa1fb17289b)), closes [#295](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/295)
* dependency updates for Gradle plugin repository ([#297](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/297)) ([0365a70](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/0365a70cef3cb68633d14d326e2071aae849d204)), closes [#297](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/297)
* dependency updates for Gradle plugin repository ([#305](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/305)) ([ba0f22e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ba0f22e243a028af441d9cf7100536acfd9d3854)), closes [#305](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/305) [#306](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/306)

# [4.1.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v4.0.2...architecture-validator-v4.1.0) (2026-09-22)


### ✨ New and updated features

* **architecture-validator:** enforce inbound adapter boundaries ([ab60739](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ab60739d3b051ac5c7bdfafe0f53682da2db5162))

## [4.0.2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v4.0.1...architecture-validator-v4.0.2) (2026-09-22)


### 🐛 Bug Fixes

* **architecture-validator:** clarify port dependency rule name ([#290](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/290)) ([26f93d0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/26f93d01df0a81ba307975fb7af6cb42c15a0a37)), closes [#290](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/290)

## [4.0.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v4.0.0...architecture-validator-v4.0.1) (2026-09-22)


### 🐛 Bug Fixes

* **architecture-validator:** allow query port DTOs ([8a4425b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/8a4425b183188cae860adb3ee91ac4298177c379))

## [2.3.2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v2.3.1...architecture-validator-v2.3.2) (2026-09-22)


### 🔧 Misc

* update dependency versions in libs.versions.toml ([#288](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/288)) ([45677b5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/45677b5947b4e8d1c7ef6d9acbfeda19a3e0a923)), closes [#288](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/288)

## [2.3.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v2.3.0...architecture-validator-v2.3.1) (2026-09-21)


### 🐛 Bug Fixes

* **architecture-validator:** tighten hexagonal ruleset and rename domainServices ([b86119d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/b86119d12d9eecd6419ea16dbe37d3051564a0f4)), closes [Arc-E-Tect/SoftwareEngineeringDoneRight-Library#100](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/100)

# [2.3.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v2.2.1...architecture-validator-v2.3.0) (2026-09-11)


### ✨ New and updated features

* **gherkin-to-asciidoc:** add failOnDuplicateScenarios DSL property ([#277](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/277)) ([22e11b8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/22e11b8c05fef3645a295b369d6e14112c0b69f1)), closes [#277](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/277)
* **gherkin-to-asciidoc:** report a Scenario Outline per Examples row ([#281](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/281)) ([b4724c1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/b4724c149b2d7da81e4b324d56c59917253b08c4)), closes [#281](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/281)


### 🐛 Bug Fixes

* **gherkin-to-asciidoc:** correct multi-project docs on when consolidatedIndex applies ([#278](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/278)) ([58b69d5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/58b69d5641d77d598340a2fc4d3f54e8988fc74c)), closes [#278](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/278)
* **gherkin-to-asciidoc:** scope scenario title identity to the owning project ([#280](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/280)) ([ae87e8e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ae87e8eb8fd49e1e529c355e26e8b66102faa883)), closes [#280](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/280) [#279](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/279)
* ship the licence with every published plugin ([#282](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/282)) ([858bb43](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/858bb43bd8ead6a668278acbb6d8164d3705bd62)), closes [#282](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/282)
* **gherkin-to-asciidoc:** warn when consolidatedIndex cannot span projects ([#279](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/279)) ([3ab555c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/3ab555cd66be040b2386287419109c42d66430c1)), closes [#279](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/279)

## [2.2.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v2.2.0...architecture-validator-v2.2.1) (2026-09-04)


### 🐛 Bug Fixes

* release docs commits as patches, stop failing release workflows on legitimate no-op pushes ([#276](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/276)) ([9a440f2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9a440f27f1e944090aa662ef7026bab93626f015)), closes [#276](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/276)


### 📝 Documentation

* fix missing-javadoc warnings (architecture-validator, jacoco-exclusion-report) ([#275](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/275)) ([f48d7fe](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f48d7fee73a7d0cb82dbb65ef1e2da8ecf65e84e)), closes [#275](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/275)
* promote each plugin's updateDSL task with a top-of-README TIP ([#274](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/274)) ([872632c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/872632c87dacbf87f7657223269e86d01db5d053)), closes [#274](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/274)

# [2.2.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v2.1.1...architecture-validator-v2.2.0) (2026-09-02)


### ✨ New and updated features

* **tracker-lens:** add a Removed metric card counting items no longer present ([#261](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/261)) ([556b01b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/556b01b1f0d424b0235985bd1186423fae7de1e5)), closes [#261](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/261)
* **gherkin-to-asciidoc:** add consolidatedIndex to scope indexing per project in multi-project builds ([#243](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/243)) ([64f6f5e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/64f6f5eddc357d6d460404568e27d17d67338ad6)), closes [#243](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/243)
* **doppelganger-api-detector:** add ignore5xx to exclude 5xx codes from response coverage ([#251](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/251)) ([98dfa68](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/98dfa680d271a55d34a62c9913f732cb42f657b9)), closes [#251](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/251)
* **doppelganger-api-detector:** add scanContracts task and response coverage tracking ([#221](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/221)) ([773cf7b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/773cf7b3d6039d0d7277cefcdec83fb3e1067026)), closes [#221](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/221) [Arc-E-Tect/SoftwareEngineeringDoneRight-Library#75](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Library/issues/75)
* **api-only-suite:** add updateApiOnlySuiteDSL task ([#271](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/271)) ([44f5c9d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/44f5c9dbfc41150ffdae142713fc2747188c06a3)), closes [#271](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/271)
* **architecture-validator:** add updateArchitectureValidatorDSL task ([#273](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/273)) ([f63ddc0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f63ddc06533f6c5937a7626aaac10e8e408ede56)), closes [#273](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/273)
* **doppelganger-api-detector:** add updateDoppelgangerApiDetectorDSL task ([#269](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/269)) ([1cac3e9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/1cac3e901de236ffc977cb7a6099b57b10599a6a)), closes [#269](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/269)
* **tracker-lens:** add updateDSL task to add missing DSL properties at their defaults ([#264](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/264)) ([fa20271](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/fa202714a99ab0e1d50a4b6aaac1a0afa9cf39ed)), closes [#264](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/264)
* **gherkin-to-asciidoc:** add updateGherkinToAsciidocDSL task ([#272](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/272)) ([d05bec5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/d05bec5647ae5d7502b6197b8526f56fada7872d)), closes [#272](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/272)
* **jacoco-exclusion-report:** add updateJacocoExclusionReportDSL task ([#270](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/270)) ([03942a1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/03942a1c8f039c72cac8b97821318a64a4137fab)), closes [#270](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/270)
* **mirage-api-detector:** add updateMirageApiDetectorDSL task ([#268](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/268)) ([b3cd587](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/b3cd58721448de9c830f55d8d16c34c56ae3d394)), closes [#268](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/268)
* **shadow-api-detector:** add updateShadowApiDetectorDSL task ([#267](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/267)) ([e5b8728](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/e5b8728c9107288f2df4d07548728fd1a5e538eb)), closes [#267](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/267)
* **detector-plugins:** adopt api-detector-core 1.5.0 and add scanContracts progress ([#227](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/227)) ([523e72d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/523e72d8e5b27052419dabf50d87862b9c4a0fb7)), closes [#227](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/227)
* **doppelganger-api-detector:** resolve indirect request paths via property files and @Value ([#244](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/244)) ([f921c16](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f921c160cdc97096f8ec19bc7e8a95ea1abc6354)), closes [#244](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/244)
* **mirage-api-detector:** scan WireMock stubs created at run time by Java code ([#230](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/230)) ([3c12eee](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/3c12eee655efc5936c1db0d7b6a776b041839da2)), closes [#230](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/230)
* update base path in plugin and tests ([#253](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/253)) ([dcccc8e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/dcccc8e7d06e07d95689ae4d66e40020f6e3720e)), closes [#253](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/253)
* **tracker-lens:** visualize Doppelganger response-code coverage ([#223](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/223)) ([23de77e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/23de77eff3561e03534a241d075fedfd040c5627)), closes [#223](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/223) [#160](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/160)


### 🐛 Bug Fixes

* **api-only-suite:** bump api-detector-core to 1.4.0 ([#222](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/222)) ([3d79566](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/3d79566cbf4cb63796ac9f7f348c9fe49eed2be9)), closes [#222](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/222)
* **api-only-suite:** bump api-detector-core to 1.5.0 ([#228](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/228)) ([aedfabb](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/aedfabb87e2dc6a4018e53a0e3c74ec1465d9a5f)), closes [#228](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/228) [#227](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/227)
* **shadow-api-detector:** bump api-detector-core to 1.5.1 ([#233](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/233)) ([dcc9be8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/dcc9be8cde8657fa2a060fddc725f6f37cc55139)), closes [#233](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/233)
* **mirage-api-detector:** bump api-detector-core to 1.5.1 ([#234](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/234)) ([bbb028b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/bbb028b85e66dfe3c5bd5f47133d0f0ec6beab63)), closes [#234](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/234)
* **doppelganger-api-detector:** bump api-detector-core to 1.5.1 ([#235](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/235)) ([ca0d4cf](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ca0d4cf59d2be4e9a86ad2c5fa3a0d3141259f2c)), closes [#235](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/235)
* **examples:** correct response-coverage chart math and grid legibility ([#225](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/225)) ([9317796](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/93177967fb2309194c556c0bfa688ef1dfe6c71d)), closes [#225](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/225) [#224](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/224)
* **tracker-lens:** exclude removed items from chart-series cumulative counts ([#219](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/219)) ([ee35459](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ee35459ca0f8085a610eb1ac8a18ef3ebd9f8b3a)), closes [#219](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/219)
* **tracker-lens:** exclude removed items from progress-projection counts ([#220](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/220)) ([010f581](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/010f58112a4c04afbfaa55ebd29fd07ffacf936c)), closes [#220](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/220)
* **gherkin-to-asciidoc:** explain why a scenario becomes removed ([#238](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/238)) ([66ae18b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/66ae18b25bbd19a6642d30f6854c932a12b2b488)), closes [#238](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/238)
* **api-only-suite:** forward mirage's stubSourceDirs and doppelganger's testDirsUserConfigured to detectAllApiGaps's task instances ([#231](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/231)) ([89c235c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/89c235cfbe8e9929a89a88432f85b8599cc35069)), closes [#231](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/231)
* **api-only-suite:** forward propertyFiles/pathResolverHelperMethods to doppelgangerApiGapsForSuite ([#252](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/252)) ([c47eb5f](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/c47eb5ffbb8bc1ce31b395b35fcf6e4dc0a66f5c)), closes [#252](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/252)
* **examples:** migrate doppelganger-api-detector RestDocs examples to Spring Boot 4's split test modules ([#218](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/218)) ([2b3cd7b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/2b3cd7b780cf4d09f073ee843b62760de761977a)), closes [#218](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/218) [#122](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/122)
* **tracker-lens:** recognise api-detector-core's current semver schemaVersion header line ([#236](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/236)) ([7aaf30c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/7aaf30c3cebc44e0dc7497dfc0051907fbc8e969)), closes [#236](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/236)
* **gherkin-to-asciidoc:** reject scenarios that share a title across feature files ([#254](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/254)) ([d725937](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/d72593741a8203f32f6f519ed9dd312b76519d91)), closes [#254](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/254)
* **doppelganger-api-detector:** resolve a request path argument that names a literal-initialized constant ([#239](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/239)) ([016fbde](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/016fbdee6c3d414fd3029119edada22ac9c8dbac)), closes [#239](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/239) [#79](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/79) [#79](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/79) [#79](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/79)
* **mirage-api-detector:** rewrite a literal urlPath/url purely numeric id segment into a {id} placeholder ([#237](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/237)) ([df6d205](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/df6d205ba9777d44d81c42be17f5f5001a9d07b2)), closes [#237](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/237) [#232](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/232)
* **mirage-api-detector:** rewrite a WireMock urlPattern/urlPathPattern regex id segment into a {id} placeholder ([#232](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/232)) ([ea9441e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ea9441e15015ffc807540c08085d61a6a0f29ea6)), closes [#232](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/232)
* **tracker-lens:** scope the updateDSL task and its options to this plugin ([#266](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/266)) ([5b6c7ad](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/5b6c7ad4a40a225e4f3fa14811372dc71340e645)), closes [#266](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/266)


### 👷 CI/CD

* **api-only-suite:** derive api-detector-core version from sibling plugins ([#229](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/229)) ([cca417d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/cca417de5f9c88df7d4dca836bbecd4920ffb73d)), closes [#229](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/229)


### 📝 Documentation

* **tracker-lens:** add a Tracker Registration Properties table ([#260](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/260)) ([167f341](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/167f341606610fe3e65166c1d250fd64f7fac724)), closes [#260](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/260)
* **gherkin-to-asciidoc:** add duplicate scenario titles example ([#255](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/255)) ([e712fd8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/e712fd8a1450f1607369b6bafe086f2831dc5c5b)), closes [#255](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/255)
* **mirage-api-detector:** add missing openApiDir to the Kotlin DSL example ([#258](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/258)) ([6272cb9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/6272cb9148862ad6f289c6b07ca32d515608b797)), closes [#258](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/258)
* **shadow-api-detector:** add missing openApiDir to the Kotlin DSL example ([#259](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/259)) ([3d21b80](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/3d21b80528174de0fb2f2d1a9a7ca9db82712f87)), closes [#259](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/259)
* **architecture-validator:** document junitVersion and the hexagonalArchitecture block's properties ([#256](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/256)) ([aaf60fb](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/aaf60fb8430b4aef4ce2d67a79d6bba642062b7d)), closes [#256](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/256)
* **doppelganger-api-detector:** document the ignore5xx property ([#257](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/257)) ([042b6e3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/042b6e3b195ae3238d97819ac8a732f998d6fad0)), closes [#257](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/257)
* **tracker-lens:** document the updateDSL task ([#265](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/265)) ([6770853](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/677085313c5e8c2b3e36b0b809342bb42d0f8efb)), closes [#265](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/265)
* **tracker-lens:** show response-coverage in the register() DSL examples ([#226](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/226)) ([f3217f7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f3217f7e164fc1c51ebd76bd3583504ae77c9665)), closes [#226](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/226)


### 🔧 Misc

* align api-detector-core versions ([#248](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/248)) ([fc07032](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/fc0703236944ff53d93f4e7c9efeb53c982a013e)), closes [#248](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/248)
* **examples:** align doppelganger examples to 2.6.0 ([#245](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/245)) ([4674164](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/46741641ae9a0a31880a004fed6f1354d654e557)), closes [#245](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/245)
* **mirage-api-detector:** bump api-detector-core to 1.5.2 ([#240](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/240)) ([fb3744b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/fb3744b07ae7f11a4572b78511bb6032e7d7e70b)), closes [#240](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/240) [#79](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/79)
* **shadow-api-detector:** bump api-detector-core to 1.5.2 ([#241](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/241)) ([df42c02](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/df42c02ab7bf1ff177ea923abd2bd67059ae3255)), closes [#241](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/241) [#79](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/79)
* **api-only-suite:** bump api-detector-core to 1.5.2 ([#242](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/242)) ([6e777a2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/6e777a2e0c6aeb8766d13a9fc6551ca0f52c426e)), closes [#242](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/242) [#239](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/239) [#240](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/240) [#241](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/241) [#79](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/79)
* **mirage-api-detector:** bump api-detector-core to 1.6.0 ([#246](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/246)) ([e00ed4a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/e00ed4a739c5329e076aaeb2e809d470147c3129)), closes [#246](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/246)
* **shadow-api-detector:** bump api-detector-core to 1.6.0 ([#247](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/247)) ([f59c164](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f59c164d3e1a9d7a014182c818d92a869e613e5b)), closes [#247](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/247)
* **doppelganger-api-detector:** bump api-detector-core to 1.6.1 ([#249](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/249)) ([2695235](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/26952358adc46d224a5afc792eddd17c15c28762)), closes [#249](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/249)
* **shadow-api-detector,mirage-api-detector:** bump api-detector-core to 1.6.1 ([#250](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/250)) ([67cb790](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/67cb79048d802a33362fdd450a599b85153dfb71)), closes [#250](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/250)
* **examples:** bump dashboard-extra-charts to tracker-lens 2.2.0 ([#224](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/224)) ([beaa1a0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/beaa1a0bc04827c110ae2d2417855450fbe074a6)), closes [#224](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/224) [#223](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/223)
* **dashboard-extra-charts:** bump tracker-lens to 2.4.0 ([#262](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/262)) ([9de4b4b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9de4b4b1d4c68900f5b4de38501507e17bc1440f)), closes [#262](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/262) [#261](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/261)
* **plain:** bump tracker-lens to 2.4.0 ([#263](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/263)) ([a561fe0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/a561fe06e283feadbe742eadeb6d863ba5c411c0)), closes [#263](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/263) [#261](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/261)

## [2.1.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v2.1.0...architecture-validator-v2.1.1) (2026-08-23)


### 🐛 Bug Fixes

* **ci:** stop treating a sibling-triggered no-op release as a failure ([#216](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/216)) ([ac53a54](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ac53a54fd5ccf7cb843e8a573c0c93a45adf08c3)), closes [#216](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/216)


### 🔧 Misc

* dependency updates for Gradle plugin repository ([#217](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/217)) ([de0d5e8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/de0d5e8f8983eb9b73449af89032d2fe4b35369c)), closes [#217](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/217)

# [2.1.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v2.0.1...architecture-validator-v2.1.0) (2026-08-23)


### ✨ New and updated features

* **mirage-api-detector:** add exclusion rules for known-good gaps ([#207](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/207)) ([66bf220](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/66bf2201be8b9a7399772f95a168b6f3a6d1023c)), closes [#207](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/207)
* **doppelganger-api-detector:** add exclusion rules for known-good gaps ([#208](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/208)) ([f15e916](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f15e9164e9e1a68bd038bdccbe98c6675dd7fc82)), closes [#208](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/208)
* **shadow-api-detector:** add exclusion rules for known-good implementations ([#206](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/206)) ([5c422ec](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/5c422ec7d0316d35d6c2534f8abff3b35578c1e6)), closes [#206](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/206)
* **api-only-suite:** add failOnDetection convenience property ([#205](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/205)) ([cf6a569](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/cf6a5696e8d0fb4347eec1a0b36c040b483dde78)), closes [#205](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/205)
* **jacoco-exclusion-report:** add Lombok generated-annotation example ([#212](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/212)) ([4cad2d1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/4cad2d148958784a5454a5178023d2385f22229d)), closes [#212](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/212) [#211](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/211)
* **api-only-suite:** forward exclusion rules to all three plugins ([#209](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/209)) ([c9656a3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/c9656a39256d19e12aec4b4ce1a83e0faa6c36d8)), closes [#209](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/209) [Property#convention](https://github.com/Property/issues/convention)
* **jacoco-exclusion-report:** report tool-generated exclusions (Lombok, etc.) ([#211](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/211)) ([f6fcccc](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f6fcccca33bed0a2383d15f8b768342a509866fc)), closes [#211](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/211)


### 🐛 Bug Fixes

* **api-only-suite:** bump api-detector-core to 1.2.1 ([#201](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/201)) ([583fe41](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/583fe414057fc8dbffc33b5899447bb20fa4bd19)), closes [#201](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/201)
* **shadow-api-detector:** bump api-detector-core to 1.2.1 ([#202](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/202)) ([5e9b098](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/5e9b098f0782ece963da1a15d73d84ae8e59d433)), closes [#202](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/202)
* **mirage-api-detector:** bump api-detector-core to 1.2.1 ([#203](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/203)) ([5332ff9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/5332ff9e2ef41b8850058a4aca20ae9d6f8e698f)), closes [#203](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/203)
* **doppelganger-api-detector:** bump api-detector-core to 1.2.1 ([#204](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/204)) ([121b568](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/121b5689b7f91f951ace91d409eb5162dab48e04)), closes [#204](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/204)
* **shadow-api-detector:** don't fail the build on a missing rootDocument or controllerDirs ([#198](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/198)) ([534aad9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/534aad950b43dd7bb3eb5ca4de73b41ef9cbd8d2)), closes [#198](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/198)
* **mirage-api-detector:** don't fail the build on a missing rootDocument or controllerDirs ([#199](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/199)) ([962d629](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/962d629a98c08512f01b21f2a94aa7761c83edac)), closes [#199](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/199)
* **doppelganger-api-detector:** don't hard-fail on missing rootDocument/controllerDirs/testDirs/contractsDir ([#200](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/200)) ([6ca94ed](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/6ca94eda1ef95aead7b165f6be79c1f6ae23497a)), closes [#200](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/200) [#198](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/198) [#199](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/199)
* **doppelganger-api-detector:** don't treat the plugin's own default testDirs as a bootstrapping gap ([#214](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/214)) ([0cfa6a2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/0cfa6a2fb263a601b6dbcc254ec33cd4ad5f0459)), closes [#214](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/214)
* **gherkin-to-asciidoc:** reindex colliding Feature/Scenario numbers instead of leaving them untouched ([#210](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/210)) ([aeccd02](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/aeccd026cfddb6d1c9322b24215bf61f4f0e154c)), closes [#210](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/210)
* **example-mirage-scan-mocks:** restore expected-failure behavior for CI gate ([#189](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/189)) ([ddbbede](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ddbbedeccb4f144d0459352a0d9f734a8a5bf8e5)), closes [#189](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/189)
* **gherkin-to-asciidoc:** support And/But glue and full Gherkin step keywords ([#197](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/197)) ([7b88725](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/7b88725d1d606288301e31a0aed56a41bb34ba60)), closes [#197](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/197)


### 📝 Documentation

* **readme:** add plugin versions to each plugin ([e2fae93](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/e2fae933ce4901431dec2f570a3c8473b3357702))


### 🔧 Misc

* dependency updates for Gradle plugin repository ([#215](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/215)) ([40bb245](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/40bb245643207616d45738bb6ddc92584a3efd92)), closes [#215](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/215)

## [2.0.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v2.0.0...architecture-validator-v2.0.1) (2026-08-18)


### ⏪ Reverts

* move jacoco-exclusion-report and gherkin-to-asciidoc semver scoping out of main ([#184](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/184)) ([31aaae5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/31aaae5c55e35d1e10998d1e92cf603b5c4d866c)), closes [#184](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/184)


### 🐛 Bug Fixes

* add cross-plugin edge-case coverage ([#187](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/187)) ([71480ff](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/71480ffa0def70aa1e4ca8c39f87a21c609c1ce6)), closes [#187](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/187)
* catalog example Gradle dependencies ([#186](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/186)) ([5a3994c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/5a3994c355033bffc4f78475f8d2d38bd70187da)), closes [#186](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/186)


### 🔧 Misc

* dependency updates for Gradle plugin repository ([#188](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/188)) ([a650e7c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/a650e7c01e4c092434230f18ebb8e5b6e7e197b9)), closes [#188](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/188)

# [2.0.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/architecture-validator-v1.6.0...architecture-validator-v2.0.0) (2026-08-17)


### ✅ Tests

* **gherkin-to-asciidoc:** cover scenario renumbering when moved between features ([#125](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/125)) ([201a59e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/201a59e5ff1ecd7996e28fd58529f72a17f0ff63)), closes [#125](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/125)


### ✨ New and updated features

* **shadow-api-detector:** adapt to api-detector-core's narrower implementedAt semantics ([#158](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/158)) ([ab1c5e7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ab1c5e7a8cdb4572f5e3b1684262937078556d23)), closes [#158](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/158)
* **doppelganger-api-detector:** adapt to api-detector-core's narrower implementedAt semantics ([#159](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/159)) ([d83230f](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/d83230f5cd11ea2455ba29f01dbb5c90623758cb)), closes [#159](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/159)
* **shadow-api-detector:** add --scanForShadows to scan a single controller from the CLI ([#183](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/183)) ([e4f0e6d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/e4f0e6da3fdadfa77fd0637bcfb230ddc64ac833)), closes [#183](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/183)
* **tracker-lens:** add a calibrated fixture generator for tracker-lens dashboards ([#166](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/166)) ([ce0eaa6](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ce0eaa6a544a64df79bcaf6721e184438ea7c717)), closes [#166](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/166)
* **tracker-lens:** add a favicon to the bundled default template ([#164](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/164)) ([352c833](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/352c833549feece00a04c0ba87e60d7e34748295)), closes [#164](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/164)
* **gherkin-to-asciidoc:** add ci indexing value and a CLI override for the whole build ([#102](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/102)) ([063c069](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/063c069e406f4b2ffe7f40016a4af6ceb45d2999)), closes [#102](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/102) [#99](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/99)
* **example-shadow-api-detector:** add composed RequestMapping example ([#98](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/98)) ([6ea5163](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/6ea5163e61c1fd8d271b356e0bbdff6e48f459c1)), closes [#98](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/98)
* **tracker-lens:** add dashboardName and version DSL properties ([#148](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/148)) ([8c0083a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/8c0083a6caaa99f15f682cadb55a05cddfcb8a7f)), closes [#148](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/148)
* add Doppelganger API Detector and Arc-E-Tect API-Only Suite plugins ([#111](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/111)) ([f59ee4d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f59ee4dba895f13ad8f49fb3de893c4304bd2645)), closes [#111](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/111)
* **examples:** add doppelganger-api-detector and api-only-suite examples ([#117](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/117)) ([f96de9e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f96de9eb9ec6115c73a3ac91a2e71baa0f61caab)), closes [#117](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/117)
* **gherkin-to-asciidoc:** add forceRewrite to skip renumbering already-numbered lines ([#103](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/103)) ([48a74de](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/48a74decfe2c73dfdefca747a65922756820984a)), closes [#103](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/103)
* **gherkin-to-asciidoc:** add indexing DSL property to number features and scenarios ([#99](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/99)) ([5c207c4](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/5c207c4e0052499c6b796a3b7640a7b13e7b676f)), closes [#99](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/99)
* **tracker-lens:** add initTrackerLens and bootstrapTrackerLensProject scaffolding tasks ([#138](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/138)) ([60fc170](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/60fc1707ce066bb26b112d74ee658fdcab5d9592)), closes [#138](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/138)
* **mirage-api-detector:** add Mirage API Detector Gradle plugin ([#107](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/107)) ([4606b17](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/4606b17e1aa73c69013766557e765a793692a8b8)), closes [#107](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/107)
* **examples:** add mirage-api-detector scan-mocks example ([#124](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/124)) ([edc641d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/edc641d99667c65fa9355008b215effae8988450)), closes [#124](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/124)
* **shadow-api-detector:** add OpenAPI 3.2 compatibility support and example ([#95](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/95)) ([c57432b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/c57432b4fc73fc9043291edef634ea7ba22d89e7)), closes [#95](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/95)
* **tracker-lens:** add per-date stage breakdown to #dashboard-data ([#162](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/162)) ([dd80c04](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/dd80c0414e1937298098fcc1e571231dfb932942)), closes [#dashboard-data](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/dashboard-data) [#162](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/162)
* **mirage-api-detector:** add scanMocks/stubDirs to detect mirage APIs from WireMock stubs ([#123](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/123)) ([3aa5958](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/3aa5958efc35d14af0cdd2d1d8579d20a4d115fe)), closes [#123](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/123)
* **tracker-lens:** add stubbed stage for the API_CONTRACT tracker source ([#160](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/160)) ([57a45b5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/57a45b50e81b16b4bb40303cc88b25464857348a)), closes [#160](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/160) [light/dark/hi#contrast](https://github.com/light/dark/hi/issues/contrast) [hi#contrast](https://github.com/hi/issues/contrast)
* **tracker-lens:** add Tracker Lens dashboard plugin ([#137](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/137)) ([3389c79](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/3389c79ad7f35e8d7f80f9da701d8fd77df63224)), closes [#137](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/137)
* **gherkin-to-asciidoc:** add trackProgressHistory to persist per-scenario progress history ([#126](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/126)) ([f4212f1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f4212f1d47f4036270d953fdaf6bd27642cb2bb4)), closes [#126](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/126) [#114](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/114)
* **tracker-lens:** expose per-item current-stage breakdown in #dashboard-data ([#146](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/146)) ([c38c4f3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/c38c4f311498fcd5a5e2ee5ef531ea17d49e07c1)), closes [#dashboard-data](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/dashboard-data) [#146](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/146) [#dashboard-data](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/dashboard-data)
* **dashboard-extra-charts:** full-width forecast chart and lens-colored ([#153](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/153)) ([7c86d33](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/7c86d33594f9b7961081acf6793633c26b9d158a)), closes [#153](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/153)
* **examples:** generate the custom-dashboard-template example's fixture instead of committing it ([#172](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/172)) ([02900b3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/02900b39c64a07145b3466d7d67c15a711e49cbc)), closes [#172](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/172)
* **examples:** generate the custom-lens tracker-lens example's fixture instead of committing it ([#171](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/171)) ([1fe2227](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/1fe22276405c2fb0917e30efb62eb004e4837731)), closes [#171](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/171)
* **examples:** generate the external-lens-pack example's fixture instead of committing it ([#174](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/174)) ([f3c4e59](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f3c4e59f19d093eb40b0853ae6bb5972468bd2a9)), closes [#174](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/174)
* **examples:** generate the high-contrast-accessibility example's fixture instead of committing it ([#173](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/173)) ([36ecd86](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/36ecd86739a5c79264652269d05273dcc1a05a28)), closes [hi#contrast-accessibility](https://github.com/hi/issues/contrast-accessibility) [#173](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/173) [hi#contrast-lens](https://github.com/hi/issues/contrast-lens)
* **examples:** generate the plain tracker-lens example's fixture instead of committing it ([#170](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/170)) ([7c081d8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/7c081d82cda19794c8ad3202a5cd573022631cb5)), closes [#170](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/170)
* **tracker-lens:** let lens packs ship selectable dashboard templates ([#155](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/155)) ([fa06b2a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/fa06b2a5838c65fc0b675cb7e949d3f76c851fe0)), closes [#155](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/155)
* **gherkin-to-asciidoc:** log LIFECYCLE-level scan progress during feature docs generation ([#128](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/128)) ([1e269bd](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/1e269bdc496508e5083e69ee521fa1da1c26c7df)), closes [#128](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/128) [#56](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/56) [#56](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/56)
* log LIFECYCLE-level scan progress in all three API detector plugins ([#127](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/127)) ([cb3dcfb](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/cb3dcfb49d08092d8e7fc419a1c71453ee47f82a)), closes [#127](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/127) [#56](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/56) [#56](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/56)
* **tracker-lens:** make bootstrapTrackerLensProject use the fixture generator ([#168](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/168)) ([f97bc52](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f97bc5210ed57ce12871b851fb8f71f52f74e055)), closes [#168](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/168)
* **dashboard-extra-charts:** make lens-colored a real, integrated lens-pack lens ([#154](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/154)) ([6e4e5f2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/6e4e5f280f7e651076fa71d1f6a38fe6ea2c03e5)), closes [#154](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/154) [#151](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/151) [#152](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/152)
* **mirage-api-detector:** scan controllers and stubs together, not exclusively ([#181](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/181)) ([85db5b5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/85db5b5c9c22757c76944ba3288e6d222418c6da)), closes [#181](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/181)
* **mirage-api-detector:** separate real implementation evidence from stub evidence in contract history ([#157](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/157)) ([d62db26](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/d62db26abbdd96841ea410802953c9e33d168371)), closes [#157](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/157)
* **shadow-api-detector:** stop auto-wiring detectShadowApis into check ([#105](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/105)) ([03a3da7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/03a3da700c913d2ff743698c09c44c476b93a958)), closes [#105](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/105)
* track contract progress history and report it over time in all three API detector plugins ([#131](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/131)) ([e65f7bf](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/e65f7bf72557402f4078dcfa7abc0a10436103db)), closes [#131](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/131) [#59](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/59) [#59](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/59)
* **gherkin-to-asciidoc:** write and tolerate a schema-version marker ([#163](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/163)) ([10fcb7b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/10fcb7bf3ec854eebc80db670e1f1dea32e60eaa)), closes [#163](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/163)


### 🐛 Bug Fixes

* **doppelganger-api-detector:** allow manually dispatching the release workflow ([#113](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/113)) ([714b739](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/714b739a79875cf238a1833d79eee15b648563c9)), closes [#113](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/113)
* **ci:** api-only-suite release workflow now fires on sibling-only releases ([#134](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/134)) ([8416a51](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/8416a51d1bce45f735f16e67024a7469f1b16aea)), closes [#134](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/134)
* **api-only-suite:** bump api-detector-core to 1.0.0 ([#161](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/161)) ([85f7eec](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/85f7eec397dac228e4f5d0083ab27742ff8a3593)), closes [#161](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/161) [158/#159](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/159)
* **api-only-suite:** bump api-detector-core to 1.2.0 ([#179](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/179)) ([9c62c91](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9c62c91dee506998240521ea85c609c2874c8e0f)), closes [#179](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/179) [#177](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/177)
* **tracker-lens:** correct dashboard-extra-charts' Gherkin pie and api-contracts numbers ([#145](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/145)) ([39a3bcc](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/39a3bcc182202fd740002a536dc1aa6e38d82ceb)), closes [#145](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/145) [#2f9e44](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/2f9e44) [#7048e8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/7048e8)
* **docs:** correct include directives in README for user authentication and invoice payment sections ([#144](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/144)) ([1afecc8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/1afecc85e3f773b4380a63dc0b731e396667e12c)), closes [#144](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/144)
* **doppelganger-api-detector:** default testDirs/contractsDir to a dedicated testContract source set ([#121](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/121)) ([f3b81e9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f3b81e94dae76ee42a25d00b8a89bd8810e544fa)), closes [#121](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/121)
* depend on the published api-detector-core artifact ([#114](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/114)) ([13313e6](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/13313e683f0519f446c82f0333b7030024a468b8)), closes [#114](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/114)
* **api-only-suite:** detectAllApiGaps no longer fails when an early detector finds a gap ([#132](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/132)) ([7fea3e7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/7fea3e7a02508efb7d97bb7c899512b4636659eb)), closes [#132](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/132)
* **examples:** explicitly opt in to the doppelganger verification sources these examples demonstrate ([#120](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/120)) ([0810b76](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/0810b760883dc7ec596c4df3613b5518e7b5da60)), closes [#120](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/120)
* **api-only-suite:** forward basePath to mirageApiGapsForSuite ([#182](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/182)) ([ffcc8af](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ffcc8af1740b333baf64ecd612470c50a054a109)), closes [#182](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/182) [#177](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/177)
* **tracker-lens:** make every tracker's line chart fill its container width ([#152](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/152)) ([202d2ca](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/202d2ca2a08f07a3fc1cddc2db1899b066524c4e)), closes [#152](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/152)
* **tracker-lens:** make generateTrackerLensFixture always re-execute ([#167](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/167)) ([db73cb8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/db73cb85b705cfc39941941bf197c24718d40c86)), closes [#167](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/167)
* **tracker-lens:** make projected-completion dates workday-aware ([#151](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/151)) ([086aecb](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/086aecb5bd145bb1f8e8434a62522008c42ca09c)), closes [#151](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/151)
* **docs:** mention the schema-version marker in the detector plugins' NDJSON examples ([#165](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/165)) ([0ba9880](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/0ba98809c9b57b06e25a5f68770c34014c06c10b)), closes [#165](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/165)
* **doppelganger-api-detector:** only enable Spring RestDocs by default ([#119](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/119)) ([ffd0336](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ffd03368b4f89b11e2b3cb064a018853b2781b9a)), closes [#119](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/119)
* **examples:** point doppelganger examples at their actual src/test source location ([#122](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/122)) ([eb8e8f4](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/eb8e8f46f7e3c2ce41b5388e43f00b51d445b4f0)), closes [#122](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/122)
* **api-only-suite:** publish sibling plugin versions instead of the placeholder ([#116](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/116)) ([5506967](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/5506967f684b8a85112191e2d7070ac5ce9b2cb0)), closes [#116](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/116)
* **doppelganger-api-detector:** recognize spring-restdocs-restassured and strip OpenAPI server base path ([#140](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/140)) ([b71ef3b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/b71ef3b00ad81447a0b8246b27c2d503c0fc8fd0)), closes [#140](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/140)
* renaming the history file path no longer leaves history-tracking tasks UP-TO-DATE ([#133](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/133)) ([9d7e7d6](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9d7e7d653f207440acf61cd8fe6437707b48e7d2)), closes [#133](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/133)
* **gherkin-to-asciidoc:** render Tracked since as a human-friendly timestamp ([#130](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/130)) ([96b50cd](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/96b50cd231a02e973be091e57d005373c52eb2be)), closes [#130](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/130)
* **tracker-lens:** rewrite bdd-scenarios' metric cards to match its own pie ([#147](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/147)) ([03a9c95](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/03a9c9506f0765e3a535991a61afa37a4c428d75)), closes [#147](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/147)
* **api-only-suite:** scope the Gradle Portal publish to the root project only ([#115](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/115)) ([a2fb3ea](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/a2fb3ea9444c2d4185e10721fdfeee79696d484b)), closes [#115](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/115)
* **tracker-lens:** serialize release workflow runs to stop version races ([#156](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/156)) ([c4d9e79](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/c4d9e798b56ae06077dc6a2429f06eae9d08af44)), closes [#156](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/156)
* **gherkin-to-asciidoc:** set systemUnderTestVersion in snippet-templates example ([#94](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/94)) ([ca7fb34](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/ca7fb346bd41113294928ab441ba0099fcf4301a)), closes [#94](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/94)
* **tracker-lens:** start the chart on the earliest data point, not a fixed 30-day lookback ([#176](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/176)) ([d8c3fe3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/d8c3fe3a1bc40c6da4c1ca2c9256d7cd62070aa4)), closes [#176](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/176)
* **mirage-api-detector:** strip a base path from stub-scanned paths before matching ([#177](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/177)) ([f276bef](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/f276beffa57b09bbdd4165ac97417127bf47e14c)), closes [#177](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/177)
* **gherkin-to-asciidoc:** strip numbering from persisted history fields ([#178](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/178)) ([c3b80cb](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/c3b80cb22e9b3f7c130fc3f1e0c8937f9b5fb15e)), closes [#178](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/178)
* **mirage-api-detector:** treat blank operationId/tags as missing in the report ([#108](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/108)) ([eb5f4fa](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/eb5f4fac324f32a04a17049f98a1cca8620b7c94)), closes [#108](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/108)
* **docs:** update repo root index and per-plugin GitHub release badges ([#118](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/118)) ([9385925](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9385925815598e99316379bcbd4d31e81f534f10)), closes [#118](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/118)
* **example-shadow-api-detector:** use official published plugin in examples ([#96](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/96)) ([bca72d8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/bca72d8e2dab7acecccb4cd75dafd95e030a43be)), closes [#96](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/96)
* **tracker-lens:** use stageBreakdown for GHERKIN_SCENARIO metric cards ([#149](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/149)) ([6d7c99b](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/6d7c99b5ee21cf879f747184aed58c2572572221)), closes [#149](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/149)
* **api-only-suite:** wait for sibling detector releases before resolving their published version ([#129](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/129)) ([db3d8c9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/db3d8c9b86e48f522ee1864c3220b746af5f39fa)), closes [#129](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/129)
* **ci:** Wait-For-Sibling-Releases passes --repo explicitly to gh run list ([#136](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/136)) ([b84e24e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/b84e24e3728908e782ee02889ea2be70bcf0349f)), closes [#136](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/136) [#134](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/134)
* **tracker-lens:** zero-fill chart values past a tracker's last real data point ([#180](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/180)) ([1f2fb61](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/1f2fb617b38e83abe1edab5a509951a205fc284f)), closes [#180](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/180) [#dashboard-data](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/dashboard-data)


### 📝 Documentation

* add AI/tooling-oriented history file format references to all four plugins ([#135](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/135)) ([e4c88ba](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/e4c88ba1e26b24d3972be2492ce6ec0ce493aa65)), closes [#135](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/135)
* **tracker-lens:** add dashboard-extra-charts example (pie chart + nested Venn diagram) ([#143](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/143)) ([91423f3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/91423f36fe57039b4c92081d3f955e6bfa87841e)), closes [#143](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/143) [#dashboard-data](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/dashboard-data)
* **tracker-lens:** add eight runnable examples and fix example TOC nesting ([#139](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/139)) ([92f6a2d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/92f6a2d9fc85fa94bc0c5e9cab11a814c0db08d9)), closes [#139](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/139)
* **mirage-api-detector:** add example projects using the published plugin ([#109](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/109)) ([57cc669](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/57cc6691899d57a19780a5339f026d725ad9a70c)), closes [#109](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/109)
* **api-only-suite:** add microservices multi-project example ([#175](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/175)) ([52f7913](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/52f7913e3dded1e9401d8b0907e47a008d9c0a83)), closes [#175](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/175)
* **gherkin-to-asciidoc:** add multi-project example demonstrating the indexing modes ([#100](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/100)) ([a0cd7a7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/a0cd7a7c481fdd11079b77199a16c4b43c8b1104)), closes [#100](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/100)
* **doppelganger-api-detector:** add verified-by-restdocs-restassured example ([#141](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/141)) ([0e88269](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/0e882691e014552337d163a0acfeed7c811b84bb)), closes [#141](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/141) [#140](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/140) [#140](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/140)
* **tracker-lens:** add Vulnerability Scan, Gradle Plugin Portal, and GitHub release badges ([#142](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/142)) ([8c0a602](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/8c0a602c2abe4eb4dbec0cfca98336563ca50f37)), closes [#142](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/142)
* **gherkin-to-asciidoc:** document the indexing property and the includeSubDirs/groupByFeature default changes ([#101](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/101)) ([9fe4afd](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9fe4afd23b5ee85ab95f322e4115cc67129dd2ac)), closes [#101](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/101) [#99](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/99)
* **examples:** stop freezing scaffolded-lens-pack's generated output ([#169](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/169)) ([4203c22](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/4203c2256ea87851ec4470db748efc60877f64fa)), closes [#169](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/169) [tracker-lens#168](https://github.com/tracker-lens/issues/168)
* **shadow-api-detector:** wire with-shadow-apis example into check explicitly ([#106](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/106)) ([9d75337](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9d753370456988f7f6b268d3b8fea79e622bebfe)), closes [#106](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/106)


### 🔧 Misc

* **examples:** bump tracker-lens to 0.3.1 across examples ([#150](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/150)) ([cce801a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/cce801a5bdecffae223e88450a34fa9cb26569e1)), closes [#150](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/150)
* dependency updates for Gradle plugin repository ([#110](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/110)) ([4408aa8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/4408aa829b242dba8e3807474dd1225e39493c32)), closes [#110](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/110) [#110](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/110)


### Breaking change

* **mirage-api-detector:** a project relying on scanMocks = true to mean "check against stubs instead of
controllers" now also gets real controller-based mirage detection in the same run, and its
contractHistoryFile can gain implementedAt entries it previously never would have. Verified
end-to-end against a real project via a scratch mavenLocal publish: contract history now
correctly carries both implementedAt and stubbedAt for endpoints with both kinds of evidence in
the same run, where previously that was structurally impossible.

### BREAKING CHANGE

* **shadow-api-detector:** the -PshadowApiDetector.updateContractHistory=<value>
project property no longer has any effect. Use
detectShadowApis --updateContractHistory / --no-updateContractHistory
instead.
* **tracker-lens:** a contractHistoryFile written by a pre-stubbedAt version
of the API detector plugins (9 fields) no longer matches
ApiContractTrackerSource's parser at all and is now skipped as malformed
line-by-line, same as any other unparseable line - producing an empty
tracker section rather than a populated one. Consumers should upgrade
their contractHistoryFile (see mirage-api-detector's migrateContractHistory
task) before regenerating a dashboard against it. A custom lens that
doesn't yet define a 4th --dashboard-stage-N color will fall back to
reusing stage-1's color for the new stubbed series.
* **doppelganger-api-detector:** an existing contractHistoryFile (9 fields, no stubbedAt)
now fails detectDoppelgangerApis with a clear error instead of loading.
Apply mirage-api-detector and run its migrateContractHistory task once to
upgrade the file in place, or point contractHistoryFile at a new location
to start fresh.
* **shadow-api-detector:** an existing contractHistoryFile (9 fields, no stubbedAt)
now fails detectShadowApis with a clear error instead of loading. Apply
mirage-api-detector and run its migrateContractHistory task once to
upgrade the file in place, or point contractHistoryFile at a new location
to start fresh.
* **mirage-api-detector:** an existing contractHistoryFile (9 fields, no stubbedAt)
now fails detectMirageApis with a clear error instead of loading. Run
migrateContractHistory once to upgrade it in place, or point
contractHistoryFile at a new location to start fresh.
* **shadow-api-detector:** detectShadowApis no longer runs automatically as part
of check/build. Projects relying on the previous automatic wiring must
add the dependsOn shown above to keep the check in their build.
* **gherkin-to-asciidoc:** indexing's default numbering behaviour changes.
Previously every generateFeatureDocs run fully renumbered every
Feature/Scenario from scratch; by default it now preserves numbers
that already match the current indexing value's format instead. Set
forceRewrite = true (or -PgherkinToAsciidoc.forceRewrite=true) to
keep the old always-renumber-everything behaviour.
* **gherkin-to-asciidoc:** includeSubDirs and groupByFeature now default to
true (previously false). A project relying on the old defaults -
particularly one using sourceFile without explicitly setting
includeSubDirs = false, which will now fail validation - must set
includeSubDirs = false and/or groupByFeature = false explicitly to
keep its previous behaviour. Feature file processing order is also
now deterministic (alphabetical by path, directory files before
sub-directory files) instead of filesystem-dependent, which may
reorder scenarios in existing generated reports.

# [1.6.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v1.5.0...v1.6.0) (2026-08-02)


### ✨ New and updated features

* **shadow-api-detector:** add a "what is a shadow API" preamble to the report ([#90](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/90)) ([19cfd12](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/19cfd122ebcd31a314479a216719ed821a465f92)), closes [#90](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/90)
* **zombie-api-detector:** add zombie-api-detector Gradle plugin ([#86](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/86)) ([dc57220](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/dc5722082b0f6e724d714bbfe7eb4849d562b85e)), closes [#86](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/86)
* **shadow-api-detector:** include system under test version in the report ([#91](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/91)) ([bb68915](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/bb68915d986be2abd81ccf6e4c196c2f60692e6b)), closes [#91](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/91)


### 🐛 Bug Fixes

* **CI:** make the existing-tag check respect a project's tagFormat ([#87](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/87)) ([94a076a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/94a076aefb6b219413cad3f43c5530ce624408b8)), closes [#87](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/87)


### 📝 Documentation

* **shadow-api-detector:** add example projects for the published plugin ([#89](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/89)) ([db993c3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/db993c30bd318d02d41d7c2cef2fe26055826652)), closes [#89](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/89)


### 🔧 Misc

* consolidate dependency vulnerability scanning into the NVD cache workflow ([#92](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/92)) ([35f953a](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/35f953a0b7768be3a70b9cd53213d7d7d24f3d34)), closes [#92](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/92)
* dependency updates for Gradle plugin repository ([#93](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/93)) ([fe4ca4f](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/fe4ca4f9599058f3bcb9a15f466aaf17d27162a1)), closes [#93](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/93)


### rename

* **shadow-api-detector:** rename zombie-api-detector to shadow-api-detector ([#88](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/88)) ([832967e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/832967e4f8d99bbfb240cd459ab79b360a707838)), closes [#88](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/88)

## [0.7.2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.7.1...v0.7.2) (2026-07-18)


### 🔧 Misc

* dependency updates for Gradle plugin repository ([#73](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/73)) ([a7c9f8d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/a7c9f8d5191f85073d49fd08e753b57db35902e9)), closes [#73](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/73)

# [0.7.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.6.1...v0.7.0) (2026-07-07)


### ✨ New and updated features

* Standardize naming and add configurable JUnit version support ([#70](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/70)) ([4b8cda5](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/4b8cda53e8e9248787c7a7de19ed8f81f6ac6cd6)), closes [#70](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/70)

## [0.6.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.6.0...v0.6.1) (2026-07-05)


### 🔧 Misc

* dependency updates for Gradle plugin repository ([#67](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/67)) ([dd5f61e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/dd5f61e764a5c2381f5cced040ce7386e9cd9d6f)), closes [#67](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/67)
* dependency updates for Gradle plugin repository ([#69](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/69)) ([05083cc](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/05083ccf419ab581bd490519e844f139a179797f)), closes [#69](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/69)
* **workflows:** pin GitHub Actions cache steps by sha ([#68](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/68)) ([57291a6](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/57291a6d3acff976e874961bfb2ca43f9f1d35c5)), closes [#68](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/68)
* remove NVD cache update from the standard security scan and move it to a weekly process. ([#65](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/65)) ([02ce955](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/02ce95513616ff09d9caa6befbbb49df09520a9f)), closes [#65](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/65)
* Remove unused workflows and streamline NVD cache updates ([#66](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/66)) ([a313c9e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/a313c9ed2c49e34d7263741b3954f309577262f6)), closes [#66](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/66)

## [0.5.2](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.5.1...v0.5.2) (2026-06-25)


### 🐛 Bug Fixes

* **doc:** align documentation with the implementation ([#58](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/58)) ([680b758](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/680b758deb60486edeba6424a1b1c08c5f1ad847)), closes [#58](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/58) [#58](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/58)
* **architecture-validator:** split inbound and outbound adapter rules  ([#57](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/57)) ([133ad91](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/133ad912b807a834bd98a3e8c53e27245517aabe)), closes [#57](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/57)


### 🔧 Misc

* update Gradle properties for improved performance and project configuration ([#55](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/55)) ([c7e3bf9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/c7e3bf9c603c428ca34c93a2dbb459aad0c50137)), closes [#55](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/55)

## [0.5.1](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.5.0...v0.5.1) (2026-06-25)


### 🐛 Bug Fixes

* **architecture-validator:** restore port placement rule matching ([#56](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/56)) ([324829e](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/324829e18fd2b2b86495547d9ecfdfa3a8420955)), closes [#56](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/56)

# [0.5.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.4.8...v0.5.0) (2026-06-24)


### ✨ New and updated features

* Scope generated architecture-validator rules to app code ([#54](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/54)) ([eb6ad15](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/eb6ad151f4dd766799c75707883f130e0e7b197c)), closes [#54](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/54)


### 🐛 Bug Fixes

* add missing documentation about the built-in Hexagonal Architecture validation rules to user guide ([#53](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/53)) ([2808edf](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/2808edf352b7bc8697f955fe03dd275547cba8fa)), closes [#53](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/53)

## [0.4.7](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.4.6...v0.4.7) (2026-06-12)


### 🐛 Bug Fixes

* update group and base package for examples to reflect `arc-e-tect` namespace ([#49](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/49)) ([4a919e9](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/4a919e96db25e4238b75e9d7781231dda8168e8d)), closes [#49](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/49)


### 🔧 Misc

* dependency updates for Gradle plugin repository ([#48](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/48)) ([9bba966](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9bba9666d14aba8a35afc9120a3200dba833882c)), closes [#48](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/48)
* dependency updates for Gradle plugin repository ([#50](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/50)) ([93dff75](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/93dff7592f26dd7d23f7e5a3688816b29be8e03c)), closes [#50](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/50)

## [0.4.6](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.4.5...v0.4.6) (2026-06-12)


### 🔧 Misc

* Update workflows and Node.js engine version ([#47](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/47)) ([d2e4976](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/d2e4976c86f2463eb2192793a669ad061ae0b784)), closes [#47](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/47)

## [0.4.4](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.4.3...v0.4.4) (2026-06-12)


### 🔧 Misc

* Reorder repositories and refactor Architecture Validator layout ([#46](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/46)) ([de8385c](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/de8385c039a519f1d8d23609dc869a4c76b9a1c8)), closes [#46](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/46)

## [0.4.3](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.4.2...v0.4.3) (2026-06-11)


### 🐛 Bug Fixes

* Remove spring-rules module and implement modular architecture ([#43](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/43)) ([fa07501](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/fa0750174cf45ad3fcbd4f4c520dd5122ed2b9a9)), closes [#43](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/43)


### 🔧 Misc

* **architecture-validator:** flatten plugin layout and consolidate docs ([#44](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/44)) ([9e08d7d](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/9e08d7db27684b036fc54e1c2310ccff104bf744)), closes [#44](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/44)

# [0.4.0](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/compare/v0.3.3...v0.4.0) (2026-06-11)


### ✨ New and updated features

* Add package-lock.json and update documentation for split projects ([#39](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/39)) ([03f9fb8](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/commit/03f9fb8238627f7e22ea260201baf32b66dbde9f)), closes [#39](https://github.com/Arc-E-Tect/SoftwareEngineeringDoneRight-Gradle/issues/39)

# Changelog
