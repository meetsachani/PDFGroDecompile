package oOOO0O0O.o0OoOO0o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.chip.Chip;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import oOOO0O0O.o000Oo0O.Wja3o2vx62;
import oOOO0O0O.o000Oo0O.eyd3OXAZgV;
import oOOO0O0O.o000Ooo0.C1496HISPj7KHQ7;
import oOOO0O0O.o000Ooo0.C1500eyd3OXAZgV;
import oOOO0O0O.o000Ooo0.OooO00o;
import oOOO0O0O.o0OoO0.BsUTWEAMAI;
import oOOO0O0O.o0OoOo00.C5114OooOOO;
import oOOO0O0O.o0OoOo00.C5115OooOOO0;
import oOOO0O0O.o0OoOoO0.C5133R7N8DF4OVS;
import oOOO0O0O.o0OoOoo0.C5141eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0OoOO0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5036R7N8DF4OVS extends C5165SJowARcXwM implements Drawable.Callback, C5115OooOOO0 {
    private static final boolean DEBUG = false;
    private static final int[] DEFAULT_STATE = {16842910};
    private static final int MAX_CHIP_ICON_HEIGHT = 24;
    private static final String NAMESPACE_APP = "http://schemas.android.com/apk/res-auto";
    private static final ShapeDrawable closeIconRippleMask = new ShapeDrawable(new OvalShape());
    private int alpha = 255;
    private boolean checkable;
    @Nullable
    private Drawable checkedIcon;
    @Nullable
    private ColorStateList checkedIconTint;
    private boolean checkedIconVisible;
    @Nullable
    private ColorStateList chipBackgroundColor;
    private float chipCornerRadius = -1.0f;
    private float chipEndPadding;
    @Nullable
    private Drawable chipIcon;
    private float chipIconSize;
    @Nullable
    private ColorStateList chipIconTint;
    private boolean chipIconVisible;
    private float chipMinHeight;
    private final Paint chipPaint = new Paint(1);
    private float chipStartPadding;
    @Nullable
    private ColorStateList chipStrokeColor;
    private float chipStrokeWidth;
    @Nullable
    private ColorStateList chipSurfaceColor;
    @Nullable
    private Drawable closeIcon;
    @Nullable
    private CharSequence closeIconContentDescription;
    private float closeIconEndPadding;
    @Nullable
    private Drawable closeIconRipple;
    private float closeIconSize;
    private float closeIconStartPadding;
    private int[] closeIconStateSet;
    @Nullable
    private ColorStateList closeIconTint;
    private boolean closeIconVisible;
    @Nullable
    private ColorFilter colorFilter;
    @Nullable
    private ColorStateList compatRippleColor;
    @NonNull
    private final Context context;
    private boolean currentChecked;
    private int currentChipBackgroundColor;
    private int currentChipStrokeColor;
    private int currentChipSurfaceColor;
    private int currentCompatRippleColor;
    private int currentCompositeSurfaceBackgroundColor;
    private int currentTextColor;
    private int currentTint;
    @Nullable
    private final Paint debugPaint;
    @NonNull
    private WeakReference<C5033BsUTWEAMAI> delegate = new WeakReference<>((Object) null);
    private final Paint.FontMetrics fontMetrics = new Paint.FontMetrics();
    private boolean hasChipIconTint;
    @Nullable
    private BsUTWEAMAI hideMotionSpec;
    private float iconEndPadding;
    private float iconStartPadding;
    private boolean isShapeThemingEnabled;
    private int maxWidth;
    private final PointF pointF = new PointF();
    private final RectF rectF = new RectF();
    @Nullable
    private ColorStateList rippleColor;
    private final Path shapePath = new Path();
    private boolean shouldDrawText;
    @Nullable
    private BsUTWEAMAI showMotionSpec;
    @Nullable
    private CharSequence text;
    @NonNull
    private final C5114OooOOO textDrawableHelper;
    private float textEndPadding;
    private float textStartPadding;
    @Nullable
    private ColorStateList tint;
    @Nullable
    private PorterDuffColorFilter tintFilter;
    @Nullable
    private PorterDuff.Mode tintMode = PorterDuff.Mode.SRC_IN;
    private TextUtils.TruncateAt truncateAt;
    private boolean useCompatRipple;

    public C5036R7N8DF4OVS(Context context2, AttributeSet attributeSet, int i) {
        super(context2, attributeSet, R.attr.chipStyle, i);
        OooOOOO(context2);
        this.context = context2;
        C5114OooOOO oooOOO = new C5114OooOOO(this);
        this.textDrawableHelper = oooOOO;
        this.text = "";
        oooOOO.BsUTWEAMAI().density = context2.getResources().getDisplayMetrics().density;
        this.debugPaint = null;
        int[] iArr = DEFAULT_STATE;
        setState(iArr);
        o0000oOO(iArr);
        this.shouldDrawText = true;
        closeIconRippleMask.setTint(-1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0085, code lost:
        r3 = r9.getResourceId(0, 0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0OoOO0o.C5036R7N8DF4OVS Oooo0o0(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            oOOO0O0O.o0OoOO0o.R7N8DF4OVS r0 = new oOOO0O0O.o0OoOO0o.R7N8DF4OVS
            r0.<init>(r7, r8, r9)
            android.content.Context r1 = r0.context
            int[] r3 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.R7N8DF4OVS
            r7 = 0
            int[] r6 = new int[r7]
            r4 = 2130968843(0x7f04010b, float:1.7546351E38)
            r2 = r8
            r5 = r9
            android.content.res.TypedArray r9 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r1, r2, r3, r4, r5, r6)
            r1 = 37
            boolean r1 = r9.hasValue(r1)
            r0.isShapeThemingEnabled = r1
            android.content.Context r1 = r0.context
            r2 = 24
            android.content.res.ColorStateList r1 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r1, r9, r2)
            android.content.res.ColorStateList r2 = r0.chipSurfaceColor
            if (r2 == r1) goto L_0x0032
            r0.chipSurfaceColor = r1
            int[] r1 = r0.getState()
            r0.onStateChange(r1)
        L_0x0032:
            android.content.Context r1 = r0.context
            r2 = 11
            android.content.res.ColorStateList r1 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r1, r9, r2)
            r0.o000000O(r1)
            r1 = 19
            r2 = 0
            float r1 = r9.getDimension(r1, r2)
            r0.o0000oO(r1)
            r1 = 12
            boolean r3 = r9.hasValue(r1)
            if (r3 == 0) goto L_0x0056
            float r1 = r9.getDimension(r1, r2)
            r0.o00000(r1)
        L_0x0056:
            android.content.Context r1 = r0.context
            r3 = 22
            android.content.res.ColorStateList r1 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r1, r9, r3)
            r0.o0000O(r1)
            r1 = 23
            float r1 = r9.getDimension(r1, r2)
            r0.o0000OO(r1)
            android.content.Context r1 = r0.context
            r3 = 36
            android.content.res.ColorStateList r1 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r1, r9, r3)
            r0.o000O0(r1)
            r1 = 5
            java.lang.CharSequence r1 = r9.getText(r1)
            r0.o000O0oO(r1)
            android.content.Context r1 = r0.context
            boolean r3 = r9.hasValue(r7)
            if (r3 == 0) goto L_0x0091
            int r3 = r9.getResourceId(r7, r7)
            if (r3 == 0) goto L_0x0091
            oOOO0O0O.o0OoOoO0.R7N8DF4OVS r4 = new oOOO0O0O.o0OoOoO0.R7N8DF4OVS
            r4.<init>(r1, r3)
            goto L_0x0092
        L_0x0091:
            r4 = 0
        L_0x0092:
            float r1 = r4.OyIbF7L6XB()
            r3 = 1
            float r1 = r9.getDimension(r3, r1)
            r4.OooO00o(r1)
            r0.o000O0oo(r4)
            r1 = 3
            int r4 = r9.getInt(r1, r7)
            if (r4 == r3) goto L_0x00b8
            r3 = 2
            if (r4 == r3) goto L_0x00b3
            if (r4 == r1) goto L_0x00ae
            goto L_0x00bc
        L_0x00ae:
            android.text.TextUtils$TruncateAt r1 = android.text.TextUtils.TruncateAt.END
            r0.truncateAt = r1
            goto L_0x00bc
        L_0x00b3:
            android.text.TextUtils$TruncateAt r1 = android.text.TextUtils.TruncateAt.MIDDLE
            r0.truncateAt = r1
            goto L_0x00bc
        L_0x00b8:
            android.text.TextUtils$TruncateAt r1 = android.text.TextUtils.TruncateAt.START
            r0.truncateAt = r1
        L_0x00bc:
            r1 = 18
            boolean r1 = r9.getBoolean(r1, r7)
            r0.o0000oo(r1)
            java.lang.String r1 = "http://schemas.android.com/apk/res-auto"
            if (r8 == 0) goto L_0x00e2
            java.lang.String r3 = "chipIconEnabled"
            java.lang.String r3 = r8.getAttributeValue(r1, r3)
            if (r3 == 0) goto L_0x00e2
            java.lang.String r3 = "chipIconVisible"
            java.lang.String r3 = r8.getAttributeValue(r1, r3)
            if (r3 != 0) goto L_0x00e2
            r3 = 15
            boolean r3 = r9.getBoolean(r3, r7)
            r0.o0000oo(r3)
        L_0x00e2:
            android.content.Context r3 = r0.context
            r4 = 14
            android.graphics.drawable.Drawable r3 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.DxDJysLV5r(r3, r9, r4)
            r0.o00000Oo(r3)
            r3 = 17
            boolean r4 = r9.hasValue(r3)
            if (r4 == 0) goto L_0x00fe
            android.content.Context r4 = r0.context
            android.content.res.ColorStateList r3 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r4, r9, r3)
            r0.o00000oo(r3)
        L_0x00fe:
            r3 = 16
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r3 = r9.getDimension(r3, r4)
            r0.o0000Ooo(r3)
            r3 = 31
            boolean r3 = r9.getBoolean(r3, r7)
            r0.o0000ooO(r3)
            if (r8 == 0) goto L_0x012d
            java.lang.String r3 = "closeIconEnabled"
            java.lang.String r3 = r8.getAttributeValue(r1, r3)
            if (r3 == 0) goto L_0x012d
            java.lang.String r3 = "closeIconVisible"
            java.lang.String r3 = r8.getAttributeValue(r1, r3)
            if (r3 != 0) goto L_0x012d
            r3 = 26
            boolean r3 = r9.getBoolean(r3, r7)
            r0.o0000ooO(r3)
        L_0x012d:
            android.content.Context r3 = r0.context
            r4 = 25
            android.graphics.drawable.Drawable r3 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.DxDJysLV5r(r3, r9, r4)
            r0.o0000OOo(r3)
            android.content.Context r3 = r0.context
            r4 = 30
            android.content.res.ColorStateList r3 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r3, r9, r4)
            r0.o0000oOo(r3)
            r3 = 28
            float r3 = r9.getDimension(r3, r2)
            r0.o0000o0O(r3)
            r3 = 6
            boolean r3 = r9.getBoolean(r3, r7)
            r0.o0ooOoO(r3)
            r3 = 10
            boolean r3 = r9.getBoolean(r3, r7)
            r0.o000000(r3)
            if (r8 == 0) goto L_0x0178
            java.lang.String r3 = "checkedIconEnabled"
            java.lang.String r3 = r8.getAttributeValue(r1, r3)
            if (r3 == 0) goto L_0x0178
            java.lang.String r3 = "checkedIconVisible"
            java.lang.String r8 = r8.getAttributeValue(r1, r3)
            if (r8 != 0) goto L_0x0178
            r8 = 8
            boolean r7 = r9.getBoolean(r8, r7)
            r0.o000000(r7)
        L_0x0178:
            android.content.Context r7 = r0.context
            r8 = 7
            android.graphics.drawable.Drawable r7 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.DxDJysLV5r(r7, r9, r8)
            r0.o0Oo0oo(r7)
            r7 = 9
            boolean r8 = r9.hasValue(r7)
            if (r8 == 0) goto L_0x0193
            android.content.Context r8 = r0.context
            android.content.res.ColorStateList r7 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r8, r9, r7)
            r0.oo0o0Oo(r7)
        L_0x0193:
            android.content.Context r7 = r0.context
            r8 = 39
            oOOO0O0O.o0OoO0.BsUTWEAMAI r7 = oOOO0O0O.o0OoO0.BsUTWEAMAI.HISPj7KHQ7(r7, r9, r8)
            r0.showMotionSpec = r7
            android.content.Context r7 = r0.context
            r8 = 33
            oOOO0O0O.o0OoO0.BsUTWEAMAI r7 = oOOO0O0O.o0OoO0.BsUTWEAMAI.HISPj7KHQ7(r7, r9, r8)
            r0.hideMotionSpec = r7
            r7 = 21
            float r7 = r9.getDimension(r7, r2)
            r0.o0000O0O(r7)
            r7 = 35
            float r7 = r9.getDimension(r7, r2)
            r0.o000Oo0(r7)
            r7 = 34
            float r7 = r9.getDimension(r7, r2)
            r0.o000Ooo(r7)
            r7 = 41
            float r7 = r9.getDimension(r7, r2)
            r0.o000OOO(r7)
            r7 = 40
            float r7 = r9.getDimension(r7, r2)
            r0.o000OO00(r7)
            r7 = 29
            float r7 = r9.getDimension(r7, r2)
            r0.o0000o(r7)
            r7 = 27
            float r7 = r9.getDimension(r7, r2)
            r0.o0000Oo(r7)
            r7 = 13
            float r7 = r9.getDimension(r7, r2)
            r0.o00000O(r7)
            r7 = 4
            r8 = 2147483647(0x7fffffff, float:NaN)
            int r7 = r9.getDimensionPixelSize(r7, r8)
            r0.maxWidth = r7
            r9.recycle()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOO0o.C5036R7N8DF4OVS.Oooo0o0(android.content.Context, android.util.AttributeSet, int):oOOO0O0O.o0OoOO0o.R7N8DF4OVS");
    }

    public static void o000OoOO(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }

    public static boolean o00oO0O(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static boolean o00oO0o(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public final void HISPj7KHQ7() {
        o0ooOO0();
        invalidateSelf();
    }

    public final float Oooo() {
        return this.isShapeThemingEnabled ? OooOO0o() : this.chipCornerRadius;
    }

    public final void Oooo0(Rect rect, RectF rectF2) {
        rectF2.setEmpty();
        if (o000Oo()) {
            float f = this.chipEndPadding + this.closeIconEndPadding;
            if (getLayoutDirection() == 0) {
                float f2 = ((float) rect.right) - f;
                rectF2.right = f2;
                rectF2.left = f2 - this.closeIconSize;
            } else {
                float f3 = ((float) rect.left) + f;
                rectF2.left = f3;
                rectF2.right = f3 + this.closeIconSize;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.closeIconSize;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF2.top = f5;
            rectF2.bottom = f5 + f4;
        }
    }

    public final void Oooo000(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            drawable.setLayoutDirection(getLayoutDirection());
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.closeIcon) {
                if (drawable.isStateful()) {
                    drawable.setState(this.closeIconStateSet);
                }
                drawable.setTintList(this.closeIconTint);
                return;
            }
            Drawable drawable2 = this.chipIcon;
            if (drawable == drawable2 && this.hasChipIconTint) {
                drawable2.setTintList(this.chipIconTint);
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    public final void Oooo00O(Rect rect, RectF rectF2) {
        rectF2.setEmpty();
        if (o000Oo0o() || o000Oo0O()) {
            float f = this.chipStartPadding + this.iconStartPadding;
            Drawable drawable = this.currentChecked ? this.checkedIcon : this.chipIcon;
            float f2 = this.chipIconSize;
            if (f2 <= 0.0f && drawable != null) {
                f2 = (float) drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f3 = ((float) rect.left) + f;
                rectF2.left = f3;
                rectF2.right = f3 + f2;
            } else {
                float f4 = ((float) rect.right) - f;
                rectF2.right = f4;
                rectF2.left = f4 - f2;
            }
            Drawable drawable2 = this.currentChecked ? this.checkedIcon : this.chipIcon;
            float f5 = this.chipIconSize;
            if (f5 <= 0.0f && drawable2 != null) {
                f5 = (float) Math.ceil((double) C8252OooO0OO.OooO0oo(24, this.context));
                if (((float) drawable2.getIntrinsicHeight()) <= f5) {
                    f5 = (float) drawable2.getIntrinsicHeight();
                }
            }
            float exactCenterY = rect.exactCenterY() - (f5 / 2.0f);
            rectF2.top = exactCenterY;
            rectF2.bottom = exactCenterY + f5;
        }
    }

    public final float Oooo00o() {
        if (!o000Oo0o() && !o000Oo0O()) {
            return 0.0f;
        }
        float f = this.iconStartPadding;
        Drawable drawable = this.currentChecked ? this.checkedIcon : this.chipIcon;
        float f2 = this.chipIconSize;
        if (f2 <= 0.0f && drawable != null) {
            f2 = (float) drawable.getIntrinsicWidth();
        }
        return f2 + f + this.iconEndPadding;
    }

    public final void Oooo0O0(Rect rect, RectF rectF2) {
        rectF2.setEmpty();
        if (o000Oo()) {
            float f = this.chipEndPadding + this.closeIconEndPadding + this.closeIconSize + this.closeIconStartPadding + this.textEndPadding;
            if (getLayoutDirection() == 0) {
                float f2 = (float) rect.right;
                rectF2.right = f2;
                rectF2.left = f2 - f;
            } else {
                int i = rect.left;
                rectF2.left = (float) i;
                rectF2.right = ((float) i) + f;
            }
            rectF2.top = (float) rect.top;
            rectF2.bottom = (float) rect.bottom;
        }
    }

    public final float Oooo0OO() {
        if (o000Oo()) {
            return this.closeIconStartPadding + this.closeIconSize + this.closeIconEndPadding;
        }
        return 0.0f;
    }

    public final Drawable Oooo0o() {
        return this.checkedIcon;
    }

    public final ColorStateList Oooo0oO() {
        return this.checkedIconTint;
    }

    public final ColorStateList Oooo0oo() {
        return this.chipBackgroundColor;
    }

    public final ColorStateList OoooO() {
        return this.chipIconTint;
    }

    public final Drawable OoooO0() {
        Drawable drawable = this.chipIcon;
        if (drawable == null) {
            return null;
        }
        if (!(drawable instanceof Wja3o2vx62)) {
            return drawable;
        }
        ((eyd3OXAZgV) ((Wja3o2vx62) drawable)).getClass();
        return null;
    }

    public final float OoooO00() {
        return this.chipEndPadding;
    }

    public final float OoooO0O() {
        return this.chipIconSize;
    }

    public final float OoooOO0() {
        return this.chipMinHeight;
    }

    public final ColorStateList OoooOOO() {
        return this.chipStrokeColor;
    }

    public final float OoooOOo() {
        return this.chipStrokeWidth;
    }

    public final Drawable OoooOo0() {
        Drawable drawable = this.closeIcon;
        if (drawable == null) {
            return null;
        }
        if (!(drawable instanceof Wja3o2vx62)) {
            return drawable;
        }
        ((eyd3OXAZgV) ((Wja3o2vx62) drawable)).getClass();
        return null;
    }

    public final CharSequence OoooOoO() {
        return this.closeIconContentDescription;
    }

    public final float OoooOoo() {
        return this.closeIconEndPadding;
    }

    public final float Ooooo00() {
        return this.closeIconSize;
    }

    public final float Ooooo0o() {
        return this.closeIconStartPadding;
    }

    public final ColorStateList OooooO0() {
        return this.closeIconTint;
    }

    public final TextUtils.TruncateAt OooooOO() {
        return this.truncateAt;
    }

    public final BsUTWEAMAI OooooOo() {
        return this.hideMotionSpec;
    }

    public final float Oooooo() {
        return this.iconStartPadding;
    }

    public final float Oooooo0() {
        return this.iconEndPadding;
    }

    public final ColorStateList OoooooO() {
        return this.rippleColor;
    }

    public final BsUTWEAMAI Ooooooo() {
        return this.showMotionSpec;
    }

    public final void draw(Canvas canvas) {
        int i;
        int i2;
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && (i = this.alpha) != 0) {
            int saveLayerAlpha = i < 255 ? canvas.saveLayerAlpha((float) bounds.left, (float) bounds.top, (float) bounds.right, (float) bounds.bottom, i) : 0;
            if (!this.isShapeThemingEnabled) {
                this.chipPaint.setColor(this.currentChipSurfaceColor);
                this.chipPaint.setStyle(Paint.Style.FILL);
                this.rectF.set(bounds);
                canvas2.drawRoundRect(this.rectF, Oooo(), Oooo(), this.chipPaint);
            }
            if (!this.isShapeThemingEnabled) {
                this.chipPaint.setColor(this.currentChipBackgroundColor);
                this.chipPaint.setStyle(Paint.Style.FILL);
                Paint paint = this.chipPaint;
                ColorFilter colorFilter2 = this.colorFilter;
                if (colorFilter2 == null) {
                    colorFilter2 = this.tintFilter;
                }
                paint.setColorFilter(colorFilter2);
                this.rectF.set(bounds);
                canvas2.drawRoundRect(this.rectF, Oooo(), Oooo(), this.chipPaint);
            }
            if (this.isShapeThemingEnabled) {
                super.draw(canvas);
            }
            if (this.chipStrokeWidth > 0.0f && !this.isShapeThemingEnabled) {
                this.chipPaint.setColor(this.currentChipStrokeColor);
                this.chipPaint.setStyle(Paint.Style.STROKE);
                if (!this.isShapeThemingEnabled) {
                    Paint paint2 = this.chipPaint;
                    ColorFilter colorFilter3 = this.colorFilter;
                    if (colorFilter3 == null) {
                        colorFilter3 = this.tintFilter;
                    }
                    paint2.setColorFilter(colorFilter3);
                }
                RectF rectF2 = this.rectF;
                float f = this.chipStrokeWidth / 2.0f;
                rectF2.set(((float) bounds.left) + f, ((float) bounds.top) + f, ((float) bounds.right) - f, ((float) bounds.bottom) - f);
                float f2 = this.chipCornerRadius - (this.chipStrokeWidth / 2.0f);
                canvas2.drawRoundRect(this.rectF, f2, f2, this.chipPaint);
            }
            this.chipPaint.setColor(this.currentCompatRippleColor);
            this.chipPaint.setStyle(Paint.Style.FILL);
            this.rectF.set(bounds);
            if (!this.isShapeThemingEnabled) {
                canvas2.drawRoundRect(this.rectF, Oooo(), Oooo(), this.chipPaint);
            } else {
                cWbN6pumKk(new RectF(bounds), this.shapePath);
                OooO0O0(canvas2, this.chipPaint, this.shapePath, OooO0oO());
            }
            if (o000Oo0o()) {
                Oooo00O(bounds, this.rectF);
                RectF rectF3 = this.rectF;
                float f3 = rectF3.left;
                float f4 = rectF3.top;
                canvas2.translate(f3, f4);
                this.chipIcon.setBounds(0, 0, (int) this.rectF.width(), (int) this.rectF.height());
                this.chipIcon.draw(canvas2);
                canvas2.translate(-f3, -f4);
            }
            if (o000Oo0O()) {
                Oooo00O(bounds, this.rectF);
                RectF rectF4 = this.rectF;
                float f5 = rectF4.left;
                float f6 = rectF4.top;
                canvas2.translate(f5, f6);
                this.checkedIcon.setBounds(0, 0, (int) this.rectF.width(), (int) this.rectF.height());
                this.checkedIcon.draw(canvas2);
                canvas2.translate(-f5, -f6);
            }
            if (this.shouldDrawText && this.text != null) {
                PointF pointF2 = this.pointF;
                pointF2.set(0.0f, 0.0f);
                Paint.Align align = Paint.Align.LEFT;
                if (this.text != null) {
                    float Oooo00o = Oooo00o() + this.chipStartPadding + this.textStartPadding;
                    if (getLayoutDirection() == 0) {
                        pointF2.x = ((float) bounds.left) + Oooo00o;
                    } else {
                        pointF2.x = ((float) bounds.right) - Oooo00o;
                        align = Paint.Align.RIGHT;
                    }
                    this.textDrawableHelper.BsUTWEAMAI().getFontMetrics(this.fontMetrics);
                    Paint.FontMetrics fontMetrics2 = this.fontMetrics;
                    pointF2.y = ((float) bounds.centerY()) - ((fontMetrics2.descent + fontMetrics2.ascent) / 2.0f);
                }
                RectF rectF5 = this.rectF;
                rectF5.setEmpty();
                if (this.text != null) {
                    float Oooo00o2 = Oooo00o() + this.chipStartPadding + this.textStartPadding;
                    float Oooo0OO = Oooo0OO() + this.chipEndPadding + this.textEndPadding;
                    if (getLayoutDirection() == 0) {
                        rectF5.left = ((float) bounds.left) + Oooo00o2;
                        rectF5.right = ((float) bounds.right) - Oooo0OO;
                    } else {
                        rectF5.left = ((float) bounds.left) + Oooo0OO;
                        rectF5.right = ((float) bounds.right) - Oooo00o2;
                    }
                    rectF5.top = (float) bounds.top;
                    rectF5.bottom = (float) bounds.bottom;
                }
                if (this.textDrawableHelper.eyd3OXAZgV() != null) {
                    this.textDrawableHelper.BsUTWEAMAI().drawableState = getState();
                    this.textDrawableHelper.OooO0O0(this.context);
                }
                this.textDrawableHelper.BsUTWEAMAI().setTextAlign(align);
                boolean z = Math.round(this.textDrawableHelper.R7N8DF4OVS(this.text.toString())) > Math.round(this.rectF.width());
                if (z) {
                    int save = canvas.save();
                    canvas2.clipRect(this.rectF);
                    i2 = save;
                } else {
                    i2 = 0;
                }
                CharSequence charSequence = this.text;
                if (z && this.truncateAt != null) {
                    charSequence = TextUtils.ellipsize(charSequence, this.textDrawableHelper.BsUTWEAMAI(), this.rectF.width(), this.truncateAt);
                }
                CharSequence charSequence2 = charSequence;
                int length = charSequence2.length();
                PointF pointF3 = this.pointF;
                canvas.drawText(charSequence2, 0, length, pointF3.x, pointF3.y, this.textDrawableHelper.BsUTWEAMAI());
                if (z) {
                    canvas2.restoreToCount(i2);
                }
            }
            if (o000Oo()) {
                Oooo0(bounds, this.rectF);
                RectF rectF6 = this.rectF;
                float f7 = rectF6.left;
                float f8 = rectF6.top;
                canvas2.translate(f7, f8);
                this.closeIcon.setBounds(0, 0, (int) this.rectF.width(), (int) this.rectF.height());
                this.closeIconRipple.setBounds(this.closeIcon.getBounds());
                this.closeIconRipple.jumpToCurrentState();
                this.closeIconRipple.draw(canvas2);
                canvas2.translate(-f7, -f8);
            }
            Paint paint3 = this.debugPaint;
            if (paint3 != null) {
                paint3.setColor(oOOO0O0O.o000Oo00.Wja3o2vx62.BsUTWEAMAI(-16777216, 127));
                canvas2.drawRect(bounds, this.debugPaint);
                if (o000Oo0o() || o000Oo0O()) {
                    Oooo00O(bounds, this.rectF);
                    canvas2.drawRect(this.rectF, this.debugPaint);
                }
                if (this.text != null) {
                    canvas.drawLine((float) bounds.left, bounds.exactCenterY(), (float) bounds.right, bounds.exactCenterY(), this.debugPaint);
                }
                if (o000Oo()) {
                    Oooo0(bounds, this.rectF);
                    canvas2.drawRect(this.rectF, this.debugPaint);
                }
                this.debugPaint.setColor(oOOO0O0O.o000Oo00.Wja3o2vx62.BsUTWEAMAI(-65536, 127));
                RectF rectF7 = this.rectF;
                rectF7.set(bounds);
                if (o000Oo()) {
                    float f9 = this.chipEndPadding + this.closeIconEndPadding + this.closeIconSize + this.closeIconStartPadding + this.textEndPadding;
                    if (getLayoutDirection() == 0) {
                        rectF7.right = ((float) bounds.right) - f9;
                    } else {
                        rectF7.left = ((float) bounds.left) + f9;
                    }
                }
                canvas2.drawRect(this.rectF, this.debugPaint);
                this.debugPaint.setColor(oOOO0O0O.o000Oo00.Wja3o2vx62.BsUTWEAMAI(-16711936, 127));
                Oooo0O0(bounds, this.rectF);
                canvas2.drawRect(this.rectF, this.debugPaint);
            }
            if (this.alpha < 255) {
                canvas2.restoreToCount(saveLayerAlpha);
            }
        }
    }

    public final int getAlpha() {
        return this.alpha;
    }

    public final ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    public final int getIntrinsicHeight() {
        return (int) this.chipMinHeight;
    }

    public final int getIntrinsicWidth() {
        return Math.min(Math.round(Oooo0OO() + this.textDrawableHelper.R7N8DF4OVS(this.text.toString()) + Oooo00o() + this.chipStartPadding + this.textStartPadding + this.textEndPadding + this.chipEndPadding), this.maxWidth);
    }

    public final int getOpacity() {
        return -3;
    }

    public final void getOutline(Outline outline) {
        if (this.isShapeThemingEnabled) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.chipCornerRadius);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.chipMinHeight, this.chipCornerRadius);
        }
        outline.setAlpha(((float) this.alpha) / 255.0f);
    }

    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        r0 = r2.textDrawableHelper.eyd3OXAZgV();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isStateful() {
        /*
            r2 = this;
            android.content.res.ColorStateList r0 = r2.chipSurfaceColor
            boolean r0 = o00oO0o(r0)
            if (r0 != 0) goto L_0x0065
            android.content.res.ColorStateList r0 = r2.chipBackgroundColor
            boolean r0 = o00oO0o(r0)
            if (r0 != 0) goto L_0x0065
            android.content.res.ColorStateList r0 = r2.chipStrokeColor
            boolean r0 = o00oO0o(r0)
            if (r0 != 0) goto L_0x0065
            boolean r0 = r2.useCompatRipple
            if (r0 == 0) goto L_0x0024
            android.content.res.ColorStateList r0 = r2.compatRippleColor
            boolean r0 = o00oO0o(r0)
            if (r0 != 0) goto L_0x0065
        L_0x0024:
            oOOO0O0O.o0OoOo00.OooOOO r0 = r2.textDrawableHelper
            oOOO0O0O.o0OoOoO0.R7N8DF4OVS r0 = r0.eyd3OXAZgV()
            if (r0 == 0) goto L_0x003d
            android.content.res.ColorStateList r1 = r0.SJowARcXwM()
            if (r1 == 0) goto L_0x003d
            android.content.res.ColorStateList r0 = r0.SJowARcXwM()
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L_0x003d
            goto L_0x0065
        L_0x003d:
            boolean r0 = r2.checkedIconVisible
            if (r0 == 0) goto L_0x004a
            android.graphics.drawable.Drawable r0 = r2.checkedIcon
            if (r0 == 0) goto L_0x004a
            boolean r0 = r2.checkable
            if (r0 == 0) goto L_0x004a
            goto L_0x0065
        L_0x004a:
            android.graphics.drawable.Drawable r0 = r2.chipIcon
            boolean r0 = o00oO0O(r0)
            if (r0 != 0) goto L_0x0065
            android.graphics.drawable.Drawable r0 = r2.checkedIcon
            boolean r0 = o00oO0O(r0)
            if (r0 != 0) goto L_0x0065
            android.content.res.ColorStateList r0 = r2.tint
            boolean r0 = o00oO0o(r0)
            if (r0 == 0) goto L_0x0063
            goto L_0x0065
        L_0x0063:
            r0 = 0
            goto L_0x0066
        L_0x0065:
            r0 = 1
        L_0x0066:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOO0o.C5036R7N8DF4OVS.isStateful():boolean");
    }

    public final void o000(C5033BsUTWEAMAI bsUTWEAMAI) {
        this.delegate = new WeakReference<>(bsUTWEAMAI);
    }

    public final void o0000(int i) {
        o00000oo(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(this.context, i));
    }

    public final void o00000(float f) {
        if (this.chipCornerRadius != f) {
            this.chipCornerRadius = f;
            setShapeAppearanceModel(OooOO0O().BsUTWEAMAI(f));
        }
    }

    public final void o000000(boolean z) {
        if (this.checkedIconVisible != z) {
            boolean o000Oo0O = o000Oo0O();
            this.checkedIconVisible = z;
            boolean o000Oo0O2 = o000Oo0O();
            if (o000Oo0O != o000Oo0O2) {
                if (o000Oo0O2) {
                    Oooo000(this.checkedIcon);
                } else {
                    o000OoOO(this.checkedIcon);
                }
                invalidateSelf();
                o0ooOO0();
            }
        }
    }

    public final void o000000O(ColorStateList colorStateList) {
        if (this.chipBackgroundColor != colorStateList) {
            this.chipBackgroundColor = colorStateList;
            onStateChange(getState());
        }
    }

    public final void o000000o(int i) {
        o000000O(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(this.context, i));
    }

    public final void o00000O(float f) {
        if (this.chipEndPadding != f) {
            this.chipEndPadding = f;
            invalidateSelf();
            o0ooOO0();
        }
    }

    public final void o00000O0(int i) {
        o00000(this.context.getResources().getDimension(i));
    }

    public final void o00000OO(int i) {
        o00000O(this.context.getResources().getDimension(i));
    }

    public final void o00000Oo(Drawable drawable) {
        Drawable OoooO0 = OoooO0();
        if (OoooO0 != drawable) {
            float Oooo00o = Oooo00o();
            this.chipIcon = drawable != null ? drawable.mutate() : null;
            float Oooo00o2 = Oooo00o();
            o000OoOO(OoooO0);
            if (o000Oo0o()) {
                Oooo000(this.chipIcon);
            }
            invalidateSelf();
            if (Oooo00o != Oooo00o2) {
                o0ooOO0();
            }
        }
    }

    public final void o00000o0(int i) {
        o00000Oo(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(this.context, i));
    }

    public final void o00000oO(int i) {
        o0000Ooo(this.context.getResources().getDimension(i));
    }

    public final void o00000oo(ColorStateList colorStateList) {
        this.hasChipIconTint = true;
        if (this.chipIconTint != colorStateList) {
            this.chipIconTint = colorStateList;
            if (o000Oo0o()) {
                this.chipIcon.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void o0000O(ColorStateList colorStateList) {
        if (this.chipStrokeColor != colorStateList) {
            this.chipStrokeColor = colorStateList;
            if (this.isShapeThemingEnabled) {
                OooOoOO(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void o0000O0(int i) {
        o0000oO(this.context.getResources().getDimension(i));
    }

    public final void o0000O00(int i) {
        o0000oo(this.context.getResources().getBoolean(i));
    }

    public final void o0000O0O(float f) {
        if (this.chipStartPadding != f) {
            this.chipStartPadding = f;
            invalidateSelf();
            o0ooOO0();
        }
    }

    public final void o0000OO(float f) {
        if (this.chipStrokeWidth != f) {
            this.chipStrokeWidth = f;
            this.chipPaint.setStrokeWidth(f);
            if (this.isShapeThemingEnabled) {
                OooOoo0(f);
            }
            invalidateSelf();
        }
    }

    public final void o0000OO0(int i) {
        o0000O(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(this.context, i));
    }

    public final void o0000OOO(int i) {
        o0000OO(this.context.getResources().getDimension(i));
    }

    public final void o0000OOo(Drawable drawable) {
        Drawable OoooOo0 = OoooOo0();
        if (OoooOo0 != drawable) {
            float Oooo0OO = Oooo0OO();
            this.closeIcon = drawable != null ? drawable.mutate() : null;
            this.closeIconRipple = new RippleDrawable(C5141eyd3OXAZgV.eyd3OXAZgV(this.rippleColor), this.closeIcon, closeIconRippleMask);
            float Oooo0OO2 = Oooo0OO();
            o000OoOO(OoooOo0);
            if (o000Oo()) {
                Oooo000(this.closeIcon);
            }
            invalidateSelf();
            if (Oooo0OO != Oooo0OO2) {
                o0ooOO0();
            }
        }
    }

    public final void o0000Oo(float f) {
        if (this.closeIconEndPadding != f) {
            this.closeIconEndPadding = f;
            invalidateSelf();
            if (o000Oo()) {
                o0ooOO0();
            }
        }
    }

    public final void o0000Oo0(CharSequence charSequence) {
        if (this.closeIconContentDescription != charSequence) {
            OooO00o oooO00o = C1500eyd3OXAZgV.HISPj7KHQ7;
            this.closeIconContentDescription = new C1496HISPj7KHQ7().HISPj7KHQ7().HISPj7KHQ7(charSequence);
            invalidateSelf();
        }
    }

    public final void o0000OoO(int i) {
        o0000Oo(this.context.getResources().getDimension(i));
    }

    public final void o0000Ooo(float f) {
        if (this.chipIconSize != f) {
            float Oooo00o = Oooo00o();
            this.chipIconSize = f;
            float Oooo00o2 = Oooo00o();
            invalidateSelf();
            if (Oooo00o != Oooo00o2) {
                o0ooOO0();
            }
        }
    }

    public final void o0000o(float f) {
        if (this.closeIconStartPadding != f) {
            this.closeIconStartPadding = f;
            invalidateSelf();
            if (o000Oo()) {
                o0ooOO0();
            }
        }
    }

    public final void o0000o0(int i) {
        o0000OOo(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(this.context, i));
    }

    public final void o0000o0O(float f) {
        if (this.closeIconSize != f) {
            this.closeIconSize = f;
            invalidateSelf();
            if (o000Oo()) {
                o0ooOO0();
            }
        }
    }

    public final void o0000o0o(int i) {
        o0000o0O(this.context.getResources().getDimension(i));
    }

    public final void o0000oO(float f) {
        if (this.chipMinHeight != f) {
            this.chipMinHeight = f;
            invalidateSelf();
            o0ooOO0();
        }
    }

    public final void o0000oO0(int i) {
        o0000o(this.context.getResources().getDimension(i));
    }

    public final boolean o0000oOO(int[] iArr) {
        if (Arrays.equals(this.closeIconStateSet, iArr)) {
            return false;
        }
        this.closeIconStateSet = iArr;
        if (o000Oo()) {
            return o0ooOOo(getState(), iArr);
        }
        return false;
    }

    public final void o0000oOo(ColorStateList colorStateList) {
        if (this.closeIconTint != colorStateList) {
            this.closeIconTint = colorStateList;
            if (o000Oo()) {
                this.closeIcon.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void o0000oo(boolean z) {
        if (this.chipIconVisible != z) {
            boolean o000Oo0o = o000Oo0o();
            this.chipIconVisible = z;
            boolean o000Oo0o2 = o000Oo0o();
            if (o000Oo0o != o000Oo0o2) {
                if (o000Oo0o2) {
                    Oooo000(this.chipIcon);
                } else {
                    o000OoOO(this.chipIcon);
                }
                invalidateSelf();
                o0ooOO0();
            }
        }
    }

    public final void o0000oo0(int i) {
        o0000oOo(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(this.context, i));
    }

    public final void o0000ooO(boolean z) {
        if (this.closeIconVisible != z) {
            boolean o000Oo = o000Oo();
            this.closeIconVisible = z;
            boolean o000Oo2 = o000Oo();
            if (o000Oo != o000Oo2) {
                if (o000Oo2) {
                    Oooo000(this.closeIcon);
                } else {
                    o000OoOO(this.closeIcon);
                }
                invalidateSelf();
                o0ooOO0();
            }
        }
    }

    public final void o000O(int i) {
        o000O0oo(new C5133R7N8DF4OVS(this.context, i));
    }

    public final void o000O0(ColorStateList colorStateList) {
        if (this.rippleColor != colorStateList) {
            this.rippleColor = colorStateList;
            this.compatRippleColor = this.useCompatRipple ? C5141eyd3OXAZgV.eyd3OXAZgV(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public final void o000O00(int i) {
        o000Oo0(this.context.getResources().getDimension(i));
    }

    public final void o000O000(TextUtils.TruncateAt truncateAt2) {
        this.truncateAt = truncateAt2;
    }

    public final void o000O00O(int i) {
        this.maxWidth = i;
    }

    public final void o000O0O(int i) {
        o000Ooo(this.context.getResources().getDimension(i));
    }

    public final void o000O0O0(BsUTWEAMAI bsUTWEAMAI) {
        this.showMotionSpec = bsUTWEAMAI;
    }

    public final void o000O0Oo(int i) {
        o000O0(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(this.context, i));
    }

    public final void o000O0o(int i) {
        this.hideMotionSpec = BsUTWEAMAI.Wja3o2vx62(i, this.context);
    }

    public final void o000O0o0(int i) {
        this.showMotionSpec = BsUTWEAMAI.Wja3o2vx62(i, this.context);
    }

    public final void o000O0oO(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.text, charSequence)) {
            this.text = charSequence;
            this.textDrawableHelper.OooO00o();
            invalidateSelf();
            o0ooOO0();
        }
    }

    public final void o000O0oo(C5133R7N8DF4OVS r7n8df4ovs) {
        this.textDrawableHelper.SJowARcXwM(r7n8df4ovs, this.context);
    }

    public final void o000OO(int i) {
        o0000O0O(this.context.getResources().getDimension(i));
    }

    public final void o000OO00(float f) {
        if (this.textEndPadding != f) {
            this.textEndPadding = f;
            invalidateSelf();
            o0ooOO0();
        }
    }

    public final void o000OO0O() {
        this.shouldDrawText = false;
    }

    public final void o000OO0o(float f) {
        C5133R7N8DF4OVS eyd3OXAZgV = this.textDrawableHelper.eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            eyd3OXAZgV.OooO00o(f);
            this.textDrawableHelper.BsUTWEAMAI().setTextSize(f);
            HISPj7KHQ7();
        }
    }

    public final void o000OOO(float f) {
        if (this.textStartPadding != f) {
            this.textStartPadding = f;
            invalidateSelf();
            o0ooOO0();
        }
    }

    public final void o000OOo(int i) {
        o000000(this.context.getResources().getBoolean(i));
    }

    public final void o000OOo0(int i) {
        o000OOO(this.context.getResources().getDimension(i));
    }

    public final void o000OOoO() {
        if (this.useCompatRipple) {
            this.useCompatRipple = false;
            this.compatRippleColor = null;
            onStateChange(getState());
        }
    }

    public final boolean o000Oo() {
        return this.closeIconVisible && this.closeIcon != null;
    }

    public final void o000Oo0(float f) {
        if (this.iconStartPadding != f) {
            float Oooo00o = Oooo00o();
            this.iconStartPadding = f;
            float Oooo00o2 = Oooo00o();
            invalidateSelf();
            if (Oooo00o != Oooo00o2) {
                o0ooOO0();
            }
        }
    }

    public final boolean o000Oo00() {
        return this.shouldDrawText;
    }

    public final boolean o000Oo0O() {
        return this.checkedIconVisible && this.checkedIcon != null && this.currentChecked;
    }

    public final boolean o000Oo0o() {
        return this.chipIconVisible && this.chipIcon != null;
    }

    public final void o000OoO(BsUTWEAMAI bsUTWEAMAI) {
        this.hideMotionSpec = bsUTWEAMAI;
    }

    public final void o000Ooo(float f) {
        if (this.iconEndPadding != f) {
            float Oooo00o = Oooo00o();
            this.iconEndPadding = f;
            float Oooo00o2 = Oooo00o();
            invalidateSelf();
            if (Oooo00o != Oooo00o2) {
                o0ooOO0();
            }
        }
    }

    public final float o000oOoO() {
        return this.chipStartPadding;
    }

    public final float o00O0O() {
        return this.textEndPadding;
    }

    public final float o00Oo0() {
        return this.textStartPadding;
    }

    public final boolean o00Ooo() {
        return this.useCompatRipple;
    }

    public final boolean o00o0O() {
        return this.checkable;
    }

    public final boolean o00ooo() {
        return o00oO0O(this.closeIcon);
    }

    public final void o0O0O00(int i) {
        oo0o0Oo(oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(this.context, i));
    }

    public final void o0OO00O(int i) {
        o0Oo0oo(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(this.context, i));
    }

    public final void o0OOO0o(int i) {
        o0ooOoO(this.context.getResources().getBoolean(i));
    }

    public final void o0Oo0oo(Drawable drawable) {
        if (this.checkedIcon != drawable) {
            float Oooo00o = Oooo00o();
            this.checkedIcon = drawable;
            float Oooo00o2 = Oooo00o();
            o000OoOO(this.checkedIcon);
            Oooo000(this.checkedIcon);
            invalidateSelf();
            if (Oooo00o != Oooo00o2) {
                o0ooOO0();
            }
        }
    }

    public final void o0OoO0o(int i) {
        o000OO00(this.context.getResources().getDimension(i));
    }

    public final CharSequence o0OoOo0() {
        return this.text;
    }

    public final void o0ooOO0() {
        C5033BsUTWEAMAI bsUTWEAMAI = this.delegate.get();
        if (bsUTWEAMAI != null) {
            ((Chip) bsUTWEAMAI).OooO0OO();
        }
    }

    public final boolean o0ooOOo(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.chipSurfaceColor;
        int OyIbF7L6XB = OyIbF7L6XB(colorStateList != null ? colorStateList.getColorForState(iArr, this.currentChipSurfaceColor) : 0);
        boolean z3 = true;
        if (this.currentChipSurfaceColor != OyIbF7L6XB) {
            this.currentChipSurfaceColor = OyIbF7L6XB;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.chipBackgroundColor;
        int OyIbF7L6XB2 = OyIbF7L6XB(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.currentChipBackgroundColor) : 0);
        if (this.currentChipBackgroundColor != OyIbF7L6XB2) {
            this.currentChipBackgroundColor = OyIbF7L6XB2;
            onStateChange = true;
        }
        int eyd3OXAZgV = oOOO0O0O.o000Oo00.Wja3o2vx62.eyd3OXAZgV(OyIbF7L6XB2, OyIbF7L6XB);
        if ((this.currentCompositeSurfaceBackgroundColor != eyd3OXAZgV) || (OooO() == null)) {
            this.currentCompositeSurfaceBackgroundColor = eyd3OXAZgV;
            OooOo0(ColorStateList.valueOf(eyd3OXAZgV));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.chipStrokeColor;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.currentChipStrokeColor) : 0;
        if (this.currentChipStrokeColor != colorForState) {
            this.currentChipStrokeColor = colorForState;
            onStateChange = true;
        }
        int colorForState2 = (this.compatRippleColor == null || !C5141eyd3OXAZgV.DxDJysLV5r(iArr)) ? 0 : this.compatRippleColor.getColorForState(iArr, this.currentCompatRippleColor);
        if (this.currentCompatRippleColor != colorForState2) {
            this.currentCompatRippleColor = colorForState2;
            if (this.useCompatRipple) {
                onStateChange = true;
            }
        }
        int colorForState3 = (this.textDrawableHelper.eyd3OXAZgV() == null || this.textDrawableHelper.eyd3OXAZgV().SJowARcXwM() == null) ? 0 : this.textDrawableHelper.eyd3OXAZgV().SJowARcXwM().getColorForState(iArr, this.currentTextColor);
        if (this.currentTextColor != colorForState3) {
            this.currentTextColor = colorForState3;
            onStateChange = true;
        }
        int[] state = getState();
        if (state != null) {
            int length = state.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (state[i] != 16842912) {
                    i++;
                } else if (this.checkable) {
                    z = true;
                }
            }
        }
        z = false;
        if (this.currentChecked == z || this.checkedIcon == null) {
            z2 = false;
        } else {
            float Oooo00o = Oooo00o();
            this.currentChecked = z;
            if (Oooo00o != Oooo00o()) {
                onStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                onStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.tint;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.currentTint) : 0;
        if (this.currentTint != colorForState4) {
            this.currentTint = colorForState4;
            ColorStateList colorStateList5 = this.tint;
            PorterDuff.Mode mode = this.tintMode;
            this.tintFilter = (colorStateList5 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList5.getColorForState(getState(), 0), mode);
        } else {
            z3 = onStateChange;
        }
        if (o00oO0O(this.chipIcon)) {
            z3 |= this.chipIcon.setState(iArr);
        }
        if (o00oO0O(this.checkedIcon)) {
            z3 |= this.checkedIcon.setState(iArr);
        }
        if (o00oO0O(this.closeIcon)) {
            int[] iArr3 = new int[(iArr.length + iArr2.length)];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            z3 |= this.closeIcon.setState(iArr3);
        }
        if (o00oO0O(this.closeIconRipple)) {
            z3 |= this.closeIconRipple.setState(iArr2);
        }
        if (z3) {
            invalidateSelf();
        }
        if (z2) {
            o0ooOO0();
        }
        return z3;
    }

    public final void o0ooOoO(boolean z) {
        if (this.checkable != z) {
            this.checkable = z;
            float Oooo00o = Oooo00o();
            if (!z && this.currentChecked) {
                this.currentChecked = false;
            }
            float Oooo00o2 = Oooo00o();
            invalidateSelf();
            if (Oooo00o != Oooo00o2) {
                o0ooOO0();
            }
        }
    }

    public final boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (o000Oo0o()) {
            onLayoutDirectionChanged |= this.chipIcon.setLayoutDirection(i);
        }
        if (o000Oo0O()) {
            onLayoutDirectionChanged |= this.checkedIcon.setLayoutDirection(i);
        }
        if (o000Oo()) {
            onLayoutDirectionChanged |= this.closeIcon.setLayoutDirection(i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    public final boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (o000Oo0o()) {
            onLevelChange |= this.chipIcon.setLevel(i);
        }
        if (o000Oo0O()) {
            onLevelChange |= this.checkedIcon.setLevel(i);
        }
        if (o000Oo()) {
            onLevelChange |= this.closeIcon.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    public final boolean onStateChange(int[] iArr) {
        if (this.isShapeThemingEnabled) {
            super.onStateChange(iArr);
        }
        return o0ooOOo(iArr, this.closeIconStateSet);
    }

    public final boolean oo000o() {
        return this.closeIconVisible;
    }

    public final void oo0o0Oo(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.checkedIconTint != colorStateList) {
            this.checkedIconTint = colorStateList;
            if (this.checkedIconVisible && (drawable = this.checkedIcon) != null && this.checkable) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final C5133R7N8DF4OVS ooOO() {
        return this.textDrawableHelper.eyd3OXAZgV();
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    public final void setAlpha(int i) {
        if (this.alpha != i) {
            this.alpha = i;
            invalidateSelf();
        }
    }

    public final void setColorFilter(ColorFilter colorFilter2) {
        if (this.colorFilter != colorFilter2) {
            this.colorFilter = colorFilter2;
            invalidateSelf();
        }
    }

    public final void setTintList(ColorStateList colorStateList) {
        if (this.tint != colorStateList) {
            this.tint = colorStateList;
            onStateChange(getState());
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.tintMode != mode) {
            this.tintMode = mode;
            ColorStateList colorStateList = this.tint;
            this.tintFilter = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (o000Oo0o()) {
            visible |= this.chipIcon.setVisible(z, z2);
        }
        if (o000Oo0O()) {
            visible |= this.checkedIcon.setVisible(z, z2);
        }
        if (o000Oo()) {
            visible |= this.closeIcon.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
