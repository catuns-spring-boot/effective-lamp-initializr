package io.spring.initializr.generator.spring.properties;

/**
 * Enumeration of supported Spring profile types.
 *
 * @author Devin Catuns
 * @since 1.0.0
 */
public enum ProfileType {

    DEFAULT("application.yml", "Default configuration"),
    DEV("application-dev.yml", "Development environment"),
    LOCAL("application-local.yml", "Local development environment"),
    DOCKER("application-docker.yml", "Docker container environment"),
    PROD("application-prod.yml", "Production environment");

    private static final String FILENAME_PATTERN = "application%S.yml";

    private final String filename;
    private final String description;

    ProfileType(String filename, String description) {
        this.filename = filename;
        this.description = description;
    }

    public String getFilename() {
        return filename;
    }

    public String getDescription() {
        return description;
    }

    public String getProfileName() {
        return this == DEFAULT ? "default" : name().toLowerCase();
    }

    public static ProfileType fromName(String name) {
        if (name == null || name.isEmpty() || "default".equalsIgnoreCase(name)) {
            return DEFAULT;
        }

        for (ProfileType type : values()) {
            if (type.name().equalsIgnoreCase(name)) {
                return type;
            }
        }

        throw new IllegalArgumentException("Unknown profile type: " + name);
    }
}
