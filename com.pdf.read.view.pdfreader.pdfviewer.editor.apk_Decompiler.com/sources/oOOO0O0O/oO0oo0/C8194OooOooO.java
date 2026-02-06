package oOOO0O0O.oO0oO0;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptySet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0oO0.OooOooO  reason: case insensitive filesystem */
public abstract class C8194OooOooO extends Wja3o2vx62 {
    public static EmptySet Ooooo0o() {
        return EmptySet.INSTANCE;
    }

    public static HashSet OooooO0(Object... objArr) {
        HashSet hashSet = new HashSet(C8190OooOoO0.Wja3o2vx62(objArr.length));
        C8179OooO0oO.o0OO00O(objArr, hashSet);
        return hashSet;
    }

    public static Set OooooOO(Object... objArr) {
        C8255OooO0o0.OooOOO0(objArr, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C8190OooOoO0.Wja3o2vx62(objArr.length));
        C8179OooO0oO.o0OO00O(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet OooooOo(Set set, Iterable iterable) {
        C8255OooO0o0.OooOOO0(set, "<this>");
        C8255OooO0o0.OooOOO0(iterable, "elements");
        Integer valueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet(C8190OooOoO0.Wja3o2vx62(valueOf != null ? set.size() + valueOf.intValue() : set.size() * 2));
        linkedHashSet.addAll(set);
        C8182OooOOOo.o0OOO0o(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet Oooooo0(Set set, Object obj) {
        C8255OooO0o0.OooOOO0(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C8190OooOoO0.Wja3o2vx62(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
