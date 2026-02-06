package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import com.facebook.appevents.integrity.IntegrityManager;
import com.facebook.login.LoginLogger;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RealConnection extends Http2Connection.Listener implements Connection {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final long IDLE_CONNECTION_HEALTHY_NS = 10000000000L;
    private static final int MAX_TUNNEL_ATTEMPTS = 21;
    @NotNull
    private static final String NPE_THROW_WITH_NULL = "throw with null exception";
    private int allocationLimit = 1;
    @NotNull
    private final List<Reference<RealCall>> calls = new ArrayList();
    @NotNull
    private final RealConnectionPool connectionPool;
    /* access modifiers changed from: private */
    @Nullable
    public Handshake handshake;
    @Nullable
    private Http2Connection http2Connection;
    private long idleAtNs = Long.MAX_VALUE;
    private boolean noCoalescedConnections;
    private boolean noNewExchanges;
    @Nullable
    private Protocol protocol;
    @Nullable
    private Socket rawSocket;
    private int refusedStreamCount;
    @NotNull
    private final Route route;
    private int routeFailureCount;
    @Nullable
    private C8769OooO00o sink;
    /* access modifiers changed from: private */
    @Nullable
    public Socket socket;
    @Nullable
    private C8770OooO0O0 source;
    private int successCount;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final RealConnection newTestConnection(@NotNull RealConnectionPool realConnectionPool, @NotNull Route route, @NotNull Socket socket, long j) {
            C8255OooO0o0.OooOOO0(realConnectionPool, "connectionPool");
            C8255OooO0o0.OooOOO0(route, "route");
            C8255OooO0o0.OooOOO0(socket, "socket");
            RealConnection realConnection = new RealConnection(realConnectionPool, route);
            realConnection.socket = socket;
            realConnection.setIdleAtNs$okhttp(j);
            return realConnection;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RealConnection(@NotNull RealConnectionPool realConnectionPool, @NotNull Route route2) {
        C8255OooO0o0.OooOOO0(realConnectionPool, "connectionPool");
        C8255OooO0o0.OooOOO0(route2, "route");
        this.connectionPool = realConnectionPool;
        this.route = route2;
    }

    private final boolean certificateSupportHost(HttpUrl httpUrl, Handshake handshake2) {
        List<Certificate> peerCertificates = handshake2.peerCertificates();
        return (peerCertificates.isEmpty() ^ true) && OkHostnameVerifier.INSTANCE.verify(httpUrl.host(), (X509Certificate) peerCertificates.get(0));
    }

    private final void connectSocket(int i, int i2, Call call, EventListener eventListener) throws IOException {
        Socket socket2;
        Proxy proxy = this.route.proxy();
        Address address = this.route.address();
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            socket2 = address.socketFactory().createSocket();
            C8255OooO0o0.OooOO0(socket2);
        } else {
            socket2 = new Socket(proxy);
        }
        this.rawSocket = socket2;
        eventListener.connectStart(call, this.route.socketAddress(), proxy);
        socket2.setSoTimeout(i2);
        try {
            Platform.Companion.get().connectSocket(socket2, this.route.socketAddress(), i);
            try {
                this.source = SJowARcXwM.OooO0Oo(SJowARcXwM.Oooo000(socket2));
                this.sink = SJowARcXwM.OooO0OO(SJowARcXwM.OooOoo0(socket2));
            } catch (NullPointerException e) {
                if (C8255OooO0o0.OooO0o(e.getMessage(), NPE_THROW_WITH_NULL)) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException(C8255OooO0o0.OoooOoO(this.route.socketAddress(), "Failed to connect to "));
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v2 */
    /* JADX WARNING: type inference failed for: r4v10 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x017f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void connectTls(okhttp3.internal.connection.ConnectionSpecSelector r11) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = "Hostname "
            java.lang.String r1 = "\n              |Hostname "
            okhttp3.Route r2 = r10.route
            okhttp3.Address r2 = r2.address()
            javax.net.ssl.SSLSocketFactory r3 = r2.sslSocketFactory()
            r4 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)     // Catch:{ all -> 0x0167 }
            java.net.Socket r5 = r10.rawSocket     // Catch:{ all -> 0x0167 }
            okhttp3.HttpUrl r6 = r2.url()     // Catch:{ all -> 0x0167 }
            java.lang.String r6 = r6.host()     // Catch:{ all -> 0x0167 }
            okhttp3.HttpUrl r7 = r2.url()     // Catch:{ all -> 0x0167 }
            int r7 = r7.port()     // Catch:{ all -> 0x0167 }
            r8 = 1
            java.net.Socket r3 = r3.createSocket(r5, r6, r7, r8)     // Catch:{ all -> 0x0167 }
            if (r3 == 0) goto L_0x0169
            javax.net.ssl.SSLSocket r3 = (javax.net.ssl.SSLSocket) r3     // Catch:{ all -> 0x0167 }
            okhttp3.ConnectionSpec r11 = r11.configureSecureSocket(r3)     // Catch:{ all -> 0x004d }
            boolean r5 = r11.supportsTlsExtensions()     // Catch:{ all -> 0x004d }
            if (r5 == 0) goto L_0x0051
            okhttp3.internal.platform.Platform$Companion r5 = okhttp3.internal.platform.Platform.Companion     // Catch:{ all -> 0x004d }
            okhttp3.internal.platform.Platform r5 = r5.get()     // Catch:{ all -> 0x004d }
            okhttp3.HttpUrl r6 = r2.url()     // Catch:{ all -> 0x004d }
            java.lang.String r6 = r6.host()     // Catch:{ all -> 0x004d }
            java.util.List r7 = r2.protocols()     // Catch:{ all -> 0x004d }
            r5.configureTlsExtensions(r3, r6, r7)     // Catch:{ all -> 0x004d }
            goto L_0x0051
        L_0x004d:
            r11 = move-exception
            r4 = r3
            goto L_0x0171
        L_0x0051:
            r3.startHandshake()     // Catch:{ all -> 0x004d }
            javax.net.ssl.SSLSession r5 = r3.getSession()     // Catch:{ all -> 0x004d }
            okhttp3.Handshake$Companion r6 = okhttp3.Handshake.Companion     // Catch:{ all -> 0x004d }
            java.lang.String r7 = "sslSocketSession"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r7)     // Catch:{ all -> 0x004d }
            okhttp3.Handshake r6 = r6.get(r5)     // Catch:{ all -> 0x004d }
            javax.net.ssl.HostnameVerifier r7 = r2.hostnameVerifier()     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ all -> 0x004d }
            okhttp3.HttpUrl r9 = r2.url()     // Catch:{ all -> 0x004d }
            java.lang.String r9 = r9.host()     // Catch:{ all -> 0x004d }
            boolean r5 = r7.verify(r9, r5)     // Catch:{ all -> 0x004d }
            if (r5 != 0) goto L_0x00fb
            java.util.List r11 = r6.peerCertificates()     // Catch:{ all -> 0x004d }
            r4 = r11
            java.util.Collection r4 = (java.util.Collection) r4     // Catch:{ all -> 0x004d }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x004d }
            r4 = r4 ^ r8
            if (r4 == 0) goto L_0x00dc
            r0 = 0
            java.lang.Object r11 = r11.get(r0)     // Catch:{ all -> 0x004d }
            java.security.cert.X509Certificate r11 = (java.security.cert.X509Certificate) r11     // Catch:{ all -> 0x004d }
            javax.net.ssl.SSLPeerUnverifiedException r0 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ all -> 0x004d }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x004d }
            r4.<init>(r1)     // Catch:{ all -> 0x004d }
            okhttp3.HttpUrl r1 = r2.url()     // Catch:{ all -> 0x004d }
            java.lang.String r1 = r1.host()     // Catch:{ all -> 0x004d }
            r4.append(r1)     // Catch:{ all -> 0x004d }
            java.lang.String r1 = " not verified:\n              |    certificate: "
            r4.append(r1)     // Catch:{ all -> 0x004d }
            okhttp3.CertificatePinner$Companion r1 = okhttp3.CertificatePinner.Companion     // Catch:{ all -> 0x004d }
            java.lang.String r1 = r1.pin(r11)     // Catch:{ all -> 0x004d }
            r4.append(r1)     // Catch:{ all -> 0x004d }
            java.lang.String r1 = "\n              |    DN: "
            r4.append(r1)     // Catch:{ all -> 0x004d }
            java.security.Principal r1 = r11.getSubjectDN()     // Catch:{ all -> 0x004d }
            java.lang.String r1 = r1.getName()     // Catch:{ all -> 0x004d }
            r4.append(r1)     // Catch:{ all -> 0x004d }
            java.lang.String r1 = "\n              |    subjectAltNames: "
            r4.append(r1)     // Catch:{ all -> 0x004d }
            okhttp3.internal.tls.OkHostnameVerifier r1 = okhttp3.internal.tls.OkHostnameVerifier.INSTANCE     // Catch:{ all -> 0x004d }
            java.util.List r11 = r1.allSubjectAltNames(r11)     // Catch:{ all -> 0x004d }
            r4.append(r11)     // Catch:{ all -> 0x004d }
            java.lang.String r11 = "\n              "
            r4.append(r11)     // Catch:{ all -> 0x004d }
            java.lang.String r11 = r4.toString()     // Catch:{ all -> 0x004d }
            java.lang.String r11 = oOOO0O0O.oO0oOo00.OooOO0O.Oooooo(r11)     // Catch:{ all -> 0x004d }
            r0.<init>(r11)     // Catch:{ all -> 0x004d }
            throw r0     // Catch:{ all -> 0x004d }
        L_0x00dc:
            javax.net.ssl.SSLPeerUnverifiedException r11 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ all -> 0x004d }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x004d }
            r1.<init>(r0)     // Catch:{ all -> 0x004d }
            okhttp3.HttpUrl r0 = r2.url()     // Catch:{ all -> 0x004d }
            java.lang.String r0 = r0.host()     // Catch:{ all -> 0x004d }
            r1.append(r0)     // Catch:{ all -> 0x004d }
            java.lang.String r0 = " not verified (no certificates)"
            r1.append(r0)     // Catch:{ all -> 0x004d }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x004d }
            r11.<init>(r0)     // Catch:{ all -> 0x004d }
            throw r11     // Catch:{ all -> 0x004d }
        L_0x00fb:
            okhttp3.CertificatePinner r0 = r2.certificatePinner()     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x004d }
            okhttp3.Handshake r1 = new okhttp3.Handshake     // Catch:{ all -> 0x004d }
            okhttp3.TlsVersion r5 = r6.tlsVersion()     // Catch:{ all -> 0x004d }
            okhttp3.CipherSuite r7 = r6.cipherSuite()     // Catch:{ all -> 0x004d }
            java.util.List r8 = r6.localCertificates()     // Catch:{ all -> 0x004d }
            okhttp3.internal.connection.RealConnection$connectTls$1 r9 = new okhttp3.internal.connection.RealConnection$connectTls$1     // Catch:{ all -> 0x004d }
            r9.<init>(r0, r6, r2)     // Catch:{ all -> 0x004d }
            r1.<init>(r5, r7, r8, r9)     // Catch:{ all -> 0x004d }
            r10.handshake = r1     // Catch:{ all -> 0x004d }
            okhttp3.HttpUrl r1 = r2.url()     // Catch:{ all -> 0x004d }
            java.lang.String r1 = r1.host()     // Catch:{ all -> 0x004d }
            okhttp3.internal.connection.RealConnection$connectTls$2 r2 = new okhttp3.internal.connection.RealConnection$connectTls$2     // Catch:{ all -> 0x004d }
            r2.<init>(r10)     // Catch:{ all -> 0x004d }
            r0.check$okhttp(r1, r2)     // Catch:{ all -> 0x004d }
            boolean r11 = r11.supportsTlsExtensions()     // Catch:{ all -> 0x004d }
            if (r11 == 0) goto L_0x013a
            okhttp3.internal.platform.Platform$Companion r11 = okhttp3.internal.platform.Platform.Companion     // Catch:{ all -> 0x004d }
            okhttp3.internal.platform.Platform r11 = r11.get()     // Catch:{ all -> 0x004d }
            java.lang.String r4 = r11.getSelectedProtocol(r3)     // Catch:{ all -> 0x004d }
        L_0x013a:
            r10.socket = r3     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0oooOO.Oooo000 r11 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo000(r3)     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0oooOO.OooOoOO r11 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r11)     // Catch:{ all -> 0x004d }
            r10.source = r11     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0oooOO.OooOooO r11 = oOOO0O0O.o00O0O.SJowARcXwM.OooOoo0(r3)     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0oooOO.OooOoO r11 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(r11)     // Catch:{ all -> 0x004d }
            r10.sink = r11     // Catch:{ all -> 0x004d }
            if (r4 == 0) goto L_0x0159
            okhttp3.Protocol$Companion r11 = okhttp3.Protocol.Companion     // Catch:{ all -> 0x004d }
            okhttp3.Protocol r11 = r11.get(r4)     // Catch:{ all -> 0x004d }
            goto L_0x015b
        L_0x0159:
            okhttp3.Protocol r11 = okhttp3.Protocol.HTTP_1_1     // Catch:{ all -> 0x004d }
        L_0x015b:
            r10.protocol = r11     // Catch:{ all -> 0x004d }
            okhttp3.internal.platform.Platform$Companion r11 = okhttp3.internal.platform.Platform.Companion
            okhttp3.internal.platform.Platform r11 = r11.get()
            r11.afterHandshake(r3)
            return
        L_0x0167:
            r11 = move-exception
            goto L_0x0171
        L_0x0169:
            java.lang.NullPointerException r11 = new java.lang.NullPointerException     // Catch:{ all -> 0x0167 }
            java.lang.String r0 = "null cannot be cast to non-null type javax.net.ssl.SSLSocket"
            r11.<init>(r0)     // Catch:{ all -> 0x0167 }
            throw r11     // Catch:{ all -> 0x0167 }
        L_0x0171:
            if (r4 == 0) goto L_0x017c
            okhttp3.internal.platform.Platform$Companion r0 = okhttp3.internal.platform.Platform.Companion
            okhttp3.internal.platform.Platform r0 = r0.get()
            r0.afterHandshake(r4)
        L_0x017c:
            if (r4 != 0) goto L_0x017f
            goto L_0x0182
        L_0x017f:
            okhttp3.internal.Util.closeQuietly((java.net.Socket) r4)
        L_0x0182:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.connectTls(okhttp3.internal.connection.ConnectionSpecSelector):void");
    }

    private final void connectTunnel(int i, int i2, int i3, Call call, EventListener eventListener) throws IOException {
        Request createTunnelRequest = createTunnelRequest();
        HttpUrl url = createTunnelRequest.url();
        int i4 = 0;
        while (i4 < 21) {
            i4++;
            connectSocket(i, i2, call, eventListener);
            createTunnelRequest = createTunnel(i2, i3, createTunnelRequest, url);
            if (createTunnelRequest != null) {
                Socket socket2 = this.rawSocket;
                if (socket2 != null) {
                    Util.closeQuietly(socket2);
                }
                this.rawSocket = null;
                this.sink = null;
                this.source = null;
                eventListener.connectEnd(call, this.route.socketAddress(), this.route.proxy(), (Protocol) null);
            } else {
                return;
            }
        }
    }

    private final Request createTunnel(int i, int i2, Request request, HttpUrl httpUrl) throws IOException {
        String str = "CONNECT " + Util.toHostHeader(httpUrl, true) + " HTTP/1.1";
        while (true) {
            C8770OooO0O0 oooO0O0 = this.source;
            C8255OooO0o0.OooOO0(oooO0O0);
            C8769OooO00o oooO00o = this.sink;
            C8255OooO0o0.OooOO0(oooO00o);
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec((OkHttpClient) null, this, oooO0O0, oooO00o);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            oooO0O0.timeout().timeout((long) i, timeUnit);
            oooO00o.timeout().timeout((long) i2, timeUnit);
            http1ExchangeCodec.writeRequest(request.headers(), str);
            http1ExchangeCodec.finishRequest();
            Response.Builder readResponseHeaders = http1ExchangeCodec.readResponseHeaders(false);
            C8255OooO0o0.OooOO0(readResponseHeaders);
            Response build = readResponseHeaders.request(request).build();
            http1ExchangeCodec.skipConnectBody(build);
            int code = build.code();
            if (code != 200) {
                if (code == 407) {
                    Request authenticate = this.route.address().proxyAuthenticator().authenticate(this.route, build);
                    if (authenticate == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if ("close".equalsIgnoreCase(Response.header$default(build, "Connection", (String) null, 2, (Object) null))) {
                        return authenticate;
                    } else {
                        request = authenticate;
                    }
                } else {
                    throw new IOException(C8255OooO0o0.OoooOoO(Integer.valueOf(build.code()), "Unexpected response code for CONNECT: "));
                }
            } else if (oooO0O0.HISPj7KHQ7().Oooooo0() && oooO00o.HISPj7KHQ7().Oooooo0()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    private final Request createTunnelRequest() throws IOException {
        Request build = new Request.Builder().url(this.route.address().url()).method("CONNECT", (RequestBody) null).header("Host", Util.toHostHeader(this.route.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header(Command.HTTP_HEADER_USER_AGENT, Util.userAgent).build();
        Request authenticate = this.route.address().proxyAuthenticator().authenticate(this.route, new Response.Builder().request(build).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1).receivedResponseAtMillis(-1).header("Proxy-Authenticate", "OkHttp-Preemptive").build());
        return authenticate == null ? build : authenticate;
    }

    private final void establishProtocol(ConnectionSpecSelector connectionSpecSelector, int i, Call call, EventListener eventListener) throws IOException {
        if (this.route.address().sslSocketFactory() == null) {
            List<Protocol> protocols = this.route.address().protocols();
            Protocol protocol2 = Protocol.H2_PRIOR_KNOWLEDGE;
            if (protocols.contains(protocol2)) {
                this.socket = this.rawSocket;
                this.protocol = protocol2;
                startHttp2(i);
                return;
            }
            this.socket = this.rawSocket;
            this.protocol = Protocol.HTTP_1_1;
            return;
        }
        eventListener.secureConnectStart(call);
        connectTls(connectionSpecSelector);
        eventListener.secureConnectEnd(call, this.handshake);
        if (this.protocol == Protocol.HTTP_2) {
            startHttp2(i);
        }
    }

    private final boolean routeMatchesAny(List<Route> list) {
        Iterable<Route> iterable = list;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        for (Route route2 : iterable) {
            Proxy.Type type = route2.proxy().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.route.proxy().type() == type2 && C8255OooO0o0.OooO0o(this.route.socketAddress(), route2.socketAddress())) {
                return true;
            }
        }
        return false;
    }

    private final void startHttp2(int i) throws IOException {
        Socket socket2 = this.socket;
        C8255OooO0o0.OooOO0(socket2);
        C8770OooO0O0 oooO0O0 = this.source;
        C8255OooO0o0.OooOO0(oooO0O0);
        C8769OooO00o oooO00o = this.sink;
        C8255OooO0o0.OooOO0(oooO00o);
        socket2.setSoTimeout(0);
        Http2Connection build = new Http2Connection.Builder(true, TaskRunner.INSTANCE).socket(socket2, this.route.address().url().host(), oooO0O0, oooO00o).listener(this).pingIntervalMillis(i).build();
        this.http2Connection = build;
        this.allocationLimit = Http2Connection.Companion.getDEFAULT_SETTINGS().getMaxConcurrentStreams();
        Http2Connection.start$default(build, false, (TaskRunner) null, 3, (Object) null);
    }

    private final boolean supportsUrl(HttpUrl httpUrl) {
        Handshake handshake2;
        if (!Util.assertionsEnabled || Thread.holdsLock(this)) {
            HttpUrl url = this.route.address().url();
            if (httpUrl.port() != url.port()) {
                return false;
            }
            if (C8255OooO0o0.OooO0o(httpUrl.host(), url.host())) {
                return true;
            }
            if (this.noCoalescedConnections || (handshake2 = this.handshake) == null) {
                return false;
            }
            C8255OooO0o0.OooOO0(handshake2);
            return certificateSupportHost(httpUrl, handshake2);
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    public final void cancel() {
        Socket socket2 = this.rawSocket;
        if (socket2 != null) {
            Util.closeQuietly(socket2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x008e A[Catch:{ IOException -> 0x00a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00e7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void connect(int r17, int r18, int r19, int r20, boolean r21, @org.jetbrains.annotations.NotNull okhttp3.Call r22, @org.jetbrains.annotations.NotNull okhttp3.EventListener r23) {
        /*
            r16 = this;
            r7 = r16
            r8 = r22
            r9 = r23
            java.lang.String r0 = "call"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = "eventListener"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            okhttp3.Protocol r0 = r7.protocol
            if (r0 != 0) goto L_0x014b
            okhttp3.Route r0 = r7.route
            okhttp3.Address r0 = r0.address()
            java.util.List r0 = r0.connectionSpecs()
            okhttp3.internal.connection.ConnectionSpecSelector r10 = new okhttp3.internal.connection.ConnectionSpecSelector
            r10.<init>(r0)
            okhttp3.Route r1 = r7.route
            okhttp3.Address r1 = r1.address()
            javax.net.ssl.SSLSocketFactory r1 = r1.sslSocketFactory()
            if (r1 != 0) goto L_0x0072
            okhttp3.ConnectionSpec r1 = okhttp3.ConnectionSpec.CLEARTEXT
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x0065
            okhttp3.Route r0 = r7.route
            okhttp3.Address r0 = r0.address()
            okhttp3.HttpUrl r0 = r0.url()
            java.lang.String r0 = r0.host()
            okhttp3.internal.platform.Platform$Companion r1 = okhttp3.internal.platform.Platform.Companion
            okhttp3.internal.platform.Platform r1 = r1.get()
            boolean r1 = r1.isCleartextTrafficPermitted(r0)
            if (r1 == 0) goto L_0x0052
            goto L_0x0084
        L_0x0052:
            okhttp3.internal.connection.RouteException r1 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r2 = new java.net.UnknownServiceException
            java.lang.String r3 = "CLEARTEXT communication to "
            java.lang.String r4 = " not permitted by network security policy"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r3, r0, r4)
            r2.<init>(r0)
            r1.<init>(r2)
            throw r1
        L_0x0065:
            okhttp3.internal.connection.RouteException r0 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r1 = new java.net.UnknownServiceException
            java.lang.String r2 = "CLEARTEXT communication not enabled for client"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L_0x0072:
            okhttp3.Route r0 = r7.route
            okhttp3.Address r0 = r0.address()
            java.util.List r0 = r0.protocols()
            okhttp3.Protocol r1 = okhttp3.Protocol.H2_PRIOR_KNOWLEDGE
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L_0x013e
        L_0x0084:
            r11 = 0
            r12 = r11
        L_0x0086:
            okhttp3.Route r0 = r7.route     // Catch:{ IOException -> 0x00a9 }
            boolean r0 = r0.requiresTunnel()     // Catch:{ IOException -> 0x00a9 }
            if (r0 == 0) goto L_0x00b1
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r22
            r6 = r23
            r1.connectTunnel(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x00a9 }
            java.net.Socket r0 = r7.rawSocket     // Catch:{ IOException -> 0x00a9 }
            if (r0 != 0) goto L_0x00a2
            goto L_0x00cd
        L_0x00a2:
            r13 = r17
            r14 = r18
        L_0x00a6:
            r15 = r20
            goto L_0x00b9
        L_0x00a9:
            r0 = move-exception
            r13 = r17
            r14 = r18
        L_0x00ae:
            r15 = r20
            goto L_0x00f2
        L_0x00b1:
            r13 = r17
            r14 = r18
            r7.connectSocket(r13, r14, r8, r9)     // Catch:{ IOException -> 0x00f0 }
            goto L_0x00a6
        L_0x00b9:
            r7.establishProtocol(r10, r15, r8, r9)     // Catch:{ IOException -> 0x00ee }
            okhttp3.Route r0 = r7.route     // Catch:{ IOException -> 0x00ee }
            java.net.InetSocketAddress r0 = r0.socketAddress()     // Catch:{ IOException -> 0x00ee }
            okhttp3.Route r1 = r7.route     // Catch:{ IOException -> 0x00ee }
            java.net.Proxy r1 = r1.proxy()     // Catch:{ IOException -> 0x00ee }
            okhttp3.Protocol r2 = r7.protocol     // Catch:{ IOException -> 0x00ee }
            r9.connectEnd(r8, r0, r1, r2)     // Catch:{ IOException -> 0x00ee }
        L_0x00cd:
            okhttp3.Route r0 = r7.route
            boolean r0 = r0.requiresTunnel()
            if (r0 == 0) goto L_0x00e7
            java.net.Socket r0 = r7.rawSocket
            if (r0 == 0) goto L_0x00da
            goto L_0x00e7
        L_0x00da:
            okhttp3.internal.connection.RouteException r0 = new okhttp3.internal.connection.RouteException
            java.net.ProtocolException r1 = new java.net.ProtocolException
            java.lang.String r2 = "Too many tunnel connections attempted: 21"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L_0x00e7:
            long r0 = java.lang.System.nanoTime()
            r7.idleAtNs = r0
            return
        L_0x00ee:
            r0 = move-exception
            goto L_0x00f2
        L_0x00f0:
            r0 = move-exception
            goto L_0x00ae
        L_0x00f2:
            java.net.Socket r1 = r7.socket
            if (r1 != 0) goto L_0x00f7
            goto L_0x00fa
        L_0x00f7:
            okhttp3.internal.Util.closeQuietly((java.net.Socket) r1)
        L_0x00fa:
            java.net.Socket r1 = r7.rawSocket
            if (r1 != 0) goto L_0x00ff
            goto L_0x0102
        L_0x00ff:
            okhttp3.internal.Util.closeQuietly((java.net.Socket) r1)
        L_0x0102:
            r7.socket = r11
            r7.rawSocket = r11
            r7.source = r11
            r7.sink = r11
            r7.handshake = r11
            r7.protocol = r11
            r7.http2Connection = r11
            r1 = 1
            r7.allocationLimit = r1
            okhttp3.Route r1 = r7.route
            java.net.InetSocketAddress r3 = r1.socketAddress()
            okhttp3.Route r1 = r7.route
            java.net.Proxy r4 = r1.proxy()
            r5 = 0
            r1 = r23
            r2 = r22
            r6 = r0
            r1.connectFailed(r2, r3, r4, r5, r6)
            if (r12 != 0) goto L_0x0130
            okhttp3.internal.connection.RouteException r12 = new okhttp3.internal.connection.RouteException
            r12.<init>(r0)
            goto L_0x0133
        L_0x0130:
            r12.addConnectException(r0)
        L_0x0133:
            if (r21 == 0) goto L_0x013d
            boolean r0 = r10.connectionFailed(r0)
            if (r0 == 0) goto L_0x013d
            goto L_0x0086
        L_0x013d:
            throw r12
        L_0x013e:
            okhttp3.internal.connection.RouteException r0 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r1 = new java.net.UnknownServiceException
            java.lang.String r2 = "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L_0x014b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "already connected"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.connect(int, int, int, int, boolean, okhttp3.Call, okhttp3.EventListener):void");
    }

    public final void connectFailed$okhttp(@NotNull OkHttpClient okHttpClient, @NotNull Route route2, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(okHttpClient, "client");
        C8255OooO0o0.OooOOO0(route2, "failedRoute");
        C8255OooO0o0.OooOOO0(iOException, LoginLogger.EVENT_EXTRAS_FAILURE);
        if (route2.proxy().type() != Proxy.Type.DIRECT) {
            Address address = route2.address();
            address.proxySelector().connectFailed(address.url().uri(), route2.proxy().address(), iOException);
        }
        okHttpClient.getRouteDatabase().failed(route2);
    }

    @NotNull
    public final List<Reference<RealCall>> getCalls() {
        return this.calls;
    }

    @NotNull
    public final RealConnectionPool getConnectionPool() {
        return this.connectionPool;
    }

    public final long getIdleAtNs$okhttp() {
        return this.idleAtNs;
    }

    public final boolean getNoNewExchanges() {
        return this.noNewExchanges;
    }

    public final int getRouteFailureCount$okhttp() {
        return this.routeFailureCount;
    }

    @Nullable
    public Handshake handshake() {
        return this.handshake;
    }

    public final synchronized void incrementSuccessCount$okhttp() {
        this.successCount++;
    }

    public final boolean isEligible$okhttp(@NotNull Address address, @Nullable List<Route> list) {
        C8255OooO0o0.OooOOO0(address, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        } else if (this.calls.size() >= this.allocationLimit || this.noNewExchanges || !this.route.address().equalsNonHost$okhttp(address)) {
            return false;
        } else {
            if (C8255OooO0o0.OooO0o(address.url().host(), route().address().url().host())) {
                return true;
            }
            if (this.http2Connection == null || list == null || !routeMatchesAny(list) || address.hostnameVerifier() != OkHostnameVerifier.INSTANCE || !supportsUrl(address.url())) {
                return false;
            }
            try {
                CertificatePinner certificatePinner = address.certificatePinner();
                C8255OooO0o0.OooOO0(certificatePinner);
                String host = address.url().host();
                Handshake handshake2 = handshake();
                C8255OooO0o0.OooOO0(handshake2);
                certificatePinner.check(host, (List<? extends Certificate>) handshake2.peerCertificates());
                return true;
            } catch (SSLPeerUnverifiedException unused) {
                return false;
            }
        }
    }

    public final boolean isHealthy(boolean z) {
        long idleAtNs$okhttp;
        if (!Util.assertionsEnabled || !Thread.holdsLock(this)) {
            long nanoTime = System.nanoTime();
            Socket socket2 = this.rawSocket;
            C8255OooO0o0.OooOO0(socket2);
            Socket socket3 = this.socket;
            C8255OooO0o0.OooOO0(socket3);
            C8770OooO0O0 oooO0O0 = this.source;
            C8255OooO0o0.OooOO0(oooO0O0);
            if (socket2.isClosed() || socket3.isClosed() || socket3.isInputShutdown() || socket3.isOutputShutdown()) {
                return false;
            }
            Http2Connection http2Connection2 = this.http2Connection;
            if (http2Connection2 != null) {
                return http2Connection2.isHealthy(nanoTime);
            }
            synchronized (this) {
                idleAtNs$okhttp = nanoTime - getIdleAtNs$okhttp();
            }
            if (idleAtNs$okhttp < IDLE_CONNECTION_HEALTHY_NS || !z) {
                return true;
            }
            return Util.isHealthy(socket3, oooO0O0);
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final boolean isMultiplexed$okhttp() {
        return this.http2Connection != null;
    }

    @NotNull
    public final ExchangeCodec newCodec$okhttp(@NotNull OkHttpClient okHttpClient, @NotNull RealInterceptorChain realInterceptorChain) throws SocketException {
        C8255OooO0o0.OooOOO0(okHttpClient, "client");
        C8255OooO0o0.OooOOO0(realInterceptorChain, "chain");
        Socket socket2 = this.socket;
        C8255OooO0o0.OooOO0(socket2);
        C8770OooO0O0 oooO0O0 = this.source;
        C8255OooO0o0.OooOO0(oooO0O0);
        C8769OooO00o oooO00o = this.sink;
        C8255OooO0o0.OooOO0(oooO00o);
        Http2Connection http2Connection2 = this.http2Connection;
        if (http2Connection2 != null) {
            return new Http2ExchangeCodec(okHttpClient, this, realInterceptorChain, http2Connection2);
        }
        socket2.setSoTimeout(realInterceptorChain.readTimeoutMillis());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        oooO0O0.timeout().timeout((long) realInterceptorChain.getReadTimeoutMillis$okhttp(), timeUnit);
        oooO00o.timeout().timeout((long) realInterceptorChain.getWriteTimeoutMillis$okhttp(), timeUnit);
        return new Http1ExchangeCodec(okHttpClient, this, oooO0O0, oooO00o);
    }

    @NotNull
    public final RealWebSocket.Streams newWebSocketStreams$okhttp(@NotNull Exchange exchange) throws SocketException {
        C8255OooO0o0.OooOOO0(exchange, "exchange");
        Socket socket2 = this.socket;
        C8255OooO0o0.OooOO0(socket2);
        C8770OooO0O0 oooO0O0 = this.source;
        C8255OooO0o0.OooOO0(oooO0O0);
        C8769OooO00o oooO00o = this.sink;
        C8255OooO0o0.OooOO0(oooO00o);
        socket2.setSoTimeout(0);
        noNewExchanges$okhttp();
        return new RealConnection$newWebSocketStreams$1(oooO0O0, oooO00o, exchange);
    }

    public final synchronized void noCoalescedConnections$okhttp() {
        this.noCoalescedConnections = true;
    }

    public final synchronized void noNewExchanges$okhttp() {
        this.noNewExchanges = true;
    }

    public synchronized void onSettings(@NotNull Http2Connection http2Connection2, @NotNull Settings settings) {
        C8255OooO0o0.OooOOO0(http2Connection2, "connection");
        C8255OooO0o0.OooOOO0(settings, "settings");
        this.allocationLimit = settings.getMaxConcurrentStreams();
    }

    public void onStream(@NotNull Http2Stream http2Stream) throws IOException {
        C8255OooO0o0.OooOOO0(http2Stream, "stream");
        http2Stream.close(ErrorCode.REFUSED_STREAM, (IOException) null);
    }

    @NotNull
    public Protocol protocol() {
        Protocol protocol2 = this.protocol;
        C8255OooO0o0.OooOO0(protocol2);
        return protocol2;
    }

    @NotNull
    public Route route() {
        return this.route;
    }

    public final void setIdleAtNs$okhttp(long j) {
        this.idleAtNs = j;
    }

    public final void setNoNewExchanges(boolean z) {
        this.noNewExchanges = z;
    }

    public final void setRouteFailureCount$okhttp(int i) {
        this.routeFailureCount = i;
    }

    @NotNull
    public Socket socket() {
        Socket socket2 = this.socket;
        C8255OooO0o0.OooOO0(socket2);
        return socket2;
    }

    @NotNull
    public String toString() {
        Object cipherSuite;
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.route.address().url().host());
        sb.append(':');
        sb.append(this.route.address().url().port());
        sb.append(", proxy=");
        sb.append(this.route.proxy());
        sb.append(" hostAddress=");
        sb.append(this.route.socketAddress());
        sb.append(" cipherSuite=");
        Handshake handshake2 = this.handshake;
        Object obj = "none";
        if (!(handshake2 == null || (cipherSuite = handshake2.cipherSuite()) == null)) {
            obj = cipherSuite;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.protocol);
        sb.append('}');
        return sb.toString();
    }

    public final synchronized void trackFailure$okhttp(@NotNull RealCall realCall, @Nullable IOException iOException) {
        try {
            C8255OooO0o0.OooOOO0(realCall, NotificationCompat.CATEGORY_CALL);
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i = this.refusedStreamCount + 1;
                    this.refusedStreamCount = i;
                    if (i > 1) {
                        this.noNewExchanges = true;
                        this.routeFailureCount++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !realCall.isCanceled()) {
                    this.noNewExchanges = true;
                    this.routeFailureCount++;
                }
            } else if (!isMultiplexed$okhttp() || (iOException instanceof ConnectionShutdownException)) {
                this.noNewExchanges = true;
                if (this.successCount == 0) {
                    if (iOException != null) {
                        connectFailed$okhttp(realCall.getClient(), this.route, iOException);
                    }
                    this.routeFailureCount++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
