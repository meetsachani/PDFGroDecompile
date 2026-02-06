package oOOO0O0O.oO00OooO;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9558OooO;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9560OooO0O0;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9572R7N8DF4OVS;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00OooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7393HISPj7KHQ7 implements List {
    private final List<Object> actual;
    private final C9557HISPj7KHQ7 array;
    private C9559OooO00o dictKey;
    private boolean isFiltered = false;
    private C9556DxDJysLV5r parentDict;

    public C7393HISPj7KHQ7(C9559OooO00o oooO00o, C9559OooO00o oooO00o2, C9556DxDJysLV5r dxDJysLV5r, C9559OooO00o oooO00o3) {
        C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
        this.array = hISPj7KHQ7;
        hISPj7KHQ7.OooOoOO(oooO00o2);
        ArrayList arrayList = new ArrayList();
        this.actual = arrayList;
        arrayList.add(oooO00o);
        this.parentDict = dxDJysLV5r;
        this.dictKey = oooO00o3;
    }

    public static C9557HISPj7KHQ7 HISPj7KHQ7(List list) {
        if (list == null) {
            return null;
        }
        if (list instanceof C7393HISPj7KHQ7) {
            return ((C7393HISPj7KHQ7) list).array;
        }
        C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
        for (Object next : list) {
            if (next instanceof String) {
                hISPj7KHQ7.OooOoOO(new C9558OooO((String) next));
            } else if ((next instanceof Integer) || (next instanceof Long)) {
                hISPj7KHQ7.OooOoOO(C9571OyIbF7L6XB.Oooo00O(((Number) next).longValue()));
            } else if ((next instanceof Float) || (next instanceof Double)) {
                hISPj7KHQ7.OooOoOO(new C9572R7N8DF4OVS(((Number) next).floatValue()));
            } else if (next instanceof C7398eyd3OXAZgV) {
                hISPj7KHQ7.OooOoOO(((C7398eyd3OXAZgV) next).DxDJysLV5r());
            } else if (next == null) {
                hISPj7KHQ7.OooOoOO(C9560OooO0O0.o0000OO);
            } else {
                throw new IllegalArgumentException("Error: Don't know how to convert type to COSBase '" + next.getClass().getName() + "'");
            }
        }
        return hISPj7KHQ7;
    }

    public static ArrayList Wja3o2vx62(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object next : collection) {
            if (next instanceof String) {
                arrayList.add(new C9558OooO((String) next));
            } else {
                arrayList.add(((C7398eyd3OXAZgV) next).DxDJysLV5r());
            }
        }
        return arrayList;
    }

    public final boolean add(Object obj) {
        C9556DxDJysLV5r dxDJysLV5r = this.parentDict;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.o000OO(this.dictKey, this.array);
            this.parentDict = null;
        }
        if (obj instanceof String) {
            this.array.OooOoOO(new C9558OooO((String) obj));
        } else {
            C9557HISPj7KHQ7 hISPj7KHQ7 = this.array;
            if (hISPj7KHQ7 != null) {
                hISPj7KHQ7.OooOoOO(((C7398eyd3OXAZgV) obj).DxDJysLV5r());
            }
        }
        return this.actual.add(obj);
    }

    public final boolean addAll(Collection collection) {
        if (!this.isFiltered) {
            if (this.parentDict != null && collection.size() > 0) {
                this.parentDict.o000OO(this.dictKey, this.array);
                this.parentDict = null;
            }
            this.array.Oooo00O(Wja3o2vx62(collection));
            return this.actual.addAll(collection);
        }
        throw new UnsupportedOperationException("Adding to a filtered List is not permitted");
    }

    public final void clear() {
        C9556DxDJysLV5r dxDJysLV5r = this.parentDict;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.o0000oO(this.dictKey);
        }
        this.actual.clear();
        this.array.clear();
    }

    public final boolean contains(Object obj) {
        return this.actual.contains(obj);
    }

    public final boolean containsAll(Collection collection) {
        return this.actual.containsAll(collection);
    }

    public final boolean equals(Object obj) {
        return this.actual.equals(obj);
    }

    public final Object get(int i) {
        return this.actual.get(i);
    }

    public final int hashCode() {
        return this.actual.hashCode();
    }

    public final int indexOf(Object obj) {
        return this.actual.indexOf(obj);
    }

    public final boolean isEmpty() {
        return this.actual.isEmpty();
    }

    public final Iterator iterator() {
        return this.actual.iterator();
    }

    public final int lastIndexOf(Object obj) {
        return this.actual.lastIndexOf(obj);
    }

    public final ListIterator listIterator() {
        return this.actual.listIterator();
    }

    public final boolean remove(Object obj) {
        if (!this.isFiltered) {
            int indexOf = this.actual.indexOf(obj);
            if (indexOf < 0) {
                return false;
            }
            this.actual.remove(indexOf);
            this.array.o0OOO0o(indexOf);
            return true;
        }
        throw new UnsupportedOperationException("removing entries from a filtered List is not permitted");
    }

    public final boolean removeAll(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            C9574Wja3o2vx62 DxDJysLV5r = ((C7398eyd3OXAZgV) it2.next()).DxDJysLV5r();
            for (int size = this.array.size() - 1; size >= 0; size--) {
                if (DxDJysLV5r.equals(this.array.OoooOoO(size))) {
                    this.array.o0OOO0o(size);
                }
            }
        }
        return this.actual.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            C9574Wja3o2vx62 DxDJysLV5r = ((C7398eyd3OXAZgV) it2.next()).DxDJysLV5r();
            for (int size = this.array.size() - 1; size >= 0; size--) {
                if (!DxDJysLV5r.equals(this.array.OoooOoO(size))) {
                    this.array.o0OOO0o(size);
                }
            }
        }
        return this.actual.retainAll(collection);
    }

    public final Object set(int i, Object obj) {
        if (!this.isFiltered) {
            if (obj instanceof String) {
                C9558OooO oooO = new C9558OooO((String) obj);
                C9556DxDJysLV5r dxDJysLV5r = this.parentDict;
                if (dxDJysLV5r != null && i == 0) {
                    dxDJysLV5r.o000OO(this.dictKey, oooO);
                }
                this.array.o000000(i, oooO);
            } else {
                C9556DxDJysLV5r dxDJysLV5r2 = this.parentDict;
                if (dxDJysLV5r2 != null && i == 0) {
                    dxDJysLV5r2.o000OO(this.dictKey, ((C7398eyd3OXAZgV) obj).DxDJysLV5r());
                }
                this.array.o000000(i, ((C7398eyd3OXAZgV) obj).DxDJysLV5r());
            }
            return this.actual.set(i, obj);
        }
        throw new UnsupportedOperationException("Replacing an element in a filtered List is not permitted");
    }

    public final int size() {
        return this.actual.size();
    }

    public final List subList(int i, int i2) {
        return this.actual.subList(i, i2);
    }

    public final Object[] toArray() {
        return this.actual.toArray();
    }

    public final String toString() {
        return "COSArrayList{" + this.array.toString() + "}";
    }

    public final ListIterator listIterator(int i) {
        return this.actual.listIterator(i);
    }

    public final Object[] toArray(Object[] objArr) {
        return this.actual.toArray(objArr);
    }

    public final Object remove(int i) {
        if (!this.isFiltered) {
            this.array.o0OOO0o(i);
            return this.actual.remove(i);
        }
        throw new UnsupportedOperationException("removing entries from a filtered List is not permitted");
    }

    public final boolean addAll(int i, Collection collection) {
        if (!this.isFiltered) {
            if (this.parentDict != null && collection.size() > 0) {
                this.parentDict.o000OO(this.dictKey, this.array);
                this.parentDict = null;
            }
            this.array.Oooo000(i, Wja3o2vx62(collection));
            return this.actual.addAll(i, collection);
        }
        throw new UnsupportedOperationException("Inserting to a filtered List is not permitted");
    }

    public final void add(int i, Object obj) {
        if (!this.isFiltered) {
            C9556DxDJysLV5r dxDJysLV5r = this.parentDict;
            if (dxDJysLV5r != null) {
                dxDJysLV5r.o000OO(this.dictKey, this.array);
                this.parentDict = null;
            }
            this.actual.add(i, obj);
            if (obj instanceof String) {
                this.array.OooOOOo(i, new C9558OooO((String) obj));
            } else {
                this.array.OooOOOo(i, ((C7398eyd3OXAZgV) obj).DxDJysLV5r());
            }
        } else {
            throw new UnsupportedOperationException("Adding an element in a filtered List is not permitted");
        }
    }
}
