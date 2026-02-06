package oOOO0O0O.o0OOOoO;

import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;

public final class OooOo00 extends C4083OooOooo {
    private final C4078OooOoO0 clientInfo;
    private final List<C4082OooOooO> logEvents;
    private final Integer logSource;
    private final String logSourceName;
    private final QosTier qosTier;
    private final long requestTimeMs;
    private final long requestUptimeMs;

    public OooOo00(long j, long j2, C4078OooOoO0 oooOoO0, Integer num, String str, List list, QosTier qosTier2) {
        this.requestTimeMs = j;
        this.requestUptimeMs = j2;
        this.clientInfo = oooOoO0;
        this.logSource = num;
        this.logSourceName = str;
        this.logEvents = list;
        this.qosTier = qosTier2;
    }

    public final QosTier BsUTWEAMAI() {
        return this.qosTier;
    }

    public final String DxDJysLV5r() {
        return this.logSourceName;
    }

    public final C4078OooOoO0 HISPj7KHQ7() {
        return this.clientInfo;
    }

    public final long R7N8DF4OVS() {
        return this.requestTimeMs;
    }

    public final List Wja3o2vx62() {
        return this.logEvents;
    }

    public final long cWbN6pumKk() {
        return this.requestUptimeMs;
    }

    public final boolean equals(Object obj) {
        C4078OooOoO0 oooOoO0;
        Integer num;
        String str;
        List<C4082OooOooO> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4083OooOooo)) {
            return false;
        }
        C4083OooOooo oooOooo = (C4083OooOooo) obj;
        if (this.requestTimeMs == ((OooOo00) oooOooo).requestTimeMs) {
            OooOo00 oooOo00 = (OooOo00) oooOooo;
            if (this.requestUptimeMs == oooOo00.requestUptimeMs && ((oooOoO0 = this.clientInfo) != null ? oooOoO0.equals(oooOo00.clientInfo) : oooOo00.clientInfo == null) && ((num = this.logSource) != null ? num.equals(oooOo00.logSource) : oooOo00.logSource == null) && ((str = this.logSourceName) != null ? str.equals(oooOo00.logSourceName) : oooOo00.logSourceName == null) && ((list = this.logEvents) != null ? list.equals(oooOo00.logEvents) : oooOo00.logEvents == null)) {
                QosTier qosTier2 = this.qosTier;
                if (qosTier2 == null) {
                    if (oooOo00.qosTier == null) {
                        return true;
                    }
                } else if (qosTier2.equals(oooOo00.qosTier)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Integer eyd3OXAZgV() {
        return this.logSource;
    }

    public final int hashCode() {
        long j = this.requestTimeMs;
        long j2 = this.requestUptimeMs;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        C4078OooOoO0 oooOoO0 = this.clientInfo;
        int i2 = 0;
        int hashCode = (i ^ (oooOoO0 == null ? 0 : oooOoO0.hashCode())) * 1000003;
        Integer num = this.logSource;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.logSourceName;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<C4082OooOooO> list = this.logEvents;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier2 = this.qosTier;
        if (qosTier2 != null) {
            i2 = qosTier2.hashCode();
        }
        return hashCode4 ^ i2;
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.requestTimeMs + ", requestUptimeMs=" + this.requestUptimeMs + ", clientInfo=" + this.clientInfo + ", logSource=" + this.logSource + ", logSourceName=" + this.logSourceName + ", logEvents=" + this.logEvents + ", qosTier=" + this.qosTier + "}";
    }
}
