package oOOO0O0O.oOOOOooO;

import android.content.Context;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9337OooOOoo;

/* renamed from: oOOO0O0O.oOOOOooO.OoooO0O  reason: case insensitive filesystem */
public final class C9501OoooO0O implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 contextProvider;
    private final C9489Oooo module;

    public C9501OoooO0O(C9489Oooo oooo, C9337OooOOoo oooOOoo) {
        this.module = oooo;
        this.contextProvider = oooOOoo;
    }

    public final Object get() {
        this.module.getClass();
        return new OooOOO(((Context) this.contextProvider.get()).getSharedPreferences("zendesk-authorization", 0));
    }
}
