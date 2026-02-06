package oOOO0O0O.oOOOOoo;

import android.content.Context;
import java.io.File;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000oo0o  reason: case insensitive filesystem */
public final class C9443o000oo0o implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 contextProvider;

    public C9443o000oo0o(C2954HISPj7KHQ7 hISPj7KHQ7) {
        this.contextProvider = hISPj7KHQ7;
    }

    public final Object get() {
        int i = C9420o000OoOo.HISPj7KHQ7;
        return new File(((Context) this.contextProvider.get()).getFilesDir(), "zendesk");
    }
}
