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

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DotEnvDocumentTest {

    @Test
    @DisplayName("should create default")
    void shouldCreateDefault() {
        assertThat(new DotEnvDocument().getDocumentName()).isEqualTo(".env");
    }

    @Test
    @DisplayName("should set file name")
    void shouldSetFileName() {
        DotEnvDocument document = new DotEnvDocument("example");
        assertThat(document.getDocumentName()).isEqualTo(".env.example");
    }


}