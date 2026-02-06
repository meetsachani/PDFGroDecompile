package okhttp3;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.e4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.net.Proxy;
import java.net.ProxySelector;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.WebSocket;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.WebSocketExtensions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final List<ConnectionSpec> DEFAULT_CONNECTION_SPECS = Util.immutableListOf(ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT);
    /* access modifiers changed from: private */
    @NotNull
    public static final List<Protocol> DEFAULT_PROTOCOLS = Util.immutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1);
    @NotNull
    private final Authenticator authenticator;
    @Nullable
    private final Cache cache;
    private final int callTimeoutMillis;
    @Nullable
    private final CertificateChainCleaner certificateChainCleaner;
    @NotNull
    private final CertificatePinner certificatePinner;
    private final int connectTimeoutMillis;
    @NotNull
    private final ConnectionPool connectionPool;
    @NotNull
    private final List<ConnectionSpec> connectionSpecs;
    @NotNull
    private final CookieJar cookieJar;
    @NotNull
    private final Dispatcher dispatcher;
    @NotNull
    private final Dns dns;
    @NotNull
    private final EventListener.Factory eventListenerFactory;
    private final boolean followRedirects;
    private final boolean followSslRedirects;
    @NotNull
    private final HostnameVerifier hostnameVerifier;
    @NotNull
    private final List<Interceptor> interceptors;
    private final long minWebSocketMessageToCompress;
    @NotNull
    private final List<Interceptor> networkInterceptors;
    private final int pingIntervalMillis;
    @NotNull
    private final List<Protocol> protocols;
    @Nullable
    private final Proxy proxy;
    @NotNull
    private final Authenticator proxyAuthenticator;
    @NotNull
    private final ProxySelector proxySelector;
    private final int readTimeoutMillis;
    private final boolean retryOnConnectionFailure;
    @NotNull
    private final RouteDatabase routeDatabase;
    @NotNull
    private final SocketFactory socketFactory;
    /* access modifiers changed from: private */
    @Nullable
    public final SSLSocketFactory sslSocketFactoryOrNull;
    private final int writeTimeoutMillis;
    @Nullable
    private final X509TrustManager x509TrustManager;

    public static final class Builder {
        @NotNull
        private Authenticator authenticator;
        @Nullable
        private Cache cache;
        private int callTimeout;
        @Nullable
        private CertificateChainCleaner certificateChainCleaner;
        @NotNull
        private CertificatePinner certificatePinner;
        private int connectTimeout;
        @NotNull
        private ConnectionPool connectionPool;
        @NotNull
        private List<ConnectionSpec> connectionSpecs;
        @NotNull
        private CookieJar cookieJar;
        @NotNull
        private Dispatcher dispatcher;
        @NotNull
        private Dns dns;
        @NotNull
        private EventListener.Factory eventListenerFactory;
        private boolean followRedirects;
        private boolean followSslRedirects;
        @NotNull
        private HostnameVerifier hostnameVerifier;
        @NotNull
        private final List<Interceptor> interceptors;
        private long minWebSocketMessageToCompress;
        @NotNull
        private final List<Interceptor> networkInterceptors;
        private int pingInterval;
        @NotNull
        private List<? extends Protocol> protocols;
        @Nullable
        private Proxy proxy;
        @NotNull
        private Authenticator proxyAuthenticator;
        @Nullable
        private ProxySelector proxySelector;
        private int readTimeout;
        private boolean retryOnConnectionFailure;
        @Nullable
        private RouteDatabase routeDatabase;
        @NotNull
        private SocketFactory socketFactory;
        @Nullable
        private SSLSocketFactory sslSocketFactoryOrNull;
        private int writeTimeout;
        @Nullable
        private X509TrustManager x509TrustManagerOrNull;

        public Builder() {
            this.dispatcher = new Dispatcher();
            this.connectionPool = new ConnectionPool();
            this.interceptors = new ArrayList();
            this.networkInterceptors = new ArrayList();
            this.eventListenerFactory = Util.asFactory(EventListener.NONE);
            this.retryOnConnectionFailure = true;
            Authenticator authenticator2 = Authenticator.NONE;
            this.authenticator = authenticator2;
            this.followRedirects = true;
            this.followSslRedirects = true;
            this.cookieJar = CookieJar.NO_COOKIES;
            this.dns = Dns.SYSTEM;
            this.proxyAuthenticator = authenticator2;
            SocketFactory socketFactory2 = SocketFactory.getDefault();
            C8255OooO0o0.OooOO0o(socketFactory2, "getDefault()");
            this.socketFactory = socketFactory2;
            Companion companion = OkHttpClient.Companion;
            this.connectionSpecs = companion.getDEFAULT_CONNECTION_SPECS$okhttp();
            this.protocols = companion.getDEFAULT_PROTOCOLS$okhttp();
            this.hostnameVerifier = OkHostnameVerifier.INSTANCE;
            this.certificatePinner = CertificatePinner.DEFAULT;
            this.connectTimeout = 10000;
            this.readTimeout = 10000;
            this.writeTimeout = 10000;
            this.minWebSocketMessageToCompress = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        }

        @NotNull
        /* renamed from: -addInterceptor  reason: not valid java name */
        public final Builder m4567addInterceptor(@NotNull Function1<? super Interceptor.Chain, Response> function1) {
            C8255OooO0o0.OooOOO0(function1, "block");
            return addInterceptor(new OkHttpClient$Builder$addInterceptor$2(function1));
        }

        @NotNull
        /* renamed from: -addNetworkInterceptor  reason: not valid java name */
        public final Builder m4568addNetworkInterceptor(@NotNull Function1<? super Interceptor.Chain, Response> function1) {
            C8255OooO0o0.OooOOO0(function1, "block");
            return addNetworkInterceptor(new OkHttpClient$Builder$addNetworkInterceptor$2(function1));
        }

        @NotNull
        public final Builder addInterceptor(@NotNull Interceptor interceptor) {
            C8255OooO0o0.OooOOO0(interceptor, "interceptor");
            getInterceptors$okhttp().add(interceptor);
            return this;
        }

        @NotNull
        public final Builder addNetworkInterceptor(@NotNull Interceptor interceptor) {
            C8255OooO0o0.OooOOO0(interceptor, "interceptor");
            getNetworkInterceptors$okhttp().add(interceptor);
            return this;
        }

        @NotNull
        public final Builder authenticator(@NotNull Authenticator authenticator2) {
            C8255OooO0o0.OooOOO0(authenticator2, "authenticator");
            setAuthenticator$okhttp(authenticator2);
            return this;
        }

        @NotNull
        public final OkHttpClient build() {
            return new OkHttpClient(this);
        }

        @NotNull
        public final Builder cache(@Nullable Cache cache2) {
            setCache$okhttp(cache2);
            return this;
        }

        @NotNull
        public final Builder callTimeout(long j, @NotNull TimeUnit timeUnit) {
            C8255OooO0o0.OooOOO0(timeUnit, "unit");
            setCallTimeout$okhttp(Util.checkDuration(e4.f, j, timeUnit));
            return this;
        }

        @NotNull
        public final Builder certificatePinner(@NotNull CertificatePinner certificatePinner2) {
            C8255OooO0o0.OooOOO0(certificatePinner2, "certificatePinner");
            if (!certificatePinner2.equals(getCertificatePinner$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setCertificatePinner$okhttp(certificatePinner2);
            return this;
        }

        @NotNull
        public final Builder connectTimeout(long j, @NotNull TimeUnit timeUnit) {
            C8255OooO0o0.OooOOO0(timeUnit, "unit");
            setConnectTimeout$okhttp(Util.checkDuration(e4.f, j, timeUnit));
            return this;
        }

        @NotNull
        public final Builder connectionPool(@NotNull ConnectionPool connectionPool2) {
            C8255OooO0o0.OooOOO0(connectionPool2, "connectionPool");
            setConnectionPool$okhttp(connectionPool2);
            return this;
        }

        @NotNull
        public final Builder connectionSpecs(@NotNull List<ConnectionSpec> list) {
            C8255OooO0o0.OooOOO0(list, "connectionSpecs");
            if (!list.equals(getConnectionSpecs$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setConnectionSpecs$okhttp(Util.toImmutableList(list));
            return this;
        }

        @NotNull
        public final Builder cookieJar(@NotNull CookieJar cookieJar2) {
            C8255OooO0o0.OooOOO0(cookieJar2, "cookieJar");
            setCookieJar$okhttp(cookieJar2);
            return this;
        }

        @NotNull
        public final Builder dispatcher(@NotNull Dispatcher dispatcher2) {
            C8255OooO0o0.OooOOO0(dispatcher2, "dispatcher");
            setDispatcher$okhttp(dispatcher2);
            return this;
        }

        @NotNull
        public final Builder dns(@NotNull Dns dns2) {
            C8255OooO0o0.OooOOO0(dns2, "dns");
            if (!dns2.equals(getDns$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setDns$okhttp(dns2);
            return this;
        }

        @NotNull
        public final Builder eventListener(@NotNull EventListener eventListener) {
            C8255OooO0o0.OooOOO0(eventListener, "eventListener");
            setEventListenerFactory$okhttp(Util.asFactory(eventListener));
            return this;
        }

        @NotNull
        public final Builder eventListenerFactory(@NotNull EventListener.Factory factory) {
            C8255OooO0o0.OooOOO0(factory, "eventListenerFactory");
            setEventListenerFactory$okhttp(factory);
            return this;
        }

        @NotNull
        public final Builder followRedirects(boolean z) {
            setFollowRedirects$okhttp(z);
            return this;
        }

        @NotNull
        public final Builder followSslRedirects(boolean z) {
            setFollowSslRedirects$okhttp(z);
            return this;
        }

        @NotNull
        public final Authenticator getAuthenticator$okhttp() {
            return this.authenticator;
        }

        @Nullable
        public final Cache getCache$okhttp() {
            return this.cache;
        }

        public final int getCallTimeout$okhttp() {
            return this.callTimeout;
        }

        @Nullable
        public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
            return this.certificateChainCleaner;
        }

        @NotNull
        public final CertificatePinner getCertificatePinner$okhttp() {
            return this.certificatePinner;
        }

        public final int getConnectTimeout$okhttp() {
            return this.connectTimeout;
        }

        @NotNull
        public final ConnectionPool getConnectionPool$okhttp() {
            return this.connectionPool;
        }

        @NotNull
        public final List<ConnectionSpec> getConnectionSpecs$okhttp() {
            return this.connectionSpecs;
        }

        @NotNull
        public final CookieJar getCookieJar$okhttp() {
            return this.cookieJar;
        }

        @NotNull
        public final Dispatcher getDispatcher$okhttp() {
            return this.dispatcher;
        }

        @NotNull
        public final Dns getDns$okhttp() {
            return this.dns;
        }

        @NotNull
        public final EventListener.Factory getEventListenerFactory$okhttp() {
            return this.eventListenerFactory;
        }

        public final boolean getFollowRedirects$okhttp() {
            return this.followRedirects;
        }

        public final boolean getFollowSslRedirects$okhttp() {
            return this.followSslRedirects;
        }

        @NotNull
        public final HostnameVerifier getHostnameVerifier$okhttp() {
            return this.hostnameVerifier;
        }

        @NotNull
        public final List<Interceptor> getInterceptors$okhttp() {
            return this.interceptors;
        }

        public final long getMinWebSocketMessageToCompress$okhttp() {
            return this.minWebSocketMessageToCompress;
        }

        @NotNull
        public final List<Interceptor> getNetworkInterceptors$okhttp() {
            return this.networkInterceptors;
        }

        public final int getPingInterval$okhttp() {
            return this.pingInterval;
        }

        @NotNull
        public final List<Protocol> getProtocols$okhttp() {
            return this.protocols;
        }

        @Nullable
        public final Proxy getProxy$okhttp() {
            return this.proxy;
        }

        @NotNull
        public final Authenticator getProxyAuthenticator$okhttp() {
            return this.proxyAuthenticator;
        }

        @Nullable
        public final ProxySelector getProxySelector$okhttp() {
            return this.proxySelector;
        }

        public final int getReadTimeout$okhttp() {
            return this.readTimeout;
        }

        public final boolean getRetryOnConnectionFailure$okhttp() {
            return this.retryOnConnectionFailure;
        }

        @Nullable
        public final RouteDatabase getRouteDatabase$okhttp() {
            return this.routeDatabase;
        }

        @NotNull
        public final SocketFactory getSocketFactory$okhttp() {
            return this.socketFactory;
        }

        @Nullable
        public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
            return this.sslSocketFactoryOrNull;
        }

        public final int getWriteTimeout$okhttp() {
            return this.writeTimeout;
        }

        @Nullable
        public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
            return this.x509TrustManagerOrNull;
        }

        @NotNull
        public final Builder hostnameVerifier(@NotNull HostnameVerifier hostnameVerifier2) {
            C8255OooO0o0.OooOOO0(hostnameVerifier2, "hostnameVerifier");
            if (!hostnameVerifier2.equals(getHostnameVerifier$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setHostnameVerifier$okhttp(hostnameVerifier2);
            return this;
        }

        @NotNull
        public final List<Interceptor> interceptors() {
            return this.interceptors;
        }

        @NotNull
        public final Builder minWebSocketMessageToCompress(long j) {
            if (j >= 0) {
                setMinWebSocketMessageToCompress$okhttp(j);
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Long.valueOf(j), "minWebSocketMessageToCompress must be positive: ").toString());
        }

        @NotNull
        public final List<Interceptor> networkInterceptors() {
            return this.networkInterceptors;
        }

        @NotNull
        public final Builder pingInterval(long j, @NotNull TimeUnit timeUnit) {
            C8255OooO0o0.OooOOO0(timeUnit, "unit");
            setPingInterval$okhttp(Util.checkDuration("interval", j, timeUnit));
            return this;
        }

        @NotNull
        public final Builder protocols(@NotNull List<? extends Protocol> list) {
            C8255OooO0o0.OooOOO0(list, "protocols");
            ArrayList o0000ooO = OooOO0.o0000ooO(list);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!o0000ooO.contains(protocol) && !o0000ooO.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(o0000ooO, "protocols must contain h2_prior_knowledge or http/1.1: ").toString());
            } else if (o0000ooO.contains(protocol) && o0000ooO.size() > 1) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(o0000ooO, "protocols containing h2_prior_knowledge cannot use other protocols: ").toString());
            } else if (!(!o0000ooO.contains(Protocol.HTTP_1_0))) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(o0000ooO, "protocols must not contain http/1.0: ").toString());
            } else if (true ^ o0000ooO.contains((Object) null)) {
                o0000ooO.remove(Protocol.SPDY_3);
                if (!o0000ooO.equals(getProtocols$okhttp())) {
                    setRouteDatabase$okhttp((RouteDatabase) null);
                }
                List unmodifiableList = Collections.unmodifiableList(o0000ooO);
                C8255OooO0o0.OooOO0o(unmodifiableList, "unmodifiableList(protocolsCopy)");
                setProtocols$okhttp(unmodifiableList);
                return this;
            } else {
                throw new IllegalArgumentException("protocols must not contain null".toString());
            }
        }

        @NotNull
        public final Builder proxy(@Nullable Proxy proxy2) {
            if (!C8255OooO0o0.OooO0o(proxy2, getProxy$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setProxy$okhttp(proxy2);
            return this;
        }

        @NotNull
        public final Builder proxyAuthenticator(@NotNull Authenticator authenticator2) {
            C8255OooO0o0.OooOOO0(authenticator2, "proxyAuthenticator");
            if (!authenticator2.equals(getProxyAuthenticator$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setProxyAuthenticator$okhttp(authenticator2);
            return this;
        }

        @NotNull
        public final Builder proxySelector(@NotNull ProxySelector proxySelector2) {
            C8255OooO0o0.OooOOO0(proxySelector2, "proxySelector");
            if (!proxySelector2.equals(getProxySelector$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setProxySelector$okhttp(proxySelector2);
            return this;
        }

        @NotNull
        public final Builder readTimeout(long j, @NotNull TimeUnit timeUnit) {
            C8255OooO0o0.OooOOO0(timeUnit, "unit");
            setReadTimeout$okhttp(Util.checkDuration(e4.f, j, timeUnit));
            return this;
        }

        @NotNull
        public final Builder retryOnConnectionFailure(boolean z) {
            setRetryOnConnectionFailure$okhttp(z);
            return this;
        }

        public final void setAuthenticator$okhttp(@NotNull Authenticator authenticator2) {
            C8255OooO0o0.OooOOO0(authenticator2, "<set-?>");
            this.authenticator = authenticator2;
        }

        public final void setCache$okhttp(@Nullable Cache cache2) {
            this.cache = cache2;
        }

        public final void setCallTimeout$okhttp(int i) {
            this.callTimeout = i;
        }

        public final void setCertificateChainCleaner$okhttp(@Nullable CertificateChainCleaner certificateChainCleaner2) {
            this.certificateChainCleaner = certificateChainCleaner2;
        }

        public final void setCertificatePinner$okhttp(@NotNull CertificatePinner certificatePinner2) {
            C8255OooO0o0.OooOOO0(certificatePinner2, "<set-?>");
            this.certificatePinner = certificatePinner2;
        }

        public final void setConnectTimeout$okhttp(int i) {
            this.connectTimeout = i;
        }

        public final void setConnectionPool$okhttp(@NotNull ConnectionPool connectionPool2) {
            C8255OooO0o0.OooOOO0(connectionPool2, "<set-?>");
            this.connectionPool = connectionPool2;
        }

        public final void setConnectionSpecs$okhttp(@NotNull List<ConnectionSpec> list) {
            C8255OooO0o0.OooOOO0(list, "<set-?>");
            this.connectionSpecs = list;
        }

        public final void setCookieJar$okhttp(@NotNull CookieJar cookieJar2) {
            C8255OooO0o0.OooOOO0(cookieJar2, "<set-?>");
            this.cookieJar = cookieJar2;
        }

        public final void setDispatcher$okhttp(@NotNull Dispatcher dispatcher2) {
            C8255OooO0o0.OooOOO0(dispatcher2, "<set-?>");
            this.dispatcher = dispatcher2;
        }

        public final void setDns$okhttp(@NotNull Dns dns2) {
            C8255OooO0o0.OooOOO0(dns2, "<set-?>");
            this.dns = dns2;
        }

        public final void setEventListenerFactory$okhttp(@NotNull EventListener.Factory factory) {
            C8255OooO0o0.OooOOO0(factory, "<set-?>");
            this.eventListenerFactory = factory;
        }

        public final void setFollowRedirects$okhttp(boolean z) {
            this.followRedirects = z;
        }

        public final void setFollowSslRedirects$okhttp(boolean z) {
            this.followSslRedirects = z;
        }

        public final void setHostnameVerifier$okhttp(@NotNull HostnameVerifier hostnameVerifier2) {
            C8255OooO0o0.OooOOO0(hostnameVerifier2, "<set-?>");
            this.hostnameVerifier = hostnameVerifier2;
        }

        public final void setMinWebSocketMessageToCompress$okhttp(long j) {
            this.minWebSocketMessageToCompress = j;
        }

        public final void setPingInterval$okhttp(int i) {
            this.pingInterval = i;
        }

        public final void setProtocols$okhttp(@NotNull List<? extends Protocol> list) {
            C8255OooO0o0.OooOOO0(list, "<set-?>");
            this.protocols = list;
        }

        public final void setProxy$okhttp(@Nullable Proxy proxy2) {
            this.proxy = proxy2;
        }

        public final void setProxyAuthenticator$okhttp(@NotNull Authenticator authenticator2) {
            C8255OooO0o0.OooOOO0(authenticator2, "<set-?>");
            this.proxyAuthenticator = authenticator2;
        }

        public final void setProxySelector$okhttp(@Nullable ProxySelector proxySelector2) {
            this.proxySelector = proxySelector2;
        }

        public final void setReadTimeout$okhttp(int i) {
            this.readTimeout = i;
        }

        public final void setRetryOnConnectionFailure$okhttp(boolean z) {
            this.retryOnConnectionFailure = z;
        }

        public final void setRouteDatabase$okhttp(@Nullable RouteDatabase routeDatabase2) {
            this.routeDatabase = routeDatabase2;
        }

        public final void setSocketFactory$okhttp(@NotNull SocketFactory socketFactory2) {
            C8255OooO0o0.OooOOO0(socketFactory2, "<set-?>");
            this.socketFactory = socketFactory2;
        }

        public final void setSslSocketFactoryOrNull$okhttp(@Nullable SSLSocketFactory sSLSocketFactory) {
            this.sslSocketFactoryOrNull = sSLSocketFactory;
        }

        public final void setWriteTimeout$okhttp(int i) {
            this.writeTimeout = i;
        }

        public final void setX509TrustManagerOrNull$okhttp(@Nullable X509TrustManager x509TrustManager) {
            this.x509TrustManagerOrNull = x509TrustManager;
        }

        @NotNull
        public final Builder socketFactory(@NotNull SocketFactory socketFactory2) {
            C8255OooO0o0.OooOOO0(socketFactory2, "socketFactory");
            if (!(socketFactory2 instanceof SSLSocketFactory)) {
                if (!socketFactory2.equals(getSocketFactory$okhttp())) {
                    setRouteDatabase$okhttp((RouteDatabase) null);
                }
                setSocketFactory$okhttp(socketFactory2);
                return this;
            }
            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
        }

        @C8197BsUTWEAMAI
        @NotNull
        public final Builder sslSocketFactory(@NotNull SSLSocketFactory sSLSocketFactory) {
            C8255OooO0o0.OooOOO0(sSLSocketFactory, "sslSocketFactory");
            if (!sSLSocketFactory.equals(getSslSocketFactoryOrNull$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setSslSocketFactoryOrNull$okhttp(sSLSocketFactory);
            Platform.Companion companion = Platform.Companion;
            X509TrustManager trustManager = companion.get().trustManager(sSLSocketFactory);
            if (trustManager != null) {
                setX509TrustManagerOrNull$okhttp(trustManager);
                Platform platform = companion.get();
                X509TrustManager x509TrustManagerOrNull$okhttp = getX509TrustManagerOrNull$okhttp();
                C8255OooO0o0.OooOO0(x509TrustManagerOrNull$okhttp);
                setCertificateChainCleaner$okhttp(platform.buildCertificateChainCleaner(x509TrustManagerOrNull$okhttp));
                return this;
            }
            throw new IllegalStateException("Unable to extract the trust manager on " + companion.get() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
        }

        @NotNull
        public final Builder writeTimeout(long j, @NotNull TimeUnit timeUnit) {
            C8255OooO0o0.OooOOO0(timeUnit, "unit");
            setWriteTimeout$okhttp(Util.checkDuration(e4.f, j, timeUnit));
            return this;
        }

        @NotNull
        public final Builder callTimeout(@NotNull Duration duration) {
            C8255OooO0o0.OooOOO0(duration, IronSourceConstants.EVENTS_DURATION);
            callTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder connectTimeout(@NotNull Duration duration) {
            C8255OooO0o0.OooOOO0(duration, IronSourceConstants.EVENTS_DURATION);
            connectTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder pingInterval(@NotNull Duration duration) {
            C8255OooO0o0.OooOOO0(duration, IronSourceConstants.EVENTS_DURATION);
            pingInterval(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder readTimeout(@NotNull Duration duration) {
            C8255OooO0o0.OooOOO0(duration, IronSourceConstants.EVENTS_DURATION);
            readTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder writeTimeout(@NotNull Duration duration) {
            C8255OooO0o0.OooOOO0(duration, IronSourceConstants.EVENTS_DURATION);
            writeTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @NotNull
        public final Builder sslSocketFactory(@NotNull SSLSocketFactory sSLSocketFactory, @NotNull X509TrustManager x509TrustManager) {
            C8255OooO0o0.OooOOO0(sSLSocketFactory, "sslSocketFactory");
            C8255OooO0o0.OooOOO0(x509TrustManager, "trustManager");
            if (!sSLSocketFactory.equals(getSslSocketFactoryOrNull$okhttp()) || !x509TrustManager.equals(getX509TrustManagerOrNull$okhttp())) {
                setRouteDatabase$okhttp((RouteDatabase) null);
            }
            setSslSocketFactoryOrNull$okhttp(sSLSocketFactory);
            setCertificateChainCleaner$okhttp(CertificateChainCleaner.Companion.get(x509TrustManager));
            setX509TrustManagerOrNull$okhttp(x509TrustManager);
            return this;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull OkHttpClient okHttpClient) {
            this();
            C8255OooO0o0.OooOOO0(okHttpClient, "okHttpClient");
            this.dispatcher = okHttpClient.dispatcher();
            this.connectionPool = okHttpClient.connectionPool();
            C8182OooOOOo.o0OOO0o(okHttpClient.interceptors(), this.interceptors);
            C8182OooOOOo.o0OOO0o(okHttpClient.networkInterceptors(), this.networkInterceptors);
            this.eventListenerFactory = okHttpClient.eventListenerFactory();
            this.retryOnConnectionFailure = okHttpClient.retryOnConnectionFailure();
            this.authenticator = okHttpClient.authenticator();
            this.followRedirects = okHttpClient.followRedirects();
            this.followSslRedirects = okHttpClient.followSslRedirects();
            this.cookieJar = okHttpClient.cookieJar();
            this.cache = okHttpClient.cache();
            this.dns = okHttpClient.dns();
            this.proxy = okHttpClient.proxy();
            this.proxySelector = okHttpClient.proxySelector();
            this.proxyAuthenticator = okHttpClient.proxyAuthenticator();
            this.socketFactory = okHttpClient.socketFactory();
            this.sslSocketFactoryOrNull = okHttpClient.sslSocketFactoryOrNull;
            this.x509TrustManagerOrNull = okHttpClient.x509TrustManager();
            this.connectionSpecs = okHttpClient.connectionSpecs();
            this.protocols = okHttpClient.protocols();
            this.hostnameVerifier = okHttpClient.hostnameVerifier();
            this.certificatePinner = okHttpClient.certificatePinner();
            this.certificateChainCleaner = okHttpClient.certificateChainCleaner();
            this.callTimeout = okHttpClient.callTimeoutMillis();
            this.connectTimeout = okHttpClient.connectTimeoutMillis();
            this.readTimeout = okHttpClient.readTimeoutMillis();
            this.writeTimeout = okHttpClient.writeTimeoutMillis();
            this.pingInterval = okHttpClient.pingIntervalMillis();
            this.minWebSocketMessageToCompress = okHttpClient.minWebSocketMessageToCompress();
            this.routeDatabase = okHttpClient.getRouteDatabase();
        }
    }

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final List<ConnectionSpec> getDEFAULT_CONNECTION_SPECS$okhttp() {
            return OkHttpClient.DEFAULT_CONNECTION_SPECS;
        }

        @NotNull
        public final List<Protocol> getDEFAULT_PROTOCOLS$okhttp() {
            return OkHttpClient.DEFAULT_PROTOCOLS;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public OkHttpClient(@NotNull Builder builder) {
        ProxySelector proxySelector2;
        C8255OooO0o0.OooOOO0(builder, "builder");
        this.dispatcher = builder.getDispatcher$okhttp();
        this.connectionPool = builder.getConnectionPool$okhttp();
        this.interceptors = Util.toImmutableList(builder.getInterceptors$okhttp());
        this.networkInterceptors = Util.toImmutableList(builder.getNetworkInterceptors$okhttp());
        this.eventListenerFactory = builder.getEventListenerFactory$okhttp();
        this.retryOnConnectionFailure = builder.getRetryOnConnectionFailure$okhttp();
        this.authenticator = builder.getAuthenticator$okhttp();
        this.followRedirects = builder.getFollowRedirects$okhttp();
        this.followSslRedirects = builder.getFollowSslRedirects$okhttp();
        this.cookieJar = builder.getCookieJar$okhttp();
        this.cache = builder.getCache$okhttp();
        this.dns = builder.getDns$okhttp();
        this.proxy = builder.getProxy$okhttp();
        if (builder.getProxy$okhttp() != null) {
            proxySelector2 = NullProxySelector.INSTANCE;
        } else {
            proxySelector2 = builder.getProxySelector$okhttp();
            proxySelector2 = proxySelector2 == null ? ProxySelector.getDefault() : proxySelector2;
            if (proxySelector2 == null) {
                proxySelector2 = NullProxySelector.INSTANCE;
            }
        }
        this.proxySelector = proxySelector2;
        this.proxyAuthenticator = builder.getProxyAuthenticator$okhttp();
        this.socketFactory = builder.getSocketFactory$okhttp();
        List<ConnectionSpec> connectionSpecs$okhttp = builder.getConnectionSpecs$okhttp();
        this.connectionSpecs = connectionSpecs$okhttp;
        this.protocols = builder.getProtocols$okhttp();
        this.hostnameVerifier = builder.getHostnameVerifier$okhttp();
        this.callTimeoutMillis = builder.getCallTimeout$okhttp();
        this.connectTimeoutMillis = builder.getConnectTimeout$okhttp();
        this.readTimeoutMillis = builder.getReadTimeout$okhttp();
        this.writeTimeoutMillis = builder.getWriteTimeout$okhttp();
        this.pingIntervalMillis = builder.getPingInterval$okhttp();
        this.minWebSocketMessageToCompress = builder.getMinWebSocketMessageToCompress$okhttp();
        RouteDatabase routeDatabase$okhttp = builder.getRouteDatabase$okhttp();
        this.routeDatabase = routeDatabase$okhttp == null ? new RouteDatabase() : routeDatabase$okhttp;
        Iterable iterable = connectionSpecs$okhttp;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (((ConnectionSpec) it2.next()).isTls()) {
                    if (builder.getSslSocketFactoryOrNull$okhttp() != null) {
                        this.sslSocketFactoryOrNull = builder.getSslSocketFactoryOrNull$okhttp();
                        CertificateChainCleaner certificateChainCleaner$okhttp = builder.getCertificateChainCleaner$okhttp();
                        C8255OooO0o0.OooOO0(certificateChainCleaner$okhttp);
                        this.certificateChainCleaner = certificateChainCleaner$okhttp;
                        X509TrustManager x509TrustManagerOrNull$okhttp = builder.getX509TrustManagerOrNull$okhttp();
                        C8255OooO0o0.OooOO0(x509TrustManagerOrNull$okhttp);
                        this.x509TrustManager = x509TrustManagerOrNull$okhttp;
                        this.certificatePinner = builder.getCertificatePinner$okhttp().withCertificateChainCleaner$okhttp(certificateChainCleaner$okhttp);
                    } else {
                        Platform.Companion companion = Platform.Companion;
                        X509TrustManager platformTrustManager = companion.get().platformTrustManager();
                        this.x509TrustManager = platformTrustManager;
                        Platform platform = companion.get();
                        C8255OooO0o0.OooOO0(platformTrustManager);
                        this.sslSocketFactoryOrNull = platform.newSslSocketFactory(platformTrustManager);
                        CertificateChainCleaner.Companion companion2 = CertificateChainCleaner.Companion;
                        C8255OooO0o0.OooOO0(platformTrustManager);
                        CertificateChainCleaner certificateChainCleaner2 = companion2.get(platformTrustManager);
                        this.certificateChainCleaner = certificateChainCleaner2;
                        CertificatePinner certificatePinner$okhttp = builder.getCertificatePinner$okhttp();
                        C8255OooO0o0.OooOO0(certificateChainCleaner2);
                        this.certificatePinner = certificatePinner$okhttp.withCertificateChainCleaner$okhttp(certificateChainCleaner2);
                    }
                }
            }
        }
        this.sslSocketFactoryOrNull = null;
        this.certificateChainCleaner = null;
        this.x509TrustManager = null;
        this.certificatePinner = CertificatePinner.DEFAULT;
        verifyClientState();
    }

    private final void verifyClientState() {
        if (!(!this.interceptors.contains((Object) null))) {
            throw new IllegalStateException(C8255OooO0o0.OoooOoO(interceptors(), "Null interceptor: ").toString());
        } else if (!this.networkInterceptors.contains((Object) null)) {
            Iterable<ConnectionSpec> iterable = this.connectionSpecs;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (ConnectionSpec isTls : iterable) {
                    if (isTls.isTls()) {
                        if (this.sslSocketFactoryOrNull == null) {
                            throw new IllegalStateException("sslSocketFactory == null".toString());
                        } else if (this.certificateChainCleaner == null) {
                            throw new IllegalStateException("certificateChainCleaner == null".toString());
                        } else if (this.x509TrustManager == null) {
                            throw new IllegalStateException("x509TrustManager == null".toString());
                        } else {
                            return;
                        }
                    }
                }
            }
            if (this.sslSocketFactoryOrNull != null) {
                throw new IllegalStateException("Check failed.".toString());
            } else if (this.certificateChainCleaner != null) {
                throw new IllegalStateException("Check failed.".toString());
            } else if (this.x509TrustManager != null) {
                throw new IllegalStateException("Check failed.".toString());
            } else if (!C8255OooO0o0.OooO0o(this.certificatePinner, CertificatePinner.DEFAULT)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        } else {
            throw new IllegalStateException(C8255OooO0o0.OoooOoO(networkInterceptors(), "Null network interceptor: ").toString());
        }
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_authenticator  reason: not valid java name */
    public final Authenticator m4541deprecated_authenticator() {
        return this.authenticator;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_cache  reason: not valid java name */
    public final Cache m4542deprecated_cache() {
        return this.cache;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_callTimeoutMillis  reason: not valid java name */
    public final int m4543deprecated_callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_certificatePinner  reason: not valid java name */
    public final CertificatePinner m4544deprecated_certificatePinner() {
        return this.certificatePinner;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_connectTimeoutMillis  reason: not valid java name */
    public final int m4545deprecated_connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_connectionPool  reason: not valid java name */
    public final ConnectionPool m4546deprecated_connectionPool() {
        return this.connectionPool;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_connectionSpecs  reason: not valid java name */
    public final List<ConnectionSpec> m4547deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_cookieJar  reason: not valid java name */
    public final CookieJar m4548deprecated_cookieJar() {
        return this.cookieJar;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_dispatcher  reason: not valid java name */
    public final Dispatcher m4549deprecated_dispatcher() {
        return this.dispatcher;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_dns  reason: not valid java name */
    public final Dns m4550deprecated_dns() {
        return this.dns;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_eventListenerFactory  reason: not valid java name */
    public final EventListener.Factory m4551deprecated_eventListenerFactory() {
        return this.eventListenerFactory;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_followRedirects  reason: not valid java name */
    public final boolean m4552deprecated_followRedirects() {
        return this.followRedirects;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_followSslRedirects  reason: not valid java name */
    public final boolean m4553deprecated_followSslRedirects() {
        return this.followSslRedirects;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_hostnameVerifier  reason: not valid java name */
    public final HostnameVerifier m4554deprecated_hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_interceptors  reason: not valid java name */
    public final List<Interceptor> m4555deprecated_interceptors() {
        return this.interceptors;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_networkInterceptors  reason: not valid java name */
    public final List<Interceptor> m4556deprecated_networkInterceptors() {
        return this.networkInterceptors;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_pingIntervalMillis  reason: not valid java name */
    public final int m4557deprecated_pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_protocols  reason: not valid java name */
    public final List<Protocol> m4558deprecated_protocols() {
        return this.protocols;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_proxy  reason: not valid java name */
    public final Proxy m4559deprecated_proxy() {
        return this.proxy;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_proxyAuthenticator  reason: not valid java name */
    public final Authenticator m4560deprecated_proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_proxySelector  reason: not valid java name */
    public final ProxySelector m4561deprecated_proxySelector() {
        return this.proxySelector;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_readTimeoutMillis  reason: not valid java name */
    public final int m4562deprecated_readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_retryOnConnectionFailure  reason: not valid java name */
    public final boolean m4563deprecated_retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_socketFactory  reason: not valid java name */
    public final SocketFactory m4564deprecated_socketFactory() {
        return this.socketFactory;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_sslSocketFactory  reason: not valid java name */
    public final SSLSocketFactory m4565deprecated_sslSocketFactory() {
        return sslSocketFactory();
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_writeTimeoutMillis  reason: not valid java name */
    public final int m4566deprecated_writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @NotNull
    public final Authenticator authenticator() {
        return this.authenticator;
    }

    @Nullable
    public final Cache cache() {
        return this.cache;
    }

    public final int callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @Nullable
    public final CertificateChainCleaner certificateChainCleaner() {
        return this.certificateChainCleaner;
    }

    @NotNull
    public final CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }

    @NotNull
    public Object clone() {
        return super.clone();
    }

    public final int connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @NotNull
    public final ConnectionPool connectionPool() {
        return this.connectionPool;
    }

    @NotNull
    public final List<ConnectionSpec> connectionSpecs() {
        return this.connectionSpecs;
    }

    @NotNull
    public final CookieJar cookieJar() {
        return this.cookieJar;
    }

    @NotNull
    public final Dispatcher dispatcher() {
        return this.dispatcher;
    }

    @NotNull
    public final Dns dns() {
        return this.dns;
    }

    @NotNull
    public final EventListener.Factory eventListenerFactory() {
        return this.eventListenerFactory;
    }

    public final boolean followRedirects() {
        return this.followRedirects;
    }

    public final boolean followSslRedirects() {
        return this.followSslRedirects;
    }

    @NotNull
    public final RouteDatabase getRouteDatabase() {
        return this.routeDatabase;
    }

    @NotNull
    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @NotNull
    public final List<Interceptor> interceptors() {
        return this.interceptors;
    }

    public final long minWebSocketMessageToCompress() {
        return this.minWebSocketMessageToCompress;
    }

    @NotNull
    public final List<Interceptor> networkInterceptors() {
        return this.networkInterceptors;
    }

    @NotNull
    public Builder newBuilder() {
        return new Builder(this);
    }

    @NotNull
    public Call newCall(@NotNull Request request) {
        C8255OooO0o0.OooOOO0(request, "request");
        return new RealCall(this, request, false);
    }

    @NotNull
    public WebSocket newWebSocket(@NotNull Request request, @NotNull WebSocketListener webSocketListener) {
        C8255OooO0o0.OooOOO0(request, "request");
        C8255OooO0o0.OooOOO0(webSocketListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        RealWebSocket realWebSocket = new RealWebSocket(TaskRunner.INSTANCE, request, webSocketListener, new Random(), (long) this.pingIntervalMillis, (WebSocketExtensions) null, this.minWebSocketMessageToCompress);
        realWebSocket.connect(this);
        return realWebSocket;
    }

    public final int pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @NotNull
    public final List<Protocol> protocols() {
        return this.protocols;
    }

    @Nullable
    public final Proxy proxy() {
        return this.proxy;
    }

    @NotNull
    public final Authenticator proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @NotNull
    public final ProxySelector proxySelector() {
        return this.proxySelector;
    }

    public final int readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    public final boolean retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @NotNull
    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }

    @NotNull
    public final SSLSocketFactory sslSocketFactory() {
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactoryOrNull;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @Nullable
    public final X509TrustManager x509TrustManager() {
        return this.x509TrustManager;
    }

    public OkHttpClient() {
        this(new Builder());
    }
}
