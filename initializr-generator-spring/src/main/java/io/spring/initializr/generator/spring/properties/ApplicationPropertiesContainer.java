package io.spring.initializr.generator.spring.properties;

import io.spring.initializr.generator.configuration.format.ConfigurationFileFormat;
import io.spring.initializr.generator.configuration.format.properties.PropertiesFormat;
import io.spring.initializr.generator.configuration.format.yaml.YamlFormat;
import xyz.catuns.initializr.generator.spring.document.Container;
import xyz.catuns.initializr.generator.spring.properties.ProfileType;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static xyz.catuns.initializr.generator.spring.properties.ProfileType.DEFAULT;

/**
 * Extended ApplicationProperties that supports multiple Spring profiles.
 */
public class ApplicationPropertiesContainer extends Container<ProfileType, ApplicationProperties> {

	public static String DEFAULT_FILE_FORMAT = YamlFormat.ID;

	private final String fileFormat;

	/**
	 * @param defaultProperties {@link ProfileType#DEFAULT} application properties
	 * @param fileFormat {@link ConfigurationFileFormat#id()}
	 */
	public ApplicationPropertiesContainer(ApplicationProperties defaultProperties, String fileFormat) {
		this.put(DEFAULT, defaultProperties);
		this.fileFormat = fileFormat;
	}

	public ApplicationPropertiesContainer(ApplicationProperties defaultProperties) {
		this(defaultProperties, DEFAULT_FILE_FORMAT);
	}

	public ApplicationPropertiesContainer() {
		this(new ApplicationProperties());
	}

	@Override
	public ApplicationProperties resolve(ProfileType item) {
		return this.computeIfAbsent(item, k -> new ApplicationProperties());
	}

	/**
	 * Contribute all files (main + profiles) to the project.
	 */
	public void contributeAll(Path projectRoot) throws IOException {
		Files.createDirectories(projectRoot.resolve("src/main/resources"));
		Files.createDirectories(projectRoot.resolve("src/test/resources"));

		// Write profile-specific YAMLs
		for (Map.Entry<ProfileType, ApplicationProperties> entry : this.entrySet()) {
			ProfileType profile = entry.getKey();
			ApplicationProperties props = entry.getValue();

			if (props != null) {
				Path profilePath = resolveProfilePath(projectRoot, profile);
				try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(profilePath))) {
					switch (this.fileFormat) {
						case PropertiesFormat.ID -> props.writeProperties(writer);
						case YamlFormat.ID -> props.writeYaml(writer);
						default -> throw new IllegalStateException("No file format provided");
					}
				}
			}
		}
	}

    private Path resolveProfilePath(Path projectRoot, ProfileType profile) {
        return projectRoot.resolve(String.join(
                "/",
                "src",
                profile.getRootPackage(),
                "resources",
                profile.getFilename()
        ));
    }

}