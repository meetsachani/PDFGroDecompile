package oOOO0O0O.oOOOo00;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9357Oooo0o;
import oOOO0O0O.oOOOOooO.C9506OoooOoO;
import oOOO0O0O.oOOOOooO.C9539o0ooOoO;

/* renamed from: oOOO0O0O.oOOOo00.OooO0oo  reason: case insensitive filesystem */
public final class C5672OooO0oo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 blipsProvider;
    private final C2954HISPj7KHQ7 memoryCacheProvider;
    private final C2954HISPj7KHQ7 requestInfoDataSourceProvider;
    private final C2954HISPj7KHQ7 settingsProvider;

    public C5672OooO0oo(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74) {
        this.requestInfoDataSourceProvider = hISPj7KHQ7;
        this.memoryCacheProvider = hISPj7KHQ72;
        this.blipsProvider = hISPj7KHQ73;
        this.settingsProvider = hISPj7KHQ74;
    }

    public final Object get() {
        return new C5669OooO0o((C5682OyIbF7L6XB) this.requestInfoDataSourceProvider.get(), (C9357Oooo0o) this.memoryCacheProvider.get(), (C9506OoooOoO) this.blipsProvider.get(), (C9539o0ooOoO) this.settingsProvider.get());
    }
}
