package xyz.catuns.initializr.generator.spring.dotenv;

import io.spring.initializr.generator.io.text.Section;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Objects;

public class EnvVariable implements Section {

	private final String key;

	private final String value;

	public EnvVariable(String key, String value) {
		this.key = resolveKey(key);
		this.value = value;
	}

	public EnvVariable(Map.Entry<String, String> entry) {
		this(entry.getKey(), entry.getValue());
	}

	public EnvVariable(String key) {
		this(key, "");
	}

	public String getEntry() {
		return String.format("%s=\"%s\"", key, value);
	}

	public static String resolveKey(String key) {
		return key.trim().replaceAll("\\W+", "_").toUpperCase();
	}

	/**
	 * Write the content of the section to the specified {@link PrintWriter writer}.
	 * @param writer the writer to use
	 * @throws IOException if writing the section failed
	 */
	@Override
	public void write(PrintWriter writer) throws IOException {
		writer.println(getEntry());
	}

	public String getValue() {
		return value;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		EnvVariable that = (EnvVariable) o;
		return Objects.equals(key, that.key) && Objects.equals(value, that.value);
	}

	@Override
	public int hashCode() {
		return Objects.hash(key, value);
	}

}
