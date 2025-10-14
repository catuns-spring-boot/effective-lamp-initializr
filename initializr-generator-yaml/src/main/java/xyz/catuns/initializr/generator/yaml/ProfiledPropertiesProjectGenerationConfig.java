package xyz.catuns.initializr.generator.yaml;

import io.spring.initializr.generator.project.ProjectGenerationConfiguration;
import io.spring.initializr.generator.spring.properties.ProfiledProperties;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import xyz.catuns.initializr.generator.yaml.customizers.ProfiledPropertiesCustomizer;

@ProjectGenerationConfiguration
public class ProfiledPropertiesProjectGenerationConfig {

    @Bean
    ProfiledProperties profiledApplicationProperties(ObjectProvider<ProfiledPropertiesCustomizer> customizers) {
        ProfiledProperties profiles = new ProfiledProperties();
        customizers.orderedStream().forEach(
                (customizer) -> customizer.customize(profiles));
        return profiles;
    }

    @Bean
    ProfiledPropertiesContributor profiledApplicationPropertiesContributor(ProfiledProperties properties) {
        return new ProfiledPropertiesContributor(properties);
    }
}