package com.google.android.material.appbar;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.o0OoOo00.C5119OooOOo0;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public class MaterialToolbar extends Toolbar {
    private static final int DEF_STYLE_RES = 2132018532;
    private static final ImageView.ScaleType[] LOGO_SCALE_TYPE_ARRAY = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    @Nullable
    private Boolean logoAdjustViewBounds;
    @Nullable
    private ImageView.ScaleType logoScaleType;
    @Nullable
    private Integer navigationIconTint;
    private boolean subtitleCentered;
    private boolean titleCentered;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialToolbar(@androidx.annotation.NonNull android.content.Context r8, @androidx.annotation.Nullable android.util.AttributeSet r9) {
        /*
            r7 = this;
            int r4 = DEF_STYLE_RES
            r3 = 2130970177(0x7f040641, float:1.7549057E38)
            android.content.Context r8 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r8, r9, r3, r4)
            r6 = 0
            r7.<init>(r8, r9, r6)
            android.content.Context r8 = r7.getContext()
            int[] r2 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOOOo
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            android.content.res.TypedArray r9 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r0, r1, r2, r3, r4, r5)
            r0 = 2
            boolean r1 = r9.hasValue(r0)
            r2 = -1
            if (r1 == 0) goto L_0x002a
            int r0 = r9.getColor(r0, r2)
            r7.setNavigationIconTint(r0)
        L_0x002a:
            r0 = 4
            boolean r0 = r9.getBoolean(r0, r6)
            r7.titleCentered = r0
            r0 = 3
            boolean r0 = r9.getBoolean(r0, r6)
            r7.subtitleCentered = r0
            r0 = 1
            int r0 = r9.getInt(r0, r2)
            if (r0 < 0) goto L_0x0048
            android.widget.ImageView$ScaleType[] r1 = LOGO_SCALE_TYPE_ARRAY
            int r2 = r1.length
            if (r0 >= r2) goto L_0x0048
            r0 = r1[r0]
            r7.logoScaleType = r0
        L_0x0048:
            boolean r0 = r9.hasValue(r6)
            if (r0 == 0) goto L_0x0058
            boolean r0 = r9.getBoolean(r6, r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.logoAdjustViewBounds = r0
        L_0x0058:
            r9.recycle()
            android.graphics.drawable.Drawable r9 = r7.getBackground()
            if (r9 != 0) goto L_0x0066
            android.content.res.ColorStateList r9 = android.content.res.ColorStateList.valueOf(r6)
            goto L_0x006a
        L_0x0066:
            android.content.res.ColorStateList r9 = oOOO0O0O.o0OoOOO.C5041eyd3OXAZgV.HISPj7KHQ7(r9)
        L_0x006a:
            if (r9 == 0) goto L_0x0083
            oOOO0O0O.o0OoOooO.SJowARcXwM r0 = new oOOO0O0O.o0OoOooO.SJowARcXwM
            r0.<init>()
            r0.OooOo0(r9)
            r0.OooOOOO(r8)
            int r8 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            float r8 = oOOO0O0O.o000Oooo.C1545OoooO00.BsUTWEAMAI(r7)
            r0.OooOo00(r8)
            r7.setBackground(r0)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.MaterialToolbar.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void OooO0o(int i) {
        Menu menu = getMenu();
        boolean z = menu instanceof C0744OooO0Oo;
        if (z) {
            ((C0744OooO0Oo) menu).OooOooO();
        }
        super.OooO0o(i);
        if (z) {
            ((C0744OooO0Oo) menu).OooOoo();
        }
    }

    public final void OooOo0o(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i += max;
            i2 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i, textView.getTop(), i2, textView.getBottom());
    }

    @Nullable
    public ImageView.ScaleType getLogoScaleType() {
        return this.logoScaleType;
    }

    @Nullable
    public Integer getNavigationIconTint() {
        return this.navigationIconTint;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof C5165SJowARcXwM) {
            C8259OooOO0O.o00ooo(this, (C5165SJowARcXwM) background);
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        if (this.titleCentered || this.subtitleCentered) {
            TextView eyd3OXAZgV = C5119OooOOo0.eyd3OXAZgV(this);
            TextView HISPj7KHQ7 = C5119OooOOo0.HISPj7KHQ7(this);
            if (!(eyd3OXAZgV == null && HISPj7KHQ7 == null)) {
                int measuredWidth = getMeasuredWidth();
                int i6 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i7 = 0; i7 < getChildCount(); i7++) {
                    View childAt = getChildAt(i7);
                    if (!(childAt.getVisibility() == 8 || childAt == eyd3OXAZgV || childAt == HISPj7KHQ7)) {
                        if (childAt.getRight() < i6 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i6 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.titleCentered && eyd3OXAZgV != null) {
                    OooOo0o(eyd3OXAZgV, pair);
                }
                if (this.subtitleCentered && HISPj7KHQ7 != null) {
                    OooOo0o(HISPj7KHQ7, pair);
                }
            }
        }
        Drawable logo = getLogo();
        ImageView imageView2 = null;
        if (logo != null) {
            while (true) {
                if (i5 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i5);
                if ((childAt2 instanceof ImageView) && (drawable = imageView.getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = (ImageView) childAt2;
                    break;
                }
                i5++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.logoAdjustViewBounds;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.logoScaleType;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof C5165SJowARcXwM) {
            ((C5165SJowARcXwM) background).OooOo00(f);
        }
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.logoAdjustViewBounds;
        if (bool == null || bool.booleanValue() != z) {
            this.logoAdjustViewBounds = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.logoScaleType != scaleType) {
            this.logoScaleType = scaleType;
            requestLayout();
        }
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (!(drawable == null || this.navigationIconTint == null)) {
            drawable = drawable.mutate();
            drawable.setTint(this.navigationIconTint.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i) {
        this.navigationIconTint = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.subtitleCentered != z) {
            this.subtitleCentered = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.titleCentered != z) {
            this.titleCentered = z;
            requestLayout();
        }
    }
}
