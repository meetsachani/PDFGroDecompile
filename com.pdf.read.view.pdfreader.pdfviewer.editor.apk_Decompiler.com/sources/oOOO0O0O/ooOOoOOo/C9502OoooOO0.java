package oOOO0O0O.oOOOOooO;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9342OooOo0o;
import oOOO0O0O.oOOOOoo.C9357Oooo0o;
import oOOO0O0O.oOOOOoo.C9370OoooOoo;
import oOOO0O0O.oOOOOoo.o000OOo0;

/* renamed from: oOOO0O0O.oOOOOooO.OoooOO0  reason: case insensitive filesystem */
public final class C9502OoooOO0 implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 baseStorageProvider;
    private final C2954HISPj7KHQ7 memoryCacheProvider;
    private final C9489Oooo module;
    private final C2954HISPj7KHQ7 requestMigratorProvider;

    public C9502OoooOO0(C9489Oooo oooo, C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C9342OooOo0o oooOo0o) {
        this.module = oooo;
        this.baseStorageProvider = hISPj7KHQ7;
        this.requestMigratorProvider = hISPj7KHQ72;
        this.memoryCacheProvider = oooOo0o;
    }

    public final Object get() {
        C9489Oooo oooo = this.module;
        C9486OooOoo0 oooOoo0 = (C9486OooOoo0) this.requestMigratorProvider.get();
        oooo.getClass();
        return new o0000O(((o000OOo0) ((C9370OoooOoo) this.baseStorageProvider.get())).eyd3OXAZgV(), oooOoo0, (C9357Oooo0o) this.memoryCacheProvider.get());
    }
}
