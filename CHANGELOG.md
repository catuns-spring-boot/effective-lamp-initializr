# Changelog

## [2.0.1](https://github.com/catuns-spring-boot/effective-lamp-initializr/compare/v2.0.0...v2.0.1) (2026-12-16)


### Bug Fixes

* **build:** upgrade central-publishing-maven-plugin to 0.12.0 for Maven 3.10 ([#21](https://github.com/catuns-spring-boot/effective-lamp-initializr/issues/21)) ([65c6938](https://github.com/catuns-spring-boot/effective-lamp-initializr/commit/65c6938b67aa7fe94e13591fa118ff7681b417b7))

## [2.0.0](https://github.com/catuns-spring-boot/effective-lamp-initializr/compare/v1.0.1...v2.0.0) (2026-12-16)


### ⚠ BREAKING CHANGES

* Requires Spring Boot 4.2 (Jackson 3) and JDK 25 to build. ApplicationPropertiesContainer now resolves an ApplicationPropertiesFile per ProfileType instead of an ApplicationProperties, empty profile files are no longer generated, ProfiledPropertiesContributor is removed, and the configuration file format is no longer forced to YAML. Spring Cloud Contract stubs of initializr-web are no longer published. Registering generation configurations in META-INF/spring.factories is deprecated in favor of META-INF/spring/io.spring.initializr.generator.project.ProjectGenerationConfiguration.imports.

### Features

* build on upstream Spring Initializr with Spring Boot 4.2 ([78576fa](https://github.com/catuns-spring-boot/effective-lamp-initializr/commit/78576fac825563708bfe5210fca244357ff06afa))

## [1.0.1](https://github.com/catuns-spring-boot/effective-lamp-initializr/releases/tag/v1.0.1) (2026-12-16)


### Bug Fixes

* **build:** exclude the root POM from the Maven Central release bundle ([d97a9fc](https://github.com/catuns-spring-boot/effective-lamp-initializr/commit/d97a9fc3000e87bf55e98f7f5a9f6abc877dfc50))

## 1.0.0 (2026-12-16)


### Continuous Integration

* automate releases with release-please ([8dac6da](https://github.com/catuns-spring-boot/effective-lamp-initializr/commit/8dac6dad6167038ff1c8626a701ae35017c83a0f))
