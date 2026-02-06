package zendesk.support;

import java.util.Locale;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9322OooO0OO;
import oOOO0O0O.oOOOOoo.C9334OooOOOo;
import oOOO0O0O.oOOOOoo.C9384cWbN6pumKk;
import oOOO0O0O.oOOOOoo.o000000O;
import oOOO0O0O.oOOOOooO.C9464DxDJysLV5r;
import oOOO0O0O.oOOOOooO.C9485OooOoo;
import oOOO0O0O.oOOOOooO.C9486OooOoo0;
import oOOO0O0O.oOOOOooO.C9506OoooOoO;
import oOOO0O0O.oOOOOooO.C9507OoooOoo;
import oOOO0O0O.oOOOOooO.C9522eyd3OXAZgV;
import oOOO0O0O.oOOOOooO.OooOo;
import oOOO0O0O.oOOOOooO.o000oOoO;
import zendesk.core.Zendesk;

public enum Support {
    INSTANCE;
    
    C9384cWbN6pumKk actionHandlerRegistry;
    private C9464DxDJysLV5r applicationScope;
    C9322OooO0OO authenticationProvider;
    C9506OoooOoO blipsProvider;
    private Locale helpCenterLocaleOverride;
    private boolean initialised;
    OooOo providerStore;
    C9486OooOoo0 requestMigrator;
    C9485OooOoo requestProvider;
    C9507OoooOoo supportModule;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOOOOooO.OooO0Oo] */
    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.oOOOOooO.OooOOOO, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v2, types: [java.lang.Object, oOOO0O0O.oOOOOooO.Oooo] */
    private void initApplicationScope(C9334OooOOOo oooOOOo, C9464DxDJysLV5r dxDJysLV5r) {
        this.applicationScope = dxDJysLV5r;
        ? obj = new Object();
        obj.Wja3o2vx62(oooOOOo);
        obj.eyd3OXAZgV(new Object());
        obj.DxDJysLV5r(new Object());
        obj.BsUTWEAMAI(new o000oOoO(dxDJysLV5r));
        obj.HISPj7KHQ7().HISPj7KHQ7(this);
    }

    public Locale getHelpCenterLocaleOverride() {
        return this.helpCenterLocaleOverride;
    }

    public C9507OoooOoo getSupportModule() {
        return this.supportModule;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.oOOOOooO.Wja3o2vx62] */
    public void init(Zendesk zendesk2) {
        if (zendesk2.isInitialized()) {
            C9522eyd3OXAZgV eyd3oxazgv = new C9522eyd3OXAZgV();
            eyd3oxazgv.eyd3OXAZgV(new Object());
            initApplicationScope(zendesk2.coreModule(), new C9464DxDJysLV5r(eyd3oxazgv));
            this.initialised = true;
            return;
        }
        C7543eyd3OXAZgV.DxDJysLV5r("ZendeskConfiguration", "Cannot use SupportSDK without initializing Zendesk. Call Zendesk.INSTANCE.init(...)", new Object[0]);
    }

    public boolean isAuthenticated() {
        C9322OooO0OO oooO0OO = this.authenticationProvider;
        return (oooO0OO == null || ((o000000O) oooO0OO).HISPj7KHQ7() == null) ? false : true;
    }

    public boolean isInitialized() {
        return this.initialised;
    }
}
