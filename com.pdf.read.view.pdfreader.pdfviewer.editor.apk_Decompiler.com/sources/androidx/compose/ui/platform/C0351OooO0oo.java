package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1091OooO0oO;
import oOOO0O0O.o00000Oo.C1097OooOOoo;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1109Oooo00O;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.C1120OoooO0O;
import oOOO0O0O.o00000Oo.C1122Wja3o2vx62;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.Oooo000;
import oOOO0O0O.o0000OOo.C1206OooOOoo;
import oOOO0O0O.o0000Oo0.C1242Oooo0O0;
import oOOO0O0O.o0000Oo0.C1250OoooO00;
import oOOO0O0O.o0000Oo0.C1252OoooOO0;
import oOOO0O0O.o0000Oo0.C1269o00ooo;
import oOOO0O0O.o0000Oo0.o00Oo0;
import oOOO0O0O.o0000Oo0.o00Ooo;
import oOOO0O0O.o0000Oo0.oo000o;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.ui.platform.OooO0oo  reason: case insensitive filesystem */
public final class C0351OooO0oo extends View implements C1206OooOOoo {
    private static final ViewOutlineProvider OutlineProvider = new o00Oo0(0);
    private static final Function2<View, Matrix, Unit> getMatrix = ViewLayer$Companion$getMatrix$1.INSTANCE;
    /* access modifiers changed from: private */
    public static boolean hasRetrievedMethod;
    public static final /* synthetic */ int o0000OO0 = 0;
    /* access modifiers changed from: private */
    public static Field recreateDisplayList;
    /* access modifiers changed from: private */
    public static boolean shouldUseDispatchDraw;
    /* access modifiers changed from: private */
    public static Method updateDisplayListIfDirtyMethod;
    private final C1091OooO0oO canvasHolder = new C1091OooO0oO();
    private Rect clipBoundsCache;
    private boolean clipToBounds;
    private final C1242Oooo0O0 container;
    private Function1<? super OooO0o, Unit> drawBlock;
    private boolean drawnWithZ;
    private Function0<Unit> invalidateParentLayer;
    private boolean isInvalidated;
    private long mTransformOrigin;
    private final C1250OoooO00 matrixCache = new C1250OoooO00(getMatrix);
    /* access modifiers changed from: private */
    public final C1252OoooOO0 outlineResolver;
    private final eyd3OXAZgV ownerView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0351OooO0oo(eyd3OXAZgV eyd3oxazgv, C1242Oooo0O0 oooo0O0, Function1 function1, Function0 function0) {
        super(eyd3oxazgv.getContext());
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "ownerView");
        C8255OooO0o0.OooOOO0(oooo0O0, "container");
        C8255OooO0o0.OooOOO0(function1, "drawBlock");
        C8255OooO0o0.OooOOO0(function0, "invalidateParentLayer");
        this.ownerView = eyd3oxazgv;
        this.container = oooo0O0;
        this.drawBlock = function1;
        this.invalidateParentLayer = function0;
        this.outlineResolver = new C1252OoooOO0(eyd3oxazgv.getDensity());
        int i = C1120OoooO0O.HISPj7KHQ7;
        this.mTransformOrigin = C1120OoooO0O.Center;
        setWillNotDraw(false);
        setId(View.generateViewId());
        oooo0O0.addView(this);
    }

    private final C1101OooOoO getManualClipPath() {
        if (!getClipToOutline() || this.outlineResolver.DxDJysLV5r()) {
            return null;
        }
        return this.outlineResolver.Wja3o2vx62();
    }

    private final void setInvalidated(boolean z) {
        if (z != this.isInvalidated) {
            this.isInvalidated = z;
            this.ownerView.OooOo0(this, z);
        }
    }

    public final void BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, boolean z) {
        if (z) {
            float[] HISPj7KHQ7 = this.matrixCache.HISPj7KHQ7(this);
            if (HISPj7KHQ7 != null) {
                C1097OooOOoo.eyd3OXAZgV(HISPj7KHQ7, wja3o2vx62);
            } else {
                wja3o2vx62.cWbN6pumKk();
            }
        } else {
            C1097OooOOoo.eyd3OXAZgV(this.matrixCache.Wja3o2vx62(this), wja3o2vx62);
        }
    }

    public final void DxDJysLV5r(OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        boolean z = getElevation() > 0.0f;
        this.drawnWithZ = z;
        if (z) {
            oooO0o.OooO00o();
        }
        this.container.HISPj7KHQ7(oooO0o, this, getDrawingTime());
        if (this.drawnWithZ) {
            oooO0o.OooO0Oo();
        }
    }

    public final void HISPj7KHQ7(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, C1113Oooo0o oooo0o, boolean z, C1109Oooo00O oooo00O, long j2, long j3, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62) {
        Function0<Unit> function0;
        C1113Oooo0o oooo0o2 = oooo0o;
        C8255OooO0o0.OooOOO0(oooo0o2, "shape");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        this.mTransformOrigin = j;
        setScaleX(f);
        float f11 = f2;
        setScaleY(f2);
        float f12 = f3;
        setAlpha(f3);
        float f13 = f4;
        setTranslationX(f4);
        setTranslationY(f5);
        setElevation(f6);
        setRotation(f9);
        setRotationX(f7);
        setRotationY(f8);
        long j4 = this.mTransformOrigin;
        int i = C1120OoooO0O.HISPj7KHQ7;
        setPivotX(Float.intBitsToFloat((int) (j4 >> 32)) * ((float) getWidth()));
        setPivotY(Float.intBitsToFloat((int) (this.mTransformOrigin & 4294967295L)) * ((float) getHeight()));
        setCameraDistancePx(f10);
        boolean z2 = false;
        this.clipToBounds = z && oooo0o2 == Oooo000.HISPj7KHQ7();
        OooOO0O();
        boolean z3 = getManualClipPath() != null;
        setClipToOutline(z && oooo0o2 != Oooo000.HISPj7KHQ7());
        boolean R7N8DF4OVS = this.outlineResolver.R7N8DF4OVS(oooo0o, getAlpha(), getClipToOutline(), getElevation(), layoutDirection, wja3o2vx62);
        setOutlineProvider(this.outlineResolver.eyd3OXAZgV() != null ? OutlineProvider : null);
        if (getManualClipPath() != null) {
            z2 = true;
        }
        if (z3 != z2 || (z2 && R7N8DF4OVS)) {
            invalidate();
        }
        if (!this.drawnWithZ && getElevation() > 0.0f && (function0 = this.invalidateParentLayer) != null) {
            function0.invoke();
        }
        this.matrixCache.eyd3OXAZgV();
        int i2 = Build.VERSION.SDK_INT;
        C1269o00ooo o00ooo = C1269o00ooo.HISPj7KHQ7;
        o00ooo.HISPj7KHQ7(this, C6676OooO0o.o0000O00(j2));
        o00ooo.Wja3o2vx62(this, C6676OooO0o.o0000O00(j3));
        if (i2 >= 31) {
            oo000o.HISPj7KHQ7.HISPj7KHQ7(this, oooo00O);
        }
    }

    public final boolean OooOO0() {
        return this.isInvalidated;
    }

    public final void OooOO0O() {
        Rect rect;
        if (this.clipToBounds) {
            Rect rect2 = this.clipBoundsCache;
            if (rect2 == null) {
                this.clipBoundsCache = new Rect(0, 0, getWidth(), getHeight());
            } else {
                C8255OooO0o0.OooOO0(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.clipBoundsCache;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    public final void OyIbF7L6XB() {
        if (this.isInvalidated && !shouldUseDispatchDraw) {
            setInvalidated(false);
            C8252OooO0OO.OooOoO(this);
        }
    }

    public final boolean R7N8DF4OVS(long j) {
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(j);
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(j);
        if (this.clipToBounds) {
            return 0.0f <= R7N8DF4OVS && R7N8DF4OVS < ((float) getWidth()) && 0.0f <= cWbN6pumKk && cWbN6pumKk < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.outlineResolver.BsUTWEAMAI(j);
        }
        return true;
    }

    public final void SJowARcXwM(long j) {
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        int i2 = (int) (j >> 32);
        if (i2 != getLeft()) {
            offsetLeftAndRight(i2 - getLeft());
            this.matrixCache.eyd3OXAZgV();
        }
        int i3 = (int) (j & 4294967295L);
        if (i3 != getTop()) {
            offsetTopAndBottom(i3 - getTop());
            this.matrixCache.eyd3OXAZgV();
        }
    }

    public final long Wja3o2vx62(long j, boolean z) {
        if (!z) {
            return C1097OooOOoo.Wja3o2vx62(this.matrixCache.Wja3o2vx62(this), j);
        }
        float[] HISPj7KHQ7 = this.matrixCache.HISPj7KHQ7(this);
        return HISPj7KHQ7 != null ? C1097OooOOoo.Wja3o2vx62(HISPj7KHQ7, j) : eyd3OXAZgV.Infinite;
    }

    public final void cWbN6pumKk(Function0 function0, Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "drawBlock");
        C8255OooO0o0.OooOOO0(function0, "invalidateParentLayer");
        this.container.addView(this);
        this.clipToBounds = false;
        this.drawnWithZ = false;
        int i = C1120OoooO0O.HISPj7KHQ7;
        this.mTransformOrigin = C1120OoooO0O.Center;
        this.drawBlock = function1;
        this.invalidateParentLayer = function0;
    }

    public final void destroy() {
        setInvalidated(false);
        this.ownerView.Oooo000();
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.ownerView.OooOoo(this);
        this.container.removeViewInLayout(this);
    }

    public final void dispatchDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        boolean z = false;
        setInvalidated(false);
        C1091OooO0oO oooO0oO = this.canvasHolder;
        Canvas OooOOO = oooO0oO.HISPj7KHQ7().OooOOO();
        oooO0oO.HISPj7KHQ7().OooOOOO(canvas);
        C1122Wja3o2vx62 HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        if (getManualClipPath() != null || !canvas.isHardwareAccelerated()) {
            HISPj7KHQ7.OooO0OO();
            this.outlineResolver.HISPj7KHQ7(HISPj7KHQ7);
            z = true;
        }
        Function1<? super OooO0o, Unit> function1 = this.drawBlock;
        if (function1 != null) {
            function1.invoke(HISPj7KHQ7);
        }
        if (z) {
            HISPj7KHQ7.OyIbF7L6XB();
        }
        oooO0oO.HISPj7KHQ7().OooOOOO(OooOOO);
    }

    public final void eyd3OXAZgV(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (i != getWidth() || i2 != getHeight()) {
            long j2 = this.mTransformOrigin;
            int i3 = C1120OoooO0O.HISPj7KHQ7;
            float f = (float) i;
            setPivotX(Float.intBitsToFloat((int) (j2 >> 32)) * f);
            float f2 = (float) i2;
            setPivotY(Float.intBitsToFloat((int) (4294967295L & this.mTransformOrigin)) * f2);
            this.outlineResolver.cWbN6pumKk(HISPj7KHQ7.SJowARcXwM(f, f2));
            setOutlineProvider(this.outlineResolver.eyd3OXAZgV() != null ? OutlineProvider : null);
            layout(getLeft(), getTop(), getLeft() + i, getTop() + i2);
            OooOO0O();
            this.matrixCache.eyd3OXAZgV();
        }
    }

    public final void forceLayout() {
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / ((float) getResources().getDisplayMetrics().densityDpi);
    }

    public final C1242Oooo0O0 getContainer() {
        return this.container;
    }

    public long getLayerId() {
        return (long) getId();
    }

    public final eyd3OXAZgV getOwnerView() {
        return this.ownerView;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return o00Ooo.HISPj7KHQ7(this.ownerView);
        }
        return -1;
    }

    public final void invalidate() {
        if (!this.isInvalidated) {
            setInvalidated(true);
            super.invalidate();
            this.ownerView.invalidate();
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * ((float) getResources().getDisplayMetrics().densityDpi));
    }
}
