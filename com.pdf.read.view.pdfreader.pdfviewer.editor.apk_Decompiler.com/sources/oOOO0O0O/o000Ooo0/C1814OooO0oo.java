package oOOO0O0O.o000ooO0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import oOOO0O0O.o000oo0o.C1772OooO0oO;

/* renamed from: oOOO0O0O.o000ooO0.OooO0oo  reason: case insensitive filesystem */
public final class C1814OooO0oo implements TransformationMethod {
    private final TransformationMethod mTransformationMethod;

    public C1814OooO0oo(TransformationMethod transformationMethod) {
        this.mTransformationMethod = transformationMethod;
    }

    public final TransformationMethod HISPj7KHQ7() {
        return this.mTransformationMethod;
    }

    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.mTransformationMethod;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        CharSequence charSequence2 = charSequence;
        if (charSequence2 == null || C1772OooO0oO.eyd3OXAZgV().BsUTWEAMAI() != 1) {
            return charSequence2;
        }
        C1772OooO0oO eyd3OXAZgV = C1772OooO0oO.eyd3OXAZgV();
        eyd3OXAZgV.getClass();
        return eyd3OXAZgV.OooO0OO(0, charSequence2.length(), charSequence2, Integer.MAX_VALUE, 0);
    }

    public final void onFocusChanged(View view, CharSequence charSequence, boolean z, int i, Rect rect) {
        TransformationMethod transformationMethod = this.mTransformationMethod;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z, i, rect);
        }
    }
}
