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

import java.nio.file.Path;

/**
 * Enumeration of supported Spring profile types.
 *
 * @author Devin Catuns
 * @since 1.0.0
 */
public enum ProfileType {

	DEFAULT("application.yml", "main"),
    DEV("application-dev.yml", "main"),
	LOCAL("application-local.yml", "main"),
	DOCKER("application-docker.yml", "main"),
	PROD("application-prod.yml", "main"),
	TEST("application-test.yml", "test");

	private static final String FILENAME_PATTERN = "application%S.yml";

	private final String filename;

	private final String rootPackage;

	ProfileType(String filename, String rootPackage) {
		this.filename = filename;
		this.rootPackage = rootPackage;
	}

	public String getFilename() {
		return filename;
	}

	public String getRootPackage() {
		return rootPackage;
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
