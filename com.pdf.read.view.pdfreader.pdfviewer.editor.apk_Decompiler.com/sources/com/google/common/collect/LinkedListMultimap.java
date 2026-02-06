package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5223cWbN6pumKk;
import oOOO0O0O.o0Ooo.C5226o00000Oo;
import oOOO0O0O.o0Ooo.C5227o00000o0;
import oOOO0O0O.o0Ooo.C5234o0000Ooo;
import oOOO0O0O.o0Ooo.C5239o0000oO;
import oOOO0O0O.o0Ooo.C5292o0OoO0o;
import oOOO0O0O.o0Ooo.o0000;
import oOOO0O0O.o0Ooo.o0000O0;
import oOOO0O0O.o0Ooo.o0000O00;
import oOOO0O0O.o0Ooo.o000O;
import oOOO0O0O.o0Ooo.o000OO0O;
import oOOO0O0O.o0Ooo.o000OOO;

public class LinkedListMultimap<K, V> extends C5223cWbN6pumKk implements o0000O0, Serializable {
    private static final long serialVersionUID = 0;
    /* access modifiers changed from: private */
    public transient o0000O00 head;
    /* access modifiers changed from: private */
    public transient Map<K, o0000> keyToKeyList;
    /* access modifiers changed from: private */
    public transient int modCount;
    /* access modifiers changed from: private */
    public transient int size;
    /* access modifiers changed from: private */
    public transient o0000O00 tail;

    public LinkedListMultimap() {
        this(12);
    }

    /* access modifiers changed from: private */
    public o0000O00 addNode(K k, V v, o0000O00 o0000o00) {
        o0000O00 o0000o002 = new o0000O00(k, v);
        if (this.head == null) {
            this.tail = o0000o002;
            this.head = o0000o002;
            this.keyToKeyList.put(k, new o0000(o0000o002));
            this.modCount++;
        } else if (o0000o00 == null) {
            o0000O00 o0000o003 = this.tail;
            Objects.requireNonNull(o0000o003);
            o0000o003.o0000OOO = o0000o002;
            o0000o002.o0000OOo = this.tail;
            this.tail = o0000o002;
            o0000 o0000 = this.keyToKeyList.get(k);
            if (o0000 == null) {
                this.keyToKeyList.put(k, new o0000(o0000o002));
                this.modCount++;
            } else {
                o0000.eyd3OXAZgV++;
                o0000O00 o0000o004 = o0000.Wja3o2vx62;
                o0000o004.o0000Oo0 = o0000o002;
                o0000o002.o0000Oo = o0000o004;
                o0000.Wja3o2vx62 = o0000o002;
            }
        } else {
            o0000 o00002 = this.keyToKeyList.get(k);
            Objects.requireNonNull(o00002);
            o00002.eyd3OXAZgV++;
            o0000o002.o0000OOo = o0000o00.o0000OOo;
            o0000o002.o0000Oo = o0000o00.o0000Oo;
            o0000o002.o0000OOO = o0000o00;
            o0000o002.o0000Oo0 = o0000o00;
            o0000O00 o0000o005 = o0000o00.o0000Oo;
            if (o0000o005 == null) {
                o00002.HISPj7KHQ7 = o0000o002;
            } else {
                o0000o005.o0000Oo0 = o0000o002;
            }
            o0000O00 o0000o006 = o0000o00.o0000OOo;
            if (o0000o006 == null) {
                this.head = o0000o002;
            } else {
                o0000o006.o0000OOO = o0000o002;
            }
            o0000o00.o0000OOo = o0000o002;
            o0000o00.o0000Oo = o0000o002;
        }
        this.size++;
        return o0000o002;
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    private List<V> getCopy(K k) {
        return Collections.unmodifiableList(C4924OoooOoO.OooOO0o(new C5239o0000oO(this, (Object) k)));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int readInt = objectInputStream.readInt();
        for (int i = 0; i < readInt; i++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* access modifiers changed from: private */
    public void removeAllNodes(K k) {
        C6887OooO0oo.OooOo00(new C5239o0000oO(this, (Object) k));
    }

    /* access modifiers changed from: private */
    public void removeNode(o0000O00 o0000o00) {
        o0000O00 o0000o002 = o0000o00.o0000OOo;
        if (o0000o002 != null) {
            o0000o002.o0000OOO = o0000o00.o0000OOO;
        } else {
            this.head = o0000o00.o0000OOO;
        }
        o0000O00 o0000o003 = o0000o00.o0000OOO;
        if (o0000o003 != null) {
            o0000o003.o0000OOo = o0000o002;
        } else {
            this.tail = o0000o002;
        }
        o0000O00 o0000o004 = o0000o00.o0000Oo;
        Object obj = o0000o00.o0000OO0;
        if (o0000o004 == null && o0000o00.o0000Oo0 == null) {
            o0000 remove = this.keyToKeyList.remove(obj);
            Objects.requireNonNull(remove);
            remove.eyd3OXAZgV = 0;
            this.modCount++;
        } else {
            o0000 o0000 = this.keyToKeyList.get(obj);
            Objects.requireNonNull(o0000);
            o0000.eyd3OXAZgV--;
            o0000O00 o0000o005 = o0000o00.o0000Oo;
            if (o0000o005 == null) {
                o0000O00 o0000o006 = o0000o00.o0000Oo0;
                Objects.requireNonNull(o0000o006);
                o0000.HISPj7KHQ7 = o0000o006;
            } else {
                o0000o005.o0000Oo0 = o0000o00.o0000Oo0;
            }
            o0000O00 o0000o007 = o0000o00.o0000Oo0;
            if (o0000o007 == null) {
                o0000O00 o0000o008 = o0000o00.o0000Oo;
                Objects.requireNonNull(o0000o008);
                o0000.Wja3o2vx62 = o0000o008;
            } else {
                o0000o007.o0000Oo = o0000o00.o0000Oo;
            }
        }
        this.size--;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    public boolean containsKey(Object obj) {
        return this.keyToKeyList.containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public Map<K, Collection<V>> createAsMap() {
        return new o000O(this);
    }

    public Set<K> createKeySet() {
        return new C5234o0000Ooo(this);
    }

    public o000OOO createKeys() {
        return new C5292o0OoO0o(this);
    }

    public Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    public /* bridge */ /* synthetic */ o000OOO keys() {
        return super.keys();
    }

    public boolean put(K k, V v) {
        addNode(k, v, (o0000O00) null);
        return true;
    }

    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    public int size() {
        return this.size;
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private LinkedListMultimap(int i) {
        this.keyToKeyList = CompactHashMap.createWithExpectedSize(i);
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i) {
        return new LinkedListMultimap<>(i);
    }

    public List<Map.Entry<K, V>> createEntries() {
        return new C5227o00000o0(this, 0);
    }

    public List<V> createValues() {
        return new C5227o00000o0(this, 1);
    }

    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    public List<V> get(K k) {
        return new C5226o00000Oo(this, k, 0);
    }

    public /* bridge */ /* synthetic */ boolean putAll(o000OO0O o000oo0o) {
        return super.putAll(o000oo0o);
    }

    public List<V> removeAll(Object obj) {
        List<V> copy = getCopy(obj);
        removeAllNodes(obj);
        return copy;
    }

    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        List<V> copy = getCopy(k);
        C5239o0000oO o0000oo = new C5239o0000oO(this, (Object) k);
        Iterator<? extends V> it2 = iterable.iterator();
        while (o0000oo.hasNext() && it2.hasNext()) {
            o0000oo.next();
            o0000oo.set(it2.next());
        }
        while (o0000oo.hasNext()) {
            o0000oo.next();
            o0000oo.remove();
        }
        while (it2.hasNext()) {
            o0000oo.add(it2.next());
        }
        return copy;
    }

    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(o000OO0O o000oo0o) {
        return new LinkedListMultimap<>(o000oo0o);
    }

    private LinkedListMultimap(o000OO0O o000oo0o) {
        this(o000oo0o.keySet().size());
        putAll(o000oo0o);
    }
}
