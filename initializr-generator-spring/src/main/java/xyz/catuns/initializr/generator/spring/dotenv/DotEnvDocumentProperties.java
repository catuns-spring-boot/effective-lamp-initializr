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

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;

import java.util.LinkedList;
import java.util.List;


@ConfigurationProperties(prefix = "initializr.dotenv")
public class DotEnvDocumentProperties {

    /**
     * Determines which profiles to use
     */
    @NestedConfigurationProperty
    private List<DotEnvConfig> profiles = new LinkedList<>();

    public List<DotEnvConfig> getProfiles() {
        return profiles;
    }

    public void setProfiles(List<DotEnvConfig> profiles) {
        this.profiles = profiles;
    }

    public static class DotEnvConfig {
        /**
         * name for the env file
         * ex: example -> .env.example
         */
        private String name;
        /**
         * Should add to .gitignore
         */
        private boolean gitignore = true;

        public boolean isGitignore() {
            return gitignore;
        }

        public void setGitignore(boolean gitignore) {
            this.gitignore = gitignore;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}
