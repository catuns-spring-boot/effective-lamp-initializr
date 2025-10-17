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

import io.spring.initializr.generator.condition.ConditionalOnRequestedDependency;
import io.spring.initializr.generator.project.ProjectDescription;
import io.spring.initializr.generator.spring.scm.git.GitIgnoreCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import xyz.catuns.initializr.generator.spring.dotenv.customizers.DotEnvDocumentCustomizer;
import xyz.catuns.initializr.generator.spring.dotenv.customizers.DotEnvDocumentGitignoreCustomizer;

@Configuration
public class DotEnvDocumentCustomizersConfig {

	private final ProjectDescription projectDescription;

    public DotEnvDocumentCustomizersConfig(ProjectDescription projectDescription) {
        this.projectDescription = projectDescription;
    }

    @Bean
	public GitIgnoreCustomizer dotEnvDocumentGitignoreCustomizer(DotEnvDocumentContainer container) {
		return new DotEnvDocumentGitignoreCustomizer(container);
	}


	@Bean
	@ConditionalOnRequestedDependency("mysql")
	public DotEnvDocumentCustomizer mysqlDotEnvCustomizer() {
		return (document) -> {
			document.getDocuments().forEach(d -> {
				d.setVariable("DATABASE_PORT", "3306");
			});
		};
	}

	@Bean
	@ConditionalOnRequestedDependency("postgresql")
	public DotEnvDocumentCustomizer postgresDotEnvCustomizer() {
		return (document) -> {
			document.getDocuments().forEach(d -> {
				d.setVariable("DATABASE_PORT", "5432");
			});
		};
	}

}
