package xyz.catuns.initializr.generator.spring.document;

import java.util.*;

public class DocumentContainer<T extends Document> {

    protected final Map<String, T> documents = new LinkedHashMap<>();

    public void add(T document) {
        documents.putIfAbsent(document.getDocumentName(), document);
    }

    public boolean isEmpty() {
        return documents.isEmpty();
    }

    public boolean has(String documentName) {
        return documents.containsKey(documentName);
    }

    public T get(String documentName) {
        return documents.get(documentName);
    }

    public List<T> getDocuments() {
        return new LinkedList<>(documents.values());
    }

}
