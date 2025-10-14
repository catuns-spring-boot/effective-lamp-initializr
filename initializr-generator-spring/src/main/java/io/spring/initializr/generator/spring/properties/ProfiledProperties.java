package io.spring.initializr.generator.spring.properties;


import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Extended ApplicationProperties that supports multiple Spring profiles.
 */
public class ProfiledProperties extends ApplicationProperties {

    private final Map<String, ApplicationProperties> profileProperties = new LinkedHashMap<>();

    public ProfiledProperties() {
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
     * Get properties for a specific profile.
     */
    public ApplicationProperties forProfile(ProfileType profileType) {
        if (profileType.equals(ProfileType.DEFAULT)) {
            return this;
        }
        return forProfile(profileType.getProfileName());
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

    public void writeYaml(PrintWriter writer) {
        super.writeYaml(writer);
    }

    public void writeProperties(PrintWriter writer) {
        super.writeProperties(writer);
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