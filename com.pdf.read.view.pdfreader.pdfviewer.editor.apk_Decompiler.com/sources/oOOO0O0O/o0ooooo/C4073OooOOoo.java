package oOOO0O0O.o0OOOoO;

import com.google.android.datatransport.cct.internal.QosTier;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.o0OOOoO.OooOOoo  reason: case insensitive filesystem */
public final class C4073OooOOoo {
    private C4078OooOoO0 clientInfo;
    private List<C4082OooOooO> logEvents;
    private Integer logSource;
    private String logSourceName;
    private QosTier qosTier;
    private Long requestTimeMs;
    private Long requestUptimeMs;

    public final void BsUTWEAMAI(long j) {
        this.requestTimeMs = Long.valueOf(j);
    }

    public final void DxDJysLV5r(QosTier qosTier2) {
        this.qosTier = qosTier2;
    }

    public final OooOo00 HISPj7KHQ7() {
        String str = this.requestTimeMs == null ? " requestTimeMs" : "";
        if (this.requestUptimeMs == null) {
            str = str.concat(" requestUptimeMs");
        }
        if (str.isEmpty()) {
            return new OooOo00(this.requestTimeMs.longValue(), this.requestUptimeMs.longValue(), this.clientInfo, this.logSource, this.logSourceName, this.logEvents, this.qosTier);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final void R7N8DF4OVS(long j) {
        this.requestUptimeMs = Long.valueOf(j);
    }

    public final void SJowARcXwM(String str) {
        this.logSourceName = str;
    }

    public final void Wja3o2vx62(C4068OooO0oo oooO0oo) {
        this.clientInfo = oooO0oo;
    }

    public final void cWbN6pumKk(int i) {
        this.logSource = Integer.valueOf(i);
    }

    public final void eyd3OXAZgV(ArrayList arrayList) {
        this.logEvents = arrayList;
    }
}
