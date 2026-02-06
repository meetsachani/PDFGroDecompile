package oOOO0O0O.oOOOOoo;

import android.content.Context;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000Ooo  reason: case insensitive filesystem */
public final class C9421o000Ooo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 blipsProvider;
    private final C2954HISPj7KHQ7 contextProvider;
    private final C2954HISPj7KHQ7 identityManagerProvider;
    private final C2954HISPj7KHQ7 pushDeviceIdStorageProvider;
    private final C2954HISPj7KHQ7 pushRegistrationServiceProvider;
    private final C2954HISPj7KHQ7 settingsProvider;

    public C9421o000Ooo(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76) {
        this.pushRegistrationServiceProvider = hISPj7KHQ7;
        this.identityManagerProvider = hISPj7KHQ72;
        this.settingsProvider = hISPj7KHQ73;
        this.blipsProvider = hISPj7KHQ74;
        this.pushDeviceIdStorageProvider = hISPj7KHQ75;
        this.contextProvider = hISPj7KHQ76;
    }

    public final Object get() {
        Object obj = this.pushRegistrationServiceProvider.get();
        Object obj2 = this.identityManagerProvider.get();
        Object obj3 = this.blipsProvider.get();
        Object obj4 = this.pushDeviceIdStorageProvider.get();
        return new C9411o000OO0o((C9365OoooOO0) obj, (C9354Oooo00o) obj2, (C9373OooooO0) this.settingsProvider.get(), (C9324OooO0o) obj3, (C9364OoooO0O) obj4, C9349OooOooo.HISPj7KHQ7((Context) this.contextProvider.get()));
    }
}
