package io.grpc;

import com.applovin.sdk.AppLovinEventParameters;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7585Oooo00o;

public final class HttpConnectProxiedSocketAddress extends ProxiedSocketAddress {
    private static final long serialVersionUID = 0;
    private final String password;
    private final SocketAddress proxyAddress;
    private final InetSocketAddress targetAddress;
    private final String username;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00ooOo.Oooo00o, java.lang.Object] */
    public static C7585Oooo00o newBuilder() {
        return new Object();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpConnectProxiedSocketAddress)) {
            return false;
        }
        HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress = (HttpConnectProxiedSocketAddress) obj;
        return C4651Wja3o2vx62.OooOo00(this.proxyAddress, httpConnectProxiedSocketAddress.proxyAddress) && C4651Wja3o2vx62.OooOo00(this.targetAddress, httpConnectProxiedSocketAddress.targetAddress) && C4651Wja3o2vx62.OooOo00(this.username, httpConnectProxiedSocketAddress.username) && C4651Wja3o2vx62.OooOo00(this.password, httpConnectProxiedSocketAddress.password);
    }

    public String getPassword() {
        return this.password;
    }

    public SocketAddress getProxyAddress() {
        return this.proxyAddress;
    }

    public InetSocketAddress getTargetAddress() {
        return this.targetAddress;
    }

    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.proxyAddress, this.targetAddress, this.username, this.password});
    }

    public String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.proxyAddress, "proxyAddr");
        o000oOoO.eyd3OXAZgV(this.targetAddress, "targetAddr");
        o000oOoO.eyd3OXAZgV(this.username, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        o000oOoO.BsUTWEAMAI("hasPassword", this.password != null);
        return o000oOoO.toString();
    }

    private HttpConnectProxiedSocketAddress(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        C5505OooOOO0.OoooO0O(socketAddress, "proxyAddress");
        C5505OooOOO0.OoooO0O(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            C5505OooOOO0.OoooOOo(socketAddress, "The proxy address %s is not resolved", !((InetSocketAddress) socketAddress).isUnresolved());
        }
        this.proxyAddress = socketAddress;
        this.targetAddress = inetSocketAddress;
        this.username = str;
        this.password = str2;
    }
}
