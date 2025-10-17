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

import io.spring.initializr.generator.spring.properties.ApplicationProperties;
import io.spring.initializr.generator.spring.properties.ApplicationPropertiesContainer;

import static xyz.catuns.initializr.generator.spring.properties.ProfileType.*;

public interface ProfileAwareCustomizer extends ProfiledPropertiesCustomizer {

	@Override
	default void customize(ApplicationPropertiesContainer properties) {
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
