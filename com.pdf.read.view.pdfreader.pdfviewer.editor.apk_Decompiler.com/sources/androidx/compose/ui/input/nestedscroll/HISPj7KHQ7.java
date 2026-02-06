package androidx.compose.ui.input.nestedscroll;

import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

public final class HISPj7KHQ7 {
    private Function0<? extends C8365OooOo0> calculateNestedScrollScope = new NestedScrollDispatcher$calculateNestedScrollScope$1(this);
    private C8365OooOo0 originNestedScrollScope;
    private oOOO0O0O.o0000O0O.HISPj7KHQ7 parent;

    public final C8365OooOo0 BsUTWEAMAI() {
        C8365OooOo0 oooOo0 = (C8365OooOo0) this.calculateNestedScrollScope.invoke();
        if (oooOo0 != null) {
            return oooOo0;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final long DxDJysLV5r(int i, long j) {
        oOOO0O0O.o0000O0O.HISPj7KHQ7 hISPj7KHQ7 = this.parent;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7.SJowARcXwM(i, j);
        }
        int i2 = eyd3OXAZgV.HISPj7KHQ7;
        return eyd3OXAZgV.Zero;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(long r8, long r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1
            if (r0 == 0) goto L_0x0014
            r0 = r12
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1
            r0.<init>(r7, r12)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r12 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L_0x0031
            if (r1 != r2) goto L_0x0029
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0043
        L_0x0029:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0031:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            oOOO0O0O.o0000O0O.HISPj7KHQ7 r1 = r7.parent
            if (r1 == 0) goto L_0x004a
            r6.label = r2
            r2 = r8
            r4 = r10
            java.lang.Object r12 = r1.R7N8DF4OVS(r2, r4, r6)
            if (r12 != r0) goto L_0x0043
            return r0
        L_0x0043:
            oOOO0O0O.o000Ooo.OooO0Oo r12 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r12
            long r8 = r12.R7N8DF4OVS()
            goto L_0x0050
        L_0x004a:
            int r8 = oOOO0O0O.o000Ooo.C1487OooO0Oo.HISPj7KHQ7
            long r8 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Zero
        L_0x0050:
            oOOO0O0O.o000Ooo.OooO0Oo r10 = new oOOO0O0O.o000Ooo.OooO0Oo
            r10.<init>(r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.HISPj7KHQ7.HISPj7KHQ7(long, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv) {
        this.parent = eyd3oxazgv;
    }

    public final C8365OooOo0 R7N8DF4OVS() {
        return this.originNestedScrollScope;
    }

    public final void SJowARcXwM(C8365OooOo0 oooOo0) {
        this.originNestedScrollScope = oooOo0;
    }

    public final long Wja3o2vx62(int i, long j, long j2) {
        oOOO0O0O.o0000O0O.HISPj7KHQ7 hISPj7KHQ7 = this.parent;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7.OooO0Oo(i, j, j2);
        }
        int i2 = eyd3OXAZgV.HISPj7KHQ7;
        return eyd3OXAZgV.Zero;
    }

    public final void cWbN6pumKk(Function0 function0) {
        this.calculateNestedScrollScope = function0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(long r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x003f
        L_0x0027:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            oOOO0O0O.o0000O0O.HISPj7KHQ7 r7 = r4.parent
            if (r7 == 0) goto L_0x0046
            r0.label = r3
            java.lang.Object r7 = r7.OooO0O0(r5, r0)
            if (r7 != r1) goto L_0x003f
            return r1
        L_0x003f:
            oOOO0O0O.o000Ooo.OooO0Oo r7 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r7
            long r5 = r7.R7N8DF4OVS()
            goto L_0x004c
        L_0x0046:
            int r5 = oOOO0O0O.o000Ooo.C1487OooO0Oo.HISPj7KHQ7
            long r5 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Zero
        L_0x004c:
            oOOO0O0O.o000Ooo.OooO0Oo r7 = new oOOO0O0O.o000Ooo.OooO0Oo
            r7.<init>(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.HISPj7KHQ7.eyd3OXAZgV(long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
