package xyz.catuns.initializr.generator.spring.document;

import org.jspecify.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;

public class Container<Key, Value> implements Resolver<Key, Value> {

	protected final Map<Key, Value> items = new LinkedHashMap<>();

	@Override
	public @Nullable Value resolve(Key key) {
		return this.items.get(key);
	}

	public boolean isEmpty() {
		return this.items.isEmpty();
	}

	public int size() {
		return this.items.size();
	}

}
