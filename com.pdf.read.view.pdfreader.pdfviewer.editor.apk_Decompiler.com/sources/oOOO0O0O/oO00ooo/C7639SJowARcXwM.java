package oOOO0O0O.oO00ooo;

import io.grpc.okhttp.internal.Platform$TlsExtensionType;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* renamed from: oOOO0O0O.oO00ooo.SJowARcXwM  reason: case insensitive filesystem */
public final class C7639SJowARcXwM extends C7635OooO0OO {
    private final C7638R7N8DF4OVS getAlpnSelectedProtocol;
    private final C7638R7N8DF4OVS setAlpnProtocols;
    private final C7638R7N8DF4OVS setHostname;
    private final C7638R7N8DF4OVS setUseSessionTickets;
    private final Platform$TlsExtensionType tlsExtensionType;
    private final Method trafficStatsTagSocket;
    private final Method trafficStatsUntagSocket;

    public C7639SJowARcXwM(C7638R7N8DF4OVS r7n8df4ovs, C7638R7N8DF4OVS r7n8df4ovs2, Method method, Method method2, C7638R7N8DF4OVS r7n8df4ovs3, C7638R7N8DF4OVS r7n8df4ovs4, Provider provider, Platform$TlsExtensionType platform$TlsExtensionType) {
        super(provider);
        this.setUseSessionTickets = r7n8df4ovs;
        this.setHostname = r7n8df4ovs2;
        this.trafficStatsTagSocket = method;
        this.trafficStatsUntagSocket = method2;
        this.getAlpnSelectedProtocol = r7n8df4ovs3;
        this.setAlpnProtocols = r7n8df4ovs4;
        this.tlsExtensionType = platform$TlsExtensionType;
    }

    public final String R7N8DF4OVS(SSLSocket sSLSocket) {
        byte[] bArr;
        C7638R7N8DF4OVS r7n8df4ovs = this.getAlpnSelectedProtocol;
        r7n8df4ovs.getClass();
        if ((r7n8df4ovs.HISPj7KHQ7(sSLSocket.getClass()) != null) && (bArr = (byte[]) this.getAlpnSelectedProtocol.BsUTWEAMAI(sSLSocket, new Object[0])) != null) {
            return new String(bArr, C7636OooO0Oo.Wja3o2vx62);
        }
        return null;
    }

    public final Platform$TlsExtensionType cWbN6pumKk() {
        return this.tlsExtensionType;
    }

    public final void eyd3OXAZgV(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.setUseSessionTickets.DxDJysLV5r(sSLSocket, Boolean.TRUE);
            this.setHostname.DxDJysLV5r(sSLSocket, str);
        }
        C7638R7N8DF4OVS r7n8df4ovs = this.setAlpnProtocols;
        r7n8df4ovs.getClass();
        if (r7n8df4ovs.HISPj7KHQ7(sSLSocket.getClass()) != null) {
            this.setAlpnProtocols.BsUTWEAMAI(sSLSocket, C7635OooO0OO.Wja3o2vx62(list));
        }
    }
}
