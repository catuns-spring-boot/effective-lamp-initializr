/*
 * Copyright 2012 - present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *     https://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package xyz.catuns.initializr.generator.spring.build.maven;

import io.spring.initializr.generator.buildsystem.maven.MavenBuild;
import io.spring.initializr.generator.project.ProjectDescription;
import io.spring.initializr.generator.spring.build.BuildCustomizer;
import io.spring.initializr.generator.spring.build.BuildMetadataResolver;
import io.spring.initializr.generator.version.Version;
import io.spring.initializr.metadata.DependenciesCapability;
import io.spring.initializr.metadata.Dependency;
import io.spring.initializr.metadata.InitializrMetadata;
import org.springframework.core.Ordered;
import xyz.catuns.initializr.metadata.DependencyType;

import java.util.Optional;

/**
 * Customizes Maven build to use a custom parent POM selected from dependencies.
 * If a dependency is marked as "parent-pom" type, it will be used as the Maven parent
 * instead of being added as a regular dependency.
 */
public class ParentPomContributor implements BuildCustomizer<MavenBuild>, Ordered {

    private final InitializrMetadata metadata;

    private final ProjectDescription description;

    private final Version platformVersion;

    private final BuildMetadataResolver buildMetadataResolver;


    public ParentPomContributor(InitializrMetadata metadata, ProjectDescription projectDescription) {
        this.metadata = metadata;
        this.platformVersion = projectDescription.getPlatformVersion();
        this.description = projectDescription;
        buildMetadataResolver = new BuildMetadataResolver(metadata, this.platformVersion);
    }

    @Override
    public void customize(MavenBuild build) {

        if (this.buildMetadataResolver.hasFacet(build, "parent")) {
            Optional<DependencyHolder> selectedParent = findSelectedParentPom();

            // Use selected parent
            selectedParent.ifPresent(holder -> {
                applyCustomParent(build, holder);
                handleProjectType(build, holder.dependency);
            });
        }

    }


    /**
     * Apply the selected custom parent POM.
     */
    private void applyCustomParent(MavenBuild build, DependencyHolder holder) {
        build.settings().parent(
                holder.dependency.getGroupId(),
                holder.dependency.getArtifactId(),
                holder.dependency.getVersion()
        );

        build.dependencies().remove(holder.id);
    }

    /**
     * Find the selected parent POM from requested dependencies.
     */
    private Optional<DependencyHolder> findSelectedParentPom() {
         // Get the IDs of requested dependencies
        var requestedIds = description.getRequestedDependencies().keySet();
        DependenciesCapability dependencies = metadata.getDependencies();
        // Check metadata for each requested dependency to see if it's a parent-pom
        return requestedIds.stream()
                .map(id -> new DependencyHolder(id, dependencies))
                .filter(DependencyHolder::hasDependency)
                .filter(d -> d.dependency.isParentPom())
                .findFirst();
    }

    private static class DependencyHolder {
        final String id;
        final Dependency dependency;

        DependencyHolder(String id, DependenciesCapability dependencies) {
            this.id = id;
            this.dependency = dependencies.get(id);
        }

        boolean hasDependency() {
            return dependency != null;
        }
    }

    /**
     * Handle special project types like parent-starter.
     */
    private void handleProjectType(MavenBuild build, Dependency dependency) {
        // Check project type from description or custom property
        if (dependency.getDependencyType().equals(DependencyType.PARENT_POM)) {
            // Generate as parent starter module
            build.settings()
                    .packaging("pom")
                    .description("Parent starter for " + description.getName());

            // Optionally add modules
            // build.settings().modules(Arrays.asList("core", "api"));
        }
    }

    /**
     * Get the project type from description or metadata.
     */
//    private String getProjectType() {
        // Try to get from project description metadata
        // This would be set from the web request
//        return description.getRequestedDependencies()
//                .values()
//                .stream()
//                .filter(d -> "type".equals(d.getType()))
//                .findFirst()
//                .orElseGet(() -> "maven-project");
//    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE; // Execute before other build customizers
    }
}