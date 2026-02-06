package oOOO0O0O.o0O00Ooo;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;

/* renamed from: oOOO0O0O.o0O00Ooo.OooO0oO  reason: case insensitive filesystem */
public final class C3665OooO0oO implements C3682OooOooo, OooOO0O {
    private final Context context;

    public C3665OooO0oO(Context context2) {
        this.context = context2;
    }

    public final Object DxDJysLV5r(int i, Resources.Theme theme, Resources resources) {
        return resources.openRawResourceFd(i);
    }

    public final Class HISPj7KHQ7() {
        return AssetFileDescriptor.class;
    }

    public final C3681OooOooO OooO00o(C3690Oooo0oO oooo0oO) {
        return new C3668OooOO0o(this.context, this);
    }

    public final void eyd3OXAZgV(Object obj) {
        ((AssetFileDescriptor) obj).close();
    }
}
