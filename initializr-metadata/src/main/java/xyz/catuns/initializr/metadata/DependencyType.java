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

package xyz.catuns.initializr.metadata;

/**
 * Enumeration of dependency types for special handling.
 */
public enum DependencyType {

    /**
     * Regular dependency added to dependencies section.
     */
    DEPENDENCY("dependency"),

    /**
     * Parent POM - sets the project parent.
     */
    PARENT_POM("parent-pom"),

    /**
     * Bill of Materials - added to dependencyManagement section.
     */
    BOM("bom"),

    /**
     * Plugin dependency.
     */
    PLUGIN("plugin");

    private final String id;

    DependencyType(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public static DependencyType fromId(String id) {
        if (id == null) {
            return DEPENDENCY;
        }

        for (DependencyType type : values()) {
            if (type.id.equalsIgnoreCase(id)) {
                return type;
            }
        }

        return DEPENDENCY;
    }

    @Override
    public String toString() {
        return id;
    }
}
