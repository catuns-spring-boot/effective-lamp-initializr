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

import java.io.PrintWriter;
import java.io.StringWriter;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

class DotEnvDocumentTest {

	@Test
	@DisplayName("should create default")
	void shouldCreateDefault() {
		assertThat(new DotEnvDocument().getFileName()).isEqualTo(".env");
	}

	@Test
	@DisplayName("should set file name")
	void shouldSetFileName() {
		DotEnvDocument document = new DotEnvDocument("example");
		assertThat(document.getFileName()).isEqualTo(".env.example");
	}

    @Test
    @DisplayName("string property")
    void stringProperty() {
        var document = new DotEnvDocument();
        document.add("test", "hello");
        String written = writeProperties(document);
        assertThat(written).isEqualToIgnoringNewLines("TEST=hello");
    }

    @Test
    @DisplayName("long property")
    void longProperty() {
        var doc = new DotEnvDocument();
        doc.add("along", 1L);
        String written = writeProperties(doc);
        assertThat(written).isEqualToIgnoringNewLines("ALONG=1");
    }


    @Test
    @DisplayName("boolean property")
    void booleanProperty() {
        var doc = new DotEnvDocument();
        doc.add("boolean", true);
        String written = writeProperties(doc);
        assertThat(written).isEqualToIgnoringNewLines("BOOLEAN=true");
    }

    private String writeProperties(DotEnvDocument document) {
        StringWriter stringWriter = new StringWriter();
        try (PrintWriter writer = new PrintWriter(stringWriter)) {
            document.write(writer);
        }
        return stringWriter.toString();
    }

    @Test
    @DisplayName("separate key with underscores")
    void separateKeyWithUnderscores() {
        var doc = new DotEnvDocument();
        doc.add("database port", 5432);
        String written = writeProperties(doc);
        assertThat(written).isEqualToIgnoringNewLines("DATABASE_PORT=5432");
    }

    @Test
    @DisplayName("ignore special characters")
    void ignoreSpecialCharacters() {
        var doc = new DotEnvDocument();
        doc.add("spring.kafka,bootstrap*servers", "localhost:9092");
        String written = writeProperties(doc);
        assertThat(written).isEqualToIgnoringNewLines("SPRING_KAFKA_BOOTSTRAP_SERVERS=localhost:9092");
    }
}