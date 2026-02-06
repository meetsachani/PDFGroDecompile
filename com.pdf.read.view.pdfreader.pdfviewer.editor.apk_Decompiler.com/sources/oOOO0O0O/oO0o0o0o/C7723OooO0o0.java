package oOOO0O0O.oO0O0o0O;

import io.ktor.util.Wja3o2vx62;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0o0O.OooO0o0  reason: case insensitive filesystem */
public abstract class C7723OooO0o0 implements OooO0OO {
    private final boolean caseInsensitiveName = true;
    @NotNull
    private final Map<String, List<String>> values;

    public C7723OooO0o0(Map map) {
        C8255OooO0o0.OooOOO0(map, "values");
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add((String) list.get(i));
            }
            wja3o2vx62.put(str, arrayList);
        }
        this.values = wja3o2vx62;
    }

    public final void DxDJysLV5r(Function2 function2) {
        for (Map.Entry next : this.values.entrySet()) {
            function2.invoke((String) next.getKey(), (List) next.getValue());
        }
    }

    public final boolean HISPj7KHQ7() {
        return this.caseInsensitiveName;
    }

    public final List Wja3o2vx62(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return this.values.get(str);
    }

    public final Set entries() {
        Set<Map.Entry<String, List<String>>> entrySet = this.values.entrySet();
        C8255OooO0o0.OooOOO0(entrySet, "<this>");
        Set<T> unmodifiableSet = Collections.unmodifiableSet(entrySet);
        C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(this)");
        return unmodifiableSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0OO)) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        if (this.caseInsensitiveName != oooO0OO.HISPj7KHQ7()) {
            return false;
        }
        return entries().equals(oooO0OO.entries());
    }

    public final String eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        List list = this.values.get(str);
        if (list != null) {
            return (String) OooOO0.o0000(list);
        }
        return null;
    }

    public final int hashCode() {
        return entries().hashCode() + (Boolean.hashCode(this.caseInsensitiveName) * 961);
    }

    public final boolean isEmpty() {
        return this.values.isEmpty();
    }

    public final Set names() {
        Set<String> keySet = this.values.keySet();
        C8255OooO0o0.OooOOO0(keySet, "<this>");
        Set<T> unmodifiableSet = Collections.unmodifiableSet(keySet);
        C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(this)");
        return unmodifiableSet;
    }
}
