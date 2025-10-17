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

import io.spring.initializr.generator.project.contributor.ProjectContributor;
import io.spring.initializr.generator.spring.properties.ApplicationPropertiesContainer;
import org.springframework.core.Ordered;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Contributes YAML configuration files with profile support. Replaces the default
 * ApplicationYamlPropertiesContributor.
 */
public class ProfiledPropertiesContributor implements ProjectContributor, Ordered {

	private final ApplicationPropertiesContainer properties;

	public ProfiledPropertiesContributor(ApplicationPropertiesContainer properties) {
		this.properties = properties;
	}

	@Override
	public void contribute(Path projectRoot) throws IOException {
		Path resourcesDir = projectRoot.resolve("src/main/resources");
		properties.contributeAll(resourcesDir);
	}

	@Override
	public int getOrder() {
		return Ordered.LOWEST_PRECEDENCE - 100; // Execute late, but before finalization
	}

}