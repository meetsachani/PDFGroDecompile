package io.ktor.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import oOOO0O0O.oO0O0o0O.C7722OooO0Oo;
import oOOO0O0O.oO0O0o0O.OooO0OO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class cWbN6pumKk implements C7722OooO0Oo {
    private final boolean caseInsensitiveName = true;
    @NotNull
    private final Map<String, List<String>> values = new Wja3o2vx62();

    public cWbN6pumKk(int i) {
    }

    public final void BsUTWEAMAI(OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "stringValues");
        oooO0OO.DxDJysLV5r(new StringValuesBuilderImpl$appendAll$1(this));
    }

    public final void DxDJysLV5r(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "value");
        OooO0Oo(str2);
        cWbN6pumKk(str).add(str2);
    }

    public final boolean HISPj7KHQ7() {
        return this.caseInsensitiveName;
    }

    public final void OooO00o(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.values.remove(str);
    }

    public final void OooO0O0(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "value");
        OooO0Oo(str2);
        List cWbN6pumKk = cWbN6pumKk(str);
        cWbN6pumKk.clear();
        cWbN6pumKk.add(str2);
    }

    public void OooO0OO(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
    }

    public void OooO0Oo(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
    }

    public final Map OyIbF7L6XB() {
        return this.values;
    }

    public final void R7N8DF4OVS(Iterable iterable, String str) {
        Set set;
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(iterable, "values");
        List list = this.values.get(str);
        if (list == null || (set = OooOO0.o000OoO(list)) == null) {
            set = EmptySet.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : iterable) {
            if (!set.contains((String) next)) {
                arrayList.add(next);
            }
        }
        eyd3OXAZgV(arrayList, str);
    }

    public final String SJowARcXwM(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        List Wja3o2vx62 = Wja3o2vx62(str);
        if (Wja3o2vx62 != null) {
            return (String) OooOO0.o0000(Wja3o2vx62);
        }
        return null;
    }

    public final List Wja3o2vx62(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return this.values.get(str);
    }

    public final List cWbN6pumKk(String str) {
        List list = this.values.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        OooO0OO(str);
        this.values.put(str, arrayList);
        return arrayList;
    }

    public final void clear() {
        this.values.clear();
    }

    public final boolean contains(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return this.values.containsKey(str);
    }

    public final Set entries() {
        Set<Map.Entry<String, List<String>>> entrySet = this.values.entrySet();
        C8255OooO0o0.OooOOO0(entrySet, "<this>");
        Set<T> unmodifiableSet = Collections.unmodifiableSet(entrySet);
        C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(this)");
        return unmodifiableSet;
    }

    public final void eyd3OXAZgV(Iterable iterable, String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(iterable, "values");
        List cWbN6pumKk = cWbN6pumKk(str);
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            OooO0Oo(str2);
            cWbN6pumKk.add(str2);
        }
    }

    public final boolean isEmpty() {
        return this.values.isEmpty();
    }

    public final Set names() {
        return this.values.keySet();
    }
}
