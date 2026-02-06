package oOOO0O0O.oOOOOoo;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000o0o  reason: case insensitive filesystem */
public final class C9433o000o0o implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 memoryCacheProvider;
    private final C2954HISPj7KHQ7 sdkBaseStorageProvider;
    private final C2954HISPj7KHQ7 sessionStorageProvider;
    private final C2954HISPj7KHQ7 settingsStorageProvider;

    public C9433o000o0o(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74) {
        this.settingsStorageProvider = hISPj7KHQ7;
        this.sessionStorageProvider = hISPj7KHQ72;
        this.sdkBaseStorageProvider = hISPj7KHQ73;
        this.memoryCacheProvider = hISPj7KHQ74;
    }

    public final Object get() {
        C9374OooooOO oooooOO = (C9374OooooOO) this.settingsStorageProvider.get();
        int i = C9420o000OoOo.HISPj7KHQ7;
        return new C9419o000OoOO((C9370OoooOoo) this.sessionStorageProvider.get(), oooooOO, (C9325OooO0o0) this.sdkBaseStorageProvider.get(), (C9357Oooo0o) this.memoryCacheProvider.get());
    }
}
