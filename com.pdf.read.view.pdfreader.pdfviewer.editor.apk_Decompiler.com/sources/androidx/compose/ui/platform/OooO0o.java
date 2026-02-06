package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1086BsUTWEAMAI;
import oOOO0O0O.o00000Oo.C1091OooO0oO;
import oOOO0O0O.o00000Oo.C1097OooOOoo;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1109Oooo00O;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.C1120OoooO0O;
import oOOO0O0O.o00000Oo.C1123eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooOo;
import oOOO0O0O.o00000Oo.Oooo000;
import oOOO0O0O.o0000OOo.C1206OooOOoo;
import oOOO0O0O.o0000Oo0.C1240Oooo00O;
import oOOO0O0O.o0000Oo0.C1250OoooO00;
import oOOO0O0O.o0000Oo0.C1252OoooOO0;
import oOOO0O0O.o0000Oo0.C1254OoooOOo;
import oOOO0O0O.o0000Oo0.o000OOo;
import oOOO0O0O.o0000Oo0.o000oOoO;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o implements C1206OooOOoo {
    private static final Function2<C1240Oooo00O, Matrix, Unit> getMatrix = RenderNodeLayer$Companion$getMatrix$1.INSTANCE;
    private final C1091OooO0oO canvasHolder = new C1091OooO0oO();
    private Function1<? super oOOO0O0O.o00000Oo.OooO0o, Unit> drawBlock;
    private boolean drawnWithZ;
    private Function0<Unit> invalidateParentLayer;
    private boolean isDestroyed;
    private boolean isDirty;
    private final C1250OoooO00 matrixCache = new C1250OoooO00(getMatrix);
    private final C1252OoooOO0 outlineResolver;
    private final eyd3OXAZgV ownerView;
    private final C1240Oooo00O renderNode;
    private OooOo softwareLayerPaint;
    private long transformOrigin = C1120OoooO0O.Center;

    public OooO0o(eyd3OXAZgV eyd3oxazgv, Function1 function1, Function0 function0) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "ownerView");
        C8255OooO0o0.OooOOO0(function1, "drawBlock");
        C8255OooO0o0.OooOOO0(function0, "invalidateParentLayer");
        this.ownerView = eyd3oxazgv;
        this.drawBlock = function1;
        this.invalidateParentLayer = function0;
        this.outlineResolver = new C1252OoooOO0(eyd3oxazgv.getDensity());
        C1240Oooo00O ooooOOo = Build.VERSION.SDK_INT >= 29 ? new C1254OoooOOo(eyd3oxazgv) : new o000oOoO(eyd3oxazgv);
        ooooOOo.OooO00o();
        this.renderNode = ooooOOo;
    }

    public final void BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, boolean z) {
        if (z) {
            float[] HISPj7KHQ7 = this.matrixCache.HISPj7KHQ7(this.renderNode);
            if (HISPj7KHQ7 == null) {
                wja3o2vx62.cWbN6pumKk();
            } else {
                C1097OooOOoo.eyd3OXAZgV(HISPj7KHQ7, wja3o2vx62);
            }
        } else {
            C1097OooOOoo.eyd3OXAZgV(this.matrixCache.Wja3o2vx62(this.renderNode), wja3o2vx62);
        }
    }

    public final void DxDJysLV5r(oOOO0O0O.o00000Oo.OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        Canvas Wja3o2vx62 = C1123eyd3OXAZgV.Wja3o2vx62(oooO0o);
        boolean z = false;
        if (Wja3o2vx62.isHardwareAccelerated()) {
            OyIbF7L6XB();
            if (this.renderNode.OooOoO() > 0.0f) {
                z = true;
            }
            this.drawnWithZ = z;
            if (z) {
                oooO0o.OooO00o();
            }
            this.renderNode.HISPj7KHQ7(Wja3o2vx62);
            if (this.drawnWithZ) {
                oooO0o.OooO0Oo();
                return;
            }
            return;
        }
        float Wja3o2vx622 = (float) this.renderNode.Wja3o2vx62();
        float OooO0OO = (float) this.renderNode.OooO0OO();
        float OooOo0o = (float) this.renderNode.OooOo0o();
        float OooOOO0 = (float) this.renderNode.OooOOO0();
        if (this.renderNode.OooO0oO() < 1.0f) {
            OooOo oooOo = this.softwareLayerPaint;
            if (oooOo == null) {
                oooOo = new C1086BsUTWEAMAI();
                this.softwareLayerPaint = oooOo;
            }
            C1086BsUTWEAMAI bsUTWEAMAI = (C1086BsUTWEAMAI) oooOo;
            bsUTWEAMAI.OooO0OO(this.renderNode.OooO0oO());
            Wja3o2vx62.saveLayer(Wja3o2vx622, OooO0OO, OooOo0o, OooOOO0, bsUTWEAMAI.HISPj7KHQ7());
        } else {
            oooO0o.OooO0OO();
        }
        oooO0o.cWbN6pumKk(Wja3o2vx622, OooO0OO);
        oooO0o.OooO0o(this.matrixCache.Wja3o2vx62(this.renderNode));
        if (this.renderNode.OooO0o() || this.renderNode.OooO0O0()) {
            this.outlineResolver.HISPj7KHQ7(oooO0o);
        }
        Function1<? super oOOO0O0O.o00000Oo.OooO0o, Unit> function1 = this.drawBlock;
        if (function1 != null) {
            function1.invoke(oooO0o);
        }
        oooO0o.OyIbF7L6XB();
        OooO00o(false);
    }

    public final void HISPj7KHQ7(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, C1113Oooo0o oooo0o, boolean z, C1109Oooo00O oooo00O, long j2, long j3, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62) {
        Function0<Unit> function0;
        long j4 = j;
        C1113Oooo0o oooo0o2 = oooo0o;
        C8255OooO0o0.OooOOO0(oooo0o2, "shape");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        this.transformOrigin = j4;
        boolean z2 = false;
        boolean z3 = this.renderNode.OooO0o() && !this.outlineResolver.DxDJysLV5r();
        float f11 = f;
        this.renderNode.OooO0Oo(f);
        float f12 = f2;
        this.renderNode.OooOOo0(f2);
        float f13 = f3;
        this.renderNode.OooOo00(f3);
        this.renderNode.OooOo0O(f4);
        this.renderNode.eyd3OXAZgV(f5);
        this.renderNode.cWbN6pumKk(f6);
        this.renderNode.OooOo0(C6676OooO0o.o0000O00(j2));
        this.renderNode.OooOoO0(C6676OooO0o.o0000O00(j3));
        this.renderNode.OooOOO(f9);
        this.renderNode.OooO(f7);
        this.renderNode.OooOO0O(f8);
        this.renderNode.OooO0oo(f10);
        C1240Oooo00O oooo00O2 = this.renderNode;
        int i = C1120OoooO0O.HISPj7KHQ7;
        oooo00O2.OooOOOO(Float.intBitsToFloat((int) (j4 >> 32)) * ((float) this.renderNode.getWidth()));
        this.renderNode.OooOOOo(Float.intBitsToFloat((int) (j4 & 4294967295L)) * ((float) this.renderNode.getHeight()));
        this.renderNode.OooOo(z && oooo0o2 != Oooo000.HISPj7KHQ7());
        this.renderNode.DxDJysLV5r(z && oooo0o2 == Oooo000.HISPj7KHQ7());
        this.renderNode.OooO0o0(oooo00O);
        boolean R7N8DF4OVS = this.outlineResolver.R7N8DF4OVS(oooo0o, this.renderNode.OooO0oO(), this.renderNode.OooO0o(), this.renderNode.OooOoO(), layoutDirection, wja3o2vx62);
        this.renderNode.OooOOoo(this.outlineResolver.eyd3OXAZgV());
        if (this.renderNode.OooO0o() && !this.outlineResolver.DxDJysLV5r()) {
            z2 = true;
        }
        if (z3 == z2 && (!z2 || !R7N8DF4OVS)) {
            o000OOo.HISPj7KHQ7.HISPj7KHQ7(this.ownerView);
        } else if (!this.isDirty && !this.isDestroyed) {
            this.ownerView.invalidate();
            OooO00o(true);
        }
        if (!this.drawnWithZ && this.renderNode.OooOoO() > 0.0f && (function0 = this.invalidateParentLayer) != null) {
            function0.invoke();
        }
        this.matrixCache.eyd3OXAZgV();
    }

    public final void OooO00o(boolean z) {
        if (z != this.isDirty) {
            this.isDirty = z;
            this.ownerView.OooOo0(this, z);
        }
    }

    public final void OyIbF7L6XB() {
        if (this.isDirty || !this.renderNode.OyIbF7L6XB()) {
            OooO00o(false);
            C1101OooOoO Wja3o2vx62 = (!this.renderNode.OooO0o() || this.outlineResolver.DxDJysLV5r()) ? null : this.outlineResolver.Wja3o2vx62();
            Function1<? super oOOO0O0O.o00000Oo.OooO0o, Unit> function1 = this.drawBlock;
            if (function1 != null) {
                this.renderNode.OooOOo(this.canvasHolder, Wja3o2vx62, function1);
            }
        }
    }

    public final boolean R7N8DF4OVS(long j) {
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(j);
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(j);
        if (this.renderNode.OooO0O0()) {
            return 0.0f <= R7N8DF4OVS && R7N8DF4OVS < ((float) this.renderNode.getWidth()) && 0.0f <= cWbN6pumKk && cWbN6pumKk < ((float) this.renderNode.getHeight());
        }
        if (this.renderNode.OooO0o()) {
            return this.outlineResolver.BsUTWEAMAI(j);
        }
        return true;
    }

    public final void SJowARcXwM(long j) {
        int Wja3o2vx62 = this.renderNode.Wja3o2vx62();
        int OooO0OO = this.renderNode.OooO0OO();
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        if (Wja3o2vx62 != i2 || OooO0OO != i3) {
            this.renderNode.OooOO0o(i2 - Wja3o2vx62);
            this.renderNode.SJowARcXwM(i3 - OooO0OO);
            o000OOo.HISPj7KHQ7.HISPj7KHQ7(this.ownerView);
            this.matrixCache.eyd3OXAZgV();
        }
    }

    public final long Wja3o2vx62(long j, boolean z) {
        if (!z) {
            return C1097OooOOoo.Wja3o2vx62(this.matrixCache.Wja3o2vx62(this.renderNode), j);
        }
        float[] HISPj7KHQ7 = this.matrixCache.HISPj7KHQ7(this.renderNode);
        return HISPj7KHQ7 != null ? C1097OooOOoo.Wja3o2vx62(HISPj7KHQ7, j) : eyd3OXAZgV.Infinite;
    }

    public final void cWbN6pumKk(Function0 function0, Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "drawBlock");
        C8255OooO0o0.OooOOO0(function0, "invalidateParentLayer");
        OooO00o(false);
        this.isDestroyed = false;
        this.drawnWithZ = false;
        int i = C1120OoooO0O.HISPj7KHQ7;
        this.transformOrigin = C1120OoooO0O.Center;
        this.drawBlock = function1;
        this.invalidateParentLayer = function0;
    }

    public final void destroy() {
        if (this.renderNode.OyIbF7L6XB()) {
            this.renderNode.R7N8DF4OVS();
        }
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        OooO00o(false);
        this.ownerView.Oooo000();
        this.ownerView.OooOoo(this);
    }

    public final void eyd3OXAZgV(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        C1240Oooo00O oooo00O = this.renderNode;
        long j2 = this.transformOrigin;
        int i3 = C1120OoooO0O.HISPj7KHQ7;
        float f = (float) i;
        oooo00O.OooOOOO(Float.intBitsToFloat((int) (j2 >> 32)) * f);
        float f2 = (float) i2;
        this.renderNode.OooOOOo(Float.intBitsToFloat((int) (4294967295L & this.transformOrigin)) * f2);
        C1240Oooo00O oooo00O2 = this.renderNode;
        if (oooo00O2.BsUTWEAMAI(oooo00O2.Wja3o2vx62(), this.renderNode.OooO0OO(), this.renderNode.Wja3o2vx62() + i, this.renderNode.OooO0OO() + i2)) {
            this.outlineResolver.cWbN6pumKk(HISPj7KHQ7.SJowARcXwM(f, f2));
            this.renderNode.OooOOoo(this.outlineResolver.eyd3OXAZgV());
            if (!this.isDirty && !this.isDestroyed) {
                this.ownerView.invalidate();
                OooO00o(true);
            }
            this.matrixCache.eyd3OXAZgV();
        }
    }

    public final void invalidate() {
        if (!this.isDirty && !this.isDestroyed) {
            this.ownerView.invalidate();
            OooO00o(true);
        }
    }
}
