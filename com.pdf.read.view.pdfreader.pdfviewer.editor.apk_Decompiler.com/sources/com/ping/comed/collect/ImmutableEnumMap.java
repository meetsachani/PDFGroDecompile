package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o00oO0O;

final class ImmutableEnumMap<K extends Enum<K>, V> extends ImmutableMap<K, V> {
    /* access modifiers changed from: private */
    public final transient EnumMap<K, V> delegate;

    public static class EnumSerializedForm<K extends Enum<K>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final EnumMap<K, V> delegate;

        public EnumSerializedForm(EnumMap<K, V> enumMap) {
            this.delegate = enumMap;
        }

        public Object readResolve() {
            return new ImmutableEnumMap(this.delegate);
        }
    }

    private ImmutableEnumMap(EnumMap<K, V> enumMap) {
        this.delegate = enumMap;
        C6887OooO0oo.OooO(!enumMap.isEmpty());
    }

    public static <K extends Enum<K>, V> ImmutableMap<K, V> asImmutable(EnumMap<K, V> enumMap) {
        int size = enumMap.size();
        if (size == 0) {
            return ImmutableMap.of();
        }
        if (size != 1) {
            return new ImmutableEnumMap(enumMap);
        }
        Map.Entry entry = (Map.Entry) C9850o000Ooo.OooO0o(enumMap.entrySet());
        return ImmutableMap.of(entry.getKey(), entry.getValue());
    }

    public boolean containsKey(Object obj) {
        return this.delegate.containsKey(obj);
    }

    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new ImmutableMapEntrySet<K, V>() {
            public ImmutableMap<K, V> map() {
                return ImmutableEnumMap.this;
            }

            public C9852o000OooO iterator() {
                return new C6977OooOoOO(this);
            }
        };
    }

    public ImmutableSet<K> createKeySet() {
        return new ImmutableSet<K>() {
            public boolean contains(Object obj) {
                return ImmutableEnumMap.this.delegate.containsKey(obj);
            }

            public boolean isPartialView() {
                return true;
            }

            public int size() {
                return ImmutableEnumMap.this.size();
            }

            public C9852o000OooO iterator() {
                Iterator it2 = ImmutableEnumMap.this.delegate.keySet().iterator();
                it2.getClass();
                return it2 instanceof C9852o000OooO ? (C9852o000OooO) it2 : new o00oO0O(it2, 0);
            }
        };
    }

    public V get(Object obj) {
        return this.delegate.get(obj);
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return this.delegate.size();
    }

    public Object writeReplace() {
        return new EnumSerializedForm(this.delegate);
    }
}
