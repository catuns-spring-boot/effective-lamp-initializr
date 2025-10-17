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

/**
 * Enumeration of supported Spring profile types.
 *
 * @author Devin Catuns
 * @since 1.0.0
 */
public enum ProfileType {

	DEFAULT("application.yml", "Default configuration"), DEV("application-dev.yml", "Development environment"),
	LOCAL("application-local.yml", "Local development environment"),
	DOCKER("application-docker.yml", "Docker container environment"),
	PROD("application-prod.yml", "Production environment");

	private static final String FILENAME_PATTERN = "application%S.yml";

	private final String filename;

	private final String description;

	ProfileType(String filename, String description) {
		this.filename = filename;
		this.description = description;
	}

	public String getFilename() {
		return filename;
	}

	public String getDescription() {
		return description;
	}

	public String getProfileName() {
		return this == DEFAULT ? "default" : name().toLowerCase();
	}

	public static ProfileType fromName(String name) {
		if (name == null || name.isEmpty() || "default".equalsIgnoreCase(name)) {
			return DEFAULT;
		}

		for (ProfileType type : values()) {
			if (type.name().equalsIgnoreCase(name)) {
				return type;
			}
		}

		throw new IllegalArgumentException("Unknown profile type: " + name);
	}

}
