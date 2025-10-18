package xyz.catuns.initializr.generator.spring.document;

import java.util.LinkedList;
import java.util.List;
import java.util.function.Consumer;

public class DocumentContainer<T extends Document> extends Container<String, T> {

	public void add(T document) {
		this.items.putIfAbsent(document.getName(), document);
	}

	public List<T> getDocuments() {
		return new LinkedList<>(this.items.values());
	}

	public void doWithAll(Consumer<T> consumer) {
		this.getDocuments().forEach(document -> doWith(document.getName(), consumer));
	}

}
