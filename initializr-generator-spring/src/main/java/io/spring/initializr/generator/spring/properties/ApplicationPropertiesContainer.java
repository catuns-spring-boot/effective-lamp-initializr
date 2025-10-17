package io.spring.initializr.generator.spring.properties;

import xyz.catuns.initializr.generator.spring.properties.ProfileType;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Extended ApplicationProperties that supports multiple Spring profiles.
 */
public class ApplicationPropertiesContainer {

	private static final Log log = LogFactory.getLog(ApplicationPropertiesContainer.class);

	private final Map<String, ApplicationProperties> profileProperties = new LinkedHashMap<>();

	public ApplicationPropertiesContainer(ApplicationProperties defaultProperties) {
		log.info("Initializing property profiles");
		profileProperties.put(ProfileType.DEFAULT.getProfileName(), defaultProperties);
		initializeProfiles();
	}

	private void initializeProfiles() {
		// Create properties for each profile
		Arrays.stream(ProfileType.values()).forEach(profileType -> {
			profileProperties.putIfAbsent(profileType.getProfileName(), new ApplicationProperties());
		});
	}

	/**
	 * Get properties for a specific profile.
	 */
	public ApplicationProperties forProfile(String profile) {
		return profileProperties.computeIfAbsent(profile, k -> new ApplicationProperties());
	}

	/**
	 * Get properties for a specific profile.
	 */
	public ApplicationProperties forProfile(ProfileType profileType) {
		return forProfile(profileType.getProfileName());
	}

	/**
	 * Check if a profile exists.
	 */
	public boolean hasProfile(String profile) {
		return profileProperties.containsKey(profile);
	}

	/**
	 * Get all profile names.
	 */
	public Iterable<String> getProfiles() {
		return profileProperties.keySet();
	}

	/**
	 * Contribute all YAML files (main + profiles) to the project.
	 */
	public void contributeAll(Path resourcesDir) throws IOException {
		Files.createDirectories(resourcesDir);

		// Write profile-specific YAMLs
		for (Map.Entry<String, ApplicationProperties> entry : profileProperties.entrySet()) {
			String profile = entry.getKey();
			ApplicationProperties props = entry.getValue();

			if (props != null) {
				String fileName;
				try {
					fileName = ProfileType.fromName(profile).getFilename();
				}
				catch (IllegalArgumentException ex) {
					fileName = "application-" + profile + ".yml";
				}
				Path profileYaml = resourcesDir.resolve(fileName);
				try (PrintWriter writer = new PrintWriter(Files.newOutputStream(profileYaml, StandardOpenOption.APPEND), false,
                        StandardCharsets.UTF_8)) {
					props.writeYaml(writer);
				}
			}
		}
	}

}