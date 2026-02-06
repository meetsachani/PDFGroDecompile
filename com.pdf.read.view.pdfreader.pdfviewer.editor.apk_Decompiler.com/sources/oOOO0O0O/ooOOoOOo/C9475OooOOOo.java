package oOOO0O0O.oOOOOooO;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOooO.OooOOOo  reason: case insensitive filesystem */
public final class C9475OooOOOo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 helpCenterServiceProvider;
    private final C2954HISPj7KHQ7 helpCenterSessionCacheProvider;
    private final OooOOOO module;
    private final C2954HISPj7KHQ7 settingsProvider;
    private final C2954HISPj7KHQ7 supportBlipsProvider;
    private final C2954HISPj7KHQ7 zendeskTrackerProvider;

    public C9475OooOOOo(OooOOOO oooOOOO, C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75) {
        this.module = oooOOOO;
        this.settingsProvider = hISPj7KHQ7;
        this.supportBlipsProvider = hISPj7KHQ72;
        this.helpCenterServiceProvider = hISPj7KHQ73;
        this.helpCenterSessionCacheProvider = hISPj7KHQ74;
        this.zendeskTrackerProvider = hISPj7KHQ75;
    }

    public final Object get() {
        OooOOOO oooOOOO = this.module;
        Object obj = this.helpCenterServiceProvider.get();
        Object obj2 = this.helpCenterSessionCacheProvider.get();
        oooOOOO.getClass();
        return new C9526o00000oO((C9539o0ooOoO) this.settingsProvider.get(), (C9506OoooOoO) this.supportBlipsProvider.get(), (C9527o00000oo) obj, (OooOO0O) obj2, (C9530o0000Oo0) this.zendeskTrackerProvider.get());
    }
}
