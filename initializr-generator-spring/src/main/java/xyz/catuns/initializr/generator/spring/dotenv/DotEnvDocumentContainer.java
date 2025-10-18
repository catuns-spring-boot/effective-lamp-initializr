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

import xyz.catuns.initializr.generator.spring.document.DocumentContainer;

import java.util.Arrays;
import java.util.List;

public class DotEnvDocumentContainer extends DocumentContainer<DotEnvDocument> {

	public DotEnvDocumentContainer() {
		this.add(new DotEnvDocument());
	}

    public DotEnvDocumentContainer(String... names) {
        this();
        Arrays.stream(names).forEach(name -> this.add(new DotEnvDocument(name)));
    }

	public DotEnvDocumentContainer(List<DotEnvDocumentProperties.DotEnvProperty> profiles) {
		this();
		profiles.forEach(profile -> {
			this.add(new DotEnvDocument(profile.getName(), profile.isGitignore()));
		});
	}

	public void setVariable(String key, String value) {
		this.getDocuments().forEach(document -> document.add(key, value));
	}

}
