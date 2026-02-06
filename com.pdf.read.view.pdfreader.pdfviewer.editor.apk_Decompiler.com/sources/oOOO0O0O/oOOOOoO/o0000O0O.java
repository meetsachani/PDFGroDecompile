package oOOO0O0O.oOOOOoo;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

public final class o0000O0O implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 accessProvider;
    private final C2954HISPj7KHQ7 coreSettingsStorageProvider;
    private final C2954HISPj7KHQ7 identityManagerProvider;
    private final C2954HISPj7KHQ7 storageProvider;

    public o0000O0O(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74) {
        this.identityManagerProvider = hISPj7KHQ7;
        this.accessProvider = hISPj7KHQ72;
        this.storageProvider = hISPj7KHQ73;
        this.coreSettingsStorageProvider = hISPj7KHQ74;
    }

    public final Object get() {
        return new C9446o00O0O((C9354Oooo00o) this.identityManagerProvider.get(), (C9385eyd3OXAZgV) this.accessProvider.get(), (C9377Oooooo0) this.storageProvider.get(), (C9347OooOoo0) this.coreSettingsStorageProvider.get());
    }
}
