package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

public final class OooO0O0 implements Oooo0 {
    private final Oooo0 frameClock;
    private final OyIbF7L6XB latch = new OyIbF7L6XB();

    public OooO0O0(Oooo0 oooo0) {
        this.frameClock = oooo0;
    }

    public final void HISPj7KHQ7() {
        this.latch.DxDJysLV5r();
    }

    public final void eyd3OXAZgV() {
        this.latch.BsUTWEAMAI();
    }

    public final Object fold(Object obj, Function2 function2) {
        return HISPj7KHQ7.OooOOO0(this, obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0060 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0061 A[PHI: r7 
      PHI: (r7v2 java.lang.Object) = (r7v4 java.lang.Object), (r7v1 java.lang.Object) binds: [B:19:0x005e, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0Oo0oo(kotlin.jvm.functions.Function1 r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1 r0 = (androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1 r0 = new androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0061
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r2 = r0.L$0
            androidx.compose.runtime.OooO0O0 r2 = (androidx.compose.runtime.OooO0O0) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0051
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            androidx.compose.runtime.OyIbF7L6XB r7 = r5.latch
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r7.eyd3OXAZgV(r0)
            if (r7 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r2 = r5
        L_0x0051:
            oOOO0O0O.o00oO0o.Oooo0 r7 = r2.frameClock
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r7 = r7.o0Oo0oo(r6, r0)
            if (r7 != r1) goto L_0x0061
            return r1
        L_0x0061:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.OooO0O0.o0Oo0oo(kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        return HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }
}
