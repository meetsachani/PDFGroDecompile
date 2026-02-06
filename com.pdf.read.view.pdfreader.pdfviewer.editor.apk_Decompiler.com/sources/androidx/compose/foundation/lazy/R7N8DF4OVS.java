package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.DxDJysLV5r;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.saveable.HISPj7KHQ7;
import oOOO0O0O.OooooO0.C0918OooOO0O;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.Oooooo.C1005OooOO0o;
import oOOO0O0O.Oooooo0.C1021OooO0O0;
import oOOO0O0O.Oooooo0.C1023OooO0Oo;
import oOOO0O0O.Oooooo0.C1024OooO0o;
import oOOO0O0O.Oooooo0.C1026OooO0oO;
import oOOO0O0O.Oooooo0.C1029OooOO0O;
import oOOO0O0O.Oooooo0.C1031OooOOO;
import oOOO0O0O.Oooooo0.C1041Wja3o2vx62;
import oOOO0O0O.OoooooO.C1048OooO0O0;
import oOOO0O0O.OoooooO.C1049OooO0OO;
import oOOO0O0O.o0000OO.C1188OooOoOO;
import oOOO0O0O.o0000OO.C1190OooOoo0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1493eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class R7N8DF4OVS implements C0918OooOO0O {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final C1439BsUTWEAMAI Saver = HISPj7KHQ7.HISPj7KHQ7(LazyListState$Companion$Saver$1.INSTANCE, LazyListState$Companion$Saver$2.INSTANCE);
    private final HISPj7KHQ7 awaitLayoutModifier;
    private boolean canScrollBackward;
    private boolean canScrollForward;
    private C1048OooO0O0 currentPrefetchHandle;
    private final C3036Oooo0oO density$delegate;
    private int indexToPrefetch;
    private final C0933OooO0OO internalInteractionSource = new C0934OooO0Oo();
    private final C3036Oooo0oO layoutInfoState;
    private int numMeasurePasses;
    private final C3036Oooo0oO placementAnimator$delegate;
    private final C1049OooO0OO prefetchState;
    private boolean prefetchingEnabled;
    private final C3036Oooo0oO premeasureConstraints$delegate;
    private final C3036Oooo0oO remeasurement$delegate;
    private final C1190OooOoo0 remeasurementModifier;
    private final C1031OooOOO scrollPosition;
    private float scrollToBeConsumed;
    private final C0918OooOO0O scrollableState;
    private boolean wasScrollingForward;

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, androidx.compose.foundation.lazy.HISPj7KHQ7] */
    public R7N8DF4OVS(int i, int i2) {
        this.scrollPosition = new C1031OooOOO(i, i2);
        C1041Wja3o2vx62 wja3o2vx62 = C1041Wja3o2vx62.HISPj7KHQ7;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.layoutInfoState = BsUTWEAMAI.cWbN6pumKk(wja3o2vx62, oooo00o);
        this.density$delegate = BsUTWEAMAI.cWbN6pumKk(new C1493eyd3OXAZgV(1.0f, 1.0f), oooo00o);
        this.scrollableState = new DxDJysLV5r(new LazyListState$scrollableState$1(this));
        this.prefetchingEnabled = true;
        this.indexToPrefetch = -1;
        this.remeasurement$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.remeasurementModifier = new C1005OooOO0o(this, 1);
        this.awaitLayoutModifier = new Object();
        this.placementAnimator$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.premeasureConstraints$delegate = BsUTWEAMAI.cWbN6pumKk(new C1483HISPj7KHQ7(C8275HISPj7KHQ7.Wja3o2vx62(0, 0, 15)), oooo00o);
        this.prefetchState = new C1049OooO0OO();
    }

    public static final void BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs, C1188OooOoOO oooOoOO) {
        r7n8df4ovs.remeasurement$delegate.setValue(oooOoOO);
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.LazyListState$scroll$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = (androidx.compose.foundation.lazy.LazyListState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = new androidx.compose.foundation.lazy.LazyListState$scroll$1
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
            androidx.compose.foundation.lazy.R7N8DF4OVS r2 = (androidx.compose.foundation.lazy.R7N8DF4OVS) r2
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.R7N8DF4OVS.HISPj7KHQ7(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final float OooO(float f) {
        C1048OooO0O0 oooO0O0;
        if ((f < 0.0f && !this.canScrollForward) || (f > 0.0f && !this.canScrollBackward)) {
            return 0.0f;
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            float f2 = this.scrollToBeConsumed + f;
            this.scrollToBeConsumed = f2;
            if (Math.abs(f2) > 0.5f) {
                float f3 = this.scrollToBeConsumed;
                C1188OooOoOO OooO0o = OooO0o();
                if (OooO0o != null) {
                    ((androidx.compose.ui.node.BsUTWEAMAI) OooO0o).OooOOOo();
                }
                boolean z = this.prefetchingEnabled;
                if (z) {
                    float f4 = f3 - this.scrollToBeConsumed;
                    if (z) {
                        C1024OooO0o OooO0Oo = OooO0Oo();
                        if (!OooO0Oo.Wja3o2vx62().isEmpty()) {
                            boolean z2 = f4 < 0.0f;
                            int eyd3OXAZgV = z2 ? ((C1029OooOO0O) ((C1021OooO0O0) OooOO0.o000OO(OooO0Oo.Wja3o2vx62()))).eyd3OXAZgV() + 1 : ((C1029OooOO0O) ((C1021OooO0O0) OooOO0.o00000oO(OooO0Oo.Wja3o2vx62()))).eyd3OXAZgV() - 1;
                            if (eyd3OXAZgV != this.indexToPrefetch && eyd3OXAZgV >= 0 && eyd3OXAZgV < OooO0Oo.HISPj7KHQ7()) {
                                if (!(this.wasScrollingForward == z2 || (oooO0O0 = this.currentPrefetchHandle) == null)) {
                                    oooO0O0.cancel();
                                }
                                this.wasScrollingForward = z2;
                                this.indexToPrefetch = eyd3OXAZgV;
                                this.currentPrefetchHandle = this.prefetchState.HISPj7KHQ7(eyd3OXAZgV, ((C1483HISPj7KHQ7) this.premeasureConstraints$delegate.getValue()).OooO0Oo());
                            }
                        }
                    }
                }
            }
            if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
                return f;
            }
            float f5 = f - this.scrollToBeConsumed;
            this.scrollToBeConsumed = 0.0f;
            return f5;
        }
        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.scrollToBeConsumed).toString());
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

    public final C1024OooO0o OooO0Oo() {
        return (C1024OooO0o) this.layoutInfoState.getValue();
    }

    public final C1188OooOoOO OooO0o() {
        return (C1188OooOoOO) this.remeasurement$delegate.getValue();
    }

    public final C1049OooO0OO OooO0o0() {
        return this.prefetchState;
    }

    public final C1190OooOoo0 OooO0oO() {
        return this.remeasurementModifier;
    }

    public final float OooO0oo() {
        return this.scrollToBeConsumed;
    }

    public final void OooOO0(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<set-?>");
        this.density$delegate.setValue(wja3o2vx62);
    }

    public final void OooOO0O(eyd3OXAZgV eyd3oxazgv) {
        this.placementAnimator$delegate.setValue(eyd3oxazgv);
    }

    public final void OooOO0o(long j) {
        this.premeasureConstraints$delegate.setValue(new C1483HISPj7KHQ7(j));
    }

    public final void OooOOO(C1023OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "itemProvider");
        this.scrollPosition.R7N8DF4OVS(oooO0Oo);
    }

    public final void OooOOO0(int i, int i2) {
        this.scrollPosition.eyd3OXAZgV(i, i2);
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.placementAnimator$delegate.getValue();
        if (eyd3oxazgv != null) {
            eyd3oxazgv.DxDJysLV5r();
        }
        C1188OooOoOO OooO0o = OooO0o();
        if (OooO0o != null) {
            ((androidx.compose.ui.node.BsUTWEAMAI) OooO0o).OooOOOo();
        }
    }

    public final C1491Wja3o2vx62 OyIbF7L6XB() {
        return (C1491Wja3o2vx62) this.density$delegate.getValue();
    }

    public final void R7N8DF4OVS(C1026OooO0oO oooO0oO) {
        this.scrollPosition.BsUTWEAMAI(oooO0oO);
        this.scrollToBeConsumed -= oooO0oO.R7N8DF4OVS();
        this.layoutInfoState.setValue(oooO0oO);
        this.canScrollForward = oooO0oO.BsUTWEAMAI();
        oooO0oO.cWbN6pumKk();
        boolean z = false;
        if (oooO0oO.SJowARcXwM() != 0) {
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

    public final HISPj7KHQ7 cWbN6pumKk() {
        return this.awaitLayoutModifier;
    }

    public final boolean eyd3OXAZgV() {
        return this.scrollableState.eyd3OXAZgV();
    }
}
