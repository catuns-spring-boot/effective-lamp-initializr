package io.spring.initializr.generator.spring.properties;

import io.spring.initializr.generator.project.ProjectDescription;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Extended ApplicationProperties that supports multiple Spring profiles.
 */
public class ProfileAwareApplicationProperties extends ApplicationProperties {

    private final Map<String, ApplicationProperties> profileProperties = new LinkedHashMap<>();

    public ProfileAwareApplicationProperties() {
        initializeProfiles();
    }

    private void initializeProfiles() {
        // Create properties for each profile
        profileProperties.put("dev", new ApplicationProperties());
        profileProperties.put("local", new ApplicationProperties());
        profileProperties.put("docker", new ApplicationProperties());
        profileProperties.put("prod", new ApplicationProperties());
    }

    /**
     * Get properties for a specific profile.
     */
    public ApplicationProperties forProfile(String profile) {
        return profileProperties.computeIfAbsent(profile, k -> new ApplicationProperties());
    }

    /**
     * Check if a profile exists.
     */
    public boolean hasProfile(String profile) {
        return profileProperties.containsKey(profile);
    }

    /**
     * Get all profile names.
     */
    public Iterable<String> getProfiles() {
        return profileProperties.keySet();
    }

    /**
     * Contribute all YAML files (main + profiles) to the project.
     */
    public void contributeAll(Path resourcesDir) throws IOException {
        Files.createDirectories(resourcesDir);

        // Write main application.yml
        Path mainYaml = resourcesDir.resolve("application.yml");
        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(mainYaml))) {
            this.writeYaml(writer);
        }

        // Write profile-specific YAMLs
        for (Map.Entry<String, ApplicationProperties> entry : profileProperties.entrySet()) {
            String profile = entry.getKey();
            ApplicationProperties props = entry.getValue();

            // should always be true
            if (props != null) {
                Path profileYaml = resourcesDir.resolve("application-" + profile + ".yml");
                try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(profileYaml))) {
                    props.writeYaml(writer);
                }
            }
        }
    }
}