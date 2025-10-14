/*
 * Copyright 2012 - present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.spring.initializr.metadata;

import java.util.HashMap;
import java.util.Map;

/**
 * Extended metadata for dependencies to support custom generation features.
 *
 * @author Devin Catuns
 */
public class CustomDependencyMetadata {

	/**
	 * YAML generator class name (e.g., "JpaYamlCustomizer").
	 */
	private String yamlGenerator;

	/**
	 * Environment file generator class name.
	 */
	private String envGenerator;

	/**
	 * Default port for the dependency (e.g., 5432 for PostgreSQL).
	 */
	private Integer defaultPort;

	/**
	 * Additional custom properties.
	 */
	private Map<String, Object> properties = new HashMap<>();

	public CustomDependencyMetadata() {
	}

	public String getYamlGenerator() {
		return this.yamlGenerator;
	}

	public void setYamlGenerator(String yamlGenerator) {
		this.yamlGenerator = yamlGenerator;
	}

	public String getEnvGenerator() {
		return this.envGenerator;
	}

	public void setEnvGenerator(String envGenerator) {
		this.envGenerator = envGenerator;
	}

	public Integer getDefaultPort() {
		return this.defaultPort;
	}

	public void setDefaultPort(Integer defaultPort) {
		this.defaultPort = defaultPort;
	}

	public Map<String, Object> getProperties() {
		return this.properties;
	}

	public void setProperties(Map<String, Object> properties) {
		this.properties = properties;
	}

	public void addProperty(String key, Object value) {
		this.properties.put(key, value);
	}

	public Object getProperty(String key) {
		return this.properties.get(key);
	}

}
