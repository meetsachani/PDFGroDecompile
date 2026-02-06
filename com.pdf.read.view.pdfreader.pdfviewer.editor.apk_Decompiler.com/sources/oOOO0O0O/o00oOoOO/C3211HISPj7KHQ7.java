package oOOO0O0O.o00oOooo;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oOooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3211HISPj7KHQ7 extends Paint {
    public C3211HISPj7KHQ7(PorterDuff.Mode mode) {
        super(1);
        setXfermode(new PorterDuffXfermode(mode));
    }

    public final void setAlpha(int i) {
        if (Build.VERSION.SDK_INT < 30) {
            setColor((C3321OyIbF7L6XB.eyd3OXAZgV(i) << 24) | (getColor() & 16777215));
            return;
        }
        super.setAlpha(C3321OyIbF7L6XB.eyd3OXAZgV(i));
    }

    public final void setTextLocales(LocaleList localeList) {
    }
}
