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
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import xyz.catuns.initializr.generator.spring.dotenv.DotEnvDocument;
import xyz.catuns.initializr.generator.spring.dotenv.DotEnvDocumentContainer;

/**
 * Configuration for profile-specific application properties. Profile files are written
 * by the application properties contributors, in the project's configuration file
 * format.
 *
 * @author Devin Catuns
 */
@ProjectGenerationConfiguration
public class ProfiledPropertiesProjectGenerationConfig {

	@Bean
	ApplicationPropertiesContainer applicationPropertiesContainer(ApplicationProperties applicationProperties,
			ObjectProvider<ApplicationPropertiesContainerCustomizer> customizers) {
		ApplicationPropertiesContainer container = new ApplicationPropertiesContainer(applicationProperties);
		customizers.orderedStream().forEach((customizer) -> customizer.customize(container));
		return container;
	}

	@Bean
	GitIgnoreCustomizer propertiesGitIgnoreCustomizer(DotEnvDocumentContainer container) {
		String[] ignored = container.getDocuments()
			.stream()
			.filter(DotEnvDocument::isGitIgnore)
			.map(DotEnvDocument::getFileName)
			.toArray(String[]::new);
		return (gitIgnore) -> gitIgnore.addSectionIfAbsent("Environment Variables").add(ignored);
	}

}
