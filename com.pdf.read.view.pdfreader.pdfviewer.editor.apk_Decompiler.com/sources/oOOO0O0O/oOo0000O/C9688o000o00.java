package oOOO0O0O.oOo0000O;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.ProxiedSocketAddress;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.oO00ooOo.C7585Oooo00o;
import oOOO0O0O.oO00ooOo.o0000;

/* renamed from: oOOO0O0O.oOo0000O.o000o00  reason: case insensitive filesystem */
public final class C9688o000o00 implements o0000 {
    private static final C9689o000o000 DEFAULT_AUTHENTICATOR = new C9674o000O0oo(11);
    private static final C5382OooOo DEFAULT_PROXY_SELECTOR = new C9725o00o0O(1);
    @Deprecated
    private static final String GRPC_PROXY_ENV_VAR = "GRPC_PROXY_EXP";
    private static final Logger log = Logger.getLogger(C9688o000o00.class.getName());
    private final C9689o000o000 authenticationProvider;
    private final InetSocketAddress overrideProxyAddress;
    private final C5382OooOo proxySelector;

    public C9688o000o00() {
        C5382OooOo oooOo = DEFAULT_PROXY_SELECTOR;
        C9689o000o000 o000o000 = DEFAULT_AUTHENTICATOR;
        String str = System.getenv(GRPC_PROXY_ENV_VAR);
        oooOo.getClass();
        this.proxySelector = oooOo;
        o000o000.getClass();
        this.authenticationProvider = o000o000;
        if (str != null) {
            String[] split = str.split(":", 2);
            int parseInt = split.length > 1 ? Integer.parseInt(split[1]) : 80;
            log.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
            this.overrideProxyAddress = new InetSocketAddress(split[0], parseInt);
            return;
        }
        this.overrideProxyAddress = null;
    }

    public final ProxiedSocketAddress HISPj7KHQ7(InetSocketAddress inetSocketAddress) {
        URL url;
        String str = null;
        if (!(inetSocketAddress instanceof InetSocketAddress)) {
            return null;
        }
        if (this.overrideProxyAddress != null) {
            C7585Oooo00o newBuilder = HttpConnectProxiedSocketAddress.newBuilder();
            newBuilder.eyd3OXAZgV(this.overrideProxyAddress);
            newBuilder.DxDJysLV5r(inetSocketAddress);
            return newBuilder.HISPj7KHQ7();
        }
        try {
            try {
                URI uri = new URI(TournamentShareDialogURIBuilder.scheme, (String) null, oo000o.BsUTWEAMAI(inetSocketAddress), inetSocketAddress.getPort(), (String) null, (String) null, (String) null);
                ProxySelector proxySelector2 = (ProxySelector) this.proxySelector.get();
                if (proxySelector2 == null) {
                    log.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                    return null;
                }
                List<Proxy> select = proxySelector2.select(uri);
                if (select.size() > 1) {
                    log.warning("More than 1 proxy detected, gRPC will select the first one");
                }
                Proxy proxy = select.get(0);
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
                C9689o000o000 o000o000 = this.authenticationProvider;
                String BsUTWEAMAI = oo000o.BsUTWEAMAI(inetSocketAddress2);
                InetAddress address = inetSocketAddress2.getAddress();
                int port = inetSocketAddress2.getPort();
                ((C9674o000O0oo) o000o000).getClass();
                try {
                    url = new URL(TournamentShareDialogURIBuilder.scheme, BsUTWEAMAI, port, "");
                } catch (MalformedURLException unused) {
                    log.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{TournamentShareDialogURIBuilder.scheme, BsUTWEAMAI});
                    url = null;
                }
                PasswordAuthentication requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(BsUTWEAMAI, address, port, TournamentShareDialogURIBuilder.scheme, "", (String) null, url, Authenticator.RequestorType.PROXY);
                if (inetSocketAddress2.isUnresolved()) {
                    inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
                }
                C7585Oooo00o newBuilder2 = HttpConnectProxiedSocketAddress.newBuilder();
                newBuilder2.DxDJysLV5r(inetSocketAddress);
                newBuilder2.eyd3OXAZgV(inetSocketAddress2);
                if (requestPasswordAuthentication == null) {
                    return newBuilder2.HISPj7KHQ7();
                }
                newBuilder2.BsUTWEAMAI(requestPasswordAuthentication.getUserName());
                if (requestPasswordAuthentication.getPassword() != null) {
                    str = new String(requestPasswordAuthentication.getPassword());
                }
                newBuilder2.Wja3o2vx62(str);
                return newBuilder2.HISPj7KHQ7();
            } catch (URISyntaxException e) {
                log.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", e);
                return null;
            }
        } catch (Throwable th) {
            log.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th);
            return null;
        }
    }
}
