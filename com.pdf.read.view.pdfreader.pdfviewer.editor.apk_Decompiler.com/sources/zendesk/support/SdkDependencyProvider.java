package zendesk.support;

import java.util.List;
import java.util.UUID;
import oOOO0O0O.oOOOOoo.C9381R7N8DF4OVS;
import oOOO0O0O.oOOOOoo.C9384cWbN6pumKk;
import oOOO0O0O.oOOOOoo.C9449o00o0O;
import oOOO0O0O.oOOOOooO.C9507OoooOoo;
import oOOO0O0O.oOOOOooO.C9514Oooooo0;
import zendesk.core.Zendesk;

public enum SdkDependencyProvider {
    INSTANCE;
    
    List<C9381R7N8DF4OVS> actionHandlers;
    private UUID id;
    C9384cWbN6pumKk registry;
    private C9514Oooooo0 supportSdkComponent;

    private void registerActionHandlers() {
        for (C9381R7N8DF4OVS HISPj7KHQ7 : this.actionHandlers) {
            ((C9449o00o0O) this.registry).HISPj7KHQ7(HISPj7KHQ7);
        }
    }

    public boolean isInitialized() {
        if (Zendesk.INSTANCE.isInitialized()) {
            Support support = Support.INSTANCE;
            return support.isInitialized() && support.isAuthenticated();
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.oOOOOooO.OoooooO] */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.oOOOOooO.OooO0O0] */
    public C9514Oooooo0 provideSupportSdkComponent() {
        C9507OoooOoo supportModule = Support.INSTANCE.getSupportModule();
        UUID HISPj7KHQ7 = supportModule.HISPj7KHQ7();
        if (this.supportSdkComponent == null || !HISPj7KHQ7.equals(this.id)) {
            ? obj = new Object();
            ? obj2 = new Object();
            obj2.Wja3o2vx62(Zendesk.INSTANCE.coreModule());
            obj2.eyd3OXAZgV(supportModule);
            obj2.DxDJysLV5r(obj);
            this.supportSdkComponent = obj2.HISPj7KHQ7();
            this.id = supportModule.HISPj7KHQ7();
            ((HISPj7KHQ7) this.supportSdkComponent).OooO0O0(this);
            registerActionHandlers();
        }
        return this.supportSdkComponent;
    }
}
