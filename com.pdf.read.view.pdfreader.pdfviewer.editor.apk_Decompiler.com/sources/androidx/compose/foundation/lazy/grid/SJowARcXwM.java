package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.DxDJysLV5r;
import androidx.compose.runtime.saveable.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OooooO0.C0918OooOO0O;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.Oooooo.C0999HISPj7KHQ7;
import oOOO0O0O.Oooooo.C1001OooO0Oo;
import oOOO0O0O.Oooooo.C1002OooO0o0;
import oOOO0O0O.Oooooo.C1004OooO0oo;
import oOOO0O0O.Oooooo.C1005OooOO0o;
import oOOO0O0O.Oooooo.C1012SJowARcXwM;
import oOOO0O0O.Oooooo.OooOOOO;
import oOOO0O0O.OoooooO.C1048OooO0O0;
import oOOO0O0O.OoooooO.C1049OooO0OO;
import oOOO0O0O.o0000OO.C1188OooOoOO;
import oOOO0O0O.o0000OO.C1190OooOoo0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1493eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM implements C0918OooOO0O {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final C1439BsUTWEAMAI Saver = HISPj7KHQ7.HISPj7KHQ7(LazyGridState$Companion$Saver$1.INSTANCE, LazyGridState$Companion$Saver$2.INSTANCE);
    private final androidx.compose.foundation.lazy.HISPj7KHQ7 awaitLayoutModifier;
    private boolean canScrollBackward;
    private boolean canScrollForward;
    private final BsUTWEAMAI currentLinePrefetchHandles;
    private final C3036Oooo0oO density$delegate;
    private final C0933OooO0OO internalInteractionSource = new C0934OooO0Oo();
    private final C3036Oooo0oO isVertical$delegate;
    private final C3036Oooo0oO layoutInfoState;
    private int lineToPrefetch;
    private int numMeasurePasses;
    private final C3036Oooo0oO placementAnimator$delegate;
    private final C3036Oooo0oO prefetchInfoRetriever$delegate;
    private final C1049OooO0OO prefetchState;
    private boolean prefetchingEnabled;
    private final C3036Oooo0oO remeasurement$delegate;
    private final C1190OooOoo0 remeasurementModifier;
    private final C1004OooO0oo scrollPosition;
    private float scrollToBeConsumed;
    private final C0918OooOO0O scrollableState;
    private final C3036Oooo0oO slotsPerLine$delegate;
    private boolean wasScrollingForward;

    /* JADX WARNING: type inference failed for: r0v7, types: [java.lang.Object, androidx.compose.foundation.lazy.HISPj7KHQ7] */
    public SJowARcXwM(int i, int i2) {
        this.scrollPosition = new C1004OooO0oo(i, i2);
        C0999HISPj7KHQ7 hISPj7KHQ7 = C0999HISPj7KHQ7.HISPj7KHQ7;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.layoutInfoState = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(hISPj7KHQ7, oooo00o);
        this.slotsPerLine$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(0, oooo00o);
        this.density$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(new C1493eyd3OXAZgV(1.0f, 1.0f), oooo00o);
        this.isVertical$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
        this.scrollableState = new DxDJysLV5r(new LazyGridState$scrollableState$1(this));
        this.prefetchingEnabled = true;
        this.lineToPrefetch = -1;
        this.currentLinePrefetchHandles = new BsUTWEAMAI(new C1048OooO0O0[16]);
        this.remeasurement$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.remeasurementModifier = new C1005OooOO0o(this, 0);
        this.awaitLayoutModifier = new Object();
        this.prefetchInfoRetriever$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(LazyGridState$prefetchInfoRetriever$2.INSTANCE, oooo00o);
        this.placementAnimator$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.prefetchState = new C1049OooO0OO();
    }

    public static final void BsUTWEAMAI(SJowARcXwM sJowARcXwM, C1188OooOoOO oooOoOO) {
        sJowARcXwM.remeasurement$delegate.setValue(oooOoOO);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0069 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(androidx.compose.foundation.MutatePriority r6, kotlin.jvm.functions.Function2 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0043
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x006a
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            java.lang.Object r6 = r0.L$2
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r6 = r0.L$1
            androidx.compose.foundation.MutatePriority r6 = (androidx.compose.foundation.MutatePriority) r6
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.lazy.grid.SJowARcXwM r2 = (androidx.compose.foundation.lazy.grid.SJowARcXwM) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0058
        L_0x0043:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            androidx.compose.foundation.lazy.HISPj7KHQ7 r8 = r5.awaitLayoutModifier
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r8.R7N8DF4OVS(r0)
            if (r8 != r1) goto L_0x0057
            return r1
        L_0x0057:
            r2 = r5
        L_0x0058:
            oOOO0O0O.OooooO0.OooOO0O r8 = r2.scrollableState
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r8.HISPj7KHQ7(r6, r7, r0)
            if (r6 != r1) goto L_0x006a
            return r1
        L_0x006a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.SJowARcXwM.HISPj7KHQ7(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void OooO(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<set-?>");
        this.density$delegate.setValue(wja3o2vx62);
    }

    public final int OooO00o() {
        return this.scrollPosition.HISPj7KHQ7();
    }

    public final int OooO0O0() {
        return this.scrollPosition.Wja3o2vx62();
    }

    public final C0933OooO0OO OooO0OO() {
        return this.internalInteractionSource;
    }

    public final C1001OooO0Oo OooO0Oo() {
        return (C1001OooO0Oo) this.layoutInfoState.getValue();
    }

    public final C1190OooOoo0 OooO0o() {
        return this.remeasurementModifier;
    }

    public final C1049OooO0OO OooO0o0() {
        return this.prefetchState;
    }

    public final float OooO0oO() {
        return this.scrollToBeConsumed;
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x011a A[LOOP:1: B:50:0x0118->B:51:0x011a, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float OooO0oo(float r12) {
        /*
            r11 = this;
            r0 = 0
            int r1 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x0009
            boolean r1 = r11.canScrollForward
            if (r1 == 0) goto L_0x0011
        L_0x0009:
            int r1 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x0012
            boolean r1 = r11.canScrollBackward
            if (r1 != 0) goto L_0x0012
        L_0x0011:
            return r0
        L_0x0012:
            float r1 = r11.scrollToBeConsumed
            float r1 = java.lang.Math.abs(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L_0x0151
            float r1 = r11.scrollToBeConsumed
            float r1 = r1 + r12
            r11.scrollToBeConsumed = r1
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L_0x0140
            float r1 = r11.scrollToBeConsumed
            oOOO0O0O.o00oO0o.Oooo0oO r3 = r11.remeasurement$delegate
            java.lang.Object r3 = r3.getValue()
            oOOO0O0O.o0000OO.OooOoOO r3 = (oOOO0O0O.o0000OO.C1188OooOoOO) r3
            if (r3 == 0) goto L_0x003c
            androidx.compose.ui.node.BsUTWEAMAI r3 = (androidx.compose.ui.node.BsUTWEAMAI) r3
            r3.OooOOOo()
        L_0x003c:
            boolean r3 = r11.prefetchingEnabled
            if (r3 == 0) goto L_0x0140
            float r4 = r11.scrollToBeConsumed
            float r1 = r1 - r4
            oOOO0O0O.OoooooO.OooO0OO r4 = r11.prefetchState
            if (r3 != 0) goto L_0x0049
            goto L_0x0140
        L_0x0049:
            oOOO0O0O.Oooooo.OooO0Oo r3 = r11.OooO0Oo()
            java.util.List r5 = r3.Wja3o2vx62()
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r6 = 1
            r5 = r5 ^ r6
            if (r5 == 0) goto L_0x0140
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r5 = 0
            if (r1 >= 0) goto L_0x0062
            r1 = r6
            goto L_0x0063
        L_0x0062:
            r1 = r5
        L_0x0063:
            if (r1 == 0) goto L_0x009b
            java.util.List r7 = r3.Wja3o2vx62()
            java.lang.Object r7 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r7)
            oOOO0O0O.Oooooo.R7N8DF4OVS r7 = (oOOO0O0O.Oooooo.C1011R7N8DF4OVS) r7
            oOOO0O0O.o00oO0o.Oooo0oO r8 = r11.isVertical$delegate
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            oOOO0O0O.Oooooo.OooO0o r7 = (oOOO0O0O.Oooooo.OooO0o) r7
            if (r8 == 0) goto L_0x0084
            int r7 = r7.OooO0o()
            goto L_0x0088
        L_0x0084:
            int r7 = r7.Wja3o2vx62()
        L_0x0088:
            int r7 = r7 + r6
            java.util.List r8 = r3.Wja3o2vx62()
            java.lang.Object r8 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r8)
            oOOO0O0O.Oooooo.R7N8DF4OVS r8 = (oOOO0O0O.Oooooo.C1011R7N8DF4OVS) r8
            oOOO0O0O.Oooooo.OooO0o r8 = (oOOO0O0O.Oooooo.OooO0o) r8
            int r8 = r8.R7N8DF4OVS()
            int r8 = r8 + r6
            goto L_0x00d1
        L_0x009b:
            java.util.List r7 = r3.Wja3o2vx62()
            java.lang.Object r7 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r7)
            oOOO0O0O.Oooooo.R7N8DF4OVS r7 = (oOOO0O0O.Oooooo.C1011R7N8DF4OVS) r7
            oOOO0O0O.o00oO0o.Oooo0oO r8 = r11.isVertical$delegate
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            oOOO0O0O.Oooooo.OooO0o r7 = (oOOO0O0O.Oooooo.OooO0o) r7
            if (r8 == 0) goto L_0x00ba
            int r7 = r7.OooO0o()
            goto L_0x00be
        L_0x00ba:
            int r7 = r7.Wja3o2vx62()
        L_0x00be:
            int r7 = r7 + -1
            java.util.List r8 = r3.Wja3o2vx62()
            java.lang.Object r8 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r8)
            oOOO0O0O.Oooooo.R7N8DF4OVS r8 = (oOOO0O0O.Oooooo.C1011R7N8DF4OVS) r8
            oOOO0O0O.Oooooo.OooO0o r8 = (oOOO0O0O.Oooooo.OooO0o) r8
            int r8 = r8.R7N8DF4OVS()
            int r8 = r8 - r6
        L_0x00d1:
            int r9 = r11.lineToPrefetch
            if (r7 == r9) goto L_0x0140
            if (r8 < 0) goto L_0x0140
            int r3 = r3.HISPj7KHQ7()
            if (r8 >= r3) goto L_0x0140
            boolean r3 = r11.wasScrollingForward
            if (r3 == r1) goto L_0x00f8
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r3 = r11.currentLinePrefetchHandles
            int r8 = r3.OooO0Oo()
            if (r8 <= 0) goto L_0x00f8
            java.lang.Object[] r3 = r3.OooO0OO()
            r9 = r5
        L_0x00ee:
            r10 = r3[r9]
            oOOO0O0O.OoooooO.OooO0O0 r10 = (oOOO0O0O.OoooooO.C1048OooO0O0) r10
            r10.cancel()
            int r9 = r9 + r6
            if (r9 < r8) goto L_0x00ee
        L_0x00f8:
            r11.wasScrollingForward = r1
            r11.lineToPrefetch = r7
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r1 = r11.currentLinePrefetchHandles
            r1.SJowARcXwM()
            oOOO0O0O.o00oO0o.Oooo0oO r1 = r11.prefetchInfoRetriever$delegate
            java.lang.Object r1 = r1.getValue()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            oOOO0O0O.Oooooo.OooOOOo r3 = new oOOO0O0O.Oooooo.OooOOOo
            r3.<init>(r7)
            java.lang.Object r1 = r1.invoke(r3)
            java.util.List r1 = (java.util.List) r1
            int r3 = r1.size()
        L_0x0118:
            if (r5 >= r3) goto L_0x0140
            java.lang.Object r6 = r1.get(r5)
            kotlin.Pair r6 = (kotlin.Pair) r6
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r7 = r11.currentLinePrefetchHandles
            java.lang.Object r8 = r6.getFirst()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Object r6 = r6.getSecond()
            oOOO0O0O.o000Ooo.HISPj7KHQ7 r6 = (oOOO0O0O.o000Ooo.C1483HISPj7KHQ7) r6
            long r9 = r6.OooO0Oo()
            oOOO0O0O.OoooooO.OooO0O0 r6 = r4.HISPj7KHQ7(r8, r9)
            r7.Wja3o2vx62(r6)
            int r5 = r5 + 1
            goto L_0x0118
        L_0x0140:
            float r1 = r11.scrollToBeConsumed
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L_0x014b
            return r12
        L_0x014b:
            float r1 = r11.scrollToBeConsumed
            float r12 = r12 - r1
            r11.scrollToBeConsumed = r0
            return r12
        L_0x0151:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "entered drag with non-zero pending scroll: "
            r12.<init>(r0)
            float r0 = r11.scrollToBeConsumed
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r12 = r12.toString()
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.SJowARcXwM.OooO0oo(float):float");
    }

    public final void OooOO0(HISPj7KHQ7 hISPj7KHQ7) {
        this.placementAnimator$delegate.setValue(hISPj7KHQ7);
    }

    public final void OooOO0O(Function1 function1) {
        this.prefetchInfoRetriever$delegate.setValue(function1);
    }

    public final void OooOO0o(int i) {
        this.slotsPerLine$delegate.setValue(Integer.valueOf(i));
    }

    public final void OooOOO(int i, int i2) {
        this.scrollPosition.eyd3OXAZgV(i, i2);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.placementAnimator$delegate.getValue();
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.DxDJysLV5r();
        }
        C1188OooOoOO oooOoOO = (C1188OooOoOO) this.remeasurement$delegate.getValue();
        if (oooOoOO != null) {
            ((androidx.compose.ui.node.BsUTWEAMAI) oooOoOO).OooOOOo();
        }
    }

    public final void OooOOO0(boolean z) {
        this.isVertical$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooOOOO(C1012SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "itemProvider");
        this.scrollPosition.R7N8DF4OVS(sJowARcXwM);
    }

    public final C1491Wja3o2vx62 OyIbF7L6XB() {
        return (C1491Wja3o2vx62) this.density$delegate.getValue();
    }

    public final void R7N8DF4OVS(C1002OooO0o0 oooO0o0) {
        this.scrollPosition.BsUTWEAMAI(oooO0o0);
        this.scrollToBeConsumed -= oooO0o0.R7N8DF4OVS();
        this.layoutInfoState.setValue(oooO0o0);
        this.canScrollForward = oooO0o0.BsUTWEAMAI();
        OooOOOO cWbN6pumKk = oooO0o0.cWbN6pumKk();
        boolean z = false;
        if (!((cWbN6pumKk != null ? cWbN6pumKk.HISPj7KHQ7() : 0) == 0 && oooO0o0.SJowARcXwM() == 0)) {
            z = true;
        }
        this.canScrollBackward = z;
        this.numMeasurePasses++;
    }

    public final boolean SJowARcXwM() {
        return this.canScrollForward;
    }

    public final float Wja3o2vx62(float f) {
        return this.scrollableState.Wja3o2vx62(f);
    }

    public final androidx.compose.foundation.lazy.HISPj7KHQ7 cWbN6pumKk() {
        return this.awaitLayoutModifier;
    }

    public final boolean eyd3OXAZgV() {
        return this.scrollableState.eyd3OXAZgV();
    }
}
