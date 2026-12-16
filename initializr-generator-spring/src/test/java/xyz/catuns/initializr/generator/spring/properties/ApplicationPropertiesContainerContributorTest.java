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

import io.spring.initializr.generator.buildsystem.maven.MavenBuildSystem;
import io.spring.initializr.generator.language.java.JavaLanguage;
import io.spring.initializr.generator.project.MutableProjectDescription;
import io.spring.initializr.generator.spring.properties.ApplicationYamlPropertiesContributor;
import io.spring.initializr.generator.spring.properties.ApplicationPropertiesContainer;
import io.spring.initializr.generator.test.project.ProjectStructure;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;
import static xyz.catuns.initializr.generator.spring.properties.ProfileType.*;

class ApplicationPropertiesContainerContributorTest {

	@TempDir
	@SuppressWarnings("NullAway.Init")
	Path directory;

	private void contribute(ApplicationPropertiesContainer container) throws IOException {
		MutableProjectDescription description = new MutableProjectDescription();
		description.setBuildSystem(new MavenBuildSystem());
		description.setLanguage(new JavaLanguage());
		new ApplicationYamlPropertiesContributor(container.getProperties(), description).contribute(this.directory);
	}

	@Test
	@DisplayName("configuration with default settings")
	void configurationWithDefaultSettings() throws IOException {
		contribute(new ApplicationPropertiesContainer());
		Assertions.assertThat(new ProjectStructure(this.directory))
			.textFile("src/main/resources/application.yaml")
			.isEmpty();
	}

	@Test
	void shouldAddStringProperty() throws IOException {
		ApplicationPropertiesContainer container = new ApplicationPropertiesContainer();
		container.doWith(DEFAULT, p -> p.add("spring.application.name", "test"));
		contribute(container);
		assertThat(new ProjectStructure(this.directory)).textFile("src/main/resources/application.yaml")
			.lines()
			.contains("spring:", "  application:", "    name: test");
	}

	@Test
	@DisplayName("should not write an empty profile")
	void shouldNotWriteEmptyProfile() throws IOException {
		var container = new ApplicationPropertiesContainer();
		container.resolve(DEV);
		contribute(container);
		assertThat(this.directory.resolve("src/main/resources/application-dev.yaml")).doesNotExist();
	}

	@Test
	@DisplayName("should add profile property")
	void shouldAddProfileProperty() throws IOException {
		ApplicationPropertiesContainer properties = new ApplicationPropertiesContainer();
		properties.doWith(DEV, p -> p.add("spring.application.name", "test"));
		contribute(properties);
		assertThat(new ProjectStructure(this.directory)).textFile("src/main/resources/application-dev.yaml")
			.lines()
			.contains("spring:", "  application:", "    name: test");

	}

	@Test
	@DisplayName("should create test profile")
	void shouldCreateTestProfile() throws IOException {
		ApplicationPropertiesContainer properties = new ApplicationPropertiesContainer();
		properties.doWith(TEST, p -> p.add("spring.application.name", "test"));
		contribute(properties);
		assertThat(new ProjectStructure(this.directory)).textFile("src/test/resources/application-test.yaml")
			.lines()
			.contains("spring:", "  application:", "    name: test");
	}

}