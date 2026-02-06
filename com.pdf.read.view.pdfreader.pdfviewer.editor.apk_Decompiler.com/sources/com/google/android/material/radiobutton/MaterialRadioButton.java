package com.google.android.material.radiobutton;

import android.content.res.ColorStateList;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OoooO0.C0682OooOo;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;

public class MaterialRadioButton extends C0682OooOo {
    private static final int DEF_STYLE_RES = 2132018457;
    private static final int[][] ENABLED_CHECKED_STATES = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
    @Nullable
    private ColorStateList materialThemeColorsTintList;
    private boolean useMaterialThemeColors;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MaterialRadioButton(@androidx.annotation.NonNull android.content.Context r8, @androidx.annotation.Nullable android.util.AttributeSet r9) {
        /*
            r7 = this;
            int r4 = DEF_STYLE_RES
            r3 = 2130969719(0x7f040477, float:1.7548128E38)
            android.content.Context r8 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r8, r9, r3, r4)
            r7.<init>(r8, r9)
            android.content.Context r8 = r7.getContext()
            int[] r2 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOO0o
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            android.content.res.TypedArray r9 = oOOO0O0O.o0OoOo00.C5117OooOOOo.R7N8DF4OVS(r0, r1, r2, r3, r4, r5)
            boolean r0 = r9.hasValue(r6)
            if (r0 == 0) goto L_0x0028
            android.content.res.ColorStateList r8 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r8, r9, r6)
            r7.setButtonTintList(r8)
        L_0x0028:
            r8 = 1
            boolean r8 = r9.getBoolean(r8, r6)
            r7.useMaterialThemeColors = r8
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.radiobutton.MaterialRadioButton.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.materialThemeColorsTintList == null) {
            int Wja3o2vx62 = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorControlActivated, this);
            int Wja3o2vx622 = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorOnSurface, this);
            int Wja3o2vx623 = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorSurface, this);
            int[][] iArr = ENABLED_CHECKED_STATES;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C5032HISPj7KHQ7.BsUTWEAMAI(1.0f, Wja3o2vx623, Wja3o2vx62);
            iArr2[1] = C5032HISPj7KHQ7.BsUTWEAMAI(0.54f, Wja3o2vx623, Wja3o2vx622);
            iArr2[2] = C5032HISPj7KHQ7.BsUTWEAMAI(0.38f, Wja3o2vx623, Wja3o2vx622);
            iArr2[3] = C5032HISPj7KHQ7.BsUTWEAMAI(0.38f, Wja3o2vx623, Wja3o2vx622);
            this.materialThemeColorsTintList = new ColorStateList(iArr, iArr2);
        }
        return this.materialThemeColorsTintList;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.useMaterialThemeColors && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.useMaterialThemeColors = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList((ColorStateList) null);
        }
    }
}
