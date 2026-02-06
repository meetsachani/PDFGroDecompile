package oOOO0O0O.oOOOOoo;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000o0O0  reason: case insensitive filesystem */
public final class C9430o000o0O0 implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 identityManagerProvider;
    private final C2954HISPj7KHQ7 identityStorageProvider;
    private final C2954HISPj7KHQ7 legacyIdentityBaseStorageProvider;
    private final C2954HISPj7KHQ7 legacyPushBaseStorageProvider;
    private final C2954HISPj7KHQ7 pushDeviceIdStorageProvider;

    public C9430o000o0O0(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75) {
        this.legacyIdentityBaseStorageProvider = hISPj7KHQ7;
        this.legacyPushBaseStorageProvider = hISPj7KHQ72;
        this.identityStorageProvider = hISPj7KHQ73;
        this.identityManagerProvider = hISPj7KHQ74;
        this.pushDeviceIdStorageProvider = hISPj7KHQ75;
    }

    public final Object get() {
        Object obj = this.legacyIdentityBaseStorageProvider.get();
        Object obj2 = this.legacyPushBaseStorageProvider.get();
        Object obj3 = this.identityStorageProvider.get();
        Object obj4 = this.identityManagerProvider.get();
        int i = C9420o000OoOo.HISPj7KHQ7;
        return new C9358Oooo0o0((C9375OooooOo) obj, (C9375OooooOo) obj2, (C9351Oooo0) obj3, (C9354Oooo00o) obj4, (C9364OoooO0O) this.pushDeviceIdStorageProvider.get());
    }
}
