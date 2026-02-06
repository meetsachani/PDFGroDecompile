package oOOO0O0O.oo00o;

import java.util.HashMap;
import java.util.UUID;
import oOOO0O0O.o00O000.OooO00o;
import oOOO0O0O.o00O0Oo0.C2151OooO0OO;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o0oooOoO.C7044OooO0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class SJowARcXwM {
    private C3528OooOOoo exoMediaDrmProvider = OooOo.HISPj7KHQ7;
    private final HashMap<String, String> keyRequestParameters = new HashMap<>();
    private C2152OooO0Oo loadErrorHandlingPolicy = new C2151OooO0OO();
    private boolean multiSession;
    private boolean playClearSamplesWithoutKeys = true;
    private long sessionKeepaliveMs = 300000;
    private int[] useDrmSessionsForClearContentTrackTypes = new int[0];
    private UUID uuid = OooO00o.DxDJysLV5r;

    public final void BsUTWEAMAI(int... iArr) {
        for (int i : iArr) {
            boolean z = true;
            if (!(i == 2 || i == 1)) {
                z = false;
            }
            C8253OooO0Oo.OooO0oo(z);
        }
        this.useDrmSessionsForClearContentTrackTypes = (int[]) iArr.clone();
    }

    public final void DxDJysLV5r(boolean z) {
        this.playClearSamplesWithoutKeys = z;
    }

    public final OooO0OO HISPj7KHQ7(C3533OooOoO0 oooOoO0) {
        return new OooO0OO(this.uuid, this.exoMediaDrmProvider, oooOoO0, this.keyRequestParameters, this.multiSession, this.useDrmSessionsForClearContentTrackTypes, this.playClearSamplesWithoutKeys, this.loadErrorHandlingPolicy, this.sessionKeepaliveMs);
    }

    public final void R7N8DF4OVS(UUID uuid2) {
        C7044OooO0o oooO0o = OooOo.HISPj7KHQ7;
        uuid2.getClass();
        this.uuid = uuid2;
        this.exoMediaDrmProvider = oooO0o;
    }

    public final void Wja3o2vx62(C2152OooO0Oo oooO0Oo) {
        oooO0Oo.getClass();
        this.loadErrorHandlingPolicy = oooO0Oo;
    }

    public final void eyd3OXAZgV(boolean z) {
        this.multiSession = z;
    }
}
