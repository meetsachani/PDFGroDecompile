package oOOO0O0O.oOOOo00;

import oOOO0O0O.oO00ooO0.C7544HISPj7KHQ7;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOOOOoo.C9357Oooo0o;
import oOOO0O0O.oOOOOoo.o0000;
import oOOO0O0O.oOOOOooO.C9465HISPj7KHQ7;
import oOOO0O0O.oOOOOooO.C9506OoooOoO;
import oOOO0O0O.oOOOOooO.C9528o0000OOo;
import oOOO0O0O.oOOOOooO.C9538o0ooOO0;
import oOOO0O0O.oOOOOooO.C9539o0ooOoO;
import oOOO0O0O.oOOOOooo.C9547SJowARcXwM;
import oOOO0O0O.oOo000Oo.C9739R7N8DF4OVS;

/* renamed from: oOOO0O0O.oOOOo00.OooO0o  reason: case insensitive filesystem */
public final class C5669OooO0o {
    private final C9506OoooOoO blipsProvider;
    /* access modifiers changed from: private */
    public final C9357Oooo0o cache;
    /* access modifiers changed from: private */
    public final C7544HISPj7KHQ7 mapper = new Wja3o2vx62(14);
    private final C5665OooO00o requestInfoDataSource;
    private final C9465HISPj7KHQ7 settingsAggregatedCallback = new C9465HISPj7KHQ7();
    private final C9539o0ooOoO settingsProvider;

    public C5669OooO0o(C5682OyIbF7L6XB oyIbF7L6XB, C9357Oooo0o oooo0o, C9506OoooOoO ooooOoO, C9539o0ooOoO o0ooooo) {
        this.requestInfoDataSource = oyIbF7L6XB;
        this.cache = oooo0o;
        this.blipsProvider = ooooOoO;
        this.settingsProvider = o0ooooo;
    }

    public final C9538o0ooOO0 BsUTWEAMAI() {
        return (C9538o0ooOO0) ((o0000) this.cache).HISPj7KHQ7("request_list_settings");
    }

    public final void DxDJysLV5r() {
        o0000 o0000 = (o0000) this.cache;
        synchronized (o0000) {
            o0000.HISPj7KHQ7.remove("request_list_settings");
        }
        o0000 o00002 = (o0000) this.cache;
        synchronized (o00002) {
            o00002.HISPj7KHQ7.remove("request_list_items");
        }
    }

    public final void R7N8DF4OVS(C9538o0ooOO0 o0oooo0, C9547SJowARcXwM sJowARcXwM) {
        this.requestInfoDataSource.HISPj7KHQ7(new C5670OooO0o0(this, o0oooo0, sJowARcXwM));
    }

    public final void cWbN6pumKk(C9739R7N8DF4OVS r7n8df4ovs) {
        if (this.settingsAggregatedCallback.eyd3OXAZgV(r7n8df4ovs)) {
            ((C9528o0000OOo) this.settingsProvider).eyd3OXAZgV(this.settingsAggregatedCallback);
        }
    }

    public final void eyd3OXAZgV(C9538o0ooOO0 o0oooo0) {
        ((o0000) this.cache).Wja3o2vx62(o0oooo0, "request_list_settings");
    }
}
