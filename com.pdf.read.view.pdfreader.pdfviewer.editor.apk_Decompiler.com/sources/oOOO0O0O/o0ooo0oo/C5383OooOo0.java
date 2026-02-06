package oOOO0O0O.o0Ooo0oO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OO.SJowARcXwM;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOo0  reason: case insensitive filesystem */
public final class C5383OooOo0 {
    /* access modifiers changed from: private */
    public final int limit;
    /* access modifiers changed from: private */
    public final boolean omitEmptyStrings;
    private final C5384OooOo00 strategy;
    /* access modifiers changed from: private */
    public final C5393SJowARcXwM trimmer;

    public C5383OooOo0(C5384OooOo00 oooOo00, boolean z, C5392R7N8DF4OVS r7n8df4ovs, int i) {
        this.strategy = oooOo00;
        this.omitEmptyStrings = z;
        this.trimmer = r7n8df4ovs;
        this.limit = i;
    }

    public static C5383OooOo0 DxDJysLV5r(char c) {
        return new C5383OooOo0(new SJowARcXwM(new C5360BsUTWEAMAI(c), 24), false, C5394Wja3o2vx62.o0000OOO, Integer.MAX_VALUE);
    }

    public final List BsUTWEAMAI(CharSequence charSequence) {
        charSequence.getClass();
        SJowARcXwM sJowARcXwM = (SJowARcXwM) this.strategy;
        sJowARcXwM.getClass();
        C5381OooOOoo oooOOoo = new C5381OooOOoo(sJowARcXwM, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (oooOOoo.hasNext()) {
            arrayList.add((String) oooOOoo.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final void R7N8DF4OVS() {
        C5395cWbN6pumKk.o0000OO.getClass();
    }
}
