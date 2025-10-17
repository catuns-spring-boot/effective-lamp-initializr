package xyz.catuns.initializr.generator.spring.dotenv;


import xyz.catuns.initializr.generator.spring.document.Document;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;


public class DotEnvDocument implements Document {

	private static final String BASE_NAME = ".env";

	private final String name;

    private final boolean gitIgnore;

	private final HashMap<String, String> variables = new HashMap<>();

    public DotEnvDocument() {
        this("");
    }

    public DotEnvDocument(String name) {
        this(name, true);
    }

    public DotEnvDocument(String documentName, boolean gitIgnore) {
        this.name = documentName;
        this.gitIgnore = gitIgnore;
    }

    public DotEnvDocument setVariable(String key) {
		return setVariable(key, "");
	}

	public DotEnvDocument setVariable(String key, String value) {
		this.variables.put(key, value);
		return this;
	}


	public void write(PrintWriter writer) throws IOException {
		variables.entrySet().stream()
				.map(EnvVariable::new)
				.forEach(v -> {
                    try {
                        v.write(writer);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
	}

	public boolean isEmpty() {
		return this.variables.isEmpty();
	}

    public boolean isGitIgnore() {
        return gitIgnore;
    }

    @Override
	public String getDocumentName() {
		return name;
	}

	public String getFileName() {
		return BASE_NAME + (!name.isEmpty() ? "." : "") + name;
	}

	public void addAll(Map<String, String> envVariables) {
		this.variables.putAll(envVariables);
	}
}
