package oOOO0O0O.o0OoOooO;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.BitSet;
import java.util.Objects;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OoOOO.C5041eyd3OXAZgV;
import oOOO0O0O.o0OoOOOO.C5043HISPj7KHQ7;
import oOOO0O0O.o0OoOoo.C5138HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOooO.SJowARcXwM  reason: case insensitive filesystem */
public class C5165SJowARcXwM extends Drawable implements C5159OooOOOO {
    private static final float SHADOW_OFFSET_MULTIPLIER = 0.25f;
    private static final float SHADOW_RADIUS_MULTIPLIER = 0.75f;
    private static final String TAG = "SJowARcXwM";
    private static final Paint clearPaint;
    public static final /* synthetic */ int o0000OO0 = 0;
    /* access modifiers changed from: private */
    public final BitSet containsIncompatibleShadowOp;
    /* access modifiers changed from: private */
    public final C5158OooOOO0[] cornerShadowOperation;
    private C5167cWbN6pumKk drawableState;
    /* access modifiers changed from: private */
    public final C5158OooOOO0[] edgeShadowOperation;
    private final Paint fillPaint;
    private final RectF insetRectF;
    private final Matrix matrix;
    private final Path path;
    @NonNull
    private final RectF pathBounds;
    /* access modifiers changed from: private */
    public boolean pathDirty;
    private final Path pathInsetByStroke;
    private final C5150OooO0o pathProvider;
    @NonNull
    private final C5151OooO0o0 pathShadowListener;
    private final RectF rectF;
    private int resolvedTintColor;
    private final Region scratchRegion;
    private boolean shadowBitmapDrawingEnable;
    private final C5138HISPj7KHQ7 shadowRenderer;
    private final Paint strokePaint;
    private C5148OooO0OO strokeShapeAppearance;
    @Nullable
    private PorterDuffColorFilter strokeTintFilter;
    @Nullable
    private PorterDuffColorFilter tintFilter;
    private final Region transparentRegion;

    static {
        Paint paint = new Paint(1);
        clearPaint = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C5165SJowARcXwM() {
        this(new C5148OooO0OO());
    }

    public final ColorStateList OooO() {
        return this.drawableState.eyd3OXAZgV;
    }

    public final void OooO00o(Canvas canvas) {
        if (this.containsIncompatibleShadowOp.cardinality() > 0) {
            Log.w(TAG, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.drawableState.OooO != 0) {
            canvas.drawPath(this.path, this.shadowRenderer.eyd3OXAZgV());
        }
        for (int i = 0; i < 4; i++) {
            C5158OooOOO0 oooOOO0 = this.cornerShadowOperation[i];
            C5138HISPj7KHQ7 hISPj7KHQ7 = this.shadowRenderer;
            int i2 = this.drawableState.OooO0oo;
            Matrix matrix2 = C5158OooOOO0.Wja3o2vx62;
            oooOOO0.HISPj7KHQ7(matrix2, hISPj7KHQ7, i2, canvas);
            this.edgeShadowOperation[i].HISPj7KHQ7(matrix2, this.shadowRenderer, this.drawableState.OooO0oo, canvas);
        }
        if (this.shadowBitmapDrawingEnable) {
            C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
            int sin = (int) (Math.sin(Math.toRadians((double) cwbn6pumkk.OooOO0)) * ((double) cwbn6pumkk.OooO));
            C5167cWbN6pumKk cwbn6pumkk2 = this.drawableState;
            int cos = (int) (Math.cos(Math.toRadians((double) cwbn6pumkk2.OooOO0)) * ((double) cwbn6pumkk2.OooO));
            canvas.translate((float) (-sin), (float) (-cos));
            canvas.drawPath(this.path, clearPaint);
            canvas.translate((float) sin, (float) cos);
        }
    }

    public final void OooO0O0(Canvas canvas, Paint paint, Path path2, RectF rectF2) {
        OooO0OO(canvas, paint, path2, this.drawableState.HISPj7KHQ7, rectF2);
    }

    public final void OooO0OO(Canvas canvas, Paint paint, Path path2, C5148OooO0OO oooO0OO, RectF rectF2) {
        if (oooO0OO.DxDJysLV5r(rectF2)) {
            float HISPj7KHQ7 = oooO0OO.R7N8DF4OVS.HISPj7KHQ7(rectF2) * this.drawableState.OooO00o;
            canvas.drawRoundRect(rectF2, HISPj7KHQ7, HISPj7KHQ7, paint);
            return;
        }
        canvas.drawPath(path2, paint);
    }

    public void OooO0Oo(Canvas canvas) {
        Paint paint = this.strokePaint;
        Path path2 = this.pathInsetByStroke;
        C5148OooO0OO oooO0OO = this.strokeShapeAppearance;
        this.insetRectF.set(OooO0oO());
        float strokeWidth = OooOOO() ? this.strokePaint.getStrokeWidth() / 2.0f : 0.0f;
        this.insetRectF.inset(strokeWidth, strokeWidth);
        OooO0OO(canvas, paint, path2, oooO0OO, this.insetRectF);
    }

    public final float OooO0o() {
        return this.drawableState.HISPj7KHQ7.cWbN6pumKk.HISPj7KHQ7(OooO0oO());
    }

    public final float OooO0o0() {
        return this.drawableState.HISPj7KHQ7.SJowARcXwM.HISPj7KHQ7(OooO0oO());
    }

    public final RectF OooO0oO() {
        this.rectF.set(getBounds());
        return this.rectF;
    }

    public final float OooO0oo() {
        return this.drawableState.OooO0o0;
    }

    public final float OooOO0() {
        return this.drawableState.OooO00o;
    }

    public final C5148OooO0OO OooOO0O() {
        return this.drawableState.HISPj7KHQ7;
    }

    public final float OooOO0o() {
        return this.drawableState.HISPj7KHQ7.BsUTWEAMAI.HISPj7KHQ7(OooO0oO());
    }

    public final boolean OooOOO() {
        Paint.Style style = this.drawableState.OooOO0o;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.strokePaint.getStrokeWidth() > 0.0f;
    }

    public final float OooOOO0() {
        return this.drawableState.HISPj7KHQ7.R7N8DF4OVS.HISPj7KHQ7(OooO0oO());
    }

    public final void OooOOOO(Context context) {
        this.drawableState.Wja3o2vx62 = new C5043HISPj7KHQ7(context);
        OooOooo();
    }

    public final boolean OooOOOo() {
        C5043HISPj7KHQ7 hISPj7KHQ7 = this.drawableState.Wja3o2vx62;
        return hISPj7KHQ7 != null && hISPj7KHQ7.eyd3OXAZgV();
    }

    public final void OooOOo(float f) {
        setShapeAppearanceModel(this.drawableState.HISPj7KHQ7.BsUTWEAMAI(f));
    }

    public final boolean OooOOo0() {
        return this.drawableState.HISPj7KHQ7.DxDJysLV5r(OooO0oO());
    }

    public final void OooOOoo(C5163OyIbF7L6XB oyIbF7L6XB) {
        C5148OooO0OO oooO0OO = this.drawableState.HISPj7KHQ7;
        oooO0OO.getClass();
        C5147OooO0O0 oooO0O0 = new C5147OooO0O0(oooO0OO);
        oooO0O0.DxDJysLV5r(oyIbF7L6XB);
        setShapeAppearanceModel(oooO0O0.HISPj7KHQ7());
    }

    public final void OooOo(float f) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        if (cwbn6pumkk.OooO0Oo != f) {
            cwbn6pumkk.OooO0Oo = f;
            OooOooo();
        }
    }

    public final void OooOo0(ColorStateList colorStateList) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        if (cwbn6pumkk.eyd3OXAZgV != colorStateList) {
            cwbn6pumkk.eyd3OXAZgV = colorStateList;
            onStateChange(getState());
        }
    }

    public final void OooOo00(float f) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        if (cwbn6pumkk.OooO0o0 != f) {
            cwbn6pumkk.OooO0o0 = f;
            OooOooo();
        }
    }

    public final void OooOo0O(float f) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        if (cwbn6pumkk.OooO00o != f) {
            cwbn6pumkk.OooO00o = f;
            this.pathDirty = true;
            invalidateSelf();
        }
    }

    public final void OooOo0o(int i, int i2, int i3, int i4) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        if (cwbn6pumkk.SJowARcXwM == null) {
            cwbn6pumkk.SJowARcXwM = new Rect();
        }
        this.drawableState.SJowARcXwM.set(0, i2, 0, i4);
        invalidateSelf();
    }

    public final void OooOoO() {
        this.shadowRenderer.DxDJysLV5r(-12303292);
        this.drawableState.OooOO0O = false;
        super.invalidateSelf();
    }

    public final void OooOoO0(boolean z) {
        this.shadowBitmapDrawingEnable = z;
    }

    public final void OooOoOO(ColorStateList colorStateList) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        if (cwbn6pumkk.DxDJysLV5r != colorStateList) {
            cwbn6pumkk.DxDJysLV5r = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean OooOoo(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.drawableState.eyd3OXAZgV == null || (color2 = this.fillPaint.getColor()) == (colorForState2 = this.drawableState.eyd3OXAZgV.getColorForState(iArr, color2))) {
            z = false;
        } else {
            this.fillPaint.setColor(colorForState2);
            z = true;
        }
        if (this.drawableState.DxDJysLV5r == null || (color = this.strokePaint.getColor()) == (colorForState = this.drawableState.DxDJysLV5r.getColorForState(iArr, color))) {
            return z;
        }
        this.strokePaint.setColor(colorForState);
        return true;
    }

    public final void OooOoo0(float f) {
        this.drawableState.OooO0O0 = f;
        invalidateSelf();
    }

    public final boolean OooOooO() {
        PorterDuffColorFilter porterDuffColorFilter = this.tintFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.strokeTintFilter;
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        this.tintFilter = SJowARcXwM(cwbn6pumkk.R7N8DF4OVS, cwbn6pumkk.cWbN6pumKk, this.fillPaint, true);
        C5167cWbN6pumKk cwbn6pumkk2 = this.drawableState;
        this.strokeTintFilter = SJowARcXwM(cwbn6pumkk2.BsUTWEAMAI, cwbn6pumkk2.cWbN6pumKk, this.strokePaint, false);
        C5167cWbN6pumKk cwbn6pumkk3 = this.drawableState;
        if (cwbn6pumkk3.OooOO0O) {
            this.shadowRenderer.DxDJysLV5r(cwbn6pumkk3.R7N8DF4OVS.getColorForState(getState(), 0));
        }
        return !Objects.equals(porterDuffColorFilter, this.tintFilter) || !Objects.equals(porterDuffColorFilter2, this.strokeTintFilter);
    }

    public final void OooOooo() {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        float f = cwbn6pumkk.OooO0o0 + cwbn6pumkk.OooO0o;
        cwbn6pumkk.OooO0oo = (int) Math.ceil((double) (0.75f * f));
        this.drawableState.OooO = (int) Math.ceil((double) (f * SHADOW_OFFSET_MULTIPLIER));
        OooOooO();
        super.invalidateSelf();
    }

    public final int OyIbF7L6XB(int i) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        float f = cwbn6pumkk.OooO0o0 + cwbn6pumkk.OooO0o + cwbn6pumkk.OooO0Oo;
        C5043HISPj7KHQ7 hISPj7KHQ7 = cwbn6pumkk.Wja3o2vx62;
        return hISPj7KHQ7 != null ? hISPj7KHQ7.Wja3o2vx62(f, i) : i;
    }

    public final void R7N8DF4OVS(RectF rectF2, Path path2) {
        cWbN6pumKk(rectF2, path2);
        if (this.drawableState.OyIbF7L6XB != 1.0f) {
            this.matrix.reset();
            Matrix matrix2 = this.matrix;
            float f = this.drawableState.OyIbF7L6XB;
            matrix2.setScale(f, f, rectF2.width() / 2.0f, rectF2.height() / 2.0f);
            path2.transform(this.matrix);
        }
        path2.computeBounds(this.pathBounds, true);
    }

    public final PorterDuffColorFilter SJowARcXwM(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (colorStateList == null || mode == null) {
            if (z) {
                int color = paint.getColor();
                int OyIbF7L6XB = OyIbF7L6XB(color);
                this.resolvedTintColor = OyIbF7L6XB;
                if (OyIbF7L6XB != color) {
                    porterDuffColorFilter = new PorterDuffColorFilter(OyIbF7L6XB, PorterDuff.Mode.SRC_IN);
                    return porterDuffColorFilter;
                }
            }
            porterDuffColorFilter = null;
            return porterDuffColorFilter;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = OyIbF7L6XB(colorForState);
        }
        this.resolvedTintColor = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public final void cWbN6pumKk(RectF rectF2, Path path2) {
        C5150OooO0o oooO0o = this.pathProvider;
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        C5148OooO0OO oooO0OO = cwbn6pumkk.HISPj7KHQ7;
        float f = cwbn6pumkk.OooO00o;
        oooO0o.HISPj7KHQ7(oooO0OO, f, rectF2, this.pathShadowListener, path2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0100, code lost:
        if (r3 < 29) goto L_0x0102;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void draw(android.graphics.Canvas r14) {
        /*
            r13 = this;
            android.graphics.Paint r0 = r13.fillPaint
            android.graphics.PorterDuffColorFilter r1 = r13.tintFilter
            r0.setColorFilter(r1)
            android.graphics.Paint r0 = r13.fillPaint
            int r0 = r0.getAlpha()
            android.graphics.Paint r1 = r13.fillPaint
            oOOO0O0O.o0OoOooO.cWbN6pumKk r2 = r13.drawableState
            int r2 = r2.OooO0OO
            int r3 = r2 >>> 7
            int r2 = r2 + r3
            int r2 = r2 * r0
            int r2 = r2 >>> 8
            r1.setAlpha(r2)
            android.graphics.Paint r1 = r13.strokePaint
            android.graphics.PorterDuffColorFilter r2 = r13.strokeTintFilter
            r1.setColorFilter(r2)
            android.graphics.Paint r1 = r13.strokePaint
            oOOO0O0O.o0OoOooO.cWbN6pumKk r2 = r13.drawableState
            float r2 = r2.OooO0O0
            r1.setStrokeWidth(r2)
            android.graphics.Paint r1 = r13.strokePaint
            int r1 = r1.getAlpha()
            android.graphics.Paint r2 = r13.strokePaint
            oOOO0O0O.o0OoOooO.cWbN6pumKk r3 = r13.drawableState
            int r3 = r3.OooO0OO
            int r4 = r3 >>> 7
            int r3 = r3 + r4
            int r3 = r3 * r1
            int r3 = r3 >>> 8
            r2.setAlpha(r3)
            boolean r2 = r13.pathDirty
            if (r2 == 0) goto L_0x00e0
            boolean r2 = r13.OooOOO()
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            if (r2 == 0) goto L_0x0056
            android.graphics.Paint r2 = r13.strokePaint
            float r2 = r2.getStrokeWidth()
            float r2 = r2 / r4
            goto L_0x0057
        L_0x0056:
            r2 = r3
        L_0x0057:
            float r2 = -r2
            oOOO0O0O.o0OoOooO.cWbN6pumKk r5 = r13.drawableState
            oOOO0O0O.o0OoOooO.OooO0OO r5 = r5.HISPj7KHQ7
            r5.getClass()
            oOOO0O0O.o0OoOooO.OooO0O0 r6 = new oOOO0O0O.o0OoOooO.OooO0O0
            r6.<init>(r5)
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r7 = r5.BsUTWEAMAI
            boolean r8 = r7 instanceof oOOO0O0O.o0OoOooO.C5163OyIbF7L6XB
            if (r8 == 0) goto L_0x006b
            goto L_0x0071
        L_0x006b:
            oOOO0O0O.o0OoOooO.Wja3o2vx62 r8 = new oOOO0O0O.o0OoOooO.Wja3o2vx62
            r8.<init>(r2, r7)
            r7 = r8
        L_0x0071:
            r6.OooO0oO(r7)
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r7 = r5.R7N8DF4OVS
            boolean r8 = r7 instanceof oOOO0O0O.o0OoOooO.C5163OyIbF7L6XB
            if (r8 == 0) goto L_0x007b
            goto L_0x0081
        L_0x007b:
            oOOO0O0O.o0OoOooO.Wja3o2vx62 r8 = new oOOO0O0O.o0OoOooO.Wja3o2vx62
            r8.<init>(r2, r7)
            r7 = r8
        L_0x0081:
            r6.OooOO0O(r7)
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r7 = r5.SJowARcXwM
            boolean r8 = r7 instanceof oOOO0O0O.o0OoOooO.C5163OyIbF7L6XB
            if (r8 == 0) goto L_0x008b
            goto L_0x0091
        L_0x008b:
            oOOO0O0O.o0OoOooO.Wja3o2vx62 r8 = new oOOO0O0O.o0OoOooO.Wja3o2vx62
            r8.<init>(r2, r7)
            r7 = r8
        L_0x0091:
            r6.SJowARcXwM(r7)
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r5 = r5.cWbN6pumKk
            boolean r7 = r5 instanceof oOOO0O0O.o0OoOooO.C5163OyIbF7L6XB
            if (r7 == 0) goto L_0x009b
            goto L_0x00a1
        L_0x009b:
            oOOO0O0O.o0OoOooO.Wja3o2vx62 r7 = new oOOO0O0O.o0OoOooO.Wja3o2vx62
            r7.<init>(r2, r5)
            r5 = r7
        L_0x00a1:
            r6.OooO0OO(r5)
            oOOO0O0O.o0OoOooO.OooO0OO r8 = r6.HISPj7KHQ7()
            r13.strokeShapeAppearance = r8
            oOOO0O0O.o0OoOooO.OooO0o r7 = r13.pathProvider
            oOOO0O0O.o0OoOooO.cWbN6pumKk r2 = r13.drawableState
            float r9 = r2.OooO00o
            android.graphics.RectF r2 = r13.insetRectF
            android.graphics.RectF r5 = r13.OooO0oO()
            r2.set(r5)
            boolean r2 = r13.OooOOO()
            if (r2 == 0) goto L_0x00c7
            android.graphics.Paint r2 = r13.strokePaint
            float r2 = r2.getStrokeWidth()
            float r3 = r2 / r4
        L_0x00c7:
            android.graphics.RectF r2 = r13.insetRectF
            r2.inset(r3, r3)
            android.graphics.RectF r10 = r13.insetRectF
            android.graphics.Path r12 = r13.pathInsetByStroke
            r11 = 0
            r7.HISPj7KHQ7(r8, r9, r10, r11, r12)
            android.graphics.RectF r2 = r13.OooO0oO()
            android.graphics.Path r3 = r13.path
            r13.R7N8DF4OVS(r2, r3)
            r2 = 0
            r13.pathDirty = r2
        L_0x00e0:
            oOOO0O0O.o0OoOooO.cWbN6pumKk r2 = r13.drawableState
            int r3 = r2.OooO0oO
            r4 = 1
            if (r3 == r4) goto L_0x01bc
            int r2 = r2.OooO0oo
            if (r2 <= 0) goto L_0x01bc
            r2 = 2
            if (r3 == r2) goto L_0x0102
            int r3 = android.os.Build.VERSION.SDK_INT
            boolean r4 = r13.OooOOo0()
            if (r4 != 0) goto L_0x01bc
            android.graphics.Path r4 = r13.path
            boolean r4 = r4.isConvex()
            if (r4 != 0) goto L_0x01bc
            r4 = 29
            if (r3 >= r4) goto L_0x01bc
        L_0x0102:
            r14.save()
            oOOO0O0O.o0OoOooO.cWbN6pumKk r3 = r13.drawableState
            int r4 = r3.OooO
            double r4 = (double) r4
            int r3 = r3.OooOO0
            double r6 = (double) r3
            double r6 = java.lang.Math.toRadians(r6)
            double r6 = java.lang.Math.sin(r6)
            double r6 = r6 * r4
            int r3 = (int) r6
            oOOO0O0O.o0OoOooO.cWbN6pumKk r4 = r13.drawableState
            int r5 = r4.OooO
            double r5 = (double) r5
            int r4 = r4.OooOO0
            double r7 = (double) r4
            double r7 = java.lang.Math.toRadians(r7)
            double r7 = java.lang.Math.cos(r7)
            double r7 = r7 * r5
            int r4 = (int) r7
            float r3 = (float) r3
            float r4 = (float) r4
            r14.translate(r3, r4)
            boolean r3 = r13.shadowBitmapDrawingEnable
            if (r3 != 0) goto L_0x013a
            r13.OooO00o(r14)
            r14.restore()
            goto L_0x01bc
        L_0x013a:
            android.graphics.RectF r3 = r13.pathBounds
            float r3 = r3.width()
            android.graphics.Rect r4 = r13.getBounds()
            int r4 = r4.width()
            float r4 = (float) r4
            float r3 = r3 - r4
            int r3 = (int) r3
            android.graphics.RectF r4 = r13.pathBounds
            float r4 = r4.height()
            android.graphics.Rect r5 = r13.getBounds()
            int r5 = r5.height()
            float r5 = (float) r5
            float r4 = r4 - r5
            int r4 = (int) r4
            if (r3 < 0) goto L_0x01b4
            if (r4 < 0) goto L_0x01b4
            android.graphics.RectF r5 = r13.pathBounds
            float r5 = r5.width()
            int r5 = (int) r5
            oOOO0O0O.o0OoOooO.cWbN6pumKk r6 = r13.drawableState
            int r6 = r6.OooO0oo
            int r6 = r6 * r2
            int r6 = r6 + r5
            int r6 = r6 + r3
            android.graphics.RectF r5 = r13.pathBounds
            float r5 = r5.height()
            int r5 = (int) r5
            oOOO0O0O.o0OoOooO.cWbN6pumKk r7 = r13.drawableState
            int r7 = r7.OooO0oo
            int r7 = r7 * r2
            int r7 = r7 + r5
            int r7 = r7 + r4
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r6, r7, r2)
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r2)
            android.graphics.Rect r6 = r13.getBounds()
            int r6 = r6.left
            oOOO0O0O.o0OoOooO.cWbN6pumKk r7 = r13.drawableState
            int r7 = r7.OooO0oo
            int r6 = r6 - r7
            int r6 = r6 - r3
            float r3 = (float) r6
            android.graphics.Rect r6 = r13.getBounds()
            int r6 = r6.top
            oOOO0O0O.o0OoOooO.cWbN6pumKk r7 = r13.drawableState
            int r7 = r7.OooO0oo
            int r6 = r6 - r7
            int r6 = r6 - r4
            float r4 = (float) r6
            float r6 = -r3
            float r7 = -r4
            r5.translate(r6, r7)
            r13.OooO00o(r5)
            r5 = 0
            r14.drawBitmap(r2, r3, r4, r5)
            r2.recycle()
            r14.restore()
            goto L_0x01bc
        L_0x01b4:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid shadow bounds. Check that the treatments result in a valid path."
            r14.<init>(r0)
            throw r14
        L_0x01bc:
            oOOO0O0O.o0OoOooO.cWbN6pumKk r2 = r13.drawableState
            android.graphics.Paint$Style r3 = r2.OooOO0o
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL_AND_STROKE
            if (r3 == r4) goto L_0x01c8
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL
            if (r3 != r4) goto L_0x01d7
        L_0x01c8:
            android.graphics.Paint r7 = r13.fillPaint
            android.graphics.Path r8 = r13.path
            oOOO0O0O.o0OoOooO.OooO0OO r9 = r2.HISPj7KHQ7
            android.graphics.RectF r10 = r13.OooO0oO()
            r5 = r13
            r6 = r14
            r5.OooO0OO(r6, r7, r8, r9, r10)
        L_0x01d7:
            boolean r2 = r13.OooOOO()
            if (r2 == 0) goto L_0x01e0
            r13.OooO0Oo(r14)
        L_0x01e0:
            android.graphics.Paint r14 = r13.fillPaint
            r14.setAlpha(r0)
            android.graphics.Paint r14 = r13.strokePaint
            r14.setAlpha(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOooO.C5165SJowARcXwM.draw(android.graphics.Canvas):void");
    }

    public int getAlpha() {
        return this.drawableState.OooO0OO;
    }

    public final Drawable.ConstantState getConstantState() {
        return this.drawableState;
    }

    public int getOpacity() {
        return -3;
    }

    public void getOutline(Outline outline) {
        if (this.drawableState.OooO0oO != 2) {
            if (OooOOo0()) {
                outline.setRoundRect(getBounds(), OooOO0o() * this.drawableState.OooO00o);
                return;
            }
            R7N8DF4OVS(OooO0oO(), this.path);
            C5041eyd3OXAZgV.Wja3o2vx62(outline, this.path);
        }
    }

    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.drawableState.SJowARcXwM;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public final Region getTransparentRegion() {
        this.transparentRegion.set(getBounds());
        R7N8DF4OVS(OooO0oO(), this.path);
        this.scratchRegion.setPath(this.path, this.transparentRegion);
        this.transparentRegion.op(this.scratchRegion, Region.Op.DIFFERENCE);
        return this.transparentRegion;
    }

    public final void invalidateSelf() {
        this.pathDirty = true;
        super.invalidateSelf();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        r0 = r1.drawableState.DxDJysLV5r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        r0 = r1.drawableState.eyd3OXAZgV;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r1.drawableState.R7N8DF4OVS;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r0 = r1.drawableState.BsUTWEAMAI;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isStateful() {
        /*
            r1 = this;
            boolean r0 = super.isStateful()
            if (r0 != 0) goto L_0x0039
            oOOO0O0O.o0OoOooO.cWbN6pumKk r0 = r1.drawableState
            android.content.res.ColorStateList r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x0012
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x0039
        L_0x0012:
            oOOO0O0O.o0OoOooO.cWbN6pumKk r0 = r1.drawableState
            android.content.res.ColorStateList r0 = r0.BsUTWEAMAI
            if (r0 == 0) goto L_0x001e
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x0039
        L_0x001e:
            oOOO0O0O.o0OoOooO.cWbN6pumKk r0 = r1.drawableState
            android.content.res.ColorStateList r0 = r0.DxDJysLV5r
            if (r0 == 0) goto L_0x002a
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x0039
        L_0x002a:
            oOOO0O0O.o0OoOooO.cWbN6pumKk r0 = r1.drawableState
            android.content.res.ColorStateList r0 = r0.eyd3OXAZgV
            if (r0 == 0) goto L_0x0037
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r0 = 0
            goto L_0x003a
        L_0x0039:
            r0 = 1
        L_0x003a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOooO.C5165SJowARcXwM.isStateful():boolean");
    }

    public Drawable mutate() {
        this.drawableState = new C5167cWbN6pumKk(this.drawableState);
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        this.pathDirty = true;
        super.onBoundsChange(rect);
    }

    public boolean onStateChange(int[] iArr) {
        boolean z = OooOoo(iArr) || OooOooO();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public void setAlpha(int i) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        if (cwbn6pumkk.OooO0OO != i) {
            cwbn6pumkk.OooO0OO = i;
            super.invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.drawableState.getClass();
        super.invalidateSelf();
    }

    public final void setShapeAppearanceModel(C5148OooO0OO oooO0OO) {
        this.drawableState.HISPj7KHQ7 = oooO0OO;
        invalidateSelf();
    }

    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    public void setTintList(ColorStateList colorStateList) {
        this.drawableState.R7N8DF4OVS = colorStateList;
        OooOooO();
        super.invalidateSelf();
    }

    public void setTintMode(PorterDuff.Mode mode) {
        C5167cWbN6pumKk cwbn6pumkk = this.drawableState;
        if (cwbn6pumkk.cWbN6pumKk != mode) {
            cwbn6pumkk.cWbN6pumKk = mode;
            OooOooO();
            super.invalidateSelf();
        }
    }

    public C5165SJowARcXwM(Context context, AttributeSet attributeSet, int i, int i2) {
        this(C5148OooO0OO.Wja3o2vx62(context, attributeSet, i, i2).HISPj7KHQ7());
    }

    public C5165SJowARcXwM(C5148OooO0OO oooO0OO) {
        this(new C5167cWbN6pumKk(oooO0OO));
    }

    public C5165SJowARcXwM(C5167cWbN6pumKk cwbn6pumkk) {
        C5150OooO0o oooO0o;
        this.cornerShadowOperation = new C5158OooOOO0[4];
        this.edgeShadowOperation = new C5158OooOOO0[4];
        this.containsIncompatibleShadowOp = new BitSet(8);
        this.matrix = new Matrix();
        this.path = new Path();
        this.pathInsetByStroke = new Path();
        this.rectF = new RectF();
        this.insetRectF = new RectF();
        this.transparentRegion = new Region();
        this.scratchRegion = new Region();
        Paint paint = new Paint(1);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        this.strokePaint = paint2;
        this.shadowRenderer = new C5138HISPj7KHQ7();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            oooO0o = C5149OooO0Oo.HISPj7KHQ7;
        } else {
            oooO0o = new C5150OooO0o();
        }
        this.pathProvider = oooO0o;
        this.pathBounds = new RectF();
        this.shadowBitmapDrawingEnable = true;
        this.drawableState = cwbn6pumkk;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        OooOooO();
        OooOoo(getState());
        this.pathShadowListener = new SJowARcXwM(this, 21);
    }
}
