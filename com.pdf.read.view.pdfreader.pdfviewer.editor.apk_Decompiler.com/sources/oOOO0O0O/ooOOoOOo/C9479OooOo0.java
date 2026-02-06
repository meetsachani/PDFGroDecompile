package oOOO0O0O.oOOOOooO;

import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9437o000oOoO;
import oOOO0O0O.oOOOOoo.o000OOO;

/* renamed from: oOOO0O0O.oOOOOooO.OooOo0  reason: case insensitive filesystem */
public final class C9479OooOo0 implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 articleVoteStorageProvider;
    private final C2954HISPj7KHQ7 blipsProvider;
    private final C2954HISPj7KHQ7 helpCenterProvider;
    private final OooOOOO module;
    private final C2954HISPj7KHQ7 requestProvider;
    private final C2954HISPj7KHQ7 restServiceProvider;
    private final C2954HISPj7KHQ7 settingsProvider;
    private final C2954HISPj7KHQ7 uploadProvider;
    private final C2954HISPj7KHQ7 zendeskTrackerProvider;

    public C9479OooOo0(OooOOOO oooOOOO, C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76, C2954HISPj7KHQ7 hISPj7KHQ77, C2954HISPj7KHQ7 hISPj7KHQ78) {
        this.module = oooOOOO;
        this.requestProvider = hISPj7KHQ7;
        this.uploadProvider = hISPj7KHQ72;
        this.helpCenterProvider = hISPj7KHQ73;
        this.settingsProvider = hISPj7KHQ74;
        this.restServiceProvider = hISPj7KHQ75;
        this.blipsProvider = hISPj7KHQ76;
        this.zendeskTrackerProvider = hISPj7KHQ77;
        this.articleVoteStorageProvider = hISPj7KHQ78;
    }

    public final Object get() {
        OooOOOO oooOOOO = this.module;
        C9530o0000Oo0 o0000oo0 = (C9530o0000Oo0) this.zendeskTrackerProvider.get();
        oooOOOO.getClass();
        return new C9507OoooOoo((C9485OooOoo) this.requestProvider.get(), (oo0o0Oo) this.uploadProvider.get(), (C9473OooO0oo) this.helpCenterProvider.get(), (C9539o0ooOoO) this.settingsProvider.get(), (C9506OoooOoO) this.blipsProvider.get(), ((o000OOO) ((C9437o000oOoO) this.restServiceProvider.get())).eyd3OXAZgV(), o0000oo0, (C9518R7N8DF4OVS) this.articleVoteStorageProvider.get());
    }
}
