package xyz.catuns.initializr.generator.yaml;

import io.spring.initializr.generator.project.contributor.ProjectContributor;
import io.spring.initializr.generator.spring.properties.ProfiledProperties;
import org.springframework.core.Ordered;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Contributes YAML configuration files with profile support.
 * Replaces the default ApplicationYamlPropertiesContributor.
 */
public class ProfiledPropertiesContributor implements ProjectContributor, Ordered {

    private final ProfiledProperties properties;

    public ProfiledPropertiesContributor(ProfiledProperties properties) {
        this.properties = properties;
    }

    @Override
    public void contribute(Path projectRoot) throws IOException {
        Path resourcesDir = projectRoot.resolve("src/main/resources");
        properties.contributeAll(resourcesDir);
    }

    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE - 100; // Execute late, but before finalization
    }
}