package xyz.catuns.initializr.generator.yaml.customizers;

import io.spring.initializr.generator.spring.properties.ApplicationProperties;
import io.spring.initializr.generator.spring.properties.ProfiledProperties;

import static io.spring.initializr.generator.spring.properties.ProfileType.*;

public interface ProfileAwareCustomizer extends ProfiledPropertiesCustomizer {

    @Override
    default void customize(ProfiledProperties properties) {
        customizeDefault(properties.forProfile(DEFAULT));
        customizeLocal(properties.forProfile(LOCAL));
        customizeProd(properties.forProfile(PROD));
        customizeDev(properties.forProfile(DEV));
    }

    void customizeDev(ApplicationProperties applicationProperties);

    void customizeProd(ApplicationProperties applicationProperties);

    void customizeLocal(ApplicationProperties applicationProperties);

    void customizeDefault(ApplicationProperties applicationProperties);


}
