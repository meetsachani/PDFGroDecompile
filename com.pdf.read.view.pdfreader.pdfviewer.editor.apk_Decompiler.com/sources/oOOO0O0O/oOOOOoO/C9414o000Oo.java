package oOOO0O0O.oOOOOoo;

import com.ironsource.d9;
import com.zendesk.logger.Logger$Priority;
import java.util.HashMap;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import zendesk.core.BlipsGroup;

/* renamed from: oOOO0O0O.oOOOOoo.o000Oo  reason: case insensitive filesystem */
public final class C9414o000Oo {
    private final C9324OooO0o blipsCoreProvider;
    private final C9334OooOOOo coreModule;
    private final C9354Oooo00o identityManager;
    private final C9358Oooo0o0 legacyIdentityMigrator;
    private final C9362OoooO0 providerStore;
    private final C9361OoooO pushRegistrationProvider;
    private final C9377Oooooo0 storage;

    public C9414o000Oo(C9377Oooooo0 oooooo0, C9358Oooo0o0 oooo0o0, C9354Oooo00o oooo00o, C9324OooO0o oooO0o, C9361OoooO ooooO, C9334OooOOOo oooOOOo, C9362OoooO0 ooooO0) {
        this.storage = oooooo0;
        this.legacyIdentityMigrator = oooo0o0;
        this.identityManager = oooo00o;
        this.blipsCoreProvider = oooO0o;
        this.pushRegistrationProvider = ooooO;
        this.coreModule = oooOOOo;
        this.providerStore = ooooO0;
    }

    public final void DxDJysLV5r(C9353Oooo00O oooo00O) {
        if (oooo00O == null) {
            C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskShadow", "setIdentity(): The provided Identity object must be an Anonymous Identity or a JwtIdentity with a non-empty JWT identifier. Returning.", new Object[0]);
        } else if (!(oooo00O instanceof C9380OyIbF7L6XB) && !(oooo00O instanceof C9355Oooo0O0)) {
            C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskShadow", "setIdentity(): The provided Identity object must be an Anonymous Identity or a JwtIdentity with a non-empty JWT identifier. Returning.", new Object[0]);
        } else if (!(oooo00O instanceof C9355Oooo0O0) || !C7545DxDJysLV5r.eyd3OXAZgV(((C9355Oooo0O0) oooo00O).HISPj7KHQ7())) {
            this.legacyIdentityMigrator.HISPj7KHQ7();
            if (((C9388o00000o0) this.identityManager).R7N8DF4OVS(oooo00O)) {
                ((C9411o000OO0o) this.pushRegistrationProvider).eyd3OXAZgV();
                ((o000OOo0) ((C9419o000OoOO) this.storage).eyd3OXAZgV()).HISPj7KHQ7();
                ((C9388o00000o0) this.identityManager).SJowARcXwM(oooo00O);
                return;
            }
            int i = C7543eyd3OXAZgV.HISPj7KHQ7;
            C7543eyd3OXAZgV.cWbN6pumKk(Logger$Priority.INFO, "ZendeskShadow", "Zendesk is already initialized with this identity, skipping.", (Exception) null, new Object[0]);
        } else {
            C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskShadow", "setIdentity(): The provided Identity object must be an Anonymous Identity or a JwtIdentity with a non-empty JWT identifier. Returning.", new Object[0]);
        }
    }

    public final void HISPj7KHQ7(C9321OooO0O0 oooO0O0) {
        if (((C9419o000OoOO) this.storage).DxDJysLV5r(oooO0O0)) {
            ((C9411o000OO0o) this.pushRegistrationProvider).eyd3OXAZgV();
        }
    }

    public final C9334OooOOOo Wja3o2vx62() {
        return this.coreModule;
    }

    public final void eyd3OXAZgV(C9321OooO0O0 oooO0O0, boolean z) {
        if (((C9419o000OoOO) this.storage).DxDJysLV5r(oooO0O0)) {
            C7543eyd3OXAZgV.Wja3o2vx62("ZendeskShadow", "SDK app config details have changed, cleaning up old config storage.", new Object[0]);
            ((C9419o000OoOO) this.storage).HISPj7KHQ7();
            ((C9419o000OoOO) this.storage).BsUTWEAMAI(oooO0O0);
        } else if (z) {
            int i = C7543eyd3OXAZgV.HISPj7KHQ7;
            C7543eyd3OXAZgV.cWbN6pumKk(Logger$Priority.INFO, "ZendeskShadow", "Zendesk is already initialized with these details, skipping.", (Exception) null, new Object[0]);
            return;
        }
        o00000O o00000o = (o00000O) this.blipsCoreProvider;
        o00000o.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("code", "java");
        o00000o.BsUTWEAMAI(new C9378OoooooO("3.0.2", "core_sdk", "CoreSDK", d9.a.f, hashMap), BlipsGroup.REQUIRED);
    }
}
