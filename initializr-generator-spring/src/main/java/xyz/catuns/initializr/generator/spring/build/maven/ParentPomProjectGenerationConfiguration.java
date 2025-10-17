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

package xyz.catuns.initializr.generator.spring.build.maven;

import io.spring.initializr.generator.project.ProjectDescription;
import io.spring.initializr.generator.project.ProjectGenerationConfiguration;
import io.spring.initializr.metadata.InitializrMetadata;
import org.springframework.context.annotation.Bean;

@ProjectGenerationConfiguration
public class ParentPomProjectGenerationConfiguration {


    /**
     * Register custom parent POM contributor.
     * This contributor checks for parent-pom type dependencies and uses them
     * as the Maven parent instead of adding them as regular dependencies.
     */
    @Bean
    public ParentPomContributor customParentPomContributor(
            InitializrMetadata metadata,
            ProjectDescription projectDescription) {

        return new ParentPomContributor(metadata, projectDescription);
    }
}
