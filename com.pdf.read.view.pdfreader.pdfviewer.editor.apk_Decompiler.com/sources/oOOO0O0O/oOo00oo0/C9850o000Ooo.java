package oOOO0O0O.oOo00Oo0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.base.BsUTWEAMAI;
import com.ping.comed.collect.C7003OooooO0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OOO.C7289OooO0o0;
import oOOO0O0O.oO00OOO.OooOO0O;

/* renamed from: oOOO0O0O.oOo00Oo0.o000Ooo  reason: case insensitive filesystem */
public abstract class C9850o000Ooo {
    public static final Object[] HISPj7KHQ7 = new Object[0];

    public static void BsUTWEAMAI(OooO00o oooO00o, Iterable iterable) {
        if (iterable instanceof Collection) {
            C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
            oooO00o.addAll((Collection) iterable);
            return;
        }
        iterable.getClass();
        o0OOO0o.HISPj7KHQ7(oooO00o, iterable.iterator());
    }

    public static ArrayList HISPj7KHQ7(Collection collection, C9780OooOoO0 oooOoO0) {
        ArrayList<Object> OooO = OooO(collection);
        for (Object BsUTWEAMAI : OooO) {
            oooOoO0.BsUTWEAMAI(BsUTWEAMAI);
        }
        return OooO;
    }

    public static ArrayList OooO(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return OooOO0(iterable.iterator());
        }
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        return new ArrayList((Collection) iterable);
    }

    public static void OooO00o(boolean z) {
        C6887OooO0oo.OooOOo(z, "no calls to next() since the last call to remove()");
    }

    public static C9792Oooo0o0 OooO0O0(Collection collection, C9780OooOoO0 oooOoO0) {
        if (collection instanceof SortedSet) {
            return new C9785OooOooo((SortedSet) collection, oooOoO0);
        }
        if (collection instanceof Set) {
            return new C9784OooOooO((Set) collection, oooOoO0);
        }
        if (!(collection instanceof List)) {
            return new C9779OooOoO(collection, oooOoO0);
        }
        List list = (List) collection;
        return list instanceof RandomAccess ? new C9781OooOoOO(list, oooOoO0) : new C9781OooOoOO(list, oooOoO0);
    }

    public static boolean OooO0OO(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static int OooO0Oo(int i, int i2) {
        if (i2 >= 0) {
            int i3 = i + (i >> 1) + 1;
            if (i3 < i2) {
                i3 = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (i3 < 0) {
                return Integer.MAX_VALUE;
            }
            return i3;
        }
        throw new AssertionError("cannot store more than MAX_VALUE elements");
    }

    public static Object OooO0o(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        Object next = it2.next();
        if (!it2.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <" + next);
        for (int i = 0; i < 4 && it2.hasNext(); i++) {
            sb.append(", " + it2.next());
        }
        if (it2.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static o000OO0O OooO0o0(Class cls, String str) {
        try {
            return new o000OO0O(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    public static boolean OooO0oO(Iterable iterable, Comparator comparator) {
        Object obj;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            obj = ((SortedSet) iterable).comparator();
            if (obj == null) {
                obj = C7003OooooO0.natural();
            }
        } else if (!(iterable instanceof C9838o000O0o0)) {
            return false;
        } else {
            obj = ((C9838o000O0o0) iterable).comparator();
        }
        return comparator.equals(obj);
    }

    public static int OooO0oo(Set set) {
        Iterator it2 = set.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    public static ArrayList OooOO0(Iterator it2) {
        ArrayList arrayList = new ArrayList();
        o0OOO0o.HISPj7KHQ7(arrayList, it2);
        return arrayList;
    }

    public static void OooOO0O(Map map, ObjectInputStream objectInputStream, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            map.put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static void OooOO0o(C9832o0000oOO o0000ooo, ObjectInputStream objectInputStream, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            Collection collection = o0000ooo.get(objectInputStream.readObject());
            int readInt = objectInputStream.readInt();
            for (int i3 = 0; i3 < readInt; i3++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    public static boolean OooOOO(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof o000) {
            collection = ((o000) collection).elementSet();
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            return OooOOOO(set, collection.iterator());
        }
        Iterator it2 = set.iterator();
        OooOO0O BsUTWEAMAI = BsUTWEAMAI.BsUTWEAMAI(collection);
        boolean z = false;
        while (it2.hasNext()) {
            if (BsUTWEAMAI.apply(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public static void OooOOO0(o000 o000, ObjectInputStream objectInputStream, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            o000.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    public static boolean OooOOOO(Set set, Iterator it2) {
        boolean z = false;
        while (it2.hasNext()) {
            z |= set.remove(it2.next());
        }
        return z;
    }

    public static Object[] OooOOOo(Iterable iterable) {
        return (iterable instanceof Collection ? (Collection) iterable : OooOO0(iterable.iterator())).toArray();
    }

    public static void OooOOo(C9832o0000oOO o0000ooo, ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(o0000ooo.asMap().size());
        for (Map.Entry entry : o0000ooo.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            for (Object writeObject : (Collection) entry.getValue()) {
                objectOutputStream.writeObject(writeObject);
            }
        }
    }

    public static void OooOOo0(Map map, ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public static void OooOOoo(o000 o000, ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(o000.entrySet().size());
        for (C9836o0000ooO o0000ooo : o000.entrySet()) {
            objectOutputStream.writeObject(o0000ooo.getElement());
            objectOutputStream.writeInt(o0000ooo.getCount());
        }
    }

    public static void OyIbF7L6XB(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
        }
    }

    public static Object[] R7N8DF4OVS(int i, Object[] objArr) {
        Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        System.arraycopy(objArr, 0, objArr2, 0, Math.min(objArr.length, i));
        return objArr2;
    }

    public static void SJowARcXwM(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        } else if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
    }

    public static Collection Wja3o2vx62(Collection collection) {
        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public static void cWbN6pumKk(int i, Object[] objArr) {
        int i2 = 0;
        while (i2 < i) {
            if (objArr[i2] != null) {
                i2++;
            } else {
                throw new NullPointerException(C2371HISPj7KHQ7.OooO(i2, "at index ").toString());
            }
        }
    }

    public void DxDJysLV5r(Iterator it2) {
        while (it2.hasNext()) {
            eyd3OXAZgV(it2.next());
        }
    }

    public abstract C9850o000Ooo eyd3OXAZgV(Object obj);
}
