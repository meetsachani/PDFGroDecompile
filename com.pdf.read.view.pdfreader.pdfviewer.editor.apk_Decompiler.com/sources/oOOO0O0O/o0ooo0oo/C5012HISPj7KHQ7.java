package oOOO0O0O.o0OoO0OO;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoOo00.C5114OooOOO;
import oOOO0O0O.o0OoOo00.C5115OooOOO0;
import oOOO0O0O.o0OoOo00.C5117OooOOOo;
import oOOO0O0O.o0OoOoO0.C5133R7N8DF4OVS;
import oOOO0O0O.o0OoOooO.C5144HISPj7KHQ7;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o0OoO0OO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5012HISPj7KHQ7 extends Drawable implements C5115OooOOO0 {
    private static final int DEFAULT_STYLE = 2132018423;
    private static final int DEFAULT_THEME_ATTR = 2130968710;
    private static final float FONT_SCALE_THRESHOLD = 0.3f;
    private static final String TAG = "Badge";
    @Nullable
    private WeakReference<View> anchorViewRef;
    @NonNull
    private final Rect badgeBounds = new Rect();
    private float badgeCenterX;
    private float badgeCenterY;
    @NonNull
    private final WeakReference<Context> contextRef;
    private float cornerRadius;
    @Nullable
    private WeakReference<FrameLayout> customBadgeParentRef;
    private float halfBadgeHeight;
    private float halfBadgeWidth;
    private int maxBadgeNumber;
    @NonNull
    private final C5165SJowARcXwM shapeDrawable;
    @NonNull
    private final C5013Wja3o2vx62 state;
    @NonNull
    private final C5114OooOOO textDrawableHelper;

    public C5012HISPj7KHQ7(Context context, int i, int i2) {
        C5133R7N8DF4OVS r7n8df4ovs;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.contextRef = weakReference;
        C5117OooOOOo.eyd3OXAZgV(context);
        C5114OooOOO oooOOO = new C5114OooOOO(this);
        this.textDrawableHelper = oooOOO;
        oooOOO.BsUTWEAMAI().setTextAlign(Paint.Align.CENTER);
        C5013Wja3o2vx62 wja3o2vx62 = new C5013Wja3o2vx62(context, i, i2);
        this.state = wja3o2vx62;
        C5165SJowARcXwM sJowARcXwM = new C5165SJowARcXwM(C5148OooO0OO.HISPj7KHQ7(context, cWbN6pumKk() ? wja3o2vx62.OooO0OO() : wja3o2vx62.SJowARcXwM(), cWbN6pumKk() ? wja3o2vx62.OooO0O0() : wja3o2vx62.cWbN6pumKk(), new C5144HISPj7KHQ7((float) 0)).HISPj7KHQ7());
        this.shapeDrawable = sJowARcXwM;
        OyIbF7L6XB();
        Context context2 = weakReference.get();
        if (!(context2 == null || oooOOO.eyd3OXAZgV() == (r7n8df4ovs = new C5133R7N8DF4OVS(context2, wja3o2vx62.OooOOOo())))) {
            oooOOO.SJowARcXwM(r7n8df4ovs, context2);
            oooOOO.BsUTWEAMAI().setColor(wja3o2vx62.OyIbF7L6XB());
            invalidateSelf();
            OooO0O0();
            invalidateSelf();
        }
        if (wja3o2vx62.OooOO0O() != -2) {
            this.maxBadgeNumber = ((int) Math.pow(10.0d, ((double) wja3o2vx62.OooOO0O()) - 1.0d)) - 1;
        } else {
            this.maxBadgeNumber = wja3o2vx62.OooOO0o();
        }
        oooOOO.OyIbF7L6XB();
        OooO0O0();
        invalidateSelf();
        oooOOO.OyIbF7L6XB();
        OyIbF7L6XB();
        OooO0O0();
        invalidateSelf();
        oooOOO.BsUTWEAMAI().setAlpha(wja3o2vx62.eyd3OXAZgV());
        invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(wja3o2vx62.DxDJysLV5r());
        if (sJowARcXwM.OooO() != valueOf) {
            sJowARcXwM.OooOo0(valueOf);
            invalidateSelf();
        }
        oooOOO.BsUTWEAMAI().setColor(wja3o2vx62.OyIbF7L6XB());
        invalidateSelf();
        WeakReference<View> weakReference2 = this.anchorViewRef;
        if (!(weakReference2 == null || weakReference2.get() == null)) {
            View view = this.anchorViewRef.get();
            WeakReference<FrameLayout> weakReference3 = this.customBadgeParentRef;
            OooO00o(view, weakReference3 != null ? weakReference3.get() : null);
        }
        OooO0O0();
        setVisible(wja3o2vx62.OooOo0O(), false);
    }

    public static C5012HISPj7KHQ7 Wja3o2vx62(Context context) {
        return new C5012HISPj7KHQ7(context, DEFAULT_THEME_ATTR, DEFAULT_STYLE);
    }

    public final FrameLayout BsUTWEAMAI() {
        WeakReference<FrameLayout> weakReference = this.customBadgeParentRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final CharSequence DxDJysLV5r() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (this.state.OooOo00()) {
            CharSequence OooO0o0 = this.state.OooO0o0();
            return OooO0o0 != null ? OooO0o0 : this.state.OooOOOO();
        } else if (!SJowARcXwM()) {
            return this.state.OooO0o();
        } else {
            if (this.state.OooO0oO() == 0 || (context = this.contextRef.get()) == null) {
                return null;
            }
            return (this.maxBadgeNumber == -2 || R7N8DF4OVS() <= this.maxBadgeNumber) ? context.getResources().getQuantityString(this.state.OooO0oO(), R7N8DF4OVS(), new Object[]{Integer.valueOf(R7N8DF4OVS())}) : context.getString(this.state.OooO0Oo(), new Object[]{Integer.valueOf(this.maxBadgeNumber)});
        }
    }

    public final void HISPj7KHQ7() {
        invalidateSelf();
    }

    public final void OooO00o(View view, FrameLayout frameLayout) {
        this.anchorViewRef = new WeakReference<>(view);
        this.customBadgeParentRef = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        OooO0O0();
        invalidateSelf();
    }

    public final void OooO0O0() {
        float f;
        float f2;
        Context context = this.contextRef.get();
        WeakReference<View> weakReference = this.anchorViewRef;
        ViewGroup viewGroup = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context != null && view != null) {
            Rect rect = new Rect();
            rect.set(this.badgeBounds);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference<FrameLayout> weakReference2 = this.customBadgeParentRef;
            if (weakReference2 != null) {
                viewGroup = weakReference2.get();
            }
            if (viewGroup != null) {
                if (viewGroup == null) {
                    viewGroup = (ViewGroup) view.getParent();
                }
                viewGroup.offsetDescendantRectToMyCoords(view, rect2);
            }
            float f3 = cWbN6pumKk() ? this.state.Wja3o2vx62 : this.state.HISPj7KHQ7;
            this.cornerRadius = f3;
            if (f3 != -1.0f) {
                this.halfBadgeWidth = f3;
                this.halfBadgeHeight = f3;
            } else {
                this.halfBadgeWidth = (float) Math.round((cWbN6pumKk() ? this.state.BsUTWEAMAI : this.state.eyd3OXAZgV) / 2.0f);
                this.halfBadgeHeight = (float) Math.round((cWbN6pumKk() ? this.state.R7N8DF4OVS : this.state.DxDJysLV5r) / 2.0f);
            }
            if (cWbN6pumKk()) {
                String eyd3OXAZgV = eyd3OXAZgV();
                this.halfBadgeWidth = Math.max(this.halfBadgeWidth, (this.textDrawableHelper.R7N8DF4OVS(eyd3OXAZgV) / 2.0f) + ((float) this.state.R7N8DF4OVS()));
                float max = Math.max(this.halfBadgeHeight, (this.textDrawableHelper.DxDJysLV5r(eyd3OXAZgV) / 2.0f) + ((float) this.state.OooO00o()));
                this.halfBadgeHeight = max;
                this.halfBadgeWidth = Math.max(this.halfBadgeWidth, max);
            }
            int OooOOo = this.state.OooOOo();
            if (cWbN6pumKk()) {
                OooOOo = this.state.OooOOo0();
                Context context2 = this.contextRef.get();
                if (context2 != null) {
                    OooOOo = C5010HISPj7KHQ7.eyd3OXAZgV(C5010HISPj7KHQ7.Wja3o2vx62(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), OooOOo, OooOOo - this.state.OooOO0());
                }
            }
            if (this.state.OyIbF7L6XB == 0) {
                OooOOo -= Math.round(this.halfBadgeHeight);
            }
            int Wja3o2vx62 = this.state.Wja3o2vx62() + OooOOo;
            int BsUTWEAMAI = this.state.BsUTWEAMAI();
            if (BsUTWEAMAI == 8388691 || BsUTWEAMAI == 8388693) {
                this.badgeCenterY = (float) (rect2.bottom - Wja3o2vx62);
            } else {
                this.badgeCenterY = (float) (rect2.top + Wja3o2vx62);
            }
            int OooO0oo = cWbN6pumKk() ? this.state.OooO0oo() : this.state.OooO();
            if (this.state.OyIbF7L6XB == 1) {
                OooO0oo += cWbN6pumKk() ? this.state.SJowARcXwM : this.state.cWbN6pumKk;
            }
            int HISPj7KHQ7 = this.state.HISPj7KHQ7() + OooO0oo;
            int BsUTWEAMAI2 = this.state.BsUTWEAMAI();
            if (BsUTWEAMAI2 == 8388659 || BsUTWEAMAI2 == 8388691) {
                int i = C1550OoooOo0.HISPj7KHQ7;
                this.badgeCenterX = view.getLayoutDirection() == 0 ? (((float) rect2.left) - this.halfBadgeWidth) + ((float) HISPj7KHQ7) : (((float) rect2.right) + this.halfBadgeWidth) - ((float) HISPj7KHQ7);
            } else {
                int i2 = C1550OoooOo0.HISPj7KHQ7;
                this.badgeCenterX = view.getLayoutDirection() == 0 ? (((float) rect2.right) + this.halfBadgeWidth) - ((float) HISPj7KHQ7) : (((float) rect2.left) - this.halfBadgeWidth) + ((float) HISPj7KHQ7);
            }
            if (this.state.OooOo0()) {
                View BsUTWEAMAI3 = BsUTWEAMAI();
                if (BsUTWEAMAI3 != null) {
                    FrameLayout BsUTWEAMAI4 = BsUTWEAMAI();
                    if (BsUTWEAMAI4 == null || BsUTWEAMAI4.getId() != R.id.mtrl_anchor_parent) {
                        f2 = 0.0f;
                        f = 0.0f;
                    } else if (BsUTWEAMAI3.getParent() instanceof View) {
                        f2 = BsUTWEAMAI3.getY();
                        f = BsUTWEAMAI3.getX();
                        BsUTWEAMAI3 = (View) BsUTWEAMAI3.getParent();
                    }
                } else if (view.getParent() instanceof View) {
                    float y = view.getY();
                    f = view.getX();
                    float f4 = y;
                    BsUTWEAMAI3 = (View) view.getParent();
                    f2 = f4;
                }
                float y2 = BsUTWEAMAI3.getY() + (this.badgeCenterY - this.halfBadgeHeight) + f2;
                float x = BsUTWEAMAI3.getX() + (this.badgeCenterX - this.halfBadgeWidth) + f;
                float height = BsUTWEAMAI3.getParent() instanceof View ? ((this.badgeCenterY + this.halfBadgeHeight) - (((float) ((View) BsUTWEAMAI3.getParent()).getHeight()) - BsUTWEAMAI3.getY())) + f2 : 0.0f;
                float width = BsUTWEAMAI3.getParent() instanceof View ? ((this.badgeCenterX + this.halfBadgeWidth) - (((float) ((View) BsUTWEAMAI3.getParent()).getWidth()) - BsUTWEAMAI3.getX())) + f : 0.0f;
                if (y2 < 0.0f) {
                    this.badgeCenterY = Math.abs(y2) + this.badgeCenterY;
                }
                if (x < 0.0f) {
                    this.badgeCenterX = Math.abs(x) + this.badgeCenterX;
                }
                if (height > 0.0f) {
                    this.badgeCenterY -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.badgeCenterX -= Math.abs(width);
                }
            }
            Rect rect3 = this.badgeBounds;
            float f5 = this.badgeCenterX;
            float f6 = this.badgeCenterY;
            float f7 = this.halfBadgeWidth;
            float f8 = this.halfBadgeHeight;
            rect3.set((int) (f5 - f7), (int) (f6 - f8), (int) (f5 + f7), (int) (f6 + f8));
            float f9 = this.cornerRadius;
            if (f9 != -1.0f) {
                this.shapeDrawable.OooOOo(f9);
            }
            if (!rect.equals(this.badgeBounds)) {
                this.shapeDrawable.setBounds(this.badgeBounds);
            }
        }
    }

    public final void OyIbF7L6XB() {
        Context context = this.contextRef.get();
        if (context != null) {
            this.shapeDrawable.setShapeAppearanceModel(C5148OooO0OO.HISPj7KHQ7(context, cWbN6pumKk() ? this.state.OooO0OO() : this.state.SJowARcXwM(), cWbN6pumKk() ? this.state.OooO0O0() : this.state.cWbN6pumKk(), new C5144HISPj7KHQ7((float) 0)).HISPj7KHQ7());
            invalidateSelf();
        }
    }

    public final int R7N8DF4OVS() {
        if (this.state.OooOOoo()) {
            return this.state.OooOOO0();
        }
        return 0;
    }

    public final boolean SJowARcXwM() {
        return !this.state.OooOo00() && this.state.OooOOoo();
    }

    public final boolean cWbN6pumKk() {
        return this.state.OooOo00() || SJowARcXwM();
    }

    public final void draw(Canvas canvas) {
        String eyd3OXAZgV;
        if (!getBounds().isEmpty() && this.state.eyd3OXAZgV() != 0 && isVisible()) {
            this.shapeDrawable.draw(canvas);
            if (cWbN6pumKk() && (eyd3OXAZgV = eyd3OXAZgV()) != null) {
                Rect rect = new Rect();
                this.textDrawableHelper.BsUTWEAMAI().getTextBounds(eyd3OXAZgV, 0, eyd3OXAZgV.length(), rect);
                float exactCenterY = this.badgeCenterY - rect.exactCenterY();
                canvas.drawText(eyd3OXAZgV, this.badgeCenterX, (float) (rect.bottom <= 0 ? (int) exactCenterY : Math.round(exactCenterY)), this.textDrawableHelper.BsUTWEAMAI());
            }
        }
    }

    public final String eyd3OXAZgV() {
        if (this.state.OooOo00()) {
            String OooOOOO = this.state.OooOOOO();
            int OooOO0O = this.state.OooOO0O();
            if (OooOO0O == -2 || OooOOOO == null || OooOOOO.length() <= OooOO0O) {
                return OooOOOO;
            }
            Context context = this.contextRef.get();
            if (context == null) {
                return "";
            }
            return String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), new Object[]{OooOOOO.substring(0, OooOO0O - 1), "…"});
        } else if (!SJowARcXwM()) {
            return null;
        } else {
            if (this.maxBadgeNumber == -2 || R7N8DF4OVS() <= this.maxBadgeNumber) {
                return NumberFormat.getInstance(this.state.OooOOO()).format((long) R7N8DF4OVS());
            }
            Context context2 = this.contextRef.get();
            return context2 == null ? "" : String.format(this.state.OooOOO(), context2.getString(R.string.mtrl_exceed_max_badge_number_suffix), new Object[]{Integer.valueOf(this.maxBadgeNumber), Marker.ANY_NON_NULL_MARKER});
        }
    }

    public final int getAlpha() {
        return this.state.eyd3OXAZgV();
    }

    public final int getIntrinsicHeight() {
        return this.badgeBounds.height();
    }

    public final int getIntrinsicWidth() {
        return this.badgeBounds.width();
    }

    public final int getOpacity() {
        return -3;
    }

    public final boolean isStateful() {
        return false;
    }

    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public final void setAlpha(int i) {
        this.state.OooOo0o(i);
        this.textDrawableHelper.BsUTWEAMAI().setAlpha(this.state.eyd3OXAZgV());
        invalidateSelf();
    }

    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
