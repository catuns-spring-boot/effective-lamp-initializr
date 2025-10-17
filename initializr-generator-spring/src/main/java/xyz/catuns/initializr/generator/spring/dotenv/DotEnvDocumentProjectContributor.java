package xyz.catuns.initializr.generator.spring.dotenv;

import io.spring.initializr.generator.project.contributor.ProjectContributor;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class DotEnvDocumentProjectContributor implements ProjectContributor {



	private final DotEnvDocumentContainer container;

	public DotEnvDocumentProjectContributor(DotEnvDocumentContainer container) {
		this.container = container;
	}

	/**
	 * Contribute additional resources to the project in the specified root directory.
	 * @param projectRoot the root directory of the project
	 * @throws IOException if contributing a resource failed
	 */
	@Override
	public void contribute(Path projectRoot) throws IOException {
		if (this.container.isEmpty()) {
			return;
		}

		for (DotEnvDocument document: container.getDocuments()) {
			final String fileName = document.getFileName();
			Path file = Files.createFile(projectRoot.resolve(fileName));
			try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(file))) {
				document.write(writer);
			}
		}
	}

}
