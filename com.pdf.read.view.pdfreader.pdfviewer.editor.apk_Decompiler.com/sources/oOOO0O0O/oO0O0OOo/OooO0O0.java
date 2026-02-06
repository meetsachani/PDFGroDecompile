package oOOO0O0O.oO0O0oOo;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO0O0 implements C9872eyd3OXAZgV, C8240Wja3o2vx62 {
    private int currentIndex = Integer.MIN_VALUE;
    public final /* synthetic */ OooO0OO o0000OO0;

    public OooO0O0(OooO0OO oooO0OO) {
        this.o0000OO0 = oooO0OO;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.oO0O0oOo.OooO00o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: oOOO0O0O.oO0O0oOo.OooO00o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62 getCallerFrame() {
        /*
            r5 = this;
            oOOO0O0O.oO0O0oOo.OooO00o r0 = oOOO0O0O.oO0O0oOo.OooO00o.o0000OO0
            int r1 = r5.currentIndex
            oOOO0O0O.oO0O0oOo.OooO0OO r2 = r5.o0000OO0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r3) goto L_0x0010
            int r1 = r2.lastSuspensionIndex
            r5.currentIndex = r1
        L_0x0010:
            int r1 = r5.currentIndex
            r4 = 0
            if (r1 >= 0) goto L_0x0019
            r5.currentIndex = r3
            r0 = r4
            goto L_0x0029
        L_0x0019:
            oOOO0O0O.oOo00OoO.eyd3OXAZgV[] r1 = r2.suspensions     // Catch:{ all -> 0x0029 }
            int r2 = r5.currentIndex     // Catch:{ all -> 0x0029 }
            r1 = r1[r2]     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x0024
            goto L_0x0029
        L_0x0024:
            int r2 = r2 + -1
            r5.currentIndex = r2     // Catch:{ all -> 0x0029 }
            r0 = r1
        L_0x0029:
            boolean r1 = r0 instanceof oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62
            if (r1 == 0) goto L_0x0031
            r4 = r0
            oOOO0O0O.oO0oO0Oo.Wja3o2vx62 r4 = (oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62) r4
        L_0x0031:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0O0oOo.OooO0O0.getCallerFrame():oOOO0O0O.oO0oO0Oo.Wja3o2vx62");
    }

    public final C9869SJowARcXwM getContext() {
        OooO0OO oooO0OO = this.o0000OO0;
        C9872eyd3OXAZgV eyd3oxazgv = oooO0OO.suspensions[oooO0OO.lastSuspensionIndex];
        if (eyd3oxazgv != this && eyd3oxazgv != null) {
            return eyd3oxazgv.getContext();
        }
        int SJowARcXwM = oooO0OO.lastSuspensionIndex - 1;
        while (SJowARcXwM >= 0) {
            int i = SJowARcXwM - 1;
            C9872eyd3OXAZgV eyd3oxazgv2 = oooO0OO.suspensions[SJowARcXwM];
            if (eyd3oxazgv2 != this && eyd3oxazgv2 != null) {
                return eyd3oxazgv2.getContext();
            }
            SJowARcXwM = i;
        }
        throw new IllegalStateException("Not started".toString());
    }

    public final void resumeWith(Object obj) {
        boolean r0 = Result.m4397isFailureimpl(obj);
        OooO0OO oooO0OO = this.o0000OO0;
        if (r0) {
            Throwable r3 = Result.m4394exceptionOrNullimpl(obj);
            C8255OooO0o0.OooOO0(r3);
            oooO0OO.OooO0OO(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(r3)));
            return;
        }
        oooO0OO.OooO00o(false);
    }
}
