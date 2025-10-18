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

package xyz.catuns.initializr.generator.spring.properties;

import io.spring.initializr.generator.project.ProjectGenerationConfiguration;
import io.spring.initializr.generator.spring.properties.ApplicationProperties;
import io.spring.initializr.generator.spring.properties.ApplicationPropertiesContainer;
import io.spring.initializr.generator.spring.scm.git.GitIgnoreCustomizer;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import xyz.catuns.initializr.generator.spring.dotenv.DotEnvDocument;
import xyz.catuns.initializr.generator.spring.dotenv.DotEnvDocumentContainer;

import java.util.List;

@ProjectGenerationConfiguration
@ComponentScan(basePackageClasses = ApplicationPropertiesContainer.class)
public class ProfiledPropertiesProjectGenerationConfig {

	private static final Log log = LogFactory.getLog(ProfiledPropertiesProjectGenerationConfig.class);

	@Bean
	ApplicationPropertiesContainer profiledApplicationProperties(ApplicationProperties defaultProperties,
			ObjectProvider<ApplicationPropertiesContainerCustomizer> customizers) {
		log.info("Creating profiled application properties");
		ApplicationPropertiesContainer profiles = new ApplicationPropertiesContainer(defaultProperties);
		customizers.orderedStream().forEach((customizer) -> customizer.customize(profiles));
		return profiles;
	}

	@Bean
	ProfiledPropertiesContributor profiledApplicationPropertiesContributor(ApplicationPropertiesContainer properties) {
		return new ProfiledPropertiesContributor(properties);
	}

    @Bean
    GitIgnoreCustomizer propertiesGitIgnoreCustomizer(DotEnvDocumentContainer container) {
        String[] ignoredArray = container.getDocuments().stream()
                .filter(DotEnvDocument::isGitIgnore)
                .map(DotEnvDocument::getFileName)
                .toArray(String[]::new);
        return d -> {
            d.addSectionIfAbsent("Environment Variables")
                    .add(ignoredArray);
        };
    }
}