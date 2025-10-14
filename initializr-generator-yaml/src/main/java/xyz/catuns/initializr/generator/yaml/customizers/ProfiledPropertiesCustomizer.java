package xyz.catuns.initializr.generator.yaml.customizers;


import io.spring.initializr.generator.spring.properties.ApplicationProperties;
import io.spring.initializr.generator.spring.properties.ProfiledProperties;

/**
 * Callback for customizing a project's {@link ApplicationProperties}.
 *
 * @author Devin Catuns
 */
@FunctionalInterface
public interface ProfiledPropertiesCustomizer {

    /**
     * Customizes the project's {@link ProfiledProperties}.
     * @param properties the properties to customize
     */
    void customize(ProfiledProperties properties);
}
