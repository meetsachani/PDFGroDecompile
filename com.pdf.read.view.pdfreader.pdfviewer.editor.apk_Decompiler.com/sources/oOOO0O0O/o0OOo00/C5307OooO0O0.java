package oOOO0O0O.o0Ooo00;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO0o0.C5015BsUTWEAMAI;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;

/* renamed from: oOOO0O0O.o0Ooo00.OooO0O0  reason: case insensitive filesystem */
public abstract class C5307OooO0O0 extends FrameLayout {
    private static final View.OnTouchListener consumeAllTouchListener = new C5015BsUTWEAMAI(1);
    private final float actionTextColorAlpha;
    private boolean addingToTargetParent;
    private int animationMode;
    private final float backgroundOverlayColorAlpha;
    private ColorStateList backgroundTint;
    private PorterDuff.Mode backgroundTintMode;
    @Nullable
    private C5308OooO0OO baseTransientBottomBar;
    private final int maxInlineActionWidth;
    private final int maxWidth;
    public final C5148OooO0OO o0000OO0;
    /* access modifiers changed from: private */
    @Nullable
    public Rect originalMargins;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: oOOO0O0O.o0OoOooO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C5307OooO0O0(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r5 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r5, r6, r0, r0)
            r4.<init>(r5, r6)
            android.content.Context r5 = r4.getContext()
            int[] r1 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOo
            android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r1)
            r2 = 6
            boolean r3 = r1.hasValue(r2)
            if (r3 == 0) goto L_0x0023
            int r2 = r1.getDimensionPixelSize(r2, r0)
            float r2 = (float) r2
            int r3 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            oOOO0O0O.o000Oooo.C1545OoooO00.OooO0OO(r4, r2)
        L_0x0023:
            r2 = 2
            int r2 = r1.getInt(r2, r0)
            r4.animationMode = r2
            r2 = 8
            boolean r2 = r1.hasValue(r2)
            if (r2 != 0) goto L_0x003a
            r2 = 9
            boolean r2 = r1.hasValue(r2)
            if (r2 == 0) goto L_0x0044
        L_0x003a:
            oOOO0O0O.o0OoOooO.OooO0O0 r6 = oOOO0O0O.o0OoOooO.C5148OooO0OO.Wja3o2vx62(r5, r6, r0, r0)
            oOOO0O0O.o0OoOooO.OooO0OO r6 = r6.HISPj7KHQ7()
            r4.o0000OO0 = r6
        L_0x0044:
            r6 = 3
            r2 = 1065353216(0x3f800000, float:1.0)
            float r6 = r1.getFloat(r6, r2)
            r4.backgroundOverlayColorAlpha = r6
            r6 = 4
            android.content.res.ColorStateList r5 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r5, r1, r6)
            r4.setBackgroundTintList(r5)
            r5 = 5
            r6 = -1
            int r5 = r1.getInt(r5, r6)
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r5 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo0O(r5, r3)
            r4.setBackgroundTintMode(r5)
            r5 = 1
            float r2 = r1.getFloat(r5, r2)
            r4.actionTextColorAlpha = r2
            int r2 = r1.getDimensionPixelSize(r0, r6)
            r4.maxWidth = r2
            r2 = 7
            int r6 = r1.getDimensionPixelSize(r2, r6)
            r4.maxInlineActionWidth = r6
            r1.recycle()
            android.view.View$OnTouchListener r6 = consumeAllTouchListener
            r4.setOnTouchListener(r6)
            r4.setFocusable(r5)
            android.graphics.drawable.Drawable r5 = r4.getBackground()
            if (r5 != 0) goto L_0x00da
            float r5 = r4.getBackgroundOverlayColorAlpha()
            r6 = 2130968935(0x7f040167, float:1.7546538E38)
            int r6 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.Wja3o2vx62(r6, r4)
            r1 = 2130968912(0x7f040150, float:1.7546491E38)
            int r1 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.Wja3o2vx62(r1, r4)
            int r5 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.BsUTWEAMAI(r5, r6, r1)
            oOOO0O0O.o0OoOooO.OooO0OO r6 = r4.o0000OO0
            if (r6 == 0) goto L_0x00b2
            android.os.Handler r0 = oOOO0O0O.o0Ooo00.C5308OooO0OO.eyd3OXAZgV
            oOOO0O0O.o0OoOooO.SJowARcXwM r0 = new oOOO0O0O.o0OoOooO.SJowARcXwM
            r0.<init>((oOOO0O0O.o0OoOooO.C5148OooO0OO) r6)
            android.content.res.ColorStateList r5 = android.content.res.ColorStateList.valueOf(r5)
            r0.OooOo0(r5)
            goto L_0x00ce
        L_0x00b2:
            android.content.res.Resources r6 = r4.getResources()
            android.os.Handler r1 = oOOO0O0O.o0Ooo00.C5308OooO0OO.eyd3OXAZgV
            r1 = 2131166829(0x7f07066d, float:1.7947914E38)
            float r6 = r6.getDimension(r1)
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            r1.setShape(r0)
            r1.setCornerRadius(r6)
            r1.setColor(r5)
            r0 = r1
        L_0x00ce:
            android.content.res.ColorStateList r5 = r4.backgroundTint
            if (r5 == 0) goto L_0x00d5
            r0.setTintList(r5)
        L_0x00d5:
            int r5 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r4.setBackground(r0)
        L_0x00da:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Ooo00.C5307OooO0O0.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* access modifiers changed from: private */
    public void setBaseTransientBottomBar(C5308OooO0OO oooO0OO) {
        this.baseTransientBottomBar = oooO0OO;
    }

    public final void eyd3OXAZgV(ViewGroup viewGroup) {
        this.addingToTargetParent = true;
        viewGroup.addView(this);
        this.addingToTargetParent = false;
    }

    public float getActionTextColorAlpha() {
        return this.actionTextColorAlpha;
    }

    public int getAnimationMode() {
        return this.animationMode;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.backgroundOverlayColorAlpha;
    }

    public int getMaxInlineActionWidth() {
        return this.maxInlineActionWidth;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C5308OooO0OO oooO0OO = this.baseTransientBottomBar;
        if (oooO0OO != null) {
            oooO0OO.OooO0oo();
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        C1542Oooo0oo.eyd3OXAZgV(this);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C5308OooO0OO oooO0OO = this.baseTransientBottomBar;
        if (oooO0OO != null && OooO.eyd3OXAZgV().BsUTWEAMAI(oooO0OO.Wja3o2vx62)) {
            C5308OooO0OO.eyd3OXAZgV.post(new C5303BsUTWEAMAI(oooO0OO, 1));
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C5308OooO0OO oooO0OO = this.baseTransientBottomBar;
        if (oooO0OO != null) {
            oooO0OO.OooO();
        }
    }

    public void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        if (this.maxWidth > 0 && getMeasuredWidth() > (i3 = this.maxWidth)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
        }
    }

    public void setAnimationMode(int i) {
        this.animationMode = i;
    }

    public void setBackground(@Nullable Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        if (!(drawable == null || this.backgroundTint == null)) {
            drawable = drawable.mutate();
            drawable.setTintList(this.backgroundTint);
            drawable.setTintMode(this.backgroundTintMode);
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        this.backgroundTint = colorStateList;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintList(colorStateList);
            mutate.setTintMode(this.backgroundTintMode);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.backgroundTintMode = mode;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintMode(mode);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (!this.addingToTargetParent && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.originalMargins = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            C5308OooO0OO oooO0OO = this.baseTransientBottomBar;
            if (oooO0OO != null) {
                Handler handler = C5308OooO0OO.eyd3OXAZgV;
                oooO0OO.OooOOOO();
            }
        }
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : consumeAllTouchListener);
        super.setOnClickListener(onClickListener);
    }
}
