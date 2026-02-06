package com.moloco.sdk.acm;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o {
    public final Map DxDJysLV5r;
    public final String HISPj7KHQ7;
    public String Wja3o2vx62;
    public long eyd3OXAZgV;

    public OooO00o(String str, String str2, long j, Map map) {
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        C8255OooO0o0.OooOOO0(str2, "postAnalyticsUrl");
        C8255OooO0o0.OooOOO0(map, "clientOptions");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = j;
        this.DxDJysLV5r = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO00o.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooO00o.Wja3o2vx62) && this.eyd3OXAZgV == oooO00o.eyd3OXAZgV && C8255OooO0o0.OooO0o(this.DxDJysLV5r, oooO00o.DxDJysLV5r);
    }

    public final int hashCode() {
        return this.DxDJysLV5r.hashCode() + C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(this.HISPj7KHQ7.hashCode() * 31, 31, this.Wja3o2vx62), 31, this.eyd3OXAZgV);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ACMConfig(appId=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", postAnalyticsUrl=");
        sb.append(this.Wja3o2vx62);
        sb.append(", requestPeriodSeconds=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", clientOptions=");
        return C3038OoooO.OooO0oO(sb, this.DxDJysLV5r, ')');
    }
}
