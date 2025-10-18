package xyz.catuns.initializr.generator.spring.document;

import java.util.*;

public class DocumentContainer<T extends Document> extends Container<String, T> {

	public void add(T document) {
		this.putIfAbsent(document.getName(), document);
	}

	public List<T> getDocuments() {
		return new LinkedList<>(this.values());
	}

}
