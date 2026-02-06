package oOOO0O0O.o0OOo0o;

import com.google.android.exoplayer2.drm.R7N8DF4OVS;
import com.google.android.exoplayer2.drm.Wja3o2vx62;
import java.util.HashMap;
import java.util.UUID;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4144OooO0OO;
import oOOO0O0O.o0Oo0Oo0.C4663OooOOo0;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;

/* renamed from: oOOO0O0O.o0OOo0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4296R7N8DF4OVS {
    private C4289OooOOo0 exoMediaDrmProvider = R7N8DF4OVS.HISPj7KHQ7;
    private final HashMap<String, String> keyRequestParameters = new HashMap<>();
    private C4666OooOo0O loadErrorHandlingPolicy = new C4663OooOOo0();
    private boolean multiSession;
    private boolean playClearSamplesWithoutKeys;
    private long sessionKeepaliveMs = 300000;
    private int[] useDrmSessionsForClearContentTrackTypes = new int[0];
    private UUID uuid = C4144OooO0OO.DxDJysLV5r;

    public final void BsUTWEAMAI(UUID uuid2) {
        oOOO0O0O.o0OOo0OO.R7N8DF4OVS r7n8df4ovs = R7N8DF4OVS.HISPj7KHQ7;
        uuid2.getClass();
        this.uuid = uuid2;
        this.exoMediaDrmProvider = r7n8df4ovs;
    }

    public final void DxDJysLV5r(int... iArr) {
        for (int i : iArr) {
            boolean z = true;
            if (!(i == 2 || i == 1)) {
                z = false;
            }
            C3607eyd3OXAZgV.OooO00o(z);
        }
        this.useDrmSessionsForClearContentTrackTypes = (int[]) iArr.clone();
    }

    public final Wja3o2vx62 HISPj7KHQ7(C4293OooOo0O oooOo0O) {
        return new Wja3o2vx62(this.uuid, this.exoMediaDrmProvider, oooOo0O, this.keyRequestParameters, this.multiSession, this.useDrmSessionsForClearContentTrackTypes, this.playClearSamplesWithoutKeys, this.loadErrorHandlingPolicy, this.sessionKeepaliveMs);
    }

    public final void Wja3o2vx62(boolean z) {
        this.multiSession = z;
    }

    public final void eyd3OXAZgV(boolean z) {
        this.playClearSamplesWithoutKeys = z;
    }
}
