package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5251o000OOo;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class ImmutableEnumMap<K extends Enum<K>, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {
    private final transient EnumMap<K, V> delegate;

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

    public static <K extends Enum<K>, V> ImmutableMap<K, V> asImmutable(EnumMap<K, V> enumMap) {
        int size = enumMap.size();
        if (size == 0) {
            return ImmutableMap.of();
        }
        if (size != 1) {
            return new ImmutableEnumMap(enumMap);
        }
        Map.Entry entry = (Map.Entry) C9591OooOO0o.OooOo00(enumMap.entrySet());
        return ImmutableMap.of((Enum) entry.getKey(), entry.getValue());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EnumSerializedForm");
    }

    public boolean containsKey(Object obj) {
        return this.delegate.containsKey(obj);
    }

    public oOO00O entryIterator() {
        return new C5251o000OOo((Iterator) this.delegate.entrySet().iterator(), 1);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ImmutableEnumMap) {
            obj = ((ImmutableEnumMap) obj).delegate;
        }
        return this.delegate.equals(obj);
    }

    public V get(Object obj) {
        return this.delegate.get(obj);
    }

    public boolean isPartialView() {
        return false;
    }

    public oOO00O keyIterator() {
        return C6887OooO0oo.OoooOoO(this.delegate.keySet().iterator());
    }

    public int size() {
        return this.delegate.size();
    }

    public Object writeReplace() {
        return new EnumSerializedForm(this.delegate);
    }

    private ImmutableEnumMap(EnumMap<K, V> enumMap) {
        this.delegate = enumMap;
        C5505OooOOO0.Oooo0o(!enumMap.isEmpty());
    }
}
