package androidx.compose.foundation.layout;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import java.util.concurrent.CancellationException;
import oOOO0O0O.Oooo0O0.C0614eyd3OXAZgV;
import oOOO0O0O.OooooOo.C0983Oooo0O0;
import oOOO0O0O.OooooOo.C0994Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000O0O.HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1487OooO0Oo;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooOOO0 implements HISPj7KHQ7, WindowInsetsAnimationControlListener {
    /* access modifiers changed from: private */
    public WindowInsetsAnimationController animationController;
    /* access modifiers changed from: private */
    public C8395OoooOoO animationJob;
    private final CancellationSignal cancellationSignal = new CancellationSignal();
    private C8346OooO00o continuation;
    private final C1491Wja3o2vx62 density;
    private boolean isControllerRequested;
    private float partialConsumption;
    private final C0983Oooo0O0 sideCalculator;
    private final View view;
    private final C0994Wja3o2vx62 windowInsets;

    public OooOOO0(C0994Wja3o2vx62 wja3o2vx62, View view2, C0983Oooo0O0 oooo0O0, C1491Wja3o2vx62 wja3o2vx622) {
        C8255OooO0o0.OooOOO0(view2, "view");
        C8255OooO0o0.OooOOO0(oooo0O0, "sideCalculator");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "density");
        this.windowInsets = wja3o2vx62;
        this.view = view2;
        this.sideCalculator = oooo0O0;
        this.density = wja3o2vx622;
    }

    public static final void HISPj7KHQ7(OooOOO0 oooOOO0, float f) {
        WindowInsetsAnimationController windowInsetsAnimationController = oooOOO0.animationController;
        if (windowInsetsAnimationController != null) {
            Insets cWbN6pumKk = windowInsetsAnimationController.getCurrentInsets();
            C8255OooO0o0.OooOO0o(cWbN6pumKk, "it.currentInsets");
            windowInsetsAnimationController.setInsetsAndAlpha(oooOOO0.sideCalculator.Wja3o2vx62(cWbN6pumKk, C8275HISPj7KHQ7.OoooOO0(f)), 1.0f, 0.0f);
        }
    }

    public final void BsUTWEAMAI() {
        WindowInsetsAnimationController windowInsetsAnimationController;
        WindowInsetsAnimationController windowInsetsAnimationController2 = this.animationController;
        if (!(windowInsetsAnimationController2 == null || !windowInsetsAnimationController2.isReady() || (windowInsetsAnimationController = this.animationController) == null)) {
            windowInsetsAnimationController.finish(this.windowInsets.cWbN6pumKk());
        }
        this.animationController = null;
        C8346OooO00o oooO00o = this.continuation;
        if (oooO00o != null) {
            oooO00o.OooOO0O(WindowInsetsNestedScrollConnection$animationEnded$1.INSTANCE, (Object) null);
        }
        this.continuation = null;
        C8395OoooOoO ooooOoO = this.animationJob;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
        this.animationJob = null;
        this.partialConsumption = 0.0f;
        this.isControllerRequested = false;
    }

    public final void OooO00o() {
        if (!this.isControllerRequested) {
            this.isControllerRequested = true;
            WindowInsetsController OooO0Oo = this.view.getWindowInsetsController();
            if (OooO0Oo != null) {
                OooO0Oo.controlWindowInsetsAnimation(this.windowInsets.R7N8DF4OVS(), -1, (Interpolator) null, this.cancellationSignal, C0614eyd3OXAZgV.OooO0O0(this));
            }
        }
    }

    public final Object OooO0O0(long j, C9872eyd3OXAZgV eyd3oxazgv) {
        return OyIbF7L6XB(j, C6676OooO0o.Oooo0o(this.sideCalculator.HISPj7KHQ7(C1487OooO0Oo.Wja3o2vx62(j), C1487OooO0Oo.eyd3OXAZgV(j)), 0.0f), false, eyd3oxazgv);
    }

    public final long OooO0OO(long j, float f) {
        C8395OoooOoO ooooOoO = this.animationJob;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
            this.animationJob = null;
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.animationController;
        if (f != 0.0f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (!(this.windowInsets.cWbN6pumKk() == (i > 0) && windowInsetsAnimationController == null)) {
                if (windowInsetsAnimationController == null) {
                    this.partialConsumption = 0.0f;
                    OooO00o();
                    return this.sideCalculator.DxDJysLV5r(j);
                }
                C0983Oooo0O0 oooo0O0 = this.sideCalculator;
                Insets OooOOo = windowInsetsAnimationController.getHiddenStateInsets();
                C8255OooO0o0.OooOO0o(OooOOo, "animationController.hiddenStateInsets");
                int eyd3OXAZgV = oooo0O0.eyd3OXAZgV(OooOOo);
                C0983Oooo0O0 oooo0O02 = this.sideCalculator;
                Insets OooOo0 = windowInsetsAnimationController.getShownStateInsets();
                C8255OooO0o0.OooOO0o(OooOo0, "animationController.shownStateInsets");
                int eyd3OXAZgV2 = oooo0O02.eyd3OXAZgV(OooOo0);
                Insets cWbN6pumKk = windowInsetsAnimationController.getCurrentInsets();
                C8255OooO0o0.OooOO0o(cWbN6pumKk, "animationController.currentInsets");
                int eyd3OXAZgV3 = this.sideCalculator.eyd3OXAZgV(cWbN6pumKk);
                if (eyd3OXAZgV3 == (i > 0 ? eyd3OXAZgV2 : eyd3OXAZgV)) {
                    this.partialConsumption = 0.0f;
                    return eyd3OXAZgV.Zero;
                }
                float f2 = ((float) eyd3OXAZgV3) + f + this.partialConsumption;
                int OoooO00 = C6676OooO0o.OoooO00(C8275HISPj7KHQ7.OoooOO0(f2), eyd3OXAZgV, eyd3OXAZgV2);
                this.partialConsumption = f2 - ((float) C8275HISPj7KHQ7.OoooOO0(f2));
                if (OoooO00 != eyd3OXAZgV3) {
                    windowInsetsAnimationController.setInsetsAndAlpha(this.sideCalculator.Wja3o2vx62(cWbN6pumKk, OoooO00), 1.0f, 0.0f);
                }
                return this.sideCalculator.DxDJysLV5r(j);
            }
        }
        return eyd3OXAZgV.Zero;
    }

    public final long OooO0Oo(int i, long j, long j2) {
        return OooO0OO(j2, C6676OooO0o.Oooo0o0(this.sideCalculator.HISPj7KHQ7(eyd3OXAZgV.R7N8DF4OVS(j2), eyd3OXAZgV.cWbN6pumKk(j2)), 0.0f));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OyIbF7L6XB(long r26, float r28, boolean r29, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r30) {
        /*
            r25 = this;
            r0 = r25
            r1 = r28
            r2 = r29
            r3 = r30
            boolean r4 = r3 instanceof androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1
            if (r4 == 0) goto L_0x001b
            r4 = r3
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1 r4 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.label = r5
            goto L_0x0020
        L_0x001b:
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1 r4 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1
            r4.<init>(r0, r3)
        L_0x0020:
            java.lang.Object r3 = r4.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r6 = r4.label
            r7 = 0
            r8 = 3
            r9 = 2
            r10 = 0
            r11 = 1
            if (r6 == 0) goto L_0x0061
            if (r6 == r11) goto L_0x0055
            if (r6 == r9) goto L_0x0046
            if (r6 != r8) goto L_0x003e
            long r1 = r4.J$0
            java.lang.Object r4 = r4.L$0
            androidx.compose.foundation.layout.OooOOO0 r4 = (androidx.compose.foundation.layout.OooOOO0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            goto L_0x0168
        L_0x003e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0046:
            long r1 = r4.J$0
            java.lang.Object r5 = r4.L$1
            kotlin.jvm.internal.Ref$FloatRef r5 = (kotlin.jvm.internal.Ref$FloatRef) r5
            java.lang.Object r4 = r4.L$0
            androidx.compose.foundation.layout.OooOOO0 r4 = (androidx.compose.foundation.layout.OooOOO0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            goto L_0x01a4
        L_0x0055:
            float r1 = r4.F$0
            long r12 = r4.J$0
            java.lang.Object r2 = r4.L$0
            androidx.compose.foundation.layout.OooOOO0 r2 = (androidx.compose.foundation.layout.OooOOO0) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            goto L_0x00b4
        L_0x0061:
            kotlin.Wja3o2vx62.Wja3o2vx62(r3)
            oOOO0O0O.oO0oOoO0.OoooOoO r3 = r0.animationJob
            if (r3 == 0) goto L_0x006b
            r3.Wja3o2vx62(r7)
        L_0x006b:
            r0.animationJob = r7
            r0.partialConsumption = r10
            int r3 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r3 != 0) goto L_0x0075
            if (r2 == 0) goto L_0x0081
        L_0x0075:
            android.view.WindowInsetsAnimationController r3 = r0.animationController
            if (r3 != 0) goto L_0x008b
            oOOO0O0O.OooooOo.Wja3o2vx62 r3 = r0.windowInsets
            boolean r3 = r3.cWbN6pumKk()
            if (r3 != r2) goto L_0x008b
        L_0x0081:
            long r1 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Zero
            oOOO0O0O.o000Ooo.OooO0Oo r3 = new oOOO0O0O.o000Ooo.OooO0Oo
            r3.<init>(r1)
            return r3
        L_0x008b:
            r4.L$0 = r0
            r2 = r26
            r4.J$0 = r2
            r4.F$0 = r1
            r4.label = r11
            android.view.WindowInsetsAnimationController r6 = r0.animationController
            if (r6 != 0) goto L_0x00ae
            oOOO0O0O.oO0oOoO0.OooO0O0 r6 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r12 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r4)
            r6.<init>(r11, r12)
            r6.OooOO0()
            r0.continuation = r6
            r25.OooO00o()
            java.lang.Object r6 = r6.OooO()
        L_0x00ae:
            if (r6 != r5) goto L_0x00b1
            return r5
        L_0x00b1:
            r12 = r2
            r3 = r6
            r2 = r0
        L_0x00b4:
            android.view.WindowInsetsAnimationController r3 = oOOO0O0O.Oooo0O0.C0614eyd3OXAZgV.OooO0OO(r3)
            if (r3 != 0) goto L_0x00c4
            long r1 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Zero
            oOOO0O0O.o000Ooo.OooO0Oo r3 = new oOOO0O0O.o000Ooo.OooO0Oo
            r3.<init>(r1)
            return r3
        L_0x00c4:
            oOOO0O0O.OooooOo.Oooo0O0 r6 = r2.sideCalculator
            android.graphics.Insets r14 = r3.getHiddenStateInsets()
            java.lang.String r15 = "animationController.hiddenStateInsets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r15)
            int r6 = r6.eyd3OXAZgV(r14)
            oOOO0O0O.OooooOo.Oooo0O0 r14 = r2.sideCalculator
            android.graphics.Insets r15 = r3.getShownStateInsets()
            java.lang.String r11 = "animationController.shownStateInsets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r15, r11)
            int r11 = r14.eyd3OXAZgV(r15)
            android.graphics.Insets r14 = r3.getCurrentInsets()
            java.lang.String r15 = "animationController.currentInsets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r15)
            oOOO0O0O.OooooOo.Oooo0O0 r15 = r2.sideCalculator
            int r15 = r15.eyd3OXAZgV(r14)
            int r14 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            r16 = 0
            if (r14 > 0) goto L_0x00f9
            if (r15 == r6) goto L_0x00ff
        L_0x00f9:
            int r14 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r14 < 0) goto L_0x0114
            if (r15 != r11) goto L_0x0114
        L_0x00ff:
            if (r15 != r11) goto L_0x0103
            r11 = 1
            goto L_0x0105
        L_0x0103:
            r11 = r16
        L_0x0105:
            r3.finish(r11)
            r2.animationController = r7
            long r1 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Zero
            oOOO0O0O.o000Ooo.OooO0Oo r3 = new oOOO0O0O.o000Ooo.OooO0Oo
            r3.<init>(r1)
            return r3
        L_0x0114:
            oOOO0O0O.OooooOo.Oooo0OO r7 = new oOOO0O0O.OooooOo.Oooo0OO
            oOOO0O0O.o000Ooo.Wja3o2vx62 r14 = r2.density
            r7.<init>(r14)
            float r14 = (float) r15
            float r17 = r7.BsUTWEAMAI(r1)
            float r17 = r17 + r14
            float r14 = (float) r6
            float r18 = r17 - r14
            int r9 = r11 - r6
            float r9 = (float) r9
            float r18 = r18 / r9
            r9 = 1056964608(0x3f000000, float:0.5)
            int r9 = (r18 > r9 ? 1 : (r18 == r9 ? 0 : -1))
            if (r9 <= 0) goto L_0x0133
            r23 = 1
            goto L_0x0135
        L_0x0133:
            r23 = r16
        L_0x0135:
            if (r23 == 0) goto L_0x0139
            r9 = r11
            goto L_0x013a
        L_0x0139:
            r9 = r6
        L_0x013a:
            float r10 = (float) r11
            int r10 = (r17 > r10 ? 1 : (r17 == r10 ? 0 : -1))
            if (r10 > 0) goto L_0x0143
            int r10 = (r17 > r14 ? 1 : (r17 == r14 ? 0 : -1))
            if (r10 >= 0) goto L_0x0145
        L_0x0143:
            r10 = r15
            goto L_0x0175
        L_0x0145:
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3 r6 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3
            r21 = 0
            r14 = r6
            r10 = r15
            r15 = r2
            r16 = r10
            r17 = r9
            r18 = r1
            r19 = r3
            r20 = r23
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            r4.L$0 = r2
            r4.J$0 = r12
            r4.label = r8
            java.lang.Object r1 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo0O(r6, r4)
            if (r1 != r5) goto L_0x0166
            return r5
        L_0x0166:
            r4 = r2
            r1 = r12
        L_0x0168:
            oOOO0O0O.OooooOo.Oooo0O0 r3 = r4.sideCalculator
            r4 = 0
            long r1 = r3.BsUTWEAMAI(r1, r4)
            oOOO0O0O.o000Ooo.OooO0Oo r3 = new oOOO0O0O.o000Ooo.OooO0Oo
            r3.<init>(r1)
            return r3
        L_0x0175:
            kotlin.jvm.internal.Ref$FloatRef r8 = new kotlin.jvm.internal.Ref$FloatRef
            r8.<init>()
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2 r9 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2
            r24 = 0
            r14 = r9
            r15 = r2
            r16 = r10
            r17 = r1
            r18 = r7
            r19 = r6
            r20 = r11
            r21 = r8
            r22 = r3
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r4.L$0 = r2
            r4.L$1 = r8
            r4.J$0 = r12
            r1 = 2
            r4.label = r1
            java.lang.Object r1 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo0O(r9, r4)
            if (r1 != r5) goto L_0x01a1
            return r5
        L_0x01a1:
            r4 = r2
            r5 = r8
            r1 = r12
        L_0x01a4:
            oOOO0O0O.OooooOo.Oooo0O0 r3 = r4.sideCalculator
            float r4 = r5.element
            long r1 = r3.BsUTWEAMAI(r1, r4)
            oOOO0O0O.o000Ooo.OooO0Oo r3 = new oOOO0O0O.o000Ooo.OooO0Oo
            r3.<init>(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.OooOOO0.OyIbF7L6XB(long, float, boolean, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object R7N8DF4OVS(long j, long j2, C9872eyd3OXAZgV eyd3oxazgv) {
        return OyIbF7L6XB(j2, C6676OooO0o.Oooo0o0(this.sideCalculator.HISPj7KHQ7(C1487OooO0Oo.Wja3o2vx62(j2), C1487OooO0Oo.eyd3OXAZgV(j2)), 0.0f), true, eyd3oxazgv);
    }

    public final long SJowARcXwM(int i, long j) {
        return OooO0OO(j, C6676OooO0o.Oooo0o(this.sideCalculator.HISPj7KHQ7(eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(j)), 0.0f));
    }

    public final void cWbN6pumKk() {
        C8346OooO00o oooO00o = this.continuation;
        if (oooO00o != null) {
            oooO00o.OooOO0O(WindowInsetsNestedScrollConnection$dispose$1.INSTANCE, (Object) null);
        }
        C8395OoooOoO ooooOoO = this.animationJob;
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.animationController;
        if (windowInsetsAnimationController != null) {
            windowInsetsAnimationController.finish(!C8255OooO0o0.OooO0o(windowInsetsAnimationController.getCurrentInsets(), windowInsetsAnimationController.getHiddenStateInsets()));
        }
    }

    public final void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
        BsUTWEAMAI();
    }

    public final void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
        C8255OooO0o0.OooOOO0(windowInsetsAnimationController, "controller");
        BsUTWEAMAI();
    }

    public final void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i) {
        C8255OooO0o0.OooOOO0(windowInsetsAnimationController, "controller");
        this.animationController = windowInsetsAnimationController;
        this.isControllerRequested = false;
        C8346OooO00o oooO00o = this.continuation;
        if (oooO00o != null) {
            oooO00o.OooOO0O(WindowInsetsNestedScrollConnection$onReady$1.INSTANCE, windowInsetsAnimationController);
        }
        this.continuation = null;
    }
}
