package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

public class z3 implements Set, RandomAccess {
    private final ArrayList a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final HashSet f3590b = new HashSet();

    /* renamed from: a */
    public boolean add(Comparable comparable) {
        if (contains(comparable)) {
            return false;
        }
        if (isEmpty() || comparable.compareTo(a()) > 0) {
            this.a.add(comparable);
        } else {
            this.a.add(b(comparable), comparable);
        }
        return this.f3590b.add(comparable);
    }

    public boolean addAll(Collection collection) {
        Iterator it2 = collection.iterator();
        while (true) {
            boolean z = false;
            while (true) {
                if (!it2.hasNext()) {
                    return z;
                }
                if (add((Comparable) it2.next()) || z) {
                    z = true;
                }
            }
        }
    }

    public Comparable b(int i) {
        Comparable comparable = (Comparable) this.a.remove(i);
        this.f3590b.remove(comparable);
        return comparable;
    }

    public int c(Comparable comparable) {
        int binarySearch = Collections.binarySearch(this.a, comparable);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        Comparable a2 = a(binarySearch);
        while (binarySearch < size() && a2 == a(binarySearch)) {
            binarySearch++;
        }
        return binarySearch;
    }

    public void clear() {
        this.a.clear();
        this.f3590b.clear();
    }

    public boolean contains(Object obj) {
        return this.f3590b.contains(obj);
    }

    public boolean containsAll(Collection collection) {
        return this.f3590b.containsAll(collection);
    }

    public int d(Comparable comparable) {
        if (comparable == null || !contains(comparable)) {
            return -1;
        }
        return b(comparable);
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public Iterator iterator() {
        return this.a.iterator();
    }

    public boolean remove(Object obj) {
        int d = d((Comparable) obj);
        if (d == -1) {
            return false;
        }
        this.a.remove(d);
        return this.f3590b.remove(obj);
    }

    public boolean removeAll(Collection collection) {
        Iterator it2 = collection.iterator();
        while (true) {
            boolean z = false;
            while (true) {
                if (!it2.hasNext()) {
                    return z;
                }
                if (remove(it2.next()) || z) {
                    z = true;
                }
            }
        }
    }

    public boolean retainAll(Collection collection) {
        boolean z = false;
        for (int size = size() - 1; size >= 0; size--) {
            Comparable comparable = (Comparable) this.a.get(size);
            if (!collection.contains(comparable)) {
                this.a.remove(size);
                this.f3590b.remove(comparable);
                z = true;
            }
        }
        return z;
    }

    public int size() {
        return this.a.size();
    }

    public Object[] toArray() {
        return this.a.toArray();
    }

    public Object[] toArray(Object[] objArr) {
        return this.a.toArray(objArr);
    }

    public int b(Comparable comparable) {
        int binarySearch = Collections.binarySearch(this.a, comparable);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        Comparable a2 = a(binarySearch);
        while (binarySearch >= 0 && a2 == a(binarySearch)) {
            binarySearch--;
        }
        return binarySearch + 1;
    }

    public Comparable a(int i) {
        return (Comparable) this.a.get(i);
    }

    public void a(int i, Comparable comparable) {
        this.f3590b.remove((Comparable) this.a.get(i));
        this.a.set(i, comparable);
        this.f3590b.add(comparable);
    }

    public Comparable a() {
        return (Comparable) this.a.get(size() - 1);
    }
}
