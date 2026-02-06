package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.ui.platform.C0348OooO0Oo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo0o.C0902Wja3o2vx62;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.Ooooo0o.OooOOO0;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1123eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000O0O.Wja3o2vx62;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1487OooO0Oo;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class HISPj7KHQ7 implements OooOOO {
    private final List<EdgeEffect> allEffects;
    /* access modifiers changed from: private */
    public final EdgeEffect bottomEffect;
    /* access modifiers changed from: private */
    public final EdgeEffect bottomEffectNegation;
    /* access modifiers changed from: private */
    public long containerSize;
    private final OooO0O0 effectModifier;
    private boolean invalidationEnabled;
    private boolean isEnabled;
    private final C3036Oooo0oO isEnabledState;
    /* access modifiers changed from: private */
    public final EdgeEffect leftEffect;
    /* access modifiers changed from: private */
    public final EdgeEffect leftEffectNegation;
    private final Function1<C1488OyIbF7L6XB, Unit> onNewSize;
    private final OooOOO0 overscrollConfig;
    private final C3036Oooo0oO redrawSignal;
    /* access modifiers changed from: private */
    public final EdgeEffect rightEffect;
    /* access modifiers changed from: private */
    public final EdgeEffect rightEffectNegation;
    private boolean scrollCycleInProgress;
    /* access modifiers changed from: private */
    public final EdgeEffect topEffect;
    /* access modifiers changed from: private */
    public final EdgeEffect topEffectNegation;

    public HISPj7KHQ7(Context context, OooOOO0 oooOOO0) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.overscrollConfig = oooOOO0;
        EdgeEffect OoooOo0 = C6676OooO0o.OoooOo0(context);
        this.topEffect = OoooOo0;
        EdgeEffect OoooOo02 = C6676OooO0o.OoooOo0(context);
        this.bottomEffect = OoooOo02;
        EdgeEffect OoooOo03 = C6676OooO0o.OoooOo0(context);
        this.leftEffect = OoooOo03;
        EdgeEffect OoooOo04 = C6676OooO0o.OoooOo0(context);
        this.rightEffect = OoooOo04;
        List<EdgeEffect> o00Ooo = OooOO0O.o00Ooo(OoooOo03, OoooOo0, OoooOo04, OoooOo02);
        this.allEffects = o00Ooo;
        this.topEffectNegation = C6676OooO0o.OoooOo0(context);
        this.bottomEffectNegation = C6676OooO0o.OoooOo0(context);
        this.leftEffectNegation = C6676OooO0o.OoooOo0(context);
        this.rightEffectNegation = C6676OooO0o.OoooOo0(context);
        int size = o00Ooo.size();
        for (int i = 0; i < size; i++) {
            o00Ooo.get(i).setColor(C6676OooO0o.o0000O00(this.overscrollConfig.Wja3o2vx62()));
        }
        this.redrawSignal = BsUTWEAMAI.cWbN6pumKk(Unit.INSTANCE, C3031Oooo00o.o0000OOO);
        this.invalidationEnabled = true;
        this.containerSize = R7N8DF4OVS.Zero;
        this.isEnabledState = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, C3031Oooo00o.o0000Oo);
        AndroidEdgeEffectOverscrollEffect$onNewSize$1 androidEdgeEffectOverscrollEffect$onNewSize$1 = new AndroidEdgeEffectOverscrollEffect$onNewSize$1(this);
        this.onNewSize = androidEdgeEffectOverscrollEffect$onNewSize$1;
        OooO0O0 HISPj7KHQ7 = Wja3o2vx62.StretchOverscrollNonClippingLayer;
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "other");
        this.effectModifier = DxDJysLV5r.OooOOoo(HISPj7KHQ7, androidEdgeEffectOverscrollEffect$onNewSize$1).OoooO0O(new oOOO0O0O.Ooooo0o.OooO0O0(this, C0348OooO0Oo.eyd3OXAZgV() ? new AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$1(this) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public final void BsUTWEAMAI(long j, long j2, eyd3OXAZgV eyd3oxazgv, int i) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (i == Wja3o2vx62.HISPj7KHQ7()) {
            long OooO0OO = eyd3oxazgv != null ? eyd3oxazgv.OooO0OO() : oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOOO(this.containerSize);
            if (eyd3OXAZgV.R7N8DF4OVS(j2) > 0.0f) {
                OooOOOO(j2, OooO0OO);
            } else if (eyd3OXAZgV.R7N8DF4OVS(j2) < 0.0f) {
                OooOOOo(j2, OooO0OO);
            }
            if (eyd3OXAZgV.cWbN6pumKk(j2) > 0.0f) {
                OooOOo0(j2, OooO0OO);
            } else if (eyd3OXAZgV.cWbN6pumKk(j2) < 0.0f) {
                OooOOO(j2, OooO0OO);
            }
            z = !eyd3OXAZgV.DxDJysLV5r(j2, eyd3OXAZgV.Zero);
        } else {
            z = false;
        }
        if (this.leftEffect.isFinished() || eyd3OXAZgV.R7N8DF4OVS(j) >= 0.0f) {
            z2 = false;
        } else {
            this.leftEffect.onRelease();
            z2 = this.leftEffect.isFinished();
        }
        if (!this.rightEffect.isFinished() && eyd3OXAZgV.R7N8DF4OVS(j) > 0.0f) {
            this.rightEffect.onRelease();
            z2 = z2 || this.rightEffect.isFinished();
        }
        if (!this.topEffect.isFinished() && eyd3OXAZgV.cWbN6pumKk(j) < 0.0f) {
            this.topEffect.onRelease();
            z2 = z2 || this.topEffect.isFinished();
        }
        if (!this.bottomEffect.isFinished() && eyd3OXAZgV.cWbN6pumKk(j) > 0.0f) {
            this.bottomEffect.onRelease();
            z2 = z2 || this.bottomEffect.isFinished();
        }
        if (z2 || z) {
            z3 = true;
        }
        if (z3) {
            OooOOO0();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00fe  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long DxDJysLV5r(long r7, oOOO0O0O.o00000OO.eyd3OXAZgV r9) {
        /*
            r6 = this;
            boolean r0 = r6.scrollCycleInProgress
            r1 = 0
            if (r0 != 0) goto L_0x0056
            long r2 = r6.containerSize
            long r2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOOO(r2)
            android.widget.EdgeEffect r0 = r6.leftEffect
            float r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x0016
            goto L_0x001d
        L_0x0016:
            long r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            r6.OooOOOO(r4, r2)
        L_0x001d:
            android.widget.EdgeEffect r0 = r6.rightEffect
            float r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x0028
            goto L_0x002f
        L_0x0028:
            long r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            r6.OooOOOo(r4, r2)
        L_0x002f:
            android.widget.EdgeEffect r0 = r6.topEffect
            float r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x003a
            goto L_0x0041
        L_0x003a:
            long r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            r6.OooOOo0(r4, r2)
        L_0x0041:
            android.widget.EdgeEffect r0 = r6.bottomEffect
            float r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x004c
            goto L_0x0053
        L_0x004c:
            long r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            r6.OooOOO(r4, r2)
        L_0x0053:
            r0 = 1
            r6.scrollCycleInProgress = r0
        L_0x0056:
            if (r9 == 0) goto L_0x005d
            long r2 = r9.OooO0OO()
            goto L_0x0063
        L_0x005d:
            long r2 = r6.containerSize
            long r2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOOO(r2)
        L_0x0063:
            float r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r7)
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 != 0) goto L_0x006d
        L_0x006b:
            r9 = r1
            goto L_0x00a9
        L_0x006d:
            android.widget.EdgeEffect r9 = r6.topEffect
            float r9 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r9)
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 != 0) goto L_0x0096
            android.widget.EdgeEffect r9 = r6.bottomEffect
            float r9 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r9)
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 != 0) goto L_0x0082
            goto L_0x006b
        L_0x0082:
            float r9 = r6.OooOOO(r7, r2)
            android.widget.EdgeEffect r0 = r6.bottomEffect
            float r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x00a9
            android.widget.EdgeEffect r0 = r6.bottomEffect
            r0.onRelease()
            goto L_0x00a9
        L_0x0096:
            float r9 = r6.OooOOo0(r7, r2)
            android.widget.EdgeEffect r0 = r6.topEffect
            float r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x00a9
            android.widget.EdgeEffect r0 = r6.topEffect
            r0.onRelease()
        L_0x00a9:
            float r0 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r7)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x00b2
            goto L_0x00f0
        L_0x00b2:
            android.widget.EdgeEffect r0 = r6.leftEffect
            float r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x00dc
            android.widget.EdgeEffect r0 = r6.rightEffect
            float r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x00c7
            goto L_0x00f0
        L_0x00c7:
            float r7 = r6.OooOOOo(r7, r2)
            android.widget.EdgeEffect r8 = r6.rightEffect
            float r8 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r8)
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 != 0) goto L_0x00da
            android.widget.EdgeEffect r8 = r6.rightEffect
            r8.onRelease()
        L_0x00da:
            r1 = r7
            goto L_0x00f0
        L_0x00dc:
            float r7 = r6.OooOOOO(r7, r2)
            android.widget.EdgeEffect r8 = r6.leftEffect
            float r8 = oOOO0O0O.o0ooO00o.C6676OooO0o.OooooOO(r8)
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 != 0) goto L_0x00da
            android.widget.EdgeEffect r8 = r6.leftEffect
            r8.onRelease()
            goto L_0x00da
        L_0x00f0:
            long r7 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r1, r9)
            long r0 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            boolean r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r7, r0)
            if (r9 != 0) goto L_0x0101
            r6.OooOOO0()
        L_0x0101:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.HISPj7KHQ7.DxDJysLV5r(long, oOOO0O0O.o00000OO.eyd3OXAZgV):long");
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x010a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000Ooo.C1487OooO0Oo HISPj7KHQ7(long r8) {
        /*
            r7 = this;
            float r0 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Wja3o2vx62(r8)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            oOOO0O0O.Ooooo0o.Wja3o2vx62 r2 = oOOO0O0O.Ooooo0o.C0902Wja3o2vx62.HISPj7KHQ7
            r3 = 31
            java.lang.String r4 = "<this>"
            if (r0 <= 0) goto L_0x0044
            android.widget.EdgeEffect r0 = r7.leftEffect
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r3) goto L_0x001d
            float r0 = r2.Wja3o2vx62(r0)
            goto L_0x001e
        L_0x001d:
            r0 = r1
        L_0x001e:
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x0023
            goto L_0x0044
        L_0x0023:
            android.widget.EdgeEffect r0 = r7.leftEffect
            float r6 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Wja3o2vx62(r8)
            int r6 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r6)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)
            if (r5 < r3) goto L_0x0036
            r0.onAbsorb(r6)
            goto L_0x003f
        L_0x0036:
            boolean r5 = r0.isFinished()
            if (r5 == 0) goto L_0x003f
            r0.onAbsorb(r6)
        L_0x003f:
            float r0 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Wja3o2vx62(r8)
            goto L_0x0083
        L_0x0044:
            float r0 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Wja3o2vx62(r8)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0082
            android.widget.EdgeEffect r0 = r7.rightEffect
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r3) goto L_0x005a
            float r0 = r2.Wja3o2vx62(r0)
            goto L_0x005b
        L_0x005a:
            r0 = r1
        L_0x005b:
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x0060
            goto L_0x0082
        L_0x0060:
            android.widget.EdgeEffect r0 = r7.rightEffect
            float r6 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Wja3o2vx62(r8)
            int r6 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r6)
            int r6 = -r6
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)
            if (r5 < r3) goto L_0x0074
            r0.onAbsorb(r6)
            goto L_0x007d
        L_0x0074:
            boolean r5 = r0.isFinished()
            if (r5 == 0) goto L_0x007d
            r0.onAbsorb(r6)
        L_0x007d:
            float r0 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Wja3o2vx62(r8)
            goto L_0x0083
        L_0x0082:
            r0 = r1
        L_0x0083:
            float r5 = oOOO0O0O.o000Ooo.C1487OooO0Oo.eyd3OXAZgV(r8)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 <= 0) goto L_0x00c0
            android.widget.EdgeEffect r5 = r7.topEffect
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r4)
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r3) goto L_0x0099
            float r5 = r2.Wja3o2vx62(r5)
            goto L_0x009a
        L_0x0099:
            r5 = r1
        L_0x009a:
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x009f
            goto L_0x00c0
        L_0x009f:
            android.widget.EdgeEffect r1 = r7.topEffect
            float r2 = oOOO0O0O.o000Ooo.C1487OooO0Oo.eyd3OXAZgV(r8)
            int r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r2)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            if (r6 < r3) goto L_0x00b2
            r1.onAbsorb(r2)
            goto L_0x00bb
        L_0x00b2:
            boolean r3 = r1.isFinished()
            if (r3 == 0) goto L_0x00bb
            r1.onAbsorb(r2)
        L_0x00bb:
            float r1 = oOOO0O0O.o000Ooo.C1487OooO0Oo.eyd3OXAZgV(r8)
            goto L_0x00fd
        L_0x00c0:
            float r5 = oOOO0O0O.o000Ooo.C1487OooO0Oo.eyd3OXAZgV(r8)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 >= 0) goto L_0x00fd
            android.widget.EdgeEffect r5 = r7.bottomEffect
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r4)
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r3) goto L_0x00d6
            float r2 = r2.Wja3o2vx62(r5)
            goto L_0x00d7
        L_0x00d6:
            r2 = r1
        L_0x00d7:
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 != 0) goto L_0x00dc
            goto L_0x00fd
        L_0x00dc:
            android.widget.EdgeEffect r1 = r7.bottomEffect
            float r2 = oOOO0O0O.o000Ooo.C1487OooO0Oo.eyd3OXAZgV(r8)
            int r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r2)
            int r2 = -r2
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            if (r6 < r3) goto L_0x00f0
            r1.onAbsorb(r2)
            goto L_0x00f9
        L_0x00f0:
            boolean r3 = r1.isFinished()
            if (r3 == 0) goto L_0x00f9
            r1.onAbsorb(r2)
        L_0x00f9:
            float r1 = oOOO0O0O.o000Ooo.C1487OooO0Oo.eyd3OXAZgV(r8)
        L_0x00fd:
            long r8 = com.moloco.sdk.internal.publisher.C6887OooO0oo.eyd3OXAZgV(r0, r1)
            long r0 = oOOO0O0O.o000Ooo.C1487OooO0Oo.Zero
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x010a
            goto L_0x010d
        L_0x010a:
            r7.OooOOO0()
        L_0x010d:
            oOOO0O0O.o000Ooo.OooO0Oo r0 = new oOOO0O0O.o000Ooo.OooO0Oo
            r0.<init>(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.HISPj7KHQ7.HISPj7KHQ7(long):oOOO0O0O.o000Ooo.OooO0Oo");
    }

    public final boolean OooO(C1200OooO0oO oooO0oO, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-R7N8DF4OVS.cWbN6pumKk(this.containerSize), (-R7N8DF4OVS.BsUTWEAMAI(this.containerSize)) + oooO0oO.Oooo(((C0973OooOoOO) this.overscrollConfig.HISPj7KHQ7()).HISPj7KHQ7()));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public final void OooO0oo() {
        List<EdgeEffect> list = this.allEffects;
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            EdgeEffect edgeEffect = list.get(i);
            edgeEffect.onRelease();
            z = edgeEffect.isFinished() || z;
        }
        if (z) {
            OooOOO0();
        }
    }

    public final boolean OooOO0(C1200OooO0oO oooO0oO, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-R7N8DF4OVS.BsUTWEAMAI(this.containerSize), oooO0oO.Oooo(((C0973OooOoOO) this.overscrollConfig.HISPj7KHQ7()).Wja3o2vx62(oooO0oO.getLayoutDirection())));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public final void OooOO0O(C1200OooO0oO oooO0oO) {
        boolean z;
        OooO0o HISPj7KHQ7 = ((C1287Wja3o2vx62) oooO0oO.OoooO0()).HISPj7KHQ7();
        this.redrawSignal.getValue();
        Canvas Wja3o2vx62 = C1123eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7);
        if (C6676OooO0o.OooooOO(this.leftEffectNegation) != 0.0f) {
            OooOO0o(oooO0oO, this.leftEffectNegation, Wja3o2vx62);
            this.leftEffectNegation.finish();
        }
        boolean z2 = false;
        if (!this.leftEffect.isFinished()) {
            z = OooOO0(oooO0oO, this.leftEffect, Wja3o2vx62);
            C6676OooO0o.o00000O(this.leftEffectNegation, C6676OooO0o.OooooOO(this.leftEffect));
        } else {
            z = false;
        }
        if (C6676OooO0o.OooooOO(this.topEffectNegation) != 0.0f) {
            OooO(oooO0oO, this.topEffectNegation, Wja3o2vx62);
            this.topEffectNegation.finish();
        }
        if (!this.topEffect.isFinished()) {
            EdgeEffect edgeEffect = this.topEffect;
            int save = Wja3o2vx62.save();
            Wja3o2vx62.translate(0.0f, oooO0oO.Oooo(((C0973OooOoOO) this.overscrollConfig.HISPj7KHQ7()).DxDJysLV5r()));
            boolean draw = edgeEffect.draw(Wja3o2vx62);
            Wja3o2vx62.restoreToCount(save);
            z = draw || z;
            C6676OooO0o.o00000O(this.topEffectNegation, C6676OooO0o.OooooOO(this.topEffect));
        }
        if (C6676OooO0o.OooooOO(this.rightEffectNegation) != 0.0f) {
            OooOO0(oooO0oO, this.rightEffectNegation, Wja3o2vx62);
            this.rightEffectNegation.finish();
        }
        if (!this.rightEffect.isFinished()) {
            z = OooOO0o(oooO0oO, this.rightEffect, Wja3o2vx62) || z;
            C6676OooO0o.o00000O(this.rightEffectNegation, C6676OooO0o.OooooOO(this.rightEffect));
        }
        if (C6676OooO0o.OooooOO(this.bottomEffectNegation) != 0.0f) {
            EdgeEffect edgeEffect2 = this.bottomEffectNegation;
            int save2 = Wja3o2vx62.save();
            Wja3o2vx62.translate(0.0f, oooO0oO.Oooo(((C0973OooOoOO) this.overscrollConfig.HISPj7KHQ7()).DxDJysLV5r()));
            edgeEffect2.draw(Wja3o2vx62);
            Wja3o2vx62.restoreToCount(save2);
            this.bottomEffectNegation.finish();
        }
        if (!this.bottomEffect.isFinished()) {
            if (OooO(oooO0oO, this.bottomEffect, Wja3o2vx62) || z) {
                z2 = true;
            }
            C6676OooO0o.o00000O(this.bottomEffectNegation, C6676OooO0o.OooooOO(this.bottomEffect));
            z = z2;
        }
        if (z) {
            OooOOO0();
        }
    }

    public final boolean OooOO0o(C1200OooO0oO oooO0oO, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        int OoooOO0 = C8275HISPj7KHQ7.OoooOO0(R7N8DF4OVS.cWbN6pumKk(this.containerSize));
        float eyd3OXAZgV = ((C0973OooOoOO) this.overscrollConfig.HISPj7KHQ7()).eyd3OXAZgV(oooO0oO.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, oooO0oO.Oooo(eyd3OXAZgV) + (-((float) OoooOO0)));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public final float OooOOO(long j, long j2) {
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(j2) / R7N8DF4OVS.cWbN6pumKk(this.containerSize);
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(j) / R7N8DF4OVS.BsUTWEAMAI(this.containerSize);
        EdgeEffect edgeEffect = this.bottomEffect;
        float f = -cWbN6pumKk;
        float f2 = ((float) 1) - R7N8DF4OVS;
        C8255OooO0o0.OooOOO0(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            f = C0902Wja3o2vx62.HISPj7KHQ7.eyd3OXAZgV(edgeEffect, f, f2);
        } else {
            edgeEffect.onPull(f, f2);
        }
        return R7N8DF4OVS.BsUTWEAMAI(this.containerSize) * (-f);
    }

    public final void OooOOO0() {
        if (this.invalidationEnabled) {
            this.redrawSignal.setValue(Unit.INSTANCE);
        }
    }

    public final float OooOOOO(long j, long j2) {
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(j2) / R7N8DF4OVS.BsUTWEAMAI(this.containerSize);
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(j) / R7N8DF4OVS.cWbN6pumKk(this.containerSize);
        EdgeEffect edgeEffect = this.leftEffect;
        float f = ((float) 1) - cWbN6pumKk;
        C8255OooO0o0.OooOOO0(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            R7N8DF4OVS = C0902Wja3o2vx62.HISPj7KHQ7.eyd3OXAZgV(edgeEffect, R7N8DF4OVS, f);
        } else {
            edgeEffect.onPull(R7N8DF4OVS, f);
        }
        return R7N8DF4OVS.cWbN6pumKk(this.containerSize) * R7N8DF4OVS;
    }

    public final float OooOOOo(long j, long j2) {
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(j2) / R7N8DF4OVS.BsUTWEAMAI(this.containerSize);
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(j) / R7N8DF4OVS.cWbN6pumKk(this.containerSize);
        EdgeEffect edgeEffect = this.rightEffect;
        float f = -R7N8DF4OVS;
        C8255OooO0o0.OooOOO0(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            f = C0902Wja3o2vx62.HISPj7KHQ7.eyd3OXAZgV(edgeEffect, f, cWbN6pumKk);
        } else {
            edgeEffect.onPull(f, cWbN6pumKk);
        }
        return R7N8DF4OVS.cWbN6pumKk(this.containerSize) * (-f);
    }

    public final float OooOOo0(long j, long j2) {
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(j2) / R7N8DF4OVS.cWbN6pumKk(this.containerSize);
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(j) / R7N8DF4OVS.BsUTWEAMAI(this.containerSize);
        EdgeEffect edgeEffect = this.topEffect;
        C8255OooO0o0.OooOOO0(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            cWbN6pumKk = C0902Wja3o2vx62.HISPj7KHQ7.eyd3OXAZgV(edgeEffect, cWbN6pumKk, R7N8DF4OVS);
        } else {
            edgeEffect.onPull(cWbN6pumKk, R7N8DF4OVS);
        }
        return R7N8DF4OVS.BsUTWEAMAI(this.containerSize) * cWbN6pumKk;
    }

    public final OooO0O0 R7N8DF4OVS() {
        return this.effectModifier;
    }

    public final boolean Wja3o2vx62() {
        List<EdgeEffect> list = this.allEffects;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            EdgeEffect edgeEffect = list.get(i);
            C8255OooO0o0.OooOOO0(edgeEffect, "<this>");
            if (!((Build.VERSION.SDK_INT >= 31 ? C0902Wja3o2vx62.HISPj7KHQ7.Wja3o2vx62(edgeEffect) : 0.0f) == 0.0f)) {
                return true;
            }
        }
        return false;
    }

    public final Unit eyd3OXAZgV(long j) {
        this.scrollCycleInProgress = false;
        if (C1487OooO0Oo.Wja3o2vx62(j) > 0.0f) {
            EdgeEffect edgeEffect = this.leftEffect;
            int OoooOO0 = C8275HISPj7KHQ7.OoooOO0(C1487OooO0Oo.Wja3o2vx62(j));
            C8255OooO0o0.OooOOO0(edgeEffect, "<this>");
            if (Build.VERSION.SDK_INT >= 31) {
                edgeEffect.onAbsorb(OoooOO0);
            } else if (edgeEffect.isFinished()) {
                edgeEffect.onAbsorb(OoooOO0);
            }
        } else if (C1487OooO0Oo.Wja3o2vx62(j) < 0.0f) {
            EdgeEffect edgeEffect2 = this.rightEffect;
            int i = -C8275HISPj7KHQ7.OoooOO0(C1487OooO0Oo.Wja3o2vx62(j));
            C8255OooO0o0.OooOOO0(edgeEffect2, "<this>");
            if (Build.VERSION.SDK_INT >= 31) {
                edgeEffect2.onAbsorb(i);
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb(i);
            }
        }
        if (C1487OooO0Oo.eyd3OXAZgV(j) > 0.0f) {
            EdgeEffect edgeEffect3 = this.topEffect;
            int OoooOO02 = C8275HISPj7KHQ7.OoooOO0(C1487OooO0Oo.eyd3OXAZgV(j));
            C8255OooO0o0.OooOOO0(edgeEffect3, "<this>");
            if (Build.VERSION.SDK_INT >= 31) {
                edgeEffect3.onAbsorb(OoooOO02);
            } else if (edgeEffect3.isFinished()) {
                edgeEffect3.onAbsorb(OoooOO02);
            }
        } else if (C1487OooO0Oo.eyd3OXAZgV(j) < 0.0f) {
            EdgeEffect edgeEffect4 = this.bottomEffect;
            int i2 = -C8275HISPj7KHQ7.OoooOO0(C1487OooO0Oo.eyd3OXAZgV(j));
            C8255OooO0o0.OooOOO0(edgeEffect4, "<this>");
            if (Build.VERSION.SDK_INT >= 31) {
                edgeEffect4.onAbsorb(i2);
            } else if (edgeEffect4.isFinished()) {
                edgeEffect4.onAbsorb(i2);
            }
        }
        if (j != C1487OooO0Oo.Zero) {
            OooOOO0();
        }
        OooO0oo();
        return Unit.INSTANCE;
    }

    public final boolean isEnabled() {
        return ((Boolean) this.isEnabledState.getValue()).booleanValue();
    }

    public final void setEnabled(boolean z) {
        boolean z2 = this.isEnabled != z;
        this.isEnabledState.setValue(Boolean.valueOf(z));
        this.isEnabled = z;
        if (z2) {
            this.scrollCycleInProgress = false;
            OooO0oo();
        }
    }
}
