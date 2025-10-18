package xyz.catuns.initializr.generator.spring.document;

import java.util.LinkedHashMap;

public class Container<Key, Value> extends LinkedHashMap<Key, Value> implements Resolver<Key, Value> {

	@Override
	public Value resolve(Key key) {
		return this.get(key);
	}

}
