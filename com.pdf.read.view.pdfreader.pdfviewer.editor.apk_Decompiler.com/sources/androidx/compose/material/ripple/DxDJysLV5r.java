package androidx.compose.material.ripple;

import androidx.compose.animation.core.HISPj7KHQ7;
import androidx.compose.runtime.BsUTWEAMAI;
import com.artifex.sonui.editor.R;
import kotlin.Unit;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooOO0;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1284OyIbF7L6XB;
import oOOO0O0O.o0000Ooo.C1285R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;

public final class DxDJysLV5r {
    /* access modifiers changed from: private */
    public final HISPj7KHQ7 animatedAlpha = SJowARcXwM.Wja3o2vx62(0.0f);
    /* access modifiers changed from: private */
    public final HISPj7KHQ7 animatedCenterPercent = SJowARcXwM.Wja3o2vx62(0.0f);
    /* access modifiers changed from: private */
    public final HISPj7KHQ7 animatedRadiusPercent = SJowARcXwM.Wja3o2vx62(0.0f);
    private final boolean bounded;
    private final C3036Oooo0oO finishRequested$delegate;
    private final C8345OooO finishSignalDeferred;
    private final C3036Oooo0oO finishedFadingIn$delegate;
    private eyd3OXAZgV origin;
    private final float radius;
    private Float startRadius;
    private eyd3OXAZgV targetCenter;
    private Float targetRadius;

    /* JADX WARNING: type inference failed for: r1v3, types: [kotlinx.coroutines.OyIbF7L6XB, oOOO0O0O.oO0oOoO0.OooO] */
    public DxDJysLV5r(eyd3OXAZgV eyd3oxazgv, float f, boolean z) {
        this.origin = eyd3oxazgv;
        this.radius = f;
        this.bounded = z;
        ? oyIbF7L6XB = new OyIbF7L6XB(true);
        oyIbF7L6XB.OoooO0O((C8395OoooOoO) null);
        this.finishSignalDeferred = oyIbF7L6XB;
        Boolean bool = Boolean.FALSE;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.finishedFadingIn$delegate = BsUTWEAMAI.cWbN6pumKk(bool, oooo00o);
        this.finishRequested$delegate = BsUTWEAMAI.cWbN6pumKk(bool, oooo00o);
    }

    public final void BsUTWEAMAI(C1200OooO0oO oooO0oO, long j) {
        C1200OooO0oO oooO0oO2 = oooO0oO;
        if (this.startRadius == null) {
            long SJowARcXwM = oooO0oO.SJowARcXwM();
            int i = oOOO0O0O.oo000o.DxDJysLV5r.HISPj7KHQ7;
            this.startRadius = Float.valueOf(Math.max(R7N8DF4OVS.cWbN6pumKk(SJowARcXwM), R7N8DF4OVS.BsUTWEAMAI(SJowARcXwM)) * 0.3f);
        }
        if (this.targetRadius == null) {
            this.targetRadius = Float.isNaN(this.radius) ? Float.valueOf(oOOO0O0O.oo000o.DxDJysLV5r.HISPj7KHQ7(oooO0oO2, this.bounded, oooO0oO.SJowARcXwM())) : Float.valueOf(oooO0oO2.Oooo(this.radius));
        }
        if (this.origin == null) {
            this.origin = new eyd3OXAZgV(oooO0oO.OoooOOO());
        }
        if (this.targetCenter == null) {
            this.targetCenter = new eyd3OXAZgV(Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM()) / 2.0f, R7N8DF4OVS.BsUTWEAMAI(oooO0oO.SJowARcXwM()) / 2.0f));
        }
        float floatValue = (!((Boolean) this.finishRequested$delegate.getValue()).booleanValue() || ((Boolean) this.finishedFadingIn$delegate.getValue()).booleanValue()) ? ((Number) this.animatedAlpha.OooO00o()).floatValue() : 1.0f;
        Float f = this.startRadius;
        C8255OooO0o0.OooOO0(f);
        float floatValue2 = f.floatValue();
        Float f2 = this.targetRadius;
        C8255OooO0o0.OooOO0(f2);
        float Oooo0 = C3595DxDJysLV5r.Oooo0(floatValue2, f2.floatValue(), ((Number) this.animatedRadiusPercent.OooO00o()).floatValue());
        eyd3OXAZgV eyd3oxazgv = this.origin;
        C8255OooO0o0.OooOO0(eyd3oxazgv);
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(eyd3oxazgv.OooO0OO());
        eyd3OXAZgV eyd3oxazgv2 = this.targetCenter;
        C8255OooO0o0.OooOO0(eyd3oxazgv2);
        float Oooo02 = C3595DxDJysLV5r.Oooo0(R7N8DF4OVS, eyd3OXAZgV.R7N8DF4OVS(eyd3oxazgv2.OooO0OO()), ((Number) this.animatedCenterPercent.OooO00o()).floatValue());
        eyd3OXAZgV eyd3oxazgv3 = this.origin;
        C8255OooO0o0.OooOO0(eyd3oxazgv3);
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(eyd3oxazgv3.OooO0OO());
        eyd3OXAZgV eyd3oxazgv4 = this.targetCenter;
        C8255OooO0o0.OooOO0(eyd3oxazgv4);
        long BsUTWEAMAI = Wja3o2vx62.BsUTWEAMAI(Oooo02, C3595DxDJysLV5r.Oooo0(cWbN6pumKk, eyd3OXAZgV.cWbN6pumKk(eyd3oxazgv4.OooO0OO()), ((Number) this.animatedCenterPercent.OooO00o()).floatValue()));
        long OyIbF7L6XB = OooOO0O.OyIbF7L6XB(j, OooOO0O.OooO0O0(j) * floatValue);
        if (this.bounded) {
            float cWbN6pumKk2 = R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM());
            float BsUTWEAMAI2 = R7N8DF4OVS.BsUTWEAMAI(oooO0oO.SJowARcXwM());
            int Wja3o2vx62 = OooOO0.Intersect;
            C1287Wja3o2vx62 wja3o2vx62 = (C1287Wja3o2vx62) oooO0oO.OoooO0();
            long Wja3o2vx622 = wja3o2vx62.Wja3o2vx62();
            wja3o2vx62.HISPj7KHQ7().OooO0OO();
            ((C1287Wja3o2vx62) ((C1285R7N8DF4OVS) ((com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) wja3o2vx62.eyd3OXAZgV()).o0000OO)).HISPj7KHQ7().R7N8DF4OVS(0.0f, 0.0f, cWbN6pumKk2, BsUTWEAMAI2, Wja3o2vx62);
            C1286SJowARcXwM.OooO0o0(oooO0oO, OyIbF7L6XB, Oooo0, BsUTWEAMAI, (C1284OyIbF7L6XB) null, R.styleable.AppCompatTheme_windowNoTitle);
            wja3o2vx62.HISPj7KHQ7().OyIbF7L6XB();
            wja3o2vx62.DxDJysLV5r(Wja3o2vx622);
            return;
        }
        C1286SJowARcXwM.OooO0o0(oooO0oO, OyIbF7L6XB, Oooo0, BsUTWEAMAI, (C1284OyIbF7L6XB) null, R.styleable.AppCompatTheme_windowNoTitle);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0074 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object DxDJysLV5r(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.material.ripple.RippleAnimation$animate$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = (androidx.compose.material.ripple.RippleAnimation$animate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = new androidx.compose.material.ripple.RippleAnimation$animate$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0046
            if (r2 == r5) goto L_0x003e
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x008d
        L_0x002e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0036:
            java.lang.Object r2 = r0.L$0
            androidx.compose.material.ripple.DxDJysLV5r r2 = (androidx.compose.material.ripple.DxDJysLV5r) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0075
        L_0x003e:
            java.lang.Object r2 = r0.L$0
            androidx.compose.material.ripple.DxDJysLV5r r2 = (androidx.compose.material.ripple.DxDJysLV5r) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x005f
        L_0x0046:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r7
            r0.label = r5
            androidx.compose.material.ripple.RippleAnimation$fadeIn$2 r8 = new androidx.compose.material.ripple.RippleAnimation$fadeIn$2
            r8.<init>(r7, r6)
            java.lang.Object r8 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo0O(r8, r0)
            if (r8 != r1) goto L_0x0059
            goto L_0x005b
        L_0x0059:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L_0x005b:
            if (r8 != r1) goto L_0x005e
            return r1
        L_0x005e:
            r2 = r7
        L_0x005f:
            oOOO0O0O.o00oO0o.Oooo0oO r8 = r2.finishedFadingIn$delegate
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r8.setValue(r5)
            oOOO0O0O.oO0oOoO0.OooO r8 = r2.finishSignalDeferred
            r0.L$0 = r2
            r0.label = r4
            oOOO0O0O.oO0oOoO0.OooOO0 r8 = (oOOO0O0O.oO0oOoO0.C8354OooOO0) r8
            java.lang.Object r8 = r8.OooOOo0(r0)
            if (r8 != r1) goto L_0x0075
            return r1
        L_0x0075:
            r0.L$0 = r6
            r0.label = r3
            r2.getClass()
            androidx.compose.material.ripple.RippleAnimation$fadeOut$2 r8 = new androidx.compose.material.ripple.RippleAnimation$fadeOut$2
            r8.<init>(r2, r6)
            java.lang.Object r8 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo0O(r8, r0)
            if (r8 != r1) goto L_0x0088
            goto L_0x008a
        L_0x0088:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L_0x008a:
            if (r8 != r1) goto L_0x008d
            return r1
        L_0x008d:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.DxDJysLV5r.DxDJysLV5r(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void R7N8DF4OVS() {
        this.finishRequested$delegate.setValue(Boolean.TRUE);
        ((C8354OooOO0) this.finishSignalDeferred).OoooOOO(Unit.INSTANCE);
    }
}
