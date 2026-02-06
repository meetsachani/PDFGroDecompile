package oOOO0O0O.Oooo0oo;

import android.content.Context;
import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import java.util.Locale;

/* renamed from: oOOO0O0O.Oooo0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0653HISPj7KHQ7 implements TransformationMethod {
    private Locale mLocale;

    public C0653HISPj7KHQ7(Context context) {
        this.mLocale = context.getResources().getConfiguration().locale;
    }

    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (charSequence != null) {
            return charSequence.toString().toUpperCase(this.mLocale);
        }
        return null;
    }

    public final void onFocusChanged(View view, CharSequence charSequence, boolean z, int i, Rect rect) {
    }
}
