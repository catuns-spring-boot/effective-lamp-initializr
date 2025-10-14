package io.spring.initializr.generator.spring.build.maven;

import io.spring.initializr.generator.buildsystem.maven.MavenBuild;
import io.spring.initializr.generator.buildsystem.maven.MavenParent;
import io.spring.initializr.generator.project.ProjectDescription;
import io.spring.initializr.generator.spring.build.BuildCustomizer;
import org.springframework.core.Ordered;

/**
 * Customizes Maven build to use custom parent POM instead of spring-boot-starter-parent.
 */
public class CustomParentPomContributor implements BuildCustomizer<MavenBuild>, Ordered {

    private final ProjectDescription description;
    private final String customParentGroupId;
    private final String customParentArtifactId;
    private final String customParentVersion;

    public CustomParentPomContributor(
            ProjectDescription description,
            String customParentGroupId,
            String customParentArtifactId,
            String customParentVersion) {
        this.description = description;
        this.customParentGroupId = customParentGroupId;
        this.customParentArtifactId = customParentArtifactId;
        this.customParentVersion = customParentVersion;
    }

    @Override
    public void customize(MavenBuild build) {
        String projectType = description.getRequestedDependencies()
                .get("type") != null ?
                description.getRequestedDependencies().get("type").getType() :
                "maven-project";

        if ("parent-starter".equals(projectType)) {
            // Generate as parent starter module
            build.settings()
                    .packaging("pom")
                    .description("Parent starter for " + description.getName());

            // Add modules if specified
            // build.settings().modules(Arrays.asList("core", "api"));

        } else {
            build.settings().parent(
                    customParentGroupId,
                    customParentArtifactId,
                    customParentVersion
            );
        }
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE; // Execute before other build customizers
    }
}