package oOOO0O0O.o0OoOo00;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OoO000.C5011HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOo00.OooOOOo  reason: case insensitive filesystem */
public abstract class C5117OooOOOo {
    private static final int[] APPCOMPAT_CHECK_ATTRS = {R.attr.colorPrimary};
    private static final String APPCOMPAT_THEME_NAME = "Theme.AppCompat";
    private static final int[] MATERIAL_CHECK_ATTRS = {R.attr.colorPrimaryVariant};
    private static final String MATERIAL_THEME_NAME = "Theme.MaterialComponents";

    public static void BsUTWEAMAI(Context context, String str, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int i = 0;
        while (i < iArr.length) {
            if (obtainStyledAttributes.hasValue(i)) {
                i++;
            } else {
                obtainStyledAttributes.recycle();
                throw new IllegalArgumentException(OooOOO0.OooO00o("The style on this component requires your app theme to be ", str, " (or a descendant)."));
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r0.getResourceId(0, -1) != -1) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void DxDJysLV5r(android.content.Context r5, android.util.AttributeSet r6, int[] r7, int r8, int r9, int... r10) {
        /*
            int[] r0 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOoo
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r6, r0, r8, r9)
            r1 = 2
            r2 = 0
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 != 0) goto L_0x0012
            r0.recycle()
            return
        L_0x0012:
            int r1 = r10.length
            r3 = 1
            r4 = -1
            if (r1 != 0) goto L_0x001f
            int r5 = r0.getResourceId(r2, r4)
            if (r5 == r4) goto L_0x003a
        L_0x001d:
            r2 = r3
            goto L_0x003a
        L_0x001f:
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r7, r8, r9)
            int r6 = r10.length
            r7 = r2
        L_0x0025:
            if (r7 >= r6) goto L_0x0036
            r8 = r10[r7]
            int r8 = r5.getResourceId(r8, r4)
            if (r8 != r4) goto L_0x0033
            r5.recycle()
            goto L_0x003a
        L_0x0033:
            int r7 = r7 + 1
            goto L_0x0025
        L_0x0036:
            r5.recycle()
            goto L_0x001d
        L_0x003a:
            r0.recycle()
            if (r2 == 0) goto L_0x0040
            return
        L_0x0040:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant)."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOo00.C5117OooOOOo.DxDJysLV5r(android.content.Context, android.util.AttributeSet, int[], int, int, int[]):void");
    }

    public static void HISPj7KHQ7(Context context) {
        BsUTWEAMAI(context, APPCOMPAT_THEME_NAME, APPCOMPAT_CHECK_ATTRS);
    }

    public static TypedArray R7N8DF4OVS(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        Wja3o2vx62(context, attributeSet, i, i2);
        DxDJysLV5r(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    public static void Wja3o2vx62(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5011HISPj7KHQ7.OooOoo, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(1, false);
        obtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                BsUTWEAMAI(context, MATERIAL_THEME_NAME, MATERIAL_CHECK_ATTRS);
            }
        }
        BsUTWEAMAI(context, APPCOMPAT_THEME_NAME, APPCOMPAT_CHECK_ATTRS);
    }

    public static void eyd3OXAZgV(Context context) {
        BsUTWEAMAI(context, MATERIAL_THEME_NAME, MATERIAL_CHECK_ATTRS);
    }
}
