package oOOO0O0O.oO0oO0;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import oOOO0O0O.oO0oOOoO.C8305eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public abstract class OooOO0 extends C8182OooOOOo {
    public static final List o000(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (iterable instanceof Collection) {
            return o0000ooO((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        o0000oOO(iterable, arrayList);
        return arrayList;
    }

    public static Object o0000(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static boolean o00000(Iterable iterable, Object obj) {
        int i;
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            Iterator it2 = iterable.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                Object next = it2.next();
                if (i2 < 0) {
                    OooOO0O.o00oO0O();
                    throw null;
                } else if (C8255OooO0o0.OooO0o(obj, next)) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
        } else {
            i = ((List) iterable).indexOf(obj);
        }
        return i >= 0;
    }

    public static OooO o000000(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        return new OooO(iterable, 1);
    }

    public static double o000000O(ArrayList arrayList) {
        Iterator it2 = arrayList.iterator();
        double d = 0.0d;
        int i = 0;
        while (it2.hasNext()) {
            d += (double) ((Number) it2.next()).longValue();
            i++;
            if (i < 0) {
                OooOO0O.o00oO0o();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    public static ArrayList o000000o(ArrayList arrayList) {
        C9591OooOO0o.OooO0OO(DescriptorProtos$Edition.EDITION_PROTO3_VALUE, DescriptorProtos$Edition.EDITION_PROTO3_VALUE);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList((size / DescriptorProtos$Edition.EDITION_PROTO3_VALUE) + (size % DescriptorProtos$Edition.EDITION_PROTO3_VALUE == 0 ? 0 : 1));
        int i = 0;
        while (i >= 0 && i < size) {
            int i2 = size - i;
            if (999 <= i2) {
                i2 = 999;
            }
            ArrayList arrayList3 = new ArrayList(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList3.add(arrayList.get(i3 + i));
            }
            arrayList2.add(arrayList3);
            i += DescriptorProtos$Edition.EDITION_PROTO3_VALUE;
        }
        return arrayList2;
    }

    public static List o00000O(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        return o0000oo0(o000O000(iterable));
    }

    public static int o00000O0(C8302SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM instanceof Collection) {
            return ((Collection) sJowARcXwM).size();
        }
        C8304cWbN6pumKk R7N8DF4OVS = sJowARcXwM.iterator();
        int i = 0;
        while (R7N8DF4OVS.hasNext()) {
            R7N8DF4OVS.next();
            i++;
            if (i < 0) {
                OooOO0O.o00oO0o();
                throw null;
            }
        }
        return i;
    }

    public static List o00000OO(Iterable iterable, int i) {
        ArrayList arrayList;
        Object obj;
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested element count ", i, " is less than zero.").toString());
        } else if (i == 0) {
            return o0000oo0(iterable);
        } else {
            if (iterable instanceof Collection) {
                int size = ((Collection) iterable).size() - i;
                if (size <= 0) {
                    return EmptyList.INSTANCE;
                }
                if (size == 1) {
                    if (iterable instanceof List) {
                        obj = o000OO((List) iterable);
                    } else {
                        Iterator it2 = iterable.iterator();
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            while (it2.hasNext()) {
                                next = it2.next();
                            }
                            obj = next;
                        } else {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                    }
                    return C8368OooOo0o.Oooo0o0(obj);
                }
                arrayList = new ArrayList(size);
                if (iterable instanceof List) {
                    if (iterable instanceof RandomAccess) {
                        List list = (List) iterable;
                        int size2 = list.size();
                        while (i < size2) {
                            arrayList.add(list.get(i));
                            i++;
                        }
                    } else {
                        ListIterator listIterator = ((List) iterable).listIterator(i);
                        while (listIterator.hasNext()) {
                            arrayList.add(listIterator.next());
                        }
                    }
                    return arrayList;
                }
            } else {
                arrayList = new ArrayList();
            }
            int i2 = 0;
            for (Object next2 : iterable) {
                if (i2 >= i) {
                    arrayList.add(next2);
                } else {
                    i2++;
                }
            }
            return OooOO0O.o00ooo(arrayList);
        }
    }

    public static List o00000Oo(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        Iterable iterable = list;
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return o0000o(iterable, size);
    }

    public static ArrayList o00000o0(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object next : iterable) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static Object o00000oO(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object o00000oo(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        return it2.next();
    }

    public static Object o0000O(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return C3038OoooO.OooO00o(1, list);
    }

    public static /* synthetic */ void o0000O0(ArrayList arrayList, StringBuilder sb, String str, Function1 function1, int i) {
        if ((i & 64) != 0) {
            function1 = null;
        }
        o0000oO(arrayList, sb, str, "", "", -1, "...", function1);
    }

    public static Object o0000O00(int i, List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static String o0000O0O(Iterable iterable, CharSequence charSequence, String str, String str2, Function1 function1, int i) {
        if ((i & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence2 = charSequence;
        String str3 = (i & 2) != 0 ? "" : str;
        String str4 = (i & 4) != 0 ? "" : str2;
        if ((i & 32) != 0) {
            function1 = null;
        }
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        C8255OooO0o0.OooOOO0(charSequence2, "separator");
        C8255OooO0o0.OooOOO0(str3, "prefix");
        C8255OooO0o0.OooOOO0(str4, "postfix");
        StringBuilder sb = new StringBuilder();
        o0000oO(iterable, sb, charSequence2, str3, str4, -1, "...", function1);
        return sb.toString();
    }

    public static Float o0000OO(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        float floatValue = ((Number) it2.next()).floatValue();
        while (it2.hasNext()) {
            floatValue = Math.max(floatValue, ((Number) it2.next()).floatValue());
        }
        return Float.valueOf(floatValue);
    }

    public static Comparable o0000OO0(ArrayList arrayList) {
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it2.next();
        while (it2.hasNext()) {
            Comparable comparable2 = (Comparable) it2.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Float o0000OOO(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        float floatValue = ((Number) it2.next()).floatValue();
        while (it2.hasNext()) {
            floatValue = Math.min(floatValue, ((Number) it2.next()).floatValue());
        }
        return Float.valueOf(floatValue);
    }

    public static ArrayList o0000OOo(Iterable iterable, Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        C8255OooO0o0.OooOOO0(iterable, "elements");
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection2.size() + collection.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        C8182OooOOOo.o0OOO0o(iterable, arrayList2);
        return arrayList2;
    }

    public static ArrayList o0000Oo(C8305eyd3OXAZgV eyd3oxazgv, C8305eyd3OXAZgV eyd3oxazgv2) {
        if (eyd3oxazgv instanceof Collection) {
            return o0000OOo(eyd3oxazgv2, (Collection) eyd3oxazgv);
        }
        ArrayList arrayList = new ArrayList();
        C8182OooOOOo.o0OOO0o(eyd3oxazgv, arrayList);
        C8182OooOOOo.o0OOO0o(eyd3oxazgv2, arrayList);
        return arrayList;
    }

    public static ArrayList o0000Oo0(Object obj, Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List o0000OoO(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return o0000oo0(iterable);
        }
        List o000 = o000(iterable);
        Collections.reverse(o000);
        return o000;
    }

    public static Object o0000Ooo(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (iterable instanceof List) {
            return o00000oO((List) iterable);
        }
        Iterator it2 = iterable.iterator();
        if (it2.hasNext()) {
            return it2.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static List o0000o(Iterable iterable, int i) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested element count ", i, " is less than zero.").toString());
        } else if (i == 0) {
            return EmptyList.INSTANCE;
        } else {
            if (iterable instanceof Collection) {
                if (i >= ((Collection) iterable).size()) {
                    return o0000oo0(iterable);
                }
                if (i == 1) {
                    return C8368OooOo0o.Oooo0o0(o0000Ooo(iterable));
                }
            }
            ArrayList arrayList = new ArrayList(i);
            int i2 = 0;
            for (Object add : iterable) {
                arrayList.add(add);
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            return OooOO0O.o00ooo(arrayList);
        }
    }

    public static Object o0000o0(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List o0000o0O(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return o0000oo0(iterable);
            }
            Object[] array = collection.toArray(new Comparable[0]);
            Comparable[] comparableArr = (Comparable[]) array;
            C8255OooO0o0.OooOOO0(comparableArr, "<this>");
            if (comparableArr.length > 1) {
                Arrays.sort(comparableArr);
            }
            return C8179OooO0oO.OoooOo0(array);
        }
        List o000 = o000(iterable);
        OooOOOO.o0ooOOo(o000);
        return o000;
    }

    public static List o0000o0o(Iterable iterable, Comparator comparator) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        C8255OooO0o0.OooOOO0(comparator, "comparator");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return o0000oo0(iterable);
            }
            Object[] array = collection.toArray(new Object[0]);
            C8255OooO0o0.OooOOO0(array, "<this>");
            if (array.length > 1) {
                Arrays.sort(array, comparator);
            }
            return C8179OooO0oO.OoooOo0(array);
        }
        List o000 = o000(iterable);
        OooOOOO.o0ooOoO(o000, comparator);
        return o000;
    }

    public static final void o0000oO(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        C8255OooO0o0.OooOOO0(charSequence, "separator");
        C8255OooO0o0.OooOOO0(charSequence2, "prefix");
        C8255OooO0o0.OooOOO0(charSequence3, "postfix");
        C8255OooO0o0.OooOOO0(charSequence4, "truncated");
        sb.append(charSequence2);
        int i2 = 0;
        for (Object next : iterable) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C8255OooO0o0.OooO0Oo(sb, next, function1);
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static boolean[] o0000oO0(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it2 = collection.iterator();
        int i = 0;
        while (it2.hasNext()) {
            zArr[i] = ((Boolean) it2.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    public static final void o0000oOO(Iterable iterable, AbstractCollection abstractCollection) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        for (Object add : iterable) {
            abstractCollection.add(add);
        }
    }

    public static int[] o0000oOo(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it2 = collection.iterator();
        int i = 0;
        while (it2.hasNext()) {
            iArr[i] = ((Number) it2.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static int o0000oo(Object obj, List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        return list.indexOf(obj);
    }

    public static List o0000oo0(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return OooOO0O.o00ooo(o000(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return EmptyList.INSTANCE;
        }
        if (size != 1) {
            return o0000ooO(collection);
        }
        return C8368OooOo0o.Oooo0o0(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static ArrayList o0000ooO(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set o000O000(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        o0000oOO(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Object o000OO(List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(OooOO0O.o00Oo0(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Set o000OoO(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return EmptySet.INSTANCE;
            }
            if (size != 1) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(C8190OooOoO0.Wja3o2vx62(collection.size()));
                o0000oOO(iterable, linkedHashSet);
                return linkedHashSet;
            }
            return Wja3o2vx62.OoooO0O(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        o0000oOO(iterable, linkedHashSet2);
        int size2 = linkedHashSet2.size();
        return size2 != 0 ? size2 != 1 ? linkedHashSet2 : Wja3o2vx62.OoooO0O(linkedHashSet2.iterator().next()) : EmptySet.INSTANCE;
    }
}
