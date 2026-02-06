package oOOO0O0O.oO0oO0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOO0o.C8273Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0oO0.OooOOOo  reason: case insensitive filesystem */
public abstract class C8182OooOOOo extends OooOOOO {
    public static Object o000OOo(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (!list.isEmpty()) {
            return list.remove(OooOO0O.o00Oo0(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object o0O0O00(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (!list.isEmpty()) {
            return list.remove(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static final boolean o0OO00O(Iterable iterable, Function1 function1, boolean z) {
        Iterator it2 = iterable.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            if (((Boolean) function1.invoke(it2.next())).booleanValue() == z) {
                it2.remove();
                z2 = true;
            }
        }
        return z2;
    }

    public static void o0OOO0o(Iterable iterable, Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        C8255OooO0o0.OooOOO0(iterable, "elements");
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        for (Object add : iterable) {
            collection.add(add);
        }
    }

    public static void o0Oo0oo(Collection collection, Object[] objArr) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        C8255OooO0o0.OooOOO0(objArr, "elements");
        collection.addAll(C8179OooO0oO.OoooOo0(objArr));
    }

    public static void oo0o0Oo(Function1 function1, List list) {
        int o00Oo0;
        C8255OooO0o0.OooOOO0(list, "<this>");
        C8255OooO0o0.OooOOO0(function1, "predicate");
        if (list instanceof RandomAccess) {
            int o00Oo02 = OooOO0O.o00Oo0(list);
            int i = 0;
            if (o00Oo02 >= 0) {
                int i2 = 0;
                while (true) {
                    Object obj = list.get(i);
                    if (!((Boolean) function1.invoke(obj)).booleanValue()) {
                        if (i2 != i) {
                            list.set(i2, obj);
                        }
                        i2++;
                    }
                    if (i == o00Oo02) {
                        break;
                    }
                    i++;
                }
                i = i2;
            }
            if (i < list.size() && i <= (o00Oo0 = OooOO0O.o00Oo0(list))) {
                while (true) {
                    list.remove(o00Oo0);
                    if (o00Oo0 != i) {
                        o00Oo0--;
                    } else {
                        return;
                    }
                }
            }
        } else if (!(list instanceof C8271HISPj7KHQ7) || (list instanceof C8273Wja3o2vx62)) {
            try {
                o0OO00O(list, function1, true);
            } catch (ClassCastException e) {
                C8255OooO0o0.o000oOoO(e, C8259OooOO0O.class.getName());
                throw e;
            }
        } else {
            C8259OooOO0O.o00oO0O(list, "kotlin.collections.MutableIterable");
            throw null;
        }
    }
}
