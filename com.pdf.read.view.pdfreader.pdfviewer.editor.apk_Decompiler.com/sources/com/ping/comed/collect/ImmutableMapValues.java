package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o0000OOO;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

final class ImmutableMapValues<K, V> extends ImmutableCollection<V> {
    private final ImmutableMap<K, V> map;

    public static class SerializedForm<V> implements Serializable {
        private static final long serialVersionUID = 0;
        final ImmutableMap<?, V> map;

        public SerializedForm(ImmutableMap<?, V> immutableMap) {
            this.map = immutableMap;
        }

        public Object readResolve() {
            return this.map.values();
        }
    }

    public ImmutableMapValues(ImmutableMap<K, V> immutableMap) {
        this.map = immutableMap;
    }

    public boolean contains(Object obj) {
        return obj != null && o0OOO0o.eyd3OXAZgV(obj, iterator());
    }

    public ImmutableList<V> createAsList() {
        final ImmutableList<Map.Entry<K, V>> asList = this.map.entrySet().asList();
        return new ImmutableAsList<V>() {
            public ImmutableCollection<V> delegateCollection() {
                return ImmutableMapValues.this;
            }

            public V get(int i) {
                return ((Map.Entry) asList.get(i)).getValue();
            }
        };
    }

    public boolean isPartialView() {
        return true;
    }

    public int size() {
        return this.map.size();
    }

    public Object writeReplace() {
        return new SerializedForm(this.map);
    }

    public C9852o000OooO iterator() {
        C9852o000OooO it2 = this.map.entrySet().iterator();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return new o0000OOO(it2);
    }
}
