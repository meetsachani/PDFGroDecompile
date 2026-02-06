package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.ConcurrentHashMultiset;
import java.util.ArrayList;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;

/* renamed from: oOOO0O0O.oOo00Oo0.OooOo0o  reason: case insensitive filesystem */
public final class C9778OooOo0o extends OyIbF7L6XB {
    public final /* synthetic */ ConcurrentHashMultiset o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C9778OooOo0o(ConcurrentHashMultiset concurrentHashMultiset) {
        super(concurrentHashMultiset, 0);
        this.o0000Oo0 = concurrentHashMultiset;
    }

    public final o000 Wja3o2vx62() {
        return this.o0000Oo0;
    }

    public final Object[] toArray() {
        OooO00o oooO00o = (OooO00o) this.o0000OOo;
        int distinctElements = oooO00o.distinctElements();
        C9850o000Ooo.OyIbF7L6XB(distinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(C7318Wja3o2vx62.HISPj7KHQ7(((long) distinctElements) + 5 + ((long) (distinctElements / 10))));
        o0OOO0o.HISPj7KHQ7(arrayList, oooO00o.entryIterator());
        return arrayList.toArray();
    }

    public final Object[] toArray(Object[] objArr) {
        OooO00o oooO00o = (OooO00o) this.o0000OOo;
        int distinctElements = oooO00o.distinctElements();
        C9850o000Ooo.OyIbF7L6XB(distinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(C7318Wja3o2vx62.HISPj7KHQ7(((long) distinctElements) + 5 + ((long) (distinctElements / 10))));
        o0OOO0o.HISPj7KHQ7(arrayList, oooO00o.entryIterator());
        return arrayList.toArray(objArr);
    }
}
