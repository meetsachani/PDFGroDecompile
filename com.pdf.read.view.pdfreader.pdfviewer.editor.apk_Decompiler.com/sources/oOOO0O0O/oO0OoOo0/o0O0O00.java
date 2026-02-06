package oOOO0O0O.oO0oOoO0;

import kotlin.Pair;
import kotlin.Unit;
import kotlinx.coroutines.internal.eyd3OXAZgV;
import oOOO0O0O.oO0oo00O.C8567OooOOO0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class o0O0O00 extends C8567OooOOO0 {
    private volatile boolean threadLocalIsSet;
    @NotNull
    private final ThreadLocal<Pair<C9869SJowARcXwM, Object>> threadStateToRecover;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public o0O0O00(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r3, oOOO0O0O.oOo00OoO.C9869SJowARcXwM r4) {
        /*
            r2 = this;
            oOOO0O0O.oO0oOoO0.o000OOo r0 = oOOO0O0O.oO0oOoO0.o000OOo.o0000OO0
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r1 = r4.get(r0)
            if (r1 != 0) goto L_0x000d
            oOOO0O0O.oOo00OoO.SJowARcXwM r0 = r4.plus(r0)
            goto L_0x000e
        L_0x000d:
            r0 = r4
        L_0x000e:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.threadStateToRecover = r0
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r3.getContext()
            oOOO0O0O.oOo00OoO.DxDJysLV5r r0 = oOOO0O0O.oOo00OoO.C9864DxDJysLV5r.o0000OO0
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r3 = r3.get(r0)
            boolean r3 = r3 instanceof kotlinx.coroutines.eyd3OXAZgV
            if (r3 != 0) goto L_0x0031
            r3 = 0
            java.lang.Object r3 = kotlinx.coroutines.internal.eyd3OXAZgV.eyd3OXAZgV(r4, r3)
            kotlinx.coroutines.internal.eyd3OXAZgV.HISPj7KHQ7(r4, r3)
            r2.o00O0O(r4, r3)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOoO0.o0O0O00.<init>(oOOO0O0O.oOo00OoO.eyd3OXAZgV, oOOO0O0O.oOo00OoO.SJowARcXwM):void");
    }

    public final void OooOOOO(Object obj) {
        if (this.threadLocalIsSet) {
            Pair pair = this.threadStateToRecover.get();
            if (pair != null) {
                eyd3OXAZgV.HISPj7KHQ7((C9869SJowARcXwM) pair.component1(), pair.component2());
            }
            this.threadStateToRecover.remove();
        }
        Object Oooo = Wja3o2vx62.Oooo(obj);
        C9872eyd3OXAZgV eyd3oxazgv = this.o0000OO;
        C9869SJowARcXwM context = eyd3oxazgv.getContext();
        o0O0O00 o0o0o00 = null;
        Object eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV(context, o0o0o00);
        if (eyd3OXAZgV != eyd3OXAZgV.HISPj7KHQ7) {
            o0o0o00 = kotlinx.coroutines.Wja3o2vx62.DxDJysLV5r(eyd3oxazgv, context, eyd3OXAZgV);
        }
        try {
            this.o0000OO.resumeWith(Oooo);
            Unit unit = Unit.INSTANCE;
        } finally {
            if (o0o0o00 == null || o0o0o00.ooOO()) {
                eyd3OXAZgV.HISPj7KHQ7(context, eyd3OXAZgV);
            }
        }
    }

    public final void o00O0O(C9869SJowARcXwM sJowARcXwM, Object obj) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(new Pair(sJowARcXwM, obj));
    }

    public final boolean ooOO() {
        boolean z = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z;
    }
}
