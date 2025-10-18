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

import io.spring.initializr.generator.spring.properties.ApplicationPropertiesContainer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static xyz.catuns.initializr.generator.spring.properties.ProfileType.DEFAULT;
import static xyz.catuns.initializr.generator.spring.properties.ProfileType.DEV;

class ApplicationPropertiesContainerTest {

    @Test
    @DisplayName("should create default properties")
    void shouldCreateDefaultProperties() {
        ApplicationPropertiesContainer container = new ApplicationPropertiesContainer();
        assertThat(container.resolve(DEFAULT)).isNotNull();
        assertThat(container.isEmpty()).isFalse();
    }

    @Test
    @DisplayName("should create multiple profiles")
    void shouldCreateMultipleProfiles() {
        var container = new ApplicationPropertiesContainer();
        assertThat(container.resolve(DEV)).isNotNull();
        assertThat(container.size()).isEqualTo(2);
    }
}