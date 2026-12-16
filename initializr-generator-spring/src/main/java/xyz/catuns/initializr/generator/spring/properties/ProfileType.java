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

import io.spring.initializr.generator.buildsystem.SourceSet;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;

/**
 * Enumeration of supported Spring profile types.
 *
 * @author Devin Catuns
 * @since 1.0.0
 */
public enum ProfileType {

	DEFAULT("application.yaml", "main"), DEV("application-dev.yaml", "main"), LOCAL("application-local.yaml", "main"),
	DOCKER("application-docker.yaml", "main"), PROD("application-prod.yaml", "main"),
	TEST("application-test.yaml", "test");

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

	/**
	 * Return the source set whose resources hold this profile's file.
	 * @return the source set
	 */
	public SourceSet getSourceSet() {
		return "test".equals(this.rootPackage) ? SourceSet.TEST : SourceSet.MAIN;
	}

	public String getProfileName() {
		return this == DEFAULT ? "default" : name().toLowerCase();
	}

	public static ProfileType fromName(@Nullable String name) {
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
