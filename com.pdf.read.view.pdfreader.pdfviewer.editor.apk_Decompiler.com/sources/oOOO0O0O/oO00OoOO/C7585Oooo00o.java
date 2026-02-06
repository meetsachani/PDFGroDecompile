package oOOO0O0O.oO00ooOo;

import io.grpc.HttpConnectProxiedSocketAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.Oooo00o  reason: case insensitive filesystem */
public final class C7585Oooo00o {
    private String password;
    private SocketAddress proxyAddress;
    private InetSocketAddress targetAddress;
    private String username;

    public final void BsUTWEAMAI(String str) {
        this.username = str;
    }

    public final void DxDJysLV5r(InetSocketAddress inetSocketAddress) {
        C5505OooOOO0.OoooO0O(inetSocketAddress, "targetAddress");
        this.targetAddress = inetSocketAddress;
    }

    public final HttpConnectProxiedSocketAddress HISPj7KHQ7() {
        return new HttpConnectProxiedSocketAddress(this.proxyAddress, this.targetAddress, this.username, this.password);
    }

    public final void Wja3o2vx62(String str) {
        this.password = str;
    }

    public final void eyd3OXAZgV(SocketAddress socketAddress) {
        C5505OooOOO0.OoooO0O(socketAddress, "proxyAddress");
        this.proxyAddress = socketAddress;
    }
}
