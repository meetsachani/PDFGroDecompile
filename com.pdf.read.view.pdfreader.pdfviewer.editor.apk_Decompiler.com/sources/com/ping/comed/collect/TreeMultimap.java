package com.ping.comed.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o000;

public class TreeMultimap<K, V> extends AbstractSortedKeySortedSetMultimap<K, V> {
    private static final long serialVersionUID = 0;
    private transient Comparator<? super K> keyComparator;
    private transient Comparator<? super V> valueComparator;

    public TreeMultimap(Comparator<? super K> comparator, Comparator<? super V> comparator2) {
        super(new TreeMap(comparator));
        this.keyComparator = comparator;
        this.valueComparator = comparator2;
    }

    public static <K extends Comparable, V extends Comparable> TreeMultimap<K, V> create() {
        return new TreeMultimap<>(C7003OooooO0.natural(), C7003OooooO0.natural());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Comparator<? super K> comparator = (Comparator) objectInputStream.readObject();
        comparator.getClass();
        this.keyComparator = comparator;
        Comparator<? super V> comparator2 = (Comparator) objectInputStream.readObject();
        comparator2.getClass();
        this.valueComparator = comparator2;
        setMap(new TreeMap(this.keyComparator));
        C9850o000Ooo.OooOO0o(this, objectInputStream, objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(keyComparator());
        objectOutputStream.writeObject(valueComparator());
        C9850o000Ooo.OooOOo(this, objectOutputStream);
    }

    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    public /* bridge */ /* synthetic */ Set entries() {
        return super.entries();
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public Comparator<? super K> keyComparator() {
        return this.keyComparator;
    }

    public /* bridge */ /* synthetic */ o000 keys() {
        return super.keys();
    }

    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    public /* bridge */ /* synthetic */ SortedSet removeAll(Object obj) {
        return super.removeAll(obj);
    }

    public /* bridge */ /* synthetic */ SortedSet replaceValues(Object obj, Iterable iterable) {
        return super.replaceValues(obj, iterable);
    }

    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public Collection<V> unmodifiableCollectionSubclass(Collection<V> collection) {
        return Collections.unmodifiableSortedSet((SortedSet) collection);
    }

    public Comparator<? super V> valueComparator() {
        return this.valueComparator;
    }

    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public Collection<V> wrapCollection(K k, Collection<V> collection) {
        return new OooO(this, k, (SortedSet) collection, (C6964OooO0o0) null);
    }

    private TreeMultimap(Comparator<? super K> comparator, Comparator<? super V> comparator2, C9832o0000oOO o0000ooo) {
        this(comparator, comparator2);
        putAll(o0000ooo);
    }

    public static <K, V> TreeMultimap<K, V> create(Comparator<? super K> comparator, Comparator<? super V> comparator2) {
        comparator.getClass();
        comparator2.getClass();
        return new TreeMultimap<>(comparator, comparator2);
    }

    public SortedMap<K, Collection<V>> asMap() {
        return super.asMap();
    }

    public SortedMap<K, Collection<V>> backingMap() {
        return super.backingMap();
    }

    public SortedMap<K, Collection<V>> createAsMap() {
        return new OooO0OO(this, backingMap());
    }

    public Collection<V> createCollection(K k) {
        if (k == null) {
            keyComparator().compare(k, k);
        }
        return super.createCollection(k);
    }

    public SortedSet<K> createKeySet() {
        return new C6963OooO0Oo(this, backingMap());
    }

    public SortedSet<K> keySet() {
        return super.keySet();
    }

    public /* bridge */ /* synthetic */ boolean putAll(C9832o0000oOO o0000ooo) {
        return super.putAll(o0000ooo);
    }

    public SortedSet<V> get(K k) {
        return super.get((Object) k);
    }

    public static <K extends Comparable, V extends Comparable> TreeMultimap<K, V> create(C9832o0000oOO o0000ooo) {
        return new TreeMultimap<>(C7003OooooO0.natural(), C7003OooooO0.natural(), o0000ooo);
    }

    public SortedSet<V> createCollection() {
        return new TreeSet(this.valueComparator);
    }
}
