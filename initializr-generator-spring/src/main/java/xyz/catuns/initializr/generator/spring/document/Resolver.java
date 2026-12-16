/*
 * Copyright 2012 - present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *     https://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package xyz.catuns.initializr.generator.spring.document;

import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

/**
 * Resolve items against their key
 *
 * @author Devin Catuns
 */
public interface Resolver<K, V> {

	/**
	 * Resolve the {@link V} with the specified {@code name}.
	 * @param key the key of the document
	 * @return the document with that key or {@code null}
	 */
	@Nullable V resolve(K key);

	/**
	 * Do something with a {@link V} with the specified {@code key}. If no such item
	 * exists, do nothing.
	 * @param key the key of the item
	 * @param itemConsumer a consumer of the item
	 */
	default void doWith(K key, Consumer<V> itemConsumer) {
		V item = resolve(key);
		if (item != null) {
			itemConsumer.accept(item);
		}
	}

}
