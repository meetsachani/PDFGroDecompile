package oOOO0O0O.o0OoOo;

import android.content.ContentResolver;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Arrays;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C5084DxDJysLV5r extends ProgressBar {
    private final Runnable delayedHide = new C5096Wja3o2vx62(this, 1);
    private final Runnable delayedShow = new C5096Wja3o2vx62(this, 0);
    private final C2663eyd3OXAZgV hideAnimationCallback = new C5098eyd3OXAZgV(1, this);
    /* access modifiers changed from: private */
    public boolean isIndeterminateModeChangeRequested = false;
    private boolean isParentDoneInitializing;
    /* access modifiers changed from: private */
    public long lastShowStartTime = -1;
    private final int minHideDelay;
    public C5085HISPj7KHQ7 o0000OO;
    public final OooO o0000OO0;
    private final int showDelay;
    /* access modifiers changed from: private */
    public int storedProgress;
    /* access modifiers changed from: private */
    public boolean storedProgressAnimated;
    private final C2663eyd3OXAZgV switchIndeterminateModeCallback = new C5098eyd3OXAZgV(0, this);
    /* access modifiers changed from: private */
    public int visibilityAfterHide = 4;

    /* JADX WARNING: type inference failed for: r12v0, types: [java.lang.Object, oOOO0O0O.o0OoOo.BsUTWEAMAI, oOOO0O0O.o0OoOo.OooO] */
    /* JADX WARNING: type inference failed for: r1v19, types: [java.lang.Object, oOOO0O0O.o0OoOo.HISPj7KHQ7] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C5084DxDJysLV5r(android.content.Context r19, android.util.AttributeSet r20) {
        /*
            r18 = this;
            r0 = r18
            r7 = r20
            r1 = 2132018500(0x7f140544, float:1.9675308E38)
            r8 = 2130969432(0x7f040358, float:1.7547546E38)
            r2 = r19
            android.content.Context r1 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r2, r7, r8, r1)
            r0.<init>(r1, r7, r8)
            r1 = -1
            r0.lastShowStartTime = r1
            r9 = 0
            r0.isIndeterminateModeChangeRequested = r9
            r10 = 4
            r0.visibilityAfterHide = r10
            oOOO0O0O.o0OoOo.Wja3o2vx62 r1 = new oOOO0O0O.o0OoOo.Wja3o2vx62
            r2 = 0
            r1.<init>(r0, r2)
            r0.delayedShow = r1
            oOOO0O0O.o0OoOo.Wja3o2vx62 r1 = new oOOO0O0O.o0OoOo.Wja3o2vx62
            r2 = 1
            r1.<init>(r0, r2)
            r0.delayedHide = r1
            oOOO0O0O.o0OoOo.eyd3OXAZgV r1 = new oOOO0O0O.o0OoOo.eyd3OXAZgV
            r2 = 0
            r1.<init>(r2, r0)
            r0.switchIndeterminateModeCallback = r1
            oOOO0O0O.o0OoOo.eyd3OXAZgV r1 = new oOOO0O0O.o0OoOo.eyd3OXAZgV
            r2 = 1
            r1.<init>(r2, r0)
            r0.hideAnimationCallback = r1
            android.content.Context r11 = r18.getContext()
            oOOO0O0O.o0OoOo.OooO r12 = new oOOO0O0O.o0OoOo.OooO
            r12.<init>()
            int[] r1 = new int[r9]
            r12.eyd3OXAZgV = r1
            android.content.res.Resources r1 = r11.getResources()
            r2 = 2131166813(0x7f07065d, float:1.7947882E38)
            int r13 = r1.getDimensionPixelSize(r2)
            int[] r14 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.Wja3o2vx62
            int[] r6 = new int[r9]
            r15 = 2130969432(0x7f040358, float:1.7547546E38)
            r5 = 2132018463(0x7f14051f, float:1.9675233E38)
            oOOO0O0O.o0OoOo00.C5117OooOOOo.Wja3o2vx62(r11, r7, r15, r5)
            r1 = r11
            r2 = r20
            r3 = r14
            r4 = r15
            r19 = r5
            oOOO0O0O.o0OoOo00.C5117OooOOOo.DxDJysLV5r(r1, r2, r3, r4, r5, r6)
            r1 = r19
            android.content.res.TypedArray r1 = r11.obtainStyledAttributes(r7, r14, r15, r1)
            r2 = 9
            int r2 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.eyd3OXAZgV(r11, r1, r2, r13)
            r12.HISPj7KHQ7 = r2
            r2 = 8
            int r2 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.eyd3OXAZgV(r11, r1, r2, r9)
            int r3 = r12.HISPj7KHQ7
            r13 = 2
            int r3 = r3 / r13
            int r2 = java.lang.Math.min(r2, r3)
            r12.Wja3o2vx62 = r2
            r2 = 5
            int r2 = r1.getInt(r2, r9)
            r12.BsUTWEAMAI = r2
            r15 = 1
            int r2 = r1.getInt(r15, r9)
            r12.R7N8DF4OVS = r2
            r2 = 3
            int r2 = r1.getDimensionPixelSize(r2, r9)
            r12.cWbN6pumKk = r2
            boolean r2 = r1.hasValue(r13)
            r6 = -1
            if (r2 != 0) goto L_0x00b4
            r2 = 2130968921(0x7f040159, float:1.754651E38)
            int r2 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.eyd3OXAZgV(r11, r2, r6)
            int[] r2 = new int[]{r2}
            r12.eyd3OXAZgV = r2
            goto L_0x00d8
        L_0x00b4:
            android.util.TypedValue r2 = r1.peekValue(r13)
            int r2 = r2.type
            if (r2 == r15) goto L_0x00c7
            int r2 = r1.getColor(r13, r6)
            int[] r2 = new int[]{r2}
            r12.eyd3OXAZgV = r2
            goto L_0x00d8
        L_0x00c7:
            android.content.res.Resources r2 = r11.getResources()
            int r3 = r1.getResourceId(r13, r6)
            int[] r2 = r2.getIntArray(r3)
            r12.eyd3OXAZgV = r2
            int r2 = r2.length
            if (r2 == 0) goto L_0x019d
        L_0x00d8:
            r2 = 7
            boolean r3 = r1.hasValue(r2)
            if (r3 == 0) goto L_0x00e6
            int r2 = r1.getColor(r2, r6)
            r12.DxDJysLV5r = r2
            goto L_0x0111
        L_0x00e6:
            int[] r2 = r12.eyd3OXAZgV
            r2 = r2[r9]
            r12.DxDJysLV5r = r2
            android.content.res.Resources$Theme r2 = r11.getTheme()
            r3 = 16842803(0x1010033, float:2.36937E-38)
            int[] r3 = new int[]{r3}
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3)
            r3 = 1045220557(0x3e4ccccd, float:0.2)
            float r3 = r2.getFloat(r9, r3)
            r2.recycle()
            r2 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r2
            int r2 = (int) r3
            int r3 = r12.DxDJysLV5r
            int r2 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.HISPj7KHQ7(r3, r2)
            r12.DxDJysLV5r = r2
        L_0x0111:
            r1.recycle()
            int[] r5 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooO0Oo
            int[] r4 = new int[r9]
            r3 = 2130969432(0x7f040358, float:1.7547546E38)
            r2 = 2132018463(0x7f14051f, float:1.9675233E38)
            oOOO0O0O.o0OoOo00.C5117OooOOOo.Wja3o2vx62(r11, r7, r3, r2)
            r1 = r11
            r19 = r2
            r2 = r20
            r16 = r3
            r3 = r5
            r17 = r4
            r4 = r16
            r10 = r5
            r5 = r19
            r6 = r17
            oOOO0O0O.o0OoOo00.C5117OooOOOo.DxDJysLV5r(r1, r2, r3, r4, r5, r6)
            r2 = r19
            r1 = r16
            android.content.res.TypedArray r1 = r11.obtainStyledAttributes(r7, r10, r1, r2)
            int r2 = r1.getInt(r9, r15)
            r12.SJowARcXwM = r2
            int r2 = r1.getInt(r15, r9)
            r12.OyIbF7L6XB = r2
            int r2 = r1.getDimensionPixelSize(r13, r9)
            int r3 = r12.HISPj7KHQ7
            int r2 = java.lang.Math.min(r2, r3)
            r12.OooO0O0 = r2
            r1.recycle()
            r12.HISPj7KHQ7()
            int r1 = r12.OyIbF7L6XB
            if (r1 != r15) goto L_0x0161
            r1 = r15
            goto L_0x0162
        L_0x0161:
            r1 = r9
        L_0x0162:
            r12.OooO00o = r1
            r0.o0000OO0 = r12
            int[] r6 = new int[r9]
            r9 = 2132018463(0x7f14051f, float:1.9675233E38)
            oOOO0O0O.o0OoOo00.C5117OooOOOo.Wja3o2vx62(r11, r7, r8, r9)
            r1 = r11
            r2 = r20
            r3 = r14
            r4 = r8
            r5 = r9
            oOOO0O0O.o0OoOo00.C5117OooOOOo.DxDJysLV5r(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r1 = r11.obtainStyledAttributes(r7, r14, r8, r9)
            r2 = 6
            r3 = -1
            int r2 = r1.getInt(r2, r3)
            r0.showDelay = r2
            r2 = 4
            int r2 = r1.getInt(r2, r3)
            r3 = 1000(0x3e8, float:1.401E-42)
            int r2 = java.lang.Math.min(r2, r3)
            r0.minHideDelay = r2
            r1.recycle()
            oOOO0O0O.o0OoOo.HISPj7KHQ7 r1 = new oOOO0O0O.o0OoOo.HISPj7KHQ7
            r1.<init>()
            r0.o0000OO = r1
            r0.isParentDoneInitializing = r15
            return
        L_0x019d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "indicatorColors cannot be empty when indicatorColor is not used."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOo.C5084DxDJysLV5r.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Nullable
    private C5087OooO0O0 getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().OooO0o0();
        } else if (getProgressDrawable() == null) {
            return null;
        } else {
            return getProgressDrawable().OooO0Oo();
        }
    }

    public final void R7N8DF4OVS() {
        if (this.minHideDelay > 0) {
            this.lastShowStartTime = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    public final boolean SJowARcXwM() {
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (isAttachedToWindow() && getWindowVisibility() == 0) {
            View view = this;
            while (true) {
                if (view.getVisibility() != 0) {
                    break;
                }
                ViewParent parent = view.getParent();
                if (parent == null) {
                    if (getWindowVisibility() == 0) {
                        return true;
                    }
                } else if (!(parent instanceof View)) {
                    break;
                } else {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    public void cWbN6pumKk(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() != null && !z) {
                getProgressDrawable().jumpToCurrentState();
            }
        } else if (getProgressDrawable() != null) {
            this.storedProgress = i;
            this.storedProgressAnimated = z;
            this.isIndeterminateModeChangeRequested = true;
            if (getIndeterminateDrawable().isVisible()) {
                C5085HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO;
                ContentResolver contentResolver = getContext().getContentResolver();
                hISPj7KHQ7.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().OooO0Oo().DxDJysLV5r();
                    return;
                }
            }
            this.switchIndeterminateModeCallback.HISPj7KHQ7(getIndeterminateDrawable());
        }
    }

    @Nullable
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.o0000OO0.R7N8DF4OVS;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.o0000OO0.eyd3OXAZgV;
    }

    public int getIndicatorTrackGapSize() {
        return this.o0000OO0.cWbN6pumKk;
    }

    public int getShowAnimationBehavior() {
        return this.o0000OO0.BsUTWEAMAI;
    }

    public int getTrackColor() {
        return this.o0000OO0.DxDJysLV5r;
    }

    public int getTrackCornerRadius() {
        return this.o0000OO0.Wja3o2vx62;
    }

    public int getTrackThickness() {
        return this.o0000OO0.HISPj7KHQ7;
    }

    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!(getProgressDrawable() == null || getIndeterminateDrawable() == null)) {
            getIndeterminateDrawable().OooO0Oo().eyd3OXAZgV(this.switchIndeterminateModeCallback);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().cWbN6pumKk(this.hideAnimationCallback);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().cWbN6pumKk(this.hideAnimationCallback);
        }
        if (SJowARcXwM()) {
            R7N8DF4OVS();
        }
    }

    public final void onDetachedFromWindow() {
        removeCallbacks(this.delayedHide);
        removeCallbacks(this.delayedShow);
        ((C5093OyIbF7L6XB) getCurrentDrawable()).OyIbF7L6XB(false, false, false);
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().OooO0O0(this.hideAnimationCallback);
            getIndeterminateDrawable().OooO0Oo().R7N8DF4OVS();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().OooO0O0(this.hideAnimationCallback);
        }
        super.onDetachedFromWindow();
    }

    public final synchronized void onDraw(Canvas canvas) {
        try {
            int save = canvas.save();
            if (getPaddingLeft() == 0) {
                if (getPaddingTop() != 0) {
                }
                if (!(getPaddingRight() == 0 && getPaddingBottom() == 0)) {
                    canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
                }
                getCurrentDrawable().draw(canvas);
                canvas.restoreToCount(save);
            }
            canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(save);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void onMeasure(int i, int i2) {
        try {
            C5087OooO0O0 currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate != null) {
                setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i), ((OooO) ((C5090OooO0o0) currentDrawingDelegate).HISPj7KHQ7).HISPj7KHQ7 < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i2) : ((OooO) ((C5090OooO0o0) currentDrawingDelegate).HISPj7KHQ7).HISPj7KHQ7 + getPaddingTop() + getPaddingBottom());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        boolean z = i == 0;
        if (this.isParentDoneInitializing) {
            ((C5093OyIbF7L6XB) getCurrentDrawable()).OyIbF7L6XB(SJowARcXwM(), false, z);
        }
    }

    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.isParentDoneInitializing) {
            ((C5093OyIbF7L6XB) getCurrentDrawable()).OyIbF7L6XB(SJowARcXwM(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(@NonNull C5085HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO = hISPj7KHQ7;
        if (getProgressDrawable() != null) {
            getProgressDrawable().o0000OOO = hISPj7KHQ7;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().o0000OOO = hISPj7KHQ7;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.o0000OO0.R7N8DF4OVS = i;
        invalidate();
    }

    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z != isIndeterminate()) {
                C5093OyIbF7L6XB oyIbF7L6XB = (C5093OyIbF7L6XB) getCurrentDrawable();
                if (oyIbF7L6XB != null) {
                    oyIbF7L6XB.OyIbF7L6XB(false, false, false);
                }
                super.setIndeterminate(z);
                C5093OyIbF7L6XB oyIbF7L6XB2 = (C5093OyIbF7L6XB) getCurrentDrawable();
                if (oyIbF7L6XB2 != null) {
                    oyIbF7L6XB2.OyIbF7L6XB(SJowARcXwM(), false, false);
                }
                if ((oyIbF7L6XB2 instanceof C5089OooO0Oo) && SJowARcXwM()) {
                    ((C5089OooO0Oo) oyIbF7L6XB2).OooO0Oo().BsUTWEAMAI();
                }
                this.isIndeterminateModeChangeRequested = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setIndeterminateDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable((Drawable) null);
        } else if (drawable instanceof C5089OooO0Oo) {
            ((C5093OyIbF7L6XB) drawable).OyIbF7L6XB(false, false, false);
            super.setIndeterminateDrawable(drawable);
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{C5032HISPj7KHQ7.eyd3OXAZgV(getContext(), R.attr.colorPrimary, -1)};
        }
        if (!Arrays.equals(getIndicatorColor(), iArr)) {
            this.o0000OO0.eyd3OXAZgV = iArr;
            getIndeterminateDrawable().OooO0Oo().Wja3o2vx62();
            invalidate();
        }
    }

    public void setIndicatorTrackGapSize(int i) {
        OooO oooO = this.o0000OO0;
        if (oooO.cWbN6pumKk != i) {
            oooO.cWbN6pumKk = i;
            oooO.HISPj7KHQ7();
            invalidate();
        }
    }

    public synchronized void setProgress(int i) {
        if (!isIndeterminate()) {
            cWbN6pumKk(i, false);
        }
    }

    public void setProgressDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable((Drawable) null);
        } else if (drawable instanceof C5097cWbN6pumKk) {
            C5097cWbN6pumKk cwbn6pumkk = (C5097cWbN6pumKk) drawable;
            cwbn6pumkk.OyIbF7L6XB(false, false, false);
            super.setProgressDrawable(cwbn6pumkk);
            cwbn6pumkk.setLevel((int) ((((float) getProgress()) / ((float) getMax())) * 10000.0f));
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.o0000OO0.BsUTWEAMAI = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        OooO oooO = this.o0000OO0;
        if (oooO.DxDJysLV5r != i) {
            oooO.DxDJysLV5r = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        OooO oooO = this.o0000OO0;
        if (oooO.Wja3o2vx62 != i) {
            oooO.Wja3o2vx62 = Math.min(i, oooO.HISPj7KHQ7 / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i) {
        OooO oooO = this.o0000OO0;
        if (oooO.HISPj7KHQ7 != i) {
            oooO.HISPj7KHQ7 = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i == 0 || i == 4 || i == 8) {
            this.visibilityAfterHide = i;
            return;
        }
        throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
    }

    @Nullable
    public C5089OooO0Oo getIndeterminateDrawable() {
        return (C5089OooO0Oo) super.getIndeterminateDrawable();
    }

    @Nullable
    public C5097cWbN6pumKk getProgressDrawable() {
        return (C5097cWbN6pumKk) super.getProgressDrawable();
    }
}
