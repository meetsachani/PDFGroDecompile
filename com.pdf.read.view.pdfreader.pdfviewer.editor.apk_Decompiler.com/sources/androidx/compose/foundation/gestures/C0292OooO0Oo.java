package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.nestedscroll.HISPj7KHQ7;
import com.ironsource.d9;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooO0.C0918OooOO0O;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1487OooO0Oo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.foundation.gestures.OooO0Oo  reason: case insensitive filesystem */
public final class C0292OooO0Oo {
    private final C0911OooO0OO flingBehavior;
    private final o00000O nestedScrollDispatcher;
    private final Orientation orientation;
    private final OooOOO overscrollEffect;
    private final boolean reverseDirection;
    private final C0918OooOO0O scrollableState;

    public C0292OooO0Oo(Orientation orientation2, boolean z, C3036Oooo0oO oooo0oO, C0918OooOO0O oooOO0O, C0911OooO0OO oooO0OO, OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(orientation2, d9.h.n);
        C8255OooO0o0.OooOOO0(oooo0oO, "nestedScrollDispatcher");
        C8255OooO0o0.OooOOO0(oooOO0O, "scrollableState");
        C8255OooO0o0.OooOOO0(oooO0OO, "flingBehavior");
        this.orientation = orientation2;
        this.reverseDirection = z;
        this.nestedScrollDispatcher = oooo0oO;
        this.scrollableState = oooOO0O;
        this.flingBehavior = oooO0OO;
        this.overscrollEffect = oooOOO;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00bc A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object BsUTWEAMAI(float r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r8 = 0
            r9 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x006b
            if (r1 == r5) goto L_0x005d
            if (r1 == r4) goto L_0x0053
            if (r1 == r3) goto L_0x0048
            if (r1 == r2) goto L_0x003d
            if (r1 != r9) goto L_0x0035
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0123
        L_0x0035:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x003d:
            long r1 = r0.J$0
            java.lang.Object r13 = r0.L$0
            androidx.compose.foundation.gestures.OooO0Oo r13 = (androidx.compose.foundation.gestures.C0292OooO0Oo) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00fa
        L_0x0048:
            long r3 = r0.J$0
            java.lang.Object r13 = r0.L$0
            androidx.compose.foundation.gestures.OooO0Oo r13 = (androidx.compose.foundation.gestures.C0292OooO0Oo) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00d6
        L_0x0053:
            long r4 = r0.J$0
            java.lang.Object r13 = r0.L$0
            androidx.compose.foundation.gestures.OooO0Oo r13 = (androidx.compose.foundation.gestures.C0292OooO0Oo) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00be
        L_0x005d:
            float r13 = r0.F$0
            java.lang.Object r1 = r0.L$1
            androidx.compose.foundation.gestures.OooO0Oo r1 = (androidx.compose.foundation.gestures.C0292OooO0Oo) r1
            java.lang.Object r5 = r0.L$0
            androidx.compose.foundation.gestures.OooO0Oo r5 = (androidx.compose.foundation.gestures.C0292OooO0Oo) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x008f
        L_0x006b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            oOOO0O0O.Ooooo0o.OooOOO r14 = r12.overscrollEffect
            if (r14 == 0) goto L_0x009d
            boolean r14 = r14.isEnabled()
            if (r14 == 0) goto L_0x009d
            oOOO0O0O.Ooooo0o.OooOOO r14 = r12.overscrollEffect
            long r10 = r12.OooO0Oo(r13)
            r0.L$0 = r12
            r0.L$1 = r12
            r0.F$0 = r13
            r0.label = r5
            oOOO0O0O.o000Ooo.OooO0Oo r14 = r14.HISPj7KHQ7(r10)
            if (r14 != r7) goto L_0x008d
            return r7
        L_0x008d:
            r1 = r12
            r5 = r1
        L_0x008f:
            oOOO0O0O.o000Ooo.OooO0Oo r14 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r14
            long r10 = r14.R7N8DF4OVS()
            float r14 = r1.OooO00o(r10)
            r1 = r14
            r14 = r13
            r13 = r5
            goto L_0x00a1
        L_0x009d:
            r14 = 0
            r1 = r14
            r14 = r13
            r13 = r12
        L_0x00a1:
            float r14 = r14 - r1
            long r5 = r13.OooO0Oo(r14)
            oOOO0O0O.o00oO0o.o00000O r14 = r13.nestedScrollDispatcher
            java.lang.Object r14 = r14.getValue()
            androidx.compose.ui.input.nestedscroll.HISPj7KHQ7 r14 = (androidx.compose.ui.input.nestedscroll.HISPj7KHQ7) r14
            r0.L$0 = r13
            r0.L$1 = r8
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r14 = r14.eyd3OXAZgV(r5, r0)
            if (r14 != r7) goto L_0x00bd
            return r7
        L_0x00bd:
            r4 = r5
        L_0x00be:
            oOOO0O0O.o000Ooo.OooO0Oo r14 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r14
            long r10 = r14.R7N8DF4OVS()
            long r4 = oOOO0O0O.o000Ooo.C1487OooO0Oo.DxDJysLV5r(r4, r10)
            r0.L$0 = r13
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r14 = r13.Wja3o2vx62(r4, r0)
            if (r14 != r7) goto L_0x00d5
            return r7
        L_0x00d5:
            r3 = r4
        L_0x00d6:
            oOOO0O0O.o000Ooo.OooO0Oo r14 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r14
            long r10 = r14.R7N8DF4OVS()
            oOOO0O0O.o00oO0o.o00000O r14 = r13.nestedScrollDispatcher
            java.lang.Object r14 = r14.getValue()
            r1 = r14
            androidx.compose.ui.input.nestedscroll.HISPj7KHQ7 r1 = (androidx.compose.ui.input.nestedscroll.HISPj7KHQ7) r1
            long r3 = oOOO0O0O.o000Ooo.C1487OooO0Oo.DxDJysLV5r(r3, r10)
            r0.L$0 = r13
            r0.J$0 = r10
            r0.label = r2
            r2 = r3
            r4 = r10
            r6 = r0
            java.lang.Object r14 = r1.HISPj7KHQ7(r2, r4, r6)
            if (r14 != r7) goto L_0x00f9
            return r7
        L_0x00f9:
            r1 = r10
        L_0x00fa:
            oOOO0O0O.o000Ooo.OooO0Oo r14 = (oOOO0O0O.o000Ooo.C1487OooO0Oo) r14
            long r3 = r14.R7N8DF4OVS()
            long r1 = oOOO0O0O.o000Ooo.C1487OooO0Oo.DxDJysLV5r(r1, r3)
            oOOO0O0O.Ooooo0o.OooOOO r14 = r13.overscrollEffect
            if (r14 == 0) goto L_0x0126
            boolean r14 = r14.isEnabled()
            if (r14 == 0) goto L_0x0126
            oOOO0O0O.Ooooo0o.OooOOO r14 = r13.overscrollEffect
            float r1 = r13.OooO00o(r1)
            long r1 = r13.OooO0Oo(r1)
            r0.L$0 = r8
            r0.label = r9
            kotlin.Unit r13 = r14.eyd3OXAZgV(r1)
            if (r13 != r7) goto L_0x0123
            return r7
        L_0x0123:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L_0x0126:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C0292OooO0Oo.BsUTWEAMAI(float, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C0918OooOO0O DxDJysLV5r() {
        return this.scrollableState;
    }

    public final long HISPj7KHQ7(C0908OooO oooO, long j, eyd3OXAZgV eyd3oxazgv, int i) {
        long j2;
        C0908OooO oooO2 = oooO;
        long j3 = j;
        C8255OooO0o0.OooOOO0(oooO2, "$this$dispatchScroll");
        OooOOO oooOOO = this.overscrollEffect;
        if (oooOOO == null || !oooOOO.isEnabled()) {
            eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
            j2 = eyd3OXAZgV.Zero;
        } else {
            j2 = this.overscrollEffect.DxDJysLV5r(j3, eyd3oxazgv);
        }
        long SJowARcXwM = eyd3OXAZgV.SJowARcXwM(j3, j2);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.nestedScrollDispatcher.getValue();
        long SJowARcXwM2 = eyd3OXAZgV.SJowARcXwM(SJowARcXwM, hISPj7KHQ7.DxDJysLV5r(i, SJowARcXwM));
        long SJowARcXwM3 = SJowARcXwM(OooO0OO(oooO2.HISPj7KHQ7(OooO0O0(SJowARcXwM(SJowARcXwM2)))));
        long SJowARcXwM4 = eyd3OXAZgV.SJowARcXwM(SJowARcXwM2, SJowARcXwM3);
        long Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62(i, SJowARcXwM3, SJowARcXwM4);
        OooOOO oooOOO2 = this.overscrollEffect;
        if (oooOOO2 != null && oooOOO2.isEnabled()) {
            this.overscrollEffect.BsUTWEAMAI(SJowARcXwM2, eyd3OXAZgV.SJowARcXwM(SJowARcXwM4, Wja3o2vx62), eyd3oxazgv, i);
        }
        return SJowARcXwM4;
    }

    public final float OooO00o(long j) {
        return this.orientation == Orientation.Horizontal ? C1487OooO0Oo.Wja3o2vx62(j) : C1487OooO0Oo.eyd3OXAZgV(j);
    }

    public final float OooO0O0(long j) {
        return this.orientation == Orientation.Horizontal ? eyd3OXAZgV.R7N8DF4OVS(j) : eyd3OXAZgV.cWbN6pumKk(j);
    }

    public final long OooO0OO(float f) {
        if (f != 0.0f) {
            return this.orientation == Orientation.Horizontal ? Wja3o2vx62.BsUTWEAMAI(f, 0.0f) : Wja3o2vx62.BsUTWEAMAI(0.0f, f);
        }
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return eyd3OXAZgV.Zero;
    }

    public final long OooO0Oo(float f) {
        return this.orientation == Orientation.Horizontal ? C6887OooO0oo.eyd3OXAZgV(f, 0.0f) : C6887OooO0oo.eyd3OXAZgV(0.0f, f);
    }

    public final long OooO0o0(long j, float f) {
        return this.orientation == Orientation.Horizontal ? C6887OooO0oo.eyd3OXAZgV(f, C1487OooO0Oo.eyd3OXAZgV(j)) : C6887OooO0oo.eyd3OXAZgV(C1487OooO0Oo.Wja3o2vx62(j), f);
    }

    public final boolean OyIbF7L6XB() {
        if (!this.scrollableState.eyd3OXAZgV()) {
            OooOOO oooOOO = this.overscrollEffect;
            return oooOOO != null ? oooOOO.Wja3o2vx62() : false;
        }
    }

    public final long R7N8DF4OVS(long j) {
        return this.scrollableState.eyd3OXAZgV() ? eyd3OXAZgV.Zero : OooO0OO(cWbN6pumKk(this.scrollableState.Wja3o2vx62(cWbN6pumKk(OooO0O0(j)))));
    }

    public final long SJowARcXwM(long j) {
        return this.reverseDirection ? eyd3OXAZgV.OooO00o(j, -1.0f) : j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(long r12, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r12 = r0.L$0
            kotlin.jvm.internal.Ref$LongRef r12 = (kotlin.jvm.internal.Ref$LongRef) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0057
        L_0x002b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            kotlin.jvm.internal.Ref$LongRef r14 = new kotlin.jvm.internal.Ref$LongRef
            r14.<init>()
            r14.element = r12
            oOOO0O0O.OooooO0.OooOO0O r2 = r11.scrollableState
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 r10 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r14
            r7 = r12
            r4.<init>(r5, r6, r7, r9)
            r0.L$0 = r14
            r0.label = r3
            androidx.compose.foundation.MutatePriority r12 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r12 = r2.HISPj7KHQ7(r12, r10, r0)
            if (r12 != r1) goto L_0x0056
            return r1
        L_0x0056:
            r12 = r14
        L_0x0057:
            long r12 = r12.element
            oOOO0O0O.o000Ooo.OooO0Oo r14 = new oOOO0O0O.o000Ooo.OooO0Oo
            r14.<init>(r12)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C0292OooO0Oo.Wja3o2vx62(long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final float cWbN6pumKk(float f) {
        return this.reverseDirection ? f * ((float) -1) : f;
    }

    public final C0911OooO0OO eyd3OXAZgV() {
        return this.flingBehavior;
    }
}
