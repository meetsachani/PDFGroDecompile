package oOOO0O0O.oOOOOoo;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import zendesk.core.BlipsGroup;

public final class o00000O implements C9324OooO0o, C9319OooO {
    private final String appId;
    /* access modifiers changed from: private */
    public final C9332OooOOO0 blipsService;
    private final C9347OooOoo0 coreSettingsStorage;
    private final C9349OooOooo deviceInfo;
    private final Executor executor;
    private final C9354Oooo00o identityManager;
    /* access modifiers changed from: private */
    public final C9369OoooOoO serializer;

    public o00000O(C9332OooOOO0 oooOOO0, C9349OooOooo oooOooo, C9369OoooOoO ooooOoO, C9354Oooo00o oooo00o, String str, C9347OooOoo0 oooOoo0, ExecutorService executorService) {
        this.blipsService = oooOOO0;
        this.deviceInfo = oooOooo;
        this.serializer = ooooOoO;
        this.identityManager = oooo00o;
        this.appId = str;
        this.coreSettingsStorage = oooOoo0;
        this.executor = executorService;
    }

    public final void BsUTWEAMAI(C9378OoooooO ooooooO, BlipsGroup blipsGroup) {
        R7N8DF4OVS(blipsGroup, ooooooO, ((C9388o00000o0) this.identityManager).BsUTWEAMAI());
    }

    public final void DxDJysLV5r(C9350Oooo oooo, BlipsGroup blipsGroup) {
        if (((o00000OO) this.coreSettingsStorage).HISPj7KHQ7().HISPj7KHQ7().HISPj7KHQ7(blipsGroup) && C7545DxDJysLV5r.HISPj7KHQ7(oooo.HISPj7KHQ7())) {
            String HISPj7KHQ7 = ((C9388o00000o0) this.identityManager).HISPj7KHQ7();
            String str = this.appId;
            this.executor.execute(new o00000O0(this, C9330OooOO0o.HISPj7KHQ7(HISPj7KHQ7, C8259OooOO0O.Ooooo0o(new Date()), ((C9388o00000o0) this.identityManager).BsUTWEAMAI(), str, oooo.R7N8DF4OVS(), oooo.HISPj7KHQ7(), oooo.DxDJysLV5r(), oooo.Wja3o2vx62(), oooo.eyd3OXAZgV(), eyd3OXAZgV(oooo.BsUTWEAMAI()))));
        }
    }

    public final void R7N8DF4OVS(BlipsGroup blipsGroup, C9378OoooooO ooooooO, Long l) {
        if (((o00000OO) this.coreSettingsStorage).HISPj7KHQ7().HISPj7KHQ7().HISPj7KHQ7(blipsGroup) && C7545DxDJysLV5r.HISPj7KHQ7(ooooooO.eyd3OXAZgV())) {
            Long l2 = l;
            this.executor.execute(new o00000O0(this, C9330OooOO0o.Wja3o2vx62(((C9388o00000o0) this.identityManager).HISPj7KHQ7(), C8259OooOO0O.Ooooo0o(new Date()), l2, this.appId, ooooooO.R7N8DF4OVS(), ooooooO.eyd3OXAZgV(), ooooooO.Wja3o2vx62(), ooooooO.HISPj7KHQ7(), ooooooO.DxDJysLV5r(), eyd3OXAZgV(ooooooO.BsUTWEAMAI()))));
        }
    }

    public final HashMap eyd3OXAZgV(Map map) {
        HashMap hashMap = new HashMap();
        hashMap.put("device", this.deviceInfo.Wja3o2vx62());
        if (map != null && !map.isEmpty()) {
            hashMap.put("payload", map);
        }
        return hashMap;
    }
}
