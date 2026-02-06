package oOOO0O0O.o0O00Ooo;

import android.content.Context;
import android.content.res.Resources;
import java.io.InputStream;

/* renamed from: oOOO0O0O.o0O00Ooo.OooO  reason: case insensitive filesystem */
public final class C3658OooO implements C3682OooOooo, OooOO0O {
    private final Context context;

    public C3658OooO(Context context2) {
        this.context = context2;
    }

    public final Object DxDJysLV5r(int i, Resources.Theme theme, Resources resources) {
        return resources.openRawResource(i);
    }

    public final Class HISPj7KHQ7() {
        return InputStream.class;
    }

    public final C3681OooOooO OooO00o(C3690Oooo0oO oooo0oO) {
        return new C3668OooOO0o(this.context, this);
    }

    public final void eyd3OXAZgV(Object obj) {
        ((InputStream) obj).close();
    }
}
