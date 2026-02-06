package oOOO0O0O.oO0OOo0O;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar;
import java.text.DecimalFormat;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00oOoo0.C3185OooOO0;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOo0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7873Wja3o2vx62 {
    @Nullable
    private ValueAnimator anim;
    private int bottom;
    private float currPercent;
    @NotNull
    private final Path indicatorArrowPath = new Path();
    private int indicatorArrowSize;
    private int indicatorBackgroundColor;
    @Nullable
    private Bitmap indicatorBitmap;
    private int indicatorDrawableId;
    private int indicatorHeight;
    private int indicatorMargin;
    private int indicatorPaddingBottom;
    private int indicatorPaddingLeft;
    private int indicatorPaddingRight;
    private int indicatorPaddingTop;
    private float indicatorRadius;
    @NotNull
    private final Rect indicatorRect = new Rect();
    private int indicatorShowMode;
    private int indicatorTextColor;
    @Nullable
    private DecimalFormat indicatorTextDecimalFormatNew;
    @NotNull
    private final Rect indicatorTextRect = new Rect();
    private float indicatorTextSize;
    @Nullable
    private String indicatorTextStringFormatNew;
    private int indicatorWidth;
    private boolean isActivateNew;
    private final boolean isLeft;
    private boolean isShowIndicator;
    private boolean isVisibleNew = true;
    private int left;
    private float material;
    @NotNull
    private final Paint paint = new Paint(1);
    @NotNull
    private final RangeSeekBar rangeSeekBar;
    private int right;
    private int scaleThumbHeight;
    private int scaleThumbWidth;
    @Nullable
    private Bitmap thumbBitmap;
    private int thumbDrawableId;
    private int thumbHeight;
    @Nullable
    private Bitmap thumbInactivatedBitmap;
    private int thumbInactivatedDrawableId;
    private float thumbScaleRatioNew = 1.0f;
    private int thumbWidth;
    private int top;
    @Nullable
    private String userText2Draw;

    public C7873Wja3o2vx62(RangeSeekBar rangeSeekBar2, AttributeSet attributeSet, boolean z) {
        C8255OooO0o0.OooOOO0(rangeSeekBar2, "rangeSeekBar");
        this.rangeSeekBar = rangeSeekBar2;
        this.isLeft = z;
        TypedArray obtainStyledAttributes = DxDJysLV5r().obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.cWbN6pumKk);
        if (obtainStyledAttributes != null) {
            this.indicatorMargin = (int) obtainStyledAttributes.getDimension(5, 0.0f);
            this.indicatorDrawableId = obtainStyledAttributes.getResourceId(3, 0);
            this.indicatorShowMode = obtainStyledAttributes.getInt(11, 1);
            this.indicatorHeight = obtainStyledAttributes.getLayoutDimension(4, -1);
            this.indicatorWidth = obtainStyledAttributes.getLayoutDimension(14, -1);
            this.indicatorTextSize = obtainStyledAttributes.getDimension(13, (float) C7871DxDJysLV5r.Wja3o2vx62(DxDJysLV5r(), 14.0f));
            this.indicatorTextColor = obtainStyledAttributes.getColor(12, -1);
            this.indicatorBackgroundColor = obtainStyledAttributes.getColor(2, Wja3o2vx62.getColor(DxDJysLV5r(), R.color.colorAccent));
            this.indicatorPaddingLeft = (int) obtainStyledAttributes.getDimension(7, 0.0f);
            this.indicatorPaddingRight = (int) obtainStyledAttributes.getDimension(8, 0.0f);
            this.indicatorPaddingTop = (int) obtainStyledAttributes.getDimension(9, 0.0f);
            this.indicatorPaddingBottom = (int) obtainStyledAttributes.getDimension(6, 0.0f);
            this.indicatorArrowSize = (int) obtainStyledAttributes.getDimension(1, 0.0f);
            this.thumbDrawableId = obtainStyledAttributes.getResourceId(32, R.drawable.rsb_default_thumb);
            this.thumbInactivatedDrawableId = obtainStyledAttributes.getResourceId(34, 0);
            this.thumbWidth = (int) obtainStyledAttributes.getDimension(36, (float) C7871DxDJysLV5r.Wja3o2vx62(DxDJysLV5r(), 26.0f));
            this.thumbHeight = (int) obtainStyledAttributes.getDimension(33, (float) C7871DxDJysLV5r.Wja3o2vx62(DxDJysLV5r(), 26.0f));
            this.thumbScaleRatioNew = obtainStyledAttributes.getFloat(35, 1.0f);
            this.indicatorRadius = obtainStyledAttributes.getDimension(10, 0.0f);
            obtainStyledAttributes.recycle();
        }
        OooO0oO();
        OooO0oo();
    }

    public static void HISPj7KHQ7(C7873Wja3o2vx62 wja3o2vx62, ValueAnimator valueAnimator) {
        C8255OooO0o0.OooOOO0(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        wja3o2vx62.material = ((Float) animatedValue).floatValue();
        wja3o2vx62.rangeSeekBar.invalidate();
    }

    public final float BsUTWEAMAI() {
        return this.currPercent;
    }

    public final Context DxDJysLV5r() {
        Context context = this.rangeSeekBar.getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        return context;
    }

    public final void OooO() {
        ValueAnimator valueAnimator = this.anim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.material, 0.0f});
        ofFloat.addUpdateListener(new C3185OooOO0(this, 7));
        ofFloat.addListener(new C0385OooOo0O(this, 15));
        ofFloat.start();
        this.anim = ofFloat;
    }

    public final float OooO00o() {
        float maxProgress = this.rangeSeekBar.getMaxProgress() - this.rangeSeekBar.getMinProgress();
        return (maxProgress * this.currPercent) + this.rangeSeekBar.getMinProgress();
    }

    public final RangeSeekBar OooO0O0() {
        return this.rangeSeekBar;
    }

    public final float OooO0OO() {
        return OooO0Oo() + ((float) (this.indicatorHeight + this.indicatorArrowSize + this.indicatorMargin));
    }

    public final float OooO0Oo() {
        return ((float) this.thumbHeight) * this.thumbScaleRatioNew;
    }

    public final float OooO0o() {
        return ((float) this.thumbWidth) * this.thumbScaleRatioNew;
    }

    public final float OooO0o0() {
        return this.thumbScaleRatioNew;
    }

    public final void OooO0oO() {
        int i = this.indicatorDrawableId;
        if (i != 0) {
            this.indicatorDrawableId = i;
            Resources resources = DxDJysLV5r().getResources();
            if (resources != null) {
                this.indicatorBitmap = BitmapFactory.decodeResource(resources, i);
            }
        }
        OooOo00(this.thumbDrawableId, this.thumbWidth, this.thumbHeight);
        int i2 = this.thumbInactivatedDrawableId;
        int i3 = this.thumbWidth;
        int i4 = this.thumbHeight;
        if (i2 != 0 && DxDJysLV5r().getResources() != null) {
            this.thumbInactivatedDrawableId = i2;
            Resources resources2 = DxDJysLV5r().getResources();
            if (resources2 != null) {
                Drawable drawable = resources2.getDrawable(i2, (Resources.Theme) null);
                C8255OooO0o0.OooOO0o(drawable, "getDrawable(...)");
                this.thumbInactivatedBitmap = C7871DxDJysLV5r.eyd3OXAZgV(i3, i4, drawable);
            }
        }
    }

    public final void OooO0oo() {
        this.scaleThumbWidth = this.thumbWidth;
        this.scaleThumbHeight = this.thumbHeight;
        if (this.indicatorHeight == -1) {
            float f = this.indicatorTextSize;
            Paint paint2 = new Paint();
            Rect rect = new Rect();
            paint2.setTextSize(f);
            paint2.getTextBounds("8", 0, 1, rect);
            paint2.reset();
            this.indicatorHeight = rect.height() + this.indicatorPaddingTop + this.indicatorPaddingBottom;
        }
        if (this.indicatorArrowSize <= 0) {
            this.indicatorArrowSize = this.thumbWidth / 4;
        }
    }

    public final void OooOO0(int i, int i2) {
        OooO0oo();
        OooO0oO();
        float f = (float) i;
        float f2 = (float) 2;
        this.left = (int) (f - (OooO0o() / f2));
        this.right = (int) ((OooO0o() / f2) + f);
        int i3 = this.thumbHeight;
        this.top = i2 - (i3 / 2);
        this.bottom = (i3 / 2) + i2;
    }

    public final void OooOO0O() {
        this.scaleThumbWidth = this.thumbWidth;
        this.scaleThumbHeight = this.thumbHeight;
        int progressBottom = this.rangeSeekBar.getProgressBottom();
        int i = this.scaleThumbHeight;
        this.top = progressBottom - (i / 2);
        this.bottom = (i / 2) + progressBottom;
        OooOo00(this.thumbDrawableId, this.scaleThumbWidth, i);
    }

    public final void OooOO0o() {
        this.scaleThumbWidth = (int) OooO0o();
        this.scaleThumbHeight = (int) OooO0Oo();
        int progressBottom = this.rangeSeekBar.getProgressBottom();
        int i = this.scaleThumbHeight;
        this.top = progressBottom - (i / 2);
        this.bottom = (i / 2) + progressBottom;
        OooOo00(this.thumbDrawableId, this.scaleThumbWidth, i);
    }

    public final void OooOOO(float f) {
        this.currPercent = f;
    }

    public final void OooOOO0(boolean z) {
        this.isActivateNew = z;
    }

    public final void OooOOOO(String str) {
        C8255OooO0o0.OooOOO0(str, "text");
        this.userText2Draw = str;
    }

    public final void OooOOOo(String str) {
        C8255OooO0o0.OooOOO0(str, "formatPattern");
        this.indicatorTextDecimalFormatNew = new DecimalFormat(str);
    }

    public final void OooOOo(float f) {
        this.material = f;
    }

    public final void OooOOo0(String str) {
        C8255OooO0o0.OooOOO0(str, "formatPattern");
        this.indicatorTextStringFormatNew = str;
    }

    public final void OooOOoo(boolean z) {
        int i = this.indicatorShowMode;
        if (i == 1) {
            z = false;
        } else if (i == 2 || i == 3) {
            z = true;
        }
        this.isShowIndicator = z;
    }

    public final void OooOo0(boolean z) {
        this.isVisibleNew = z;
    }

    public final void OooOo00(int i, int i2, int i3) {
        if (i != 0 && DxDJysLV5r().getResources() != null && i2 > 0 && i3 > 0) {
            this.thumbDrawableId = i;
            Resources resources = DxDJysLV5r().getResources();
            if (resources != null) {
                Drawable drawable = resources.getDrawable(i, (Resources.Theme) null);
                C8255OooO0o0.OooOO0o(drawable, "getDrawable(...)");
                this.thumbBitmap = C7871DxDJysLV5r.eyd3OXAZgV(i2, i3, drawable);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
        if (r3 > 1.0f) goto L_0x0005;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo0O(float r3) {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x0007
        L_0x0005:
            r3 = r0
            goto L_0x000e
        L_0x0007:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x000e
            goto L_0x0005
        L_0x000e:
            r2.currPercent = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OOo0O.C7873Wja3o2vx62.OooOo0O(float):void");
    }

    public final float OyIbF7L6XB() {
        return this.material;
    }

    public final int R7N8DF4OVS() {
        int i;
        int i2 = this.indicatorHeight;
        if (i2 > 0) {
            if (this.indicatorBitmap != null) {
                i = this.indicatorMargin;
            } else {
                i2 += this.indicatorArrowSize;
                i = this.indicatorMargin;
            }
        } else if (this.indicatorBitmap != null) {
            float f = this.indicatorTextSize;
            Paint paint2 = new Paint();
            Rect rect = new Rect();
            paint2.setTextSize(f);
            paint2.getTextBounds("8", 0, 1, rect);
            paint2.reset();
            i2 = rect.height() + this.indicatorPaddingTop + this.indicatorPaddingBottom;
            i = this.indicatorMargin;
        } else {
            float f2 = this.indicatorTextSize;
            Paint paint3 = new Paint();
            Rect rect2 = new Rect();
            paint3.setTextSize(f2);
            paint3.getTextBounds("8", 0, 1, rect2);
            paint3.reset();
            i2 = rect2.height() + this.indicatorPaddingTop + this.indicatorPaddingBottom + this.indicatorMargin;
            i = this.indicatorArrowSize;
        }
        return i2 + i;
    }

    public final int SJowARcXwM() {
        return this.left;
    }

    public final boolean Wja3o2vx62(float f, float f2) {
        int progressWidth = (int) (((float) this.rangeSeekBar.getProgressWidth()) * this.currPercent);
        return f > ((float) (this.left + progressWidth)) && f < ((float) (this.right + progressWidth)) && f2 > ((float) this.top) && f2 < ((float) this.bottom);
    }

    public final int cWbN6pumKk() {
        return this.indicatorShowMode;
    }

    /* JADX WARNING: Removed duplicated region for block: B:64:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x023a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(android.graphics.Canvas r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = "canvas"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            boolean r2 = r0.isVisibleNew
            if (r2 != 0) goto L_0x000e
            return
        L_0x000e:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r2 = r0.rangeSeekBar
            int r2 = r2.getProgressWidth()
            float r2 = (float) r2
            float r3 = r0.currPercent
            float r2 = r2 * r3
            int r2 = (int) r2
            r17.save()
            float r2 = (float) r2
            r3 = 0
            r1.translate(r2, r3)
            int r2 = r0.left
            float r2 = (float) r2
            r1.translate(r2, r3)
            boolean r2 = r0.isShowIndicator
            r4 = 0
            r5 = 1073741824(0x40000000, float:2.0)
            if (r2 == 0) goto L_0x0267
            android.graphics.Paint r2 = r0.paint
            java.lang.String r6 = r0.userText2Draw
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r7 = r0.rangeSeekBar
            oOOO0O0O.oO0OOo0O.eyd3OXAZgV[] r7 = r7.getRangeSeekBarState()
            boolean r8 = android.text.TextUtils.isEmpty(r6)
            r9 = 0
            r10 = 1
            if (r8 == 0) goto L_0x0083
            boolean r6 = r0.isLeft
            if (r6 == 0) goto L_0x0064
            java.text.DecimalFormat r6 = r0.indicatorTextDecimalFormatNew
            if (r6 == 0) goto L_0x005a
            r7 = r7[r9]
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)
            float r7 = r7.Wja3o2vx62()
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            java.lang.String r6 = r6.format(r7)
            goto L_0x0083
        L_0x005a:
            r6 = r7[r9]
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            java.lang.String r6 = r6.HISPj7KHQ7()
            goto L_0x0083
        L_0x0064:
            java.text.DecimalFormat r6 = r0.indicatorTextDecimalFormatNew
            if (r6 == 0) goto L_0x007a
            r7 = r7[r10]
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)
            float r7 = r7.Wja3o2vx62()
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            java.lang.String r6 = r6.format(r7)
            goto L_0x0083
        L_0x007a:
            r6 = r7[r10]
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            java.lang.String r6 = r6.HISPj7KHQ7()
        L_0x0083:
            java.lang.String r7 = r0.indicatorTextStringFormatNew
            if (r7 == 0) goto L_0x0093
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r10)
            java.lang.String r6 = java.lang.String.format(r7, r6)
        L_0x0093:
            if (r6 != 0) goto L_0x0097
            java.lang.String r6 = ""
        L_0x0097:
            java.lang.String r7 = "paint"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r7)
            float r7 = r0.indicatorTextSize
            r2.setTextSize(r7)
            android.graphics.Paint$Style r7 = android.graphics.Paint.Style.FILL
            r2.setStyle(r7)
            int r7 = r0.indicatorBackgroundColor
            r2.setColor(r7)
            int r7 = r6.length()
            android.graphics.Rect r8 = r0.indicatorTextRect
            r2.getTextBounds(r6, r9, r7, r8)
            android.graphics.Rect r7 = r0.indicatorTextRect
            int r7 = r7.width()
            int r8 = r0.indicatorPaddingLeft
            int r7 = r7 + r8
            int r8 = r0.indicatorPaddingRight
            int r7 = r7 + r8
            int r8 = r0.indicatorWidth
            if (r8 <= r7) goto L_0x00c5
            r7 = r8
        L_0x00c5:
            android.graphics.Rect r8 = r0.indicatorTextRect
            int r8 = r8.height()
            int r11 = r0.indicatorPaddingTop
            int r8 = r8 + r11
            int r11 = r0.indicatorPaddingBottom
            int r8 = r8 + r11
            int r11 = r0.indicatorHeight
            if (r11 <= r8) goto L_0x00d6
            r8 = r11
        L_0x00d6:
            android.graphics.Rect r11 = r0.indicatorRect
            int r12 = r0.scaleThumbWidth
            float r13 = (float) r12
            float r13 = r13 / r5
            float r14 = (float) r7
            float r14 = r14 / r5
            float r13 = r13 - r14
            int r13 = (int) r13
            r11.left = r13
            int r14 = r0.bottom
            int r14 = r14 - r8
            int r15 = r0.scaleThumbHeight
            int r14 = r14 - r15
            int r15 = r0.indicatorMargin
            int r14 = r14 - r15
            r11.top = r14
            int r13 = r13 + r7
            r11.right = r13
            int r14 = r14 + r8
            r11.bottom = r14
            android.graphics.Bitmap r11 = r0.indicatorBitmap
            if (r11 != 0) goto L_0x0131
            int r12 = r12 / 2
            int r11 = r0.indicatorArrowSize
            int r13 = r12 - r11
            int r15 = r14 - r11
            int r11 = r11 + r12
            android.graphics.Path r9 = r0.indicatorArrowPath
            r9.reset()
            android.graphics.Path r9 = r0.indicatorArrowPath
            float r12 = (float) r12
            float r14 = (float) r14
            r9.moveTo(r12, r14)
            android.graphics.Path r9 = r0.indicatorArrowPath
            float r12 = (float) r13
            float r13 = (float) r15
            r9.lineTo(r12, r13)
            android.graphics.Path r9 = r0.indicatorArrowPath
            float r11 = (float) r11
            r9.lineTo(r11, r13)
            android.graphics.Path r9 = r0.indicatorArrowPath
            r9.close()
            android.graphics.Path r9 = r0.indicatorArrowPath
            r1.drawPath(r9, r2)
            android.graphics.Rect r9 = r0.indicatorRect
            int r11 = r9.bottom
            int r12 = r0.indicatorArrowSize
            int r11 = r11 - r12
            r9.bottom = r11
            int r11 = r9.top
            int r11 = r11 - r12
            r9.top = r11
        L_0x0131:
            android.content.Context r9 = r16.DxDJysLV5r()
            r11 = 1000000(0xf4240, float:1.401298E-39)
            float r11 = (float) r11
            float r12 = r3 * r11
            int r12 = java.lang.Math.round(r12)
            r13 = 1065353216(0x3f800000, float:1.0)
            float r11 = r11 * r13
            int r11 = java.lang.Math.round(r11)
            if (r12 <= r11) goto L_0x0149
            goto L_0x014b
        L_0x0149:
            if (r12 >= r11) goto L_0x015b
        L_0x014b:
            android.content.res.Resources r9 = r9.getResources()
            android.util.DisplayMetrics r9 = r9.getDisplayMetrics()
            float r9 = r9.density
            float r13 = r13 * r9
            r9 = 1056964608(0x3f000000, float:0.5)
            float r13 = r13 + r9
            int r9 = (int) r13
            goto L_0x015c
        L_0x015b:
            r9 = 0
        L_0x015c:
            android.graphics.Rect r11 = r0.indicatorRect
            int r11 = r11.width()
            int r11 = r11 / 2
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r12 = r0.rangeSeekBar
            int r12 = r12.getProgressWidth()
            float r12 = (float) r12
            float r13 = r0.currPercent
            float r12 = r12 * r13
            int r12 = (int) r12
            int r11 = r11 - r12
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r12 = r0.rangeSeekBar
            int r12 = r12.getProgressLeft()
            int r11 = r11 - r12
            int r11 = r11 + r9
            android.graphics.Rect r12 = r0.indicatorRect
            int r12 = r12.width()
            int r12 = r12 / 2
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r13 = r0.rangeSeekBar
            int r13 = r13.getProgressWidth()
            float r13 = (float) r13
            float r14 = (float) r10
            float r15 = r0.currPercent
            float r14 = r14 - r15
            float r14 = r14 * r13
            int r13 = (int) r14
            int r12 = r12 - r13
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r13 = r0.rangeSeekBar
            int r13 = r13.getProgressPaddingRight()
            int r12 = r12 - r13
            int r12 = r12 + r9
            if (r11 <= 0) goto L_0x01a5
            android.graphics.Rect r9 = r0.indicatorRect
            int r12 = r9.left
            int r12 = r12 + r11
            r9.left = r12
            int r12 = r9.right
            int r12 = r12 + r11
            r9.right = r12
            goto L_0x01b3
        L_0x01a5:
            if (r12 <= 0) goto L_0x01b3
            android.graphics.Rect r9 = r0.indicatorRect
            int r11 = r9.left
            int r11 = r11 - r12
            r9.left = r11
            int r11 = r9.right
            int r11 = r11 - r12
            r9.right = r11
        L_0x01b3:
            android.graphics.Bitmap r9 = r0.indicatorBitmap
            if (r9 == 0) goto L_0x01e6
            android.graphics.Rect r11 = r0.indicatorRect
            java.lang.String r12 = "rect"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r12)
            byte[] r12 = r9.getNinePatchChunk()     // Catch:{ Exception -> 0x01dc }
            boolean r12 = android.graphics.NinePatch.isNinePatchChunk(r12)     // Catch:{ Exception -> 0x01dc }
            if (r12 == 0) goto L_0x01dc
            byte[] r12 = r9.getNinePatchChunk()     // Catch:{ Exception -> 0x01dc }
            android.graphics.NinePatch.isNinePatchChunk(r12)     // Catch:{ Exception -> 0x01dc }
            android.graphics.NinePatch r12 = new android.graphics.NinePatch     // Catch:{ Exception -> 0x01dc }
            byte[] r13 = r9.getNinePatchChunk()     // Catch:{ Exception -> 0x01dc }
            r12.<init>(r9, r13, r4)     // Catch:{ Exception -> 0x01dc }
            r12.draw(r1, r11)     // Catch:{ Exception -> 0x01dc }
            goto L_0x01fe
        L_0x01dc:
            int r12 = r11.left
            float r12 = (float) r12
            int r11 = r11.top
            float r11 = (float) r11
            r1.drawBitmap(r9, r12, r11, r2)
            goto L_0x01fe
        L_0x01e6:
            float r9 = r0.indicatorRadius
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 <= 0) goto L_0x01f9
            android.graphics.RectF r9 = new android.graphics.RectF
            android.graphics.Rect r11 = r0.indicatorRect
            r9.<init>(r11)
            float r11 = r0.indicatorRadius
            r1.drawRoundRect(r9, r11, r11, r2)
            goto L_0x01fe
        L_0x01f9:
            android.graphics.Rect r9 = r0.indicatorRect
            r1.drawRect(r9, r2)
        L_0x01fe:
            int r9 = r0.indicatorPaddingLeft
            if (r9 <= 0) goto L_0x0208
            android.graphics.Rect r7 = r0.indicatorRect
            int r7 = r7.left
        L_0x0206:
            int r7 = r7 + r9
            goto L_0x0227
        L_0x0208:
            int r9 = r0.indicatorPaddingRight
            if (r9 <= 0) goto L_0x0219
            android.graphics.Rect r7 = r0.indicatorRect
            int r7 = r7.right
            int r7 = r7 - r9
            android.graphics.Rect r9 = r0.indicatorTextRect
            int r9 = r9.width()
            int r7 = r7 - r9
            goto L_0x0227
        L_0x0219:
            android.graphics.Rect r9 = r0.indicatorRect
            int r9 = r9.left
            android.graphics.Rect r11 = r0.indicatorTextRect
            int r11 = r11.width()
            int r7 = r7 - r11
            int r7 = r7 / 2
            goto L_0x0206
        L_0x0227:
            int r9 = r0.indicatorPaddingTop
            if (r9 <= 0) goto L_0x023a
            android.graphics.Rect r8 = r0.indicatorRect
            int r8 = r8.top
            android.graphics.Rect r9 = r0.indicatorTextRect
            int r9 = r9.height()
            int r9 = r9 + r8
            int r8 = r0.indicatorPaddingTop
            int r9 = r9 + r8
            goto L_0x025d
        L_0x023a:
            int r9 = r0.indicatorPaddingBottom
            if (r9 <= 0) goto L_0x024e
            android.graphics.Rect r8 = r0.indicatorRect
            int r8 = r8.bottom
            android.graphics.Rect r9 = r0.indicatorTextRect
            int r9 = r9.height()
            int r8 = r8 - r9
            int r9 = r0.indicatorPaddingBottom
            int r9 = r8 - r9
            goto L_0x025d
        L_0x024e:
            android.graphics.Rect r9 = r0.indicatorRect
            int r9 = r9.bottom
            android.graphics.Rect r11 = r0.indicatorTextRect
            int r11 = r11.height()
            int r8 = r8 - r11
            int r8 = r8 / 2
            int r9 = r9 - r8
            int r9 = r9 + r10
        L_0x025d:
            int r8 = r0.indicatorTextColor
            r2.setColor(r8)
            float r7 = (float) r7
            float r8 = (float) r9
            r1.drawText(r6, r7, r8, r2)
        L_0x0267:
            android.graphics.Bitmap r2 = r0.thumbInactivatedBitmap
            if (r2 == 0) goto L_0x0286
            boolean r6 = r0.isActivateNew
            if (r6 != 0) goto L_0x0286
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r6 = r0.rangeSeekBar
            int r6 = r6.getProgressTop()
            float r6 = (float) r6
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r7 = r0.rangeSeekBar
            int r7 = r7.getProgressHeight()
            int r8 = r0.scaleThumbHeight
            int r7 = r7 - r8
            float r7 = (float) r7
            float r7 = r7 / r5
            float r7 = r7 + r6
            r1.drawBitmap(r2, r3, r7, r4)
            goto L_0x02a0
        L_0x0286:
            android.graphics.Bitmap r2 = r0.thumbBitmap
            if (r2 == 0) goto L_0x02a0
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r6 = r0.rangeSeekBar
            int r6 = r6.getProgressTop()
            float r6 = (float) r6
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.RangeSeekBar r7 = r0.rangeSeekBar
            int r7 = r7.getProgressHeight()
            int r8 = r0.scaleThumbHeight
            int r7 = r7 - r8
            float r7 = (float) r7
            float r7 = r7 / r5
            float r7 = r7 + r6
            r1.drawBitmap(r2, r3, r7, r4)
        L_0x02a0:
            r17.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OOo0O.C7873Wja3o2vx62.eyd3OXAZgV(android.graphics.Canvas):void");
    }
}
