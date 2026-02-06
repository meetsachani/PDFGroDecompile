package androidx.compose.foundation.lazy;

import com.ironsource.e9;
import kotlin.Result;
import kotlin.Unit;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.C1180OooOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements C1180OooOOo {
    private C9872eyd3OXAZgV<? super Unit> continuation;
    private boolean wasPositioned;

    public final void OooOoOO(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, e9.f);
        if (!this.wasPositioned) {
            this.wasPositioned = true;
            C9872eyd3OXAZgV<? super Unit> eyd3oxazgv = this.continuation;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
            }
            this.continuation = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R7N8DF4OVS(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.lazy.AwaitFirstLayoutModifier$waitForFirstLayout$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            androidx.compose.foundation.lazy.AwaitFirstLayoutModifier$waitForFirstLayout$1 r0 = (androidx.compose.foundation.lazy.AwaitFirstLayoutModifier$waitForFirstLayout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.lazy.AwaitFirstLayoutModifier$waitForFirstLayout$1 r0 = new androidx.compose.foundation.lazy.AwaitFirstLayoutModifier$waitForFirstLayout$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r1 = r0.L$1
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r1 = (oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV) r1
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.lazy.HISPj7KHQ7 r0 = (androidx.compose.foundation.lazy.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x0059
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            boolean r5 = r4.wasPositioned
            if (r5 != 0) goto L_0x0064
            oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit> r5 = r4.continuation
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            oOOO0O0O.oOo00OoO.OooO00o r2 = new oOOO0O0O.oOo00OoO.OooO00o
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            r2.<init>(r0)
            r4.continuation = r2
            java.lang.Object r0 = r2.HISPj7KHQ7()
            if (r0 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r1 = r5
        L_0x0059:
            if (r1 == 0) goto L_0x0064
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            java.lang.Object r5 = kotlin.Result.m4391constructorimpl(r5)
            r1.resumeWith(r5)
        L_0x0064:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.HISPj7KHQ7.R7N8DF4OVS(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
