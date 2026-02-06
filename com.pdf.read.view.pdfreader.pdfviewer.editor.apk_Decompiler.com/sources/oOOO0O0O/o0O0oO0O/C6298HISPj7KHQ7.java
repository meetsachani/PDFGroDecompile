package oOOO0O0O.o0o0Oo0O;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0Oo0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6298HISPj7KHQ7 {
    public static Typeface HISPj7KHQ7(Context context) {
        Typeface typeface;
        SharedPreferences sharedPreferences = context.getSharedPreferences("AppRedirectorPrefs", 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        if (sharedPreferences.getBoolean("isSystemFont", false)) {
            typeface = null;
        } else {
            typeface = C1447OooO0oO.Wja3o2vx62(R.font.roboto_regular, context);
            C8255OooO0o0.OooOO0(typeface);
        }
        if (typeface != null) {
            return typeface;
        }
        Typeface typeface2 = Typeface.DEFAULT;
        C8255OooO0o0.OooOO0o(typeface2, "DEFAULT");
        return typeface2;
    }
}
