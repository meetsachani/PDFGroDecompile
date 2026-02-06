package oOOO0O0O.o00o000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.util.ArrayDeque;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.o000OOoO.C1448OooO0oo;
import oOOO0O0O.o000Oo00.R7N8DF4OVS;
import oOOO0O0O.o000Oo0O.C1452HISPj7KHQ7;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: oOOO0O0O.o00o000.OooO0oo  reason: case insensitive filesystem */
public final class C2657OooO0oo extends C2660SJowARcXwM {
    private static final boolean DBG_VECTOR_DRAWABLE = false;
    private static final int LINECAP_BUTT = 0;
    private static final int LINECAP_ROUND = 1;
    private static final int LINECAP_SQUARE = 2;
    private static final int LINEJOIN_BEVEL = 2;
    private static final int LINEJOIN_MITER = 0;
    private static final int LINEJOIN_ROUND = 1;
    private static final int MAX_CACHED_BITMAP_SIZE = 2048;
    private static final String SHAPE_CLIP_PATH = "clip-path";
    private static final String SHAPE_GROUP = "group";
    private static final String SHAPE_PATH = "path";
    private static final String SHAPE_VECTOR = "vector";
    public static final PorterDuff.Mode o0000OOO = PorterDuff.Mode.SRC_IN;
    private boolean mAllowCaching = true;
    private Drawable.ConstantState mCachedConstantStateDelegate;
    private ColorFilter mColorFilter;
    private boolean mMutated;
    private PorterDuffColorFilter mTintFilter;
    private final Rect mTmpBounds = new Rect();
    private final float[] mTmpFloats = new float[9];
    private final Matrix mTmpMatrix = new Matrix();
    private C2654OooO0o mVectorState;

    /* JADX WARNING: type inference failed for: r0v6, types: [android.graphics.drawable.Drawable$ConstantState, oOOO0O0O.o00o000.OooO0o] */
    public C2657OooO0oo() {
        super(0);
        ? constantState = new Drawable.ConstantState();
        constantState.eyd3OXAZgV = null;
        constantState.DxDJysLV5r = o0000OOO;
        constantState.Wja3o2vx62 = new C2655OooO0o0();
        this.mVectorState = constantState;
    }

    public static C2657OooO0oo HISPj7KHQ7(int i, Resources.Theme theme, Resources resources) {
        C2657OooO0oo oooO0oo = new C2657OooO0oo();
        int i2 = C1447OooO0oO.HISPj7KHQ7;
        oooO0oo.o0000OO = resources.getDrawable(i, theme);
        oooO0oo.mCachedConstantStateDelegate = new C2656OooO0oO(((Drawable) oooO0oo.o0000OO).getConstantState());
        return oooO0oo;
    }

    public final PorterDuffColorFilter DxDJysLV5r(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final Object Wja3o2vx62(String str) {
        return this.mVectorState.Wja3o2vx62.OooO0O0.get(str);
    }

    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.mTmpBounds);
        if (this.mTmpBounds.width() > 0 && this.mTmpBounds.height() > 0) {
            ColorFilter colorFilter = this.mColorFilter;
            if (colorFilter == null) {
                colorFilter = this.mTintFilter;
            }
            canvas.getMatrix(this.mTmpMatrix);
            this.mTmpMatrix.getValues(this.mTmpFloats);
            float abs = Math.abs(this.mTmpFloats[0]);
            float abs2 = Math.abs(this.mTmpFloats[4]);
            float abs3 = Math.abs(this.mTmpFloats[1]);
            float abs4 = Math.abs(this.mTmpFloats[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (((float) this.mTmpBounds.width()) * abs));
            int min2 = Math.min(2048, (int) (((float) this.mTmpBounds.height()) * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.mTmpBounds;
                canvas.translate((float) rect.left, (float) rect.top);
                if (isAutoMirrored() && getLayoutDirection() == 1) {
                    canvas.translate((float) this.mTmpBounds.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.mTmpBounds.offsetTo(0, 0);
                C2654OooO0o oooO0o = this.mVectorState;
                Bitmap bitmap = oooO0o.R7N8DF4OVS;
                if (!(bitmap != null && min == bitmap.getWidth() && min2 == oooO0o.R7N8DF4OVS.getHeight())) {
                    oooO0o.R7N8DF4OVS = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    oooO0o.OooO0O0 = true;
                }
                if (!this.mAllowCaching) {
                    C2654OooO0o oooO0o2 = this.mVectorState;
                    oooO0o2.R7N8DF4OVS.eraseColor(0);
                    oooO0o2.Wja3o2vx62.HISPj7KHQ7(new Canvas(oooO0o2.R7N8DF4OVS), min, min2);
                } else {
                    C2654OooO0o oooO0o3 = this.mVectorState;
                    if (!(!oooO0o3.OooO0O0 && oooO0o3.cWbN6pumKk == oooO0o3.eyd3OXAZgV && oooO0o3.SJowARcXwM == oooO0o3.DxDJysLV5r && oooO0o3.OooO00o == oooO0o3.BsUTWEAMAI && oooO0o3.OyIbF7L6XB == oooO0o3.Wja3o2vx62.getRootAlpha())) {
                        C2654OooO0o oooO0o4 = this.mVectorState;
                        oooO0o4.R7N8DF4OVS.eraseColor(0);
                        oooO0o4.Wja3o2vx62.HISPj7KHQ7(new Canvas(oooO0o4.R7N8DF4OVS), min, min2);
                        C2654OooO0o oooO0o5 = this.mVectorState;
                        oooO0o5.cWbN6pumKk = oooO0o5.eyd3OXAZgV;
                        oooO0o5.SJowARcXwM = oooO0o5.DxDJysLV5r;
                        oooO0o5.OyIbF7L6XB = oooO0o5.Wja3o2vx62.getRootAlpha();
                        oooO0o5.OooO00o = oooO0o5.BsUTWEAMAI;
                        oooO0o5.OooO0O0 = false;
                    }
                }
                C2654OooO0o oooO0o6 = this.mVectorState;
                Rect rect2 = this.mTmpBounds;
                if (oooO0o6.Wja3o2vx62.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (oooO0o6.OooO0OO == null) {
                        Paint paint2 = new Paint();
                        oooO0o6.OooO0OO = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    oooO0o6.OooO0OO.setAlpha(oooO0o6.Wja3o2vx62.getRootAlpha());
                    oooO0o6.OooO0OO.setColorFilter(colorFilter);
                    paint = oooO0o6.OooO0OO;
                }
                canvas.drawBitmap(oooO0o6.R7N8DF4OVS, (Rect) null, rect2, paint);
                canvas.restoreToCount(save);
            }
        }
    }

    public final void eyd3OXAZgV() {
        this.mAllowCaching = false;
    }

    public final int getAlpha() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getAlpha() : this.mVectorState.Wja3o2vx62.getRootAlpha();
    }

    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.mVectorState.getChangingConfigurations();
    }

    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getColorFilter() : this.mColorFilter;
    }

    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.o0000OO) != null) {
            return new C2656OooO0oO(((Drawable) this.o0000OO).getConstantState());
        }
        this.mVectorState.HISPj7KHQ7 = getChangingConfigurations();
        return this.mVectorState;
    }

    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.mVectorState.Wja3o2vx62.BsUTWEAMAI;
    }

    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.mVectorState.Wja3o2vx62.DxDJysLV5r;
    }

    public final int getOpacity() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
        }
    }

    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.isAutoMirrored() : this.mVectorState.BsUTWEAMAI;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            C2654OooO0o oooO0o = this.mVectorState;
            if (oooO0o != null) {
                C2655OooO0o0 oooO0o0 = oooO0o.Wja3o2vx62;
                if (oooO0o0.OooO00o == null) {
                    oooO0o0.OooO00o = Boolean.valueOf(oooO0o0.eyd3OXAZgV.HISPj7KHQ7());
                }
                if (oooO0o0.OooO00o.booleanValue() || ((colorStateList = this.mVectorState.eyd3OXAZgV) != null && colorStateList.isStateful())) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [android.graphics.drawable.Drawable$ConstantState, oOOO0O0O.o00o000.OooO0o] */
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.mMutated && super.mutate() == this) {
            C2654OooO0o oooO0o = this.mVectorState;
            ? constantState = new Drawable.ConstantState();
            constantState.eyd3OXAZgV = null;
            constantState.DxDJysLV5r = o0000OOO;
            if (oooO0o != null) {
                constantState.HISPj7KHQ7 = oooO0o.HISPj7KHQ7;
                C2655OooO0o0 oooO0o0 = new C2655OooO0o0(oooO0o.Wja3o2vx62);
                constantState.Wja3o2vx62 = oooO0o0;
                if (oooO0o.Wja3o2vx62.Wja3o2vx62 != null) {
                    oooO0o0.Wja3o2vx62 = new Paint(oooO0o.Wja3o2vx62.Wja3o2vx62);
                }
                if (oooO0o.Wja3o2vx62.HISPj7KHQ7 != null) {
                    constantState.Wja3o2vx62.HISPj7KHQ7 = new Paint(oooO0o.Wja3o2vx62.HISPj7KHQ7);
                }
                constantState.eyd3OXAZgV = oooO0o.eyd3OXAZgV;
                constantState.DxDJysLV5r = oooO0o.DxDJysLV5r;
                constantState.BsUTWEAMAI = oooO0o.BsUTWEAMAI;
            }
            this.mVectorState = constantState;
            this.mMutated = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C2654OooO0o oooO0o = this.mVectorState;
        ColorStateList colorStateList = oooO0o.eyd3OXAZgV;
        if (colorStateList == null || (mode = oooO0o.DxDJysLV5r) == null) {
            z = false;
        } else {
            this.mTintFilter = DxDJysLV5r(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        C2655OooO0o0 oooO0o0 = oooO0o.Wja3o2vx62;
        if (oooO0o0.OooO00o == null) {
            oooO0o0.OooO00o = Boolean.valueOf(oooO0o0.eyd3OXAZgV.HISPj7KHQ7());
        }
        if (oooO0o0.OooO00o.booleanValue()) {
            boolean Wja3o2vx62 = oooO0o.Wja3o2vx62.eyd3OXAZgV.Wja3o2vx62(iArr);
            oooO0o.OooO0O0 |= Wja3o2vx62;
            if (Wja3o2vx62) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    public final void setAlpha(int i) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.mVectorState.Wja3o2vx62.getRootAlpha() != i) {
            this.mVectorState.Wja3o2vx62.setRootAlpha(i);
            invalidateSelf();
        }
    }

    public final void setAutoMirrored(boolean z) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.mVectorState.BsUTWEAMAI = z;
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.mColorFilter = colorFilter;
        invalidateSelf();
    }

    public final void setTint(int i) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            C1452HISPj7KHQ7.HISPj7KHQ7(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        C2654OooO0o oooO0o = this.mVectorState;
        if (oooO0o.eyd3OXAZgV != colorStateList) {
            oooO0o.eyd3OXAZgV = colorStateList;
            this.mTintFilter = DxDJysLV5r(colorStateList, oooO0o.DxDJysLV5r);
            invalidateSelf();
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        C2654OooO0o oooO0o = this.mVectorState;
        if (oooO0o.DxDJysLV5r != mode) {
            oooO0o.DxDJysLV5r = mode;
            this.mTintFilter = DxDJysLV5r(oooO0o.eyd3OXAZgV, mode);
            invalidateSelf();
        }
    }

    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = (Drawable) this.o0000OO;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX WARNING: type inference failed for: r9v15, types: [oOOO0O0O.o00o000.OooO00o, oOOO0O0O.o00o000.OooO0Oo, java.lang.Object] */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        int i3;
        Resources resources2 = resources;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        Drawable drawable = (Drawable) this.o0000OO;
        if (drawable != null) {
            drawable.inflate(resources2, xmlPullParser2, attributeSet2, theme2);
            return;
        }
        C2654OooO0o oooO0o = this.mVectorState;
        oooO0o.Wja3o2vx62 = new C2655OooO0o0();
        TypedArray BsUTWEAMAI = C1448OooO0oo.BsUTWEAMAI(resources2, theme2, attributeSet2, C2649HISPj7KHQ7.HISPj7KHQ7);
        C2654OooO0o oooO0o2 = this.mVectorState;
        C2655OooO0o0 oooO0o0 = oooO0o2.Wja3o2vx62;
        int i4 = -1;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser2, "tintMode")) {
            i4 = BsUTWEAMAI.getInt(6, -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i5 = 3;
        if (i4 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i4 != 5) {
            if (i4 != 9) {
                switch (i4) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        oooO0o2.DxDJysLV5r = mode;
        int i6 = 1;
        ColorStateList Wja3o2vx62 = C1448OooO0oo.Wja3o2vx62(BsUTWEAMAI, xmlPullParser2, theme2, 1);
        if (Wja3o2vx62 != null) {
            oooO0o2.eyd3OXAZgV = Wja3o2vx62;
        }
        boolean z = oooO0o2.BsUTWEAMAI;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser2, "autoMirrored")) {
            z = BsUTWEAMAI.getBoolean(5, z);
        }
        oooO0o2.BsUTWEAMAI = z;
        float f = oooO0o0.R7N8DF4OVS;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser2, "viewportWidth")) {
            f = BsUTWEAMAI.getFloat(7, f);
        }
        oooO0o0.R7N8DF4OVS = f;
        float f2 = oooO0o0.cWbN6pumKk;
        if (C1448OooO0oo.DxDJysLV5r(xmlPullParser2, "viewportHeight")) {
            f2 = BsUTWEAMAI.getFloat(8, f2);
        }
        oooO0o0.cWbN6pumKk = f2;
        float f3 = 0.0f;
        if (oooO0o0.R7N8DF4OVS <= 0.0f) {
            throw new XmlPullParserException(BsUTWEAMAI.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (f2 > 0.0f) {
            oooO0o0.DxDJysLV5r = BsUTWEAMAI.getDimension(3, oooO0o0.DxDJysLV5r);
            int i7 = 2;
            float dimension = BsUTWEAMAI.getDimension(2, oooO0o0.BsUTWEAMAI);
            oooO0o0.BsUTWEAMAI = dimension;
            if (oooO0o0.DxDJysLV5r <= 0.0f) {
                throw new XmlPullParserException(BsUTWEAMAI.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension > 0.0f) {
                float alpha = oooO0o0.getAlpha();
                if (C1448OooO0oo.DxDJysLV5r(xmlPullParser2, "alpha")) {
                    alpha = BsUTWEAMAI.getFloat(4, alpha);
                }
                oooO0o0.setAlpha(alpha);
                String string = BsUTWEAMAI.getString(0);
                if (string != null) {
                    oooO0o0.OyIbF7L6XB = string;
                    oooO0o0.OooO0O0.put(string, oooO0o0);
                }
                BsUTWEAMAI.recycle();
                oooO0o.HISPj7KHQ7 = getChangingConfigurations();
                oooO0o.OooO0O0 = true;
                C2654OooO0o oooO0o3 = this.mVectorState;
                C2655OooO0o0 oooO0o02 = oooO0o3.Wja3o2vx62;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(oooO0o02.eyd3OXAZgV);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z2 = true;
                while (eventType != i6 && (xmlPullParser.getDepth() >= depth || eventType != i5)) {
                    if (eventType == i7) {
                        String name = xmlPullParser.getName();
                        C2651OooO0O0 oooO0O0 = (C2651OooO0O0) arrayDeque.peek();
                        boolean equals = "path".equals(name);
                        C0798eyd3OXAZgV eyd3oxazgv = oooO0o02.OooO0O0;
                        if (equals) {
                            ? oooO0Oo = new C2653OooO0Oo();
                            oooO0Oo.R7N8DF4OVS = f3;
                            oooO0Oo.SJowARcXwM = 1.0f;
                            oooO0Oo.OyIbF7L6XB = 1.0f;
                            oooO0Oo.OooO00o = f3;
                            oooO0Oo.OooO0O0 = 1.0f;
                            oooO0Oo.OooO0OO = f3;
                            oooO0Oo.OooO0Oo = Paint.Cap.BUTT;
                            oooO0Oo.OooO0o0 = Paint.Join.MITER;
                            oooO0Oo.OooO0o = 4.0f;
                            oooO0Oo.eyd3OXAZgV(resources2, xmlPullParser2, attributeSet2, theme2);
                            oooO0O0.Wja3o2vx62.add(oooO0Oo);
                            if (oooO0Oo.getPathName() != null) {
                                eyd3oxazgv.put(oooO0Oo.getPathName(), oooO0Oo);
                            }
                            oooO0o3.HISPj7KHQ7 |= oooO0Oo.DxDJysLV5r;
                            i7 = 2;
                            z2 = false;
                        } else if (SHAPE_CLIP_PATH.equals(name)) {
                            C2653OooO0Oo oooO0Oo2 = new C2653OooO0Oo();
                            if (!C1448OooO0oo.DxDJysLV5r(xmlPullParser2, "pathData")) {
                                i2 = 2;
                            } else {
                                TypedArray BsUTWEAMAI2 = C1448OooO0oo.BsUTWEAMAI(resources2, theme2, attributeSet2, C2649HISPj7KHQ7.DxDJysLV5r);
                                String string2 = BsUTWEAMAI2.getString(0);
                                if (string2 != null) {
                                    oooO0Oo2.Wja3o2vx62 = string2;
                                }
                                String string3 = BsUTWEAMAI2.getString(1);
                                if (string3 != null) {
                                    oooO0Oo2.HISPj7KHQ7 = R7N8DF4OVS.Wja3o2vx62(string3);
                                }
                                if (!C1448OooO0oo.DxDJysLV5r(xmlPullParser2, "fillType")) {
                                    i3 = 0;
                                    i2 = 2;
                                } else {
                                    i2 = 2;
                                    i3 = BsUTWEAMAI2.getInt(2, 0);
                                }
                                oooO0Oo2.eyd3OXAZgV = i3;
                                BsUTWEAMAI2.recycle();
                            }
                            oooO0O0.Wja3o2vx62.add(oooO0Oo2);
                            if (oooO0Oo2.getPathName() != null) {
                                eyd3oxazgv.put(oooO0Oo2.getPathName(), oooO0Oo2);
                            }
                            oooO0o3.HISPj7KHQ7 |= oooO0Oo2.DxDJysLV5r;
                            i7 = i2;
                        } else {
                            i7 = 2;
                            if ("group".equals(name)) {
                                C2651OooO0O0 oooO0O02 = new C2651OooO0O0();
                                oooO0O02.eyd3OXAZgV(resources2, xmlPullParser2, attributeSet2, theme2);
                                oooO0O0.Wja3o2vx62.add(oooO0O02);
                                arrayDeque.push(oooO0O02);
                                if (oooO0O02.getGroupName() != null) {
                                    eyd3oxazgv.put(oooO0O02.getGroupName(), oooO0O02);
                                }
                                oooO0o3.HISPj7KHQ7 |= oooO0O02.BsUTWEAMAI;
                            }
                        }
                        i = 3;
                    } else {
                        i = i5;
                        if (eventType == i && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i5 = i;
                    i6 = 1;
                    f3 = 0.0f;
                }
                if (!z2) {
                    this.mTintFilter = DxDJysLV5r(oooO0o.eyd3OXAZgV, oooO0o.DxDJysLV5r);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            } else {
                throw new XmlPullParserException(BsUTWEAMAI.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(BsUTWEAMAI.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    public C2657OooO0oo(C2654OooO0o oooO0o) {
        super(0);
        this.mVectorState = oooO0o;
        this.mTintFilter = DxDJysLV5r(oooO0o.eyd3OXAZgV, oooO0o.DxDJysLV5r);
    }
}
