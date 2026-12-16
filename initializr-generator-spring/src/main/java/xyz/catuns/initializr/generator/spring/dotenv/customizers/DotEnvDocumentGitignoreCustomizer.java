package xyz.catuns.initializr.generator.spring.dotenv.customizers;

import io.spring.initializr.generator.spring.scm.git.GitIgnore.GitIgnoreSection;

import io.spring.initializr.generator.spring.scm.git.GitIgnore;
import io.spring.initializr.generator.spring.scm.git.GitIgnoreCustomizer;
import xyz.catuns.initializr.generator.spring.dotenv.DotEnvDocument;
import xyz.catuns.initializr.generator.spring.dotenv.DotEnvDocumentContainer;

public class DotEnvDocumentGitignoreCustomizer implements GitIgnoreCustomizer {

	private static final String SECTION_NAME = "Environment Variables";

	private final DotEnvDocumentContainer container;

	public DotEnvDocumentGitignoreCustomizer(DotEnvDocumentContainer container) {
		this.container = container;
	}

	/**
	 * @param gitIgnore GitIgnore
	 */
	@Override
	public void customize(GitIgnore gitIgnore) {
		GitIgnoreSection section = gitIgnore.addSectionIfAbsent(SECTION_NAME);
		container.getDocuments()
			.stream()
			.filter(DotEnvDocument::isGitIgnore)
			.forEach(document -> section.add(document.getName()));
	}

}
