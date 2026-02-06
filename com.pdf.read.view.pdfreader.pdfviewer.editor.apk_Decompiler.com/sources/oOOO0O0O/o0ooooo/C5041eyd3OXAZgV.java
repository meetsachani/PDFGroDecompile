package oOOO0O0O.o0OoOOO;

import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import oOOO0O0O.o0O0OooO.C3822HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOOO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C5041eyd3OXAZgV {
    private static final int UNSPECIFIED_HEIGHT = -1;
    private static final int UNSPECIFIED_WIDTH = -1;

    public static ColorStateList HISPj7KHQ7(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !C3822HISPj7KHQ7.OooOOoo(drawable)) {
            return null;
        }
        return C3822HISPj7KHQ7.OooO0O0(drawable).getColorStateList();
    }

    public static void Wja3o2vx62(Outline outline, Path path) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            C5040Wja3o2vx62.HISPj7KHQ7(outline, path);
        } else if (i >= 29) {
            try {
                C5039HISPj7KHQ7.HISPj7KHQ7(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            C5039HISPj7KHQ7.HISPj7KHQ7(outline, path);
        }
    }
}
