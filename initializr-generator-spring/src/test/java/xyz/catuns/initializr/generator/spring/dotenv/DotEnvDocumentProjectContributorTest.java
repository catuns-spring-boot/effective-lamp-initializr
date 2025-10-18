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

package xyz.catuns.initializr.generator.spring.dotenv;

import io.spring.initializr.generator.test.project.ProjectStructure;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DotEnvDocumentProjectContributorTest {

	@TempDir
	Path directory;

	@Test
	@DisplayName("create default .env")
	void createDefaultEnv() throws IOException {
		new DotEnvDocumentProjectContributor(new DotEnvDocumentContainer()).contribute(directory);
		assertThat(new ProjectStructure(this.directory)).textFile(".env").isEmpty();
	}

	@Test
	@DisplayName("add property")
	void addProperty() throws IOException {
		DotEnvDocumentContainer container = new DotEnvDocumentContainer();
		container.setVariable("foo", "bar");
		new DotEnvDocumentProjectContributor(container).contribute(directory);

		assertThat(new ProjectStructure(this.directory)).textFile(".env")
                .containsExactly("FOO=bar");
	}

	@Test
	@DisplayName("should create profile")
	void shouldCreateProfile() throws IOException {
        DotEnvDocumentProperties.DotEnvProperty exampleConfig = new DotEnvDocumentProperties.DotEnvProperty();
        exampleConfig.setName("example");
        DotEnvDocumentContainer container = new DotEnvDocumentContainer(List.of(exampleConfig));
        new DotEnvDocumentProjectContributor(container).contribute(directory);
        assertThat(new ProjectStructure(this.directory)).textFile(".env.example")
                .isEmpty();

    }

    @Test
    @DisplayName("should write to all")
    void shouldWriteToAll() throws IOException {
        DotEnvDocumentContainer container = new DotEnvDocumentContainer("example");
        container.setVariable("foo", "bar");
        new DotEnvDocumentProjectContributor(container).contribute(directory);
        ProjectStructure projectStructure = new ProjectStructure(this.directory);
        assertThat(projectStructure).textFile(".env")
                .containsExactly("FOO=bar");
        assertThat(projectStructure).textFile(".env.example")
                .containsExactly("FOO=bar");
    }


}