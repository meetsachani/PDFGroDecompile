package com.ping.comed.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import oOOO0O0O.o0Ooo.C5226o00000Oo;
import oOOO0O0O.o0Ooo.C5239o0000oO;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.C9833o0000oOo;
import oOOO0O0O.oOo00Oo0.C9842o000OOo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o000;
import oOOO0O0O.oOo00Oo0.o000000;
import oOOO0O0O.oOo00Oo0.o000000O;
import oOOO0O0O.oOo00Oo0.o0O0O00;
import oOOO0O0O.oOo00Oo0.o0OO00O;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public class LinkedListMultimap<K, V> extends C6967OooOO0o implements o000000O, Serializable {
    private static final long serialVersionUID = 0;
    /* access modifiers changed from: private */
    public transient o000000 head;
    /* access modifiers changed from: private */
    public transient Map<K, C9842o000OOo> keyToKeyList;
    /* access modifiers changed from: private */
    public transient int modCount;
    /* access modifiers changed from: private */
    public transient int size;
    /* access modifiers changed from: private */
    public transient o000000 tail;

    public LinkedListMultimap() {
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        this.keyToKeyList = new HashMap();
    }

    /* access modifiers changed from: private */
    public o000000 addNode(K k, V v, o000000 o000000) {
        C9842o000OOo o000ooo;
        Map<K, C9842o000OOo> map;
        o000000 o0000002 = new o000000(k, v);
        if (this.head == null) {
            this.tail = o0000002;
            this.head = o0000002;
            map = this.keyToKeyList;
            o000ooo = new C9842o000OOo(o0000002);
        } else {
            if (o000000 == null) {
                o000000 o0000003 = this.tail;
                o0000003.o0000OO = o0000002;
                o0000002.o0000OOo = o0000003;
                this.tail = o0000002;
                C9842o000OOo o000ooo2 = this.keyToKeyList.get(k);
                if (o000ooo2 == null) {
                    map = this.keyToKeyList;
                    o000ooo = new C9842o000OOo(o0000002);
                } else {
                    o000ooo2.HISPj7KHQ7++;
                    o000000 o0000004 = o000ooo2.eyd3OXAZgV;
                    o0000004.o0000OOO = o0000002;
                    o0000002.o0000Oo0 = o0000004;
                    o000ooo2.eyd3OXAZgV = o0000002;
                }
            } else {
                this.keyToKeyList.get(k).HISPj7KHQ7++;
                o0000002.o0000OOo = o000000.o0000OOo;
                o0000002.o0000Oo0 = o000000.o0000Oo0;
                o0000002.o0000OO = o000000;
                o0000002.o0000OOO = o000000;
                o000000 o0000005 = o000000.o0000Oo0;
                if (o0000005 == null) {
                    this.keyToKeyList.get(k).Wja3o2vx62 = o0000002;
                } else {
                    o0000005.o0000OOO = o0000002;
                }
                o000000 o0000006 = o000000.o0000OOo;
                if (o0000006 == null) {
                    this.head = o0000002;
                } else {
                    o0000006.o0000OO = o0000002;
                }
                o000000.o0000OOo = o0000002;
                o000000.o0000Oo0 = o0000002;
            }
            this.size++;
            return o0000002;
        }
        map.put(k, o000ooo);
        this.modCount++;
        this.size++;
        return o0000002;
    }

    /* access modifiers changed from: private */
    public static void checkElement(Object obj) {
        if (obj == null) {
            throw new NoSuchElementException();
        }
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    private List<V> getCopy(Object obj) {
        return Collections.unmodifiableList(C9850o000Ooo.OooOO0(new C5239o0000oO(this, obj)));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        this.keyToKeyList = new LinkedHashMap();
        int readInt = objectInputStream.readInt();
        for (int i = 0; i < readInt; i++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* access modifiers changed from: private */
    public void removeAllNodes(Object obj) {
        o0OOO0o.Wja3o2vx62(new C5239o0000oO(this, obj));
    }

    /* access modifiers changed from: private */
    public void removeNode(o000000 o000000) {
        o000000 o0000002 = o000000.o0000OOo;
        o000000 o0000003 = o000000.o0000OO;
        if (o0000002 != null) {
            o0000002.o0000OO = o0000003;
        } else {
            this.head = o0000003;
        }
        o000000 o0000004 = o000000.o0000OO;
        if (o0000004 != null) {
            o0000004.o0000OOo = o0000002;
        } else {
            this.tail = o0000002;
        }
        o000000 o0000005 = o000000.o0000Oo0;
        Object obj = o000000.o0000OO0;
        if (o0000005 == null && o000000.o0000OOO == null) {
            this.keyToKeyList.remove(obj).HISPj7KHQ7 = 0;
            this.modCount++;
        } else {
            C9842o000OOo o000ooo = this.keyToKeyList.get(obj);
            o000ooo.HISPj7KHQ7--;
            o000000 o0000006 = o000000.o0000Oo0;
            o000000 o0000007 = o000000.o0000OOO;
            if (o0000006 == null) {
                o000ooo.Wja3o2vx62 = o0000007;
            } else {
                o0000006.o0000OOO = o0000007;
            }
            o000000 o0000008 = o000000.o0000OOO;
            if (o0000008 == null) {
                o000ooo.eyd3OXAZgV = o0000006;
            } else {
                o0000008.o0000Oo0 = o0000006;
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
        return new C9833o0000oOo(this);
    }

    public Set<K> createKeySet() {
        return new o0OO00O(this);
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

    public /* bridge */ /* synthetic */ o000 keys() {
        return super.keys();
    }

    public boolean put(K k, V v) {
        addNode(k, v, (o000000) null);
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

    public static <K, V> LinkedListMultimap<K, V> create(int i) {
        return new LinkedListMultimap<>(i);
    }

    public List<Map.Entry<K, V>> createEntries() {
        return new o0O0O00(this, 1);
    }

    public List<V> createValues() {
        return new o0O0O00(this, 0);
    }

    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    public List<V> get(K k) {
        return new C5226o00000Oo(this, k, 1);
    }

    public /* bridge */ /* synthetic */ boolean putAll(C9832o0000oOO o0000ooo) {
        return super.putAll(o0000ooo);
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

    private LinkedListMultimap(int i) {
        this.keyToKeyList = new HashMap(i);
    }

    public static <K, V> LinkedListMultimap<K, V> create(C9832o0000oOO o0000ooo) {
        return new LinkedListMultimap<>(o0000ooo);
    }

    private LinkedListMultimap(C9832o0000oOO o0000ooo) {
        this(o0000ooo.keySet().size());
        putAll(o0000ooo);
    }
}
