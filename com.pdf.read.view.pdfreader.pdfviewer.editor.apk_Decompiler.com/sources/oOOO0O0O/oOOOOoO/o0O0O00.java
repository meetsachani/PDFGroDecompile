package oOOO0O0O.oOOOOoo;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

public final class o0O0O00 implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 blipsCoreProvider;
    private final C2954HISPj7KHQ7 coreModuleProvider;
    private final C2954HISPj7KHQ7 identityManagerProvider;
    private final C2954HISPj7KHQ7 legacyIdentityMigratorProvider;
    private final C2954HISPj7KHQ7 providerStoreProvider;
    private final C2954HISPj7KHQ7 pushRegistrationProvider;
    private final C2954HISPj7KHQ7 storageProvider;

    public o0O0O00(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76, C2954HISPj7KHQ7 hISPj7KHQ77) {
        this.storageProvider = hISPj7KHQ7;
        this.legacyIdentityMigratorProvider = hISPj7KHQ72;
        this.identityManagerProvider = hISPj7KHQ73;
        this.blipsCoreProvider = hISPj7KHQ74;
        this.pushRegistrationProvider = hISPj7KHQ75;
        this.coreModuleProvider = hISPj7KHQ76;
        this.providerStoreProvider = hISPj7KHQ77;
    }

    public final Object get() {
        Object obj = this.storageProvider.get();
        Object obj2 = this.legacyIdentityMigratorProvider.get();
        Object obj3 = this.identityManagerProvider.get();
        return new C9414o000Oo((C9377Oooooo0) obj, (C9358Oooo0o0) obj2, (C9354Oooo00o) obj3, (C9324OooO0o) this.blipsCoreProvider.get(), (C9361OoooO) this.pushRegistrationProvider.get(), (C9334OooOOOo) this.coreModuleProvider.get(), (C9362OoooO0) this.providerStoreProvider.get());
    }
}
