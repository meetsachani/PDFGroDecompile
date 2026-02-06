package oOOO0O0O.oOOOOooO;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9322OooO0OO;

/* renamed from: oOOO0O0O.oOOOOooO.OooOOo  reason: case insensitive filesystem */
public final class C9476OooOOo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 authenticationProvider;
    private final C2954HISPj7KHQ7 blipsProvider;
    private final OooOOOO module;
    private final C2954HISPj7KHQ7 requestServiceProvider;
    private final C2954HISPj7KHQ7 requestSessionCacheProvider;
    private final C2954HISPj7KHQ7 requestStorageProvider;
    private final C2954HISPj7KHQ7 settingsProvider;
    private final C2954HISPj7KHQ7 supportSdkMetadataProvider;
    private final C2954HISPj7KHQ7 zendeskTrackerProvider;

    public C9476OooOOo(OooOOOO oooOOOO, C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76, C2954HISPj7KHQ7 hISPj7KHQ77, C2954HISPj7KHQ7 hISPj7KHQ78) {
        this.module = oooOOOO;
        this.settingsProvider = hISPj7KHQ7;
        this.authenticationProvider = hISPj7KHQ72;
        this.requestServiceProvider = hISPj7KHQ73;
        this.requestStorageProvider = hISPj7KHQ74;
        this.requestSessionCacheProvider = hISPj7KHQ75;
        this.zendeskTrackerProvider = hISPj7KHQ76;
        this.supportSdkMetadataProvider = hISPj7KHQ77;
        this.blipsProvider = hISPj7KHQ78;
    }

    public final Object get() {
        OooOOOO oooOOOO = this.module;
        Object obj = this.requestServiceProvider.get();
        Object obj2 = this.requestStorageProvider.get();
        Object obj3 = this.requestSessionCacheProvider.get();
        Object obj4 = this.zendeskTrackerProvider.get();
        Object obj5 = this.supportSdkMetadataProvider.get();
        oooOOOO.getClass();
        return new o0000O0((C9539o0ooOoO) this.settingsProvider.get(), (o0000O0O) obj, (C9322OooO0OO) this.authenticationProvider.get(), (Oooo000) obj2, (C9488OooOooo) obj3, (C9530o0000Oo0) obj4, (C9513Oooooo) obj5, (C9506OoooOoO) this.blipsProvider.get());
    }
}
