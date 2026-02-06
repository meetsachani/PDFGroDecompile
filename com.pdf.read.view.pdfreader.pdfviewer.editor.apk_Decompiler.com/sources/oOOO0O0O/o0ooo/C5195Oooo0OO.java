package oOOO0O0O.o0Ooo;

import com.google.common.collect.ConcurrentHashMultiset;
import com.google.common.primitives.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Ooo.Oooo0OO  reason: case insensitive filesystem */
public final class C5195Oooo0OO extends C5219OyIbF7L6XB {
    public final /* synthetic */ ConcurrentHashMultiset o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5195Oooo0OO(ConcurrentHashMultiset concurrentHashMultiset) {
        super(concurrentHashMultiset, 0);
        this.o0000Oo0 = concurrentHashMultiset;
    }

    public final o000OOO Wja3o2vx62() {
        return this.o0000Oo0;
    }

    public final Object[] toArray() {
        OooO00o oooO00o = (OooO00o) this.o0000OOo;
        int distinctElements = oooO00o.distinctElements();
        C8275HISPj7KHQ7.OooO(distinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(HISPj7KHQ7.DxDJysLV5r(((long) distinctElements) + 5 + ((long) (distinctElements / 10))));
        C6887OooO0oo.OooO00o(arrayList, oooO00o.entryIterator());
        return arrayList.toArray();
    }

    public final Object[] toArray(Object[] objArr) {
        OooO00o oooO00o = (OooO00o) this.o0000OOo;
        int distinctElements = oooO00o.distinctElements();
        C8275HISPj7KHQ7.OooO(distinctElements, "arraySize");
        ArrayList arrayList = new ArrayList(HISPj7KHQ7.DxDJysLV5r(((long) distinctElements) + 5 + ((long) (distinctElements / 10))));
        C6887OooO0oo.OooO00o(arrayList, oooO00o.entryIterator());
        return arrayList.toArray(objArr);
    }
}
