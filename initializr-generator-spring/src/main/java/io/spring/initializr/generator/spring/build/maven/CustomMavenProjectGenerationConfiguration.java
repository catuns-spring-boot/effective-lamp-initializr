package io.spring.initializr.generator.spring.build.maven;

import io.spring.initializr.generator.buildsystem.maven.MavenBuildSystem;
import io.spring.initializr.generator.condition.ConditionalOnBuildSystem;
import io.spring.initializr.generator.project.ProjectDescription;
import io.spring.initializr.generator.project.ProjectGenerationConfiguration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

@ProjectGenerationConfiguration
@ConditionalOnBuildSystem(MavenBuildSystem.ID)
public class CustomMavenProjectGenerationConfiguration {

    /**
     * Register custom parent POM contributor when enabled.
     */
    @Bean
    @ConditionalOnProperty(
            name = "initializr.maven.custom-parent.enabled",
            havingValue = "true",
            matchIfMissing = true  // Enabled by default
    )
    public CustomParentPomContributor customParentPomContributor(
            ProjectDescription description,
            @Value("${initializr.maven.custom-parent.group-id:com.yourcompany}")
            String groupId,
            @Value("${initializr.maven.custom-parent.artifact-id:custom-spring-boot-parent}")
            String artifactId,
            @Value("${initializr.maven.custom-parent.version:1.0.0}")
            String version) {

        return new CustomParentPomContributor(description, groupId, artifactId, version);
    }
}