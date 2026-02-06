package oOOO0O0O.oO0O000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7605OooooOO;
import oOOO0O0O.oO00ooOo.C7606OooooOo;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;

/* renamed from: oOOO0O0O.oO0O000.OooOo0  reason: case insensitive filesystem */
public final class C7675OooOo0 extends C7610Ooooooo {
    private final int hashCode;
    private final AtomicInteger index;
    private final List<C7610Ooooooo> subchannelPickers;

    public C7675OooOo0(ArrayList arrayList, AtomicInteger atomicInteger) {
        C5505OooOOO0.Oooo0oO(!arrayList.isEmpty(), "empty list");
        this.subchannelPickers = arrayList;
        C5505OooOOO0.OoooO0O(atomicInteger, FirebaseAnalytics.Param.INDEX);
        this.index = atomicInteger;
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i += ((C7610Ooooooo) it2.next()).hashCode();
        }
        this.hashCode = i;
    }

    public final C7605OooooOO HISPj7KHQ7(C7606OooooOo oooooOo) {
        return this.subchannelPickers.get((this.index.getAndIncrement() & Integer.MAX_VALUE) % this.subchannelPickers.size()).HISPj7KHQ7(oooooOo);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7675OooOo0)) {
            return false;
        }
        C7675OooOo0 oooOo0 = (C7675OooOo0) obj;
        if (oooOo0 == this) {
            return true;
        }
        return this.hashCode == oooOo0.hashCode && this.index == oooOo0.index && this.subchannelPickers.size() == oooOo0.subchannelPickers.size() && new HashSet(this.subchannelPickers).containsAll(oooOo0.subchannelPickers);
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public final String toString() {
        C5376OooOOO0 oooOOO0 = new C5376OooOOO0(C7675OooOo0.class.getSimpleName());
        oooOOO0.eyd3OXAZgV(this.subchannelPickers, "subchannelPickers");
        return oooOOO0.toString();
    }
}
