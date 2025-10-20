package xyz.catuns.initializr.generator.spring.dotenv.customizers;

import xyz.catuns.initializr.generator.spring.dotenv.DotEnvDocument;
import xyz.catuns.initializr.generator.spring.dotenv.DotEnvDocumentContainer;

/**
 * Callback for customizing a project's {@link DotEnvDocument}. Invoked with an
 *
 * @author Devin Catuns
 */
@FunctionalInterface
public interface DotEnvDocumentCustomizer {

	void customize(DotEnvDocumentContainer container);

}
