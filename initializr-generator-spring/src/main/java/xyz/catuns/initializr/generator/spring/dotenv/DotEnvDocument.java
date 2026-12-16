package xyz.catuns.initializr.generator.spring.dotenv;

import com.github.slugify.Slugify;
import xyz.catuns.initializr.generator.spring.document.Document;

import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class DotEnvDocument implements Document {

	public static final String DEFAULT_ENV_NAME = "";

	private static final String BASE_FILE_NAME = ".env";

	private static final Slugify SLUG = new Slugify().withUnderscoreSeparator(true);

	private final String name;

	private boolean gitIgnore;

	private final HashMap<String, String> variables = new HashMap<>();

	public DotEnvDocument() {
		this(DEFAULT_ENV_NAME);
	}

	public DotEnvDocument(String name) {
		this(name, true);
	}

	public DotEnvDocument(String name, boolean gitIgnore) {
		this.name = name;
		this.gitIgnore = gitIgnore;
	}

	public DotEnvDocument(DotEnvDocumentProperties.DotEnvProperty dotEnvProperty) {
		String name = dotEnvProperty.getName();
		this.name = (name != null) ? name : DEFAULT_ENV_NAME;
		this.gitIgnore = dotEnvProperty.isGitignore();
	}

	public DotEnvDocument add(String key, String value) {
		this.variables.put(SLUG.slugify(key).toUpperCase(), value);
		return this;
	}

	public DotEnvDocument add(String key) {
		return this.add(key, "");
	}

	public DotEnvDocument add(String key, long value) {
		return this.add(key, Long.toString(value));
	}

	public DotEnvDocument add(String key, int value) {
		return this.add(key, Integer.toString(value));
	}

	public DotEnvDocument add(String key, double value) {
		return this.add(key, Double.toString(value));
	}

	public DotEnvDocument add(String key, boolean value) {
		return this.add(key, Boolean.toString(value));
	}

	void write(PrintWriter writer) {
		for (Map.Entry<String, String> entry : this.variables.entrySet()) {
			writer.printf("%s=%s%n", entry.getKey(), entry.getValue());
		}
	}

	public boolean isEmpty() {
		return this.variables.isEmpty();
	}

	public boolean isGitIgnore() {
		return gitIgnore;
	}

	public void setGitIgnore(boolean gitIgnore) {
		this.gitIgnore = gitIgnore;
	}

	@Override
	public String getName() {
		return name;
	}

	public String getFileName() {
		return BASE_FILE_NAME + (!name.isEmpty() ? "." : "") + name;
	}

}
