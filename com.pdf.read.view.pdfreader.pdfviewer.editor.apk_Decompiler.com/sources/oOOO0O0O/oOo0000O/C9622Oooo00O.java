package oOOO0O0O.oOo0000O;

import io.grpc.HttpConnectProxiedSocketAddress;
import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo0000O.Oooo00O  reason: case insensitive filesystem */
public final class C9622Oooo00O {
    private String authority = "unknown-authority";
    private C7555OooO0OO channelLogger;
    private HttpConnectProxiedSocketAddress connectProxiedSocketAddr;
    private C7616eyd3OXAZgV eagAttributes = C7616eyd3OXAZgV.HISPj7KHQ7;
    private String userAgent;

    public final void BsUTWEAMAI(String str) {
        C5505OooOOO0.OoooO0O(str, "authority");
        this.authority = str;
    }

    public final String DxDJysLV5r() {
        return this.userAgent;
    }

    public final String HISPj7KHQ7() {
        return this.authority;
    }

    public final void R7N8DF4OVS(C7616eyd3OXAZgV eyd3oxazgv) {
        this.eagAttributes = eyd3oxazgv;
    }

    public final void SJowARcXwM(String str) {
        this.userAgent = str;
    }

    public final C7616eyd3OXAZgV Wja3o2vx62() {
        return this.eagAttributes;
    }

    public final void cWbN6pumKk(HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress) {
        this.connectProxiedSocketAddr = httpConnectProxiedSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9622Oooo00O)) {
            return false;
        }
        C9622Oooo00O oooo00O = (C9622Oooo00O) obj;
        return this.authority.equals(oooo00O.authority) && this.eagAttributes.equals(oooo00O.eagAttributes) && C4651Wja3o2vx62.OooOo00(this.userAgent, oooo00O.userAgent) && C4651Wja3o2vx62.OooOo00(this.connectProxiedSocketAddr, oooo00O.connectProxiedSocketAddr);
    }

    public final HttpConnectProxiedSocketAddress eyd3OXAZgV() {
        return this.connectProxiedSocketAddr;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.authority, this.eagAttributes, this.userAgent, this.connectProxiedSocketAddr});
    }
}
