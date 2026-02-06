package com.bytedance.sdk.component.eV;

public interface Is<K, V> {
    V Is(K k);

    boolean Is(K k, V v);

    boolean vDE(K k);
}
