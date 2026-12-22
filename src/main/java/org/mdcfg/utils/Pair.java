/**
 *   Copyright (C) 2026 LvivCoffeeCoders team.
 */
package org.mdcfg.utils;

import lombok.Value;

/** Immutable key/value pair, both parts could be null. */
@Value(staticConstructor = "of")
public class Pair<K, V> {
    K key;
    V value;
}
