package io.spring.initializr.metadata;

import java.util.HashMap;
import java.util.Map;

/**
 * Extended metadata for dependencies to support custom generation features.
 */
public class CustomDependencyMetadata {

    /**
     * YAML generator class name (e.g., "JpaYamlCustomizer")
     */
    private String yamlGenerator;

    /**
     * Environment file generator class name
     */
    private String envGenerator;

    /**
     * Default port for the dependency (e.g., 5432 for PostgreSQL)
     */
    private Integer defaultPort;

    /**
     * Additional custom properties
     */
    private Map<String, Object> properties = new HashMap<>();

    // Constructors
    public CustomDependencyMetadata() {
    }

    // Getters and Setters
    public String getYamlGenerator() {
        return yamlGenerator;
    }

    public void setYamlGenerator(String yamlGenerator) {
        this.yamlGenerator = yamlGenerator;
    }

    public String getEnvGenerator() {
        return envGenerator;
    }

    public void setEnvGenerator(String envGenerator) {
        this.envGenerator = envGenerator;
    }

    public Integer getDefaultPort() {
        return defaultPort;
    }

    public void setDefaultPort(Integer defaultPort) {
        this.defaultPort = defaultPort;
    }

    public Map<String, Object> getProperties() {
        return properties;
    }

    public void setProperties(Map<String, Object> properties) {
        this.properties = properties;
    }

    public void addProperty(String key, Object value) {
        this.properties.put(key, value);
    }

    public Object getProperty(String key) {
        return this.properties.get(key);
    }
}