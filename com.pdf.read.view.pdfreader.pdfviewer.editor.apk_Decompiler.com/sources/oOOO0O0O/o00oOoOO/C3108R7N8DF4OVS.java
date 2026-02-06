package oOOO0O0O.o00oOOOO;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import coil.decode.DataSource;
import oOOO0O0O.o00o000.C2657OooO0oo;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.o00oOoOO.C3168SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oOOOO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3108R7N8DF4OVS implements C3102OooO00o {
    private final Drawable data;
    private final OooO0OO options;

    public C3108R7N8DF4OVS(Drawable drawable, OooO0OO oooO0OO) {
        this.data = drawable;
        this.options = oooO0OO;
    }

    public final Object HISPj7KHQ7(C9872eyd3OXAZgV eyd3oxazgv) {
        Drawable drawable = this.data;
        int i = C3167R7N8DF4OVS.HISPj7KHQ7;
        boolean z = (drawable instanceof VectorDrawable) || (drawable instanceof C2657OooO0oo);
        if (z) {
            drawable = new BitmapDrawable(this.options.R7N8DF4OVS().getResources(), C3168SJowARcXwM.HISPj7KHQ7(drawable, this.options.BsUTWEAMAI(), this.options.OooO0Oo(), this.options.OooO0OO(), this.options.Wja3o2vx62()));
        }
        return new C3111cWbN6pumKk(drawable, z, DataSource.MEMORY);
    }
}
