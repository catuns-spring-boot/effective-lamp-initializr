package io.spring.initializr.generator.spring.properties;

import xyz.catuns.initializr.generator.spring.document.Container;
import xyz.catuns.initializr.generator.spring.properties.ProfileType;

import static xyz.catuns.initializr.generator.spring.properties.ProfileType.DEFAULT;

/**
 * Gives access to the {@link ApplicationPropertiesFile file} of each {@link ProfileType}
 * of an {@link ApplicationProperties}. Files are written by the application properties
 * contributors, in the project's configuration file format.
 *
 * @author Devin Catuns
 */
public class ApplicationPropertiesContainer extends Container<ProfileType, ApplicationPropertiesFile> {

	private final ApplicationProperties properties;

	/**
	 * Create a container backed by the given application properties.
	 * @param properties the application properties that hold the profile files
	 */
	public ApplicationPropertiesContainer(ApplicationProperties properties) {
		this.properties = properties;
		this.items.put(DEFAULT, file(properties, DEFAULT));
	}

	/**
	 * Create a container backed by new application properties.
	 */
	public ApplicationPropertiesContainer() {
		this(new ApplicationProperties());
	}

	/**
	 * Return the file of the given profile, creating it if necessary.
	 * @param profile the profile
	 * @return the file of the profile
	 */
	@Override
	public ApplicationPropertiesFile resolve(ProfileType profile) {
		return this.items.computeIfAbsent(profile, (key) -> file(this.properties, key));
	}

	/**
	 * Return the application properties that hold the profile files.
	 * @return the application properties
	 */
	public ApplicationProperties getProperties() {
		return this.properties;
	}

	private static ApplicationPropertiesFile file(ApplicationProperties properties, ProfileType profile) {
		return (profile == DEFAULT) ? properties.file(profile.getSourceSet())
				: properties.file(profile.getSourceSet(), profile.getProfileName());
	}

}
