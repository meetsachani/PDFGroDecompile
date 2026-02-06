package oOOO0O0O.oO0O0O;

import io.ktor.http.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import org.jetbrains.annotations.NotNull;

public final class OooOo implements C7707OooOOoo {
    private final boolean caseInsensitiveName;
    @NotNull
    private final C7707OooOOoo encodedParametersBuilder;

    public OooOo(C7707OooOOoo oooOOoo) {
        C8255OooO0o0.OooOOO0(oooOOoo, "encodedParametersBuilder");
        this.encodedParametersBuilder = oooOOoo;
        this.caseInsensitiveName = oooOOoo.HISPj7KHQ7();
    }

    public final boolean HISPj7KHQ7() {
        return this.caseInsensitiveName;
    }

    public final List Wja3o2vx62(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        List Wja3o2vx62 = this.encodedParametersBuilder.Wja3o2vx62(HISPj7KHQ7.OyIbF7L6XB(str, false));
        if (Wja3o2vx62 == null) {
            return null;
        }
        Iterable<String> iterable = Wja3o2vx62;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (String SJowARcXwM : iterable) {
            arrayList.add(HISPj7KHQ7.SJowARcXwM(SJowARcXwM, 0, 0, true, 11));
        }
        return arrayList;
    }

    public final C7705OooOOo build() {
        return C8259OooOO0O.OooOOoo(this.encodedParametersBuilder);
    }

    public final void clear() {
        this.encodedParametersBuilder.clear();
    }

    public final boolean contains(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return this.encodedParametersBuilder.contains(HISPj7KHQ7.OyIbF7L6XB(str, false));
    }

    public final Set entries() {
        return C8259OooOO0O.OooOOoo(this.encodedParametersBuilder).entries();
    }

    public final void eyd3OXAZgV(Iterable iterable, String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(iterable, "values");
        C7707OooOOoo oooOOoo = this.encodedParametersBuilder;
        String OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(str, false);
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            C8255OooO0o0.OooOOO0(str2, "<this>");
            arrayList.add(HISPj7KHQ7.OyIbF7L6XB(str2, true));
        }
        oooOOoo.eyd3OXAZgV(arrayList, OyIbF7L6XB);
    }

    public final boolean isEmpty() {
        return this.encodedParametersBuilder.isEmpty();
    }

    public final Set names() {
        Iterable<String> names = this.encodedParametersBuilder.names();
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(names, 10));
        for (String SJowARcXwM : names) {
            arrayList.add(HISPj7KHQ7.SJowARcXwM(SJowARcXwM, 0, 0, false, 15));
        }
        return OooOO0.o000OoO(arrayList);
    }
}
