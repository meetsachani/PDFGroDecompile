package oOOO0O0O.o0Ooo00o;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.Oooo.C0571BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0Ooo00o.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5324HISPj7KHQ7 {
    private static final int[] ANDROID_THEME_OVERLAY_ATTRS = {16842752, R.attr.theme};
    private static final int[] MATERIAL_THEME_OVERLAY_ATTR = {R.attr.materialThemeOverlay};

    public static Context HISPj7KHQ7(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, MATERIAL_THEME_OVERLAY_ATTR, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        boolean z = (context instanceof C0571BsUTWEAMAI) && ((C0571BsUTWEAMAI) context).Wja3o2vx62() == resourceId;
        if (resourceId == 0 || z) {
            return context;
        }
        C0571BsUTWEAMAI bsUTWEAMAI = new C0571BsUTWEAMAI(context, resourceId);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ANDROID_THEME_OVERLAY_ATTRS);
        int resourceId2 = obtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = obtainStyledAttributes2.getResourceId(1, 0);
        obtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            bsUTWEAMAI.getTheme().applyStyle(resourceId2, true);
        }
        return bsUTWEAMAI;
    }
}
