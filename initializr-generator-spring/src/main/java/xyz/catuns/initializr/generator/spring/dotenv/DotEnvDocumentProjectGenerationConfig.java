package xyz.catuns.initializr.generator.spring.dotenv;

import io.spring.initializr.generator.project.ProjectGenerationConfiguration;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import xyz.catuns.initializr.generator.spring.dotenv.customizers.DotEnvDocumentCustomizer;

@ProjectGenerationConfiguration
@EnableConfigurationProperties(DotEnvDocumentProperties.class)
public class DotEnvDocumentProjectGenerationConfig {

    private final DotEnvDocumentProperties properties;

    public DotEnvDocumentProjectGenerationConfig(DotEnvDocumentProperties properties) {
        this.properties = properties;
    }

    @Bean
	DotEnvDocumentProjectContributor envDocumentProjectContributor(DotEnvDocumentContainer container) {
		return new DotEnvDocumentProjectContributor(container);
	}

	@Bean
	DotEnvDocumentContainer dotEnvDocumentContainer(ObjectProvider<DotEnvDocumentCustomizer> dotEnvDocumentCustomizers) {
		DotEnvDocumentContainer container = new DotEnvDocumentContainer(properties.getProfiles());
		dotEnvDocumentCustomizers.orderedStream().forEach(customizer -> customizer.customize(container));
		return container;
	}

}
