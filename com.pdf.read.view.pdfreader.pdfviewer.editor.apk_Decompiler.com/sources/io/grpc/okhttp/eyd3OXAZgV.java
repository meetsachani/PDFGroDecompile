package io.grpc.okhttp;

import com.itextpdf.text.pdf.PdfFormField;
import io.grpc.TlsChannelCredentials$Feature;
import io.grpc.okhttp.internal.CipherSuite;
import io.grpc.okhttp.internal.HISPj7KHQ7;
import io.grpc.okhttp.internal.TlsVersion;
import java.security.GeneralSecurityException;
import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7580OooOoo0;
import oOOO0O0O.oO00ooo.C7632HISPj7KHQ7;
import oOOO0O0O.oO00ooo.C7635OooO0OO;
import oOOO0O0O.oO00ooo0.C7657SJowARcXwM;
import oOOO0O0O.oO00ooo0.C7659cWbN6pumKk;
import oOOO0O0O.oOo0000O.C9669o0000oo0;
import oOOO0O0O.oOo0000O.C9721o00O0OoO;
import oOOO0O0O.oOo0000O.C9724o00O0o00;
import oOOO0O0O.oOo0000O.o000O;
import oOOO0O0O.oOo0000O.o00O0O0O;
import oOOO0O0O.oOo0000O.oo000o;
import oOOO0O0O.oOo0000O.oo0o0O0;
import okhttp3.internal.http2.Settings;

public final class eyd3OXAZgV extends C7580OooOoo0 {
    private static final long AS_LARGE_AS_INFINITE = TimeUnit.DAYS.toNanos(1000);
    public static final C7632HISPj7KHQ7 HISPj7KHQ7;
    private static final o00O0O0O SHARED_EXECUTOR;
    public static final oo0o0O0 Wja3o2vx62;
    private static final Logger log = Logger.getLogger(eyd3OXAZgV.class.getName());
    private static final EnumSet<TlsChannelCredentials$Feature> understoodTlsFeatures = EnumSet.of(TlsChannelCredentials$Feature.MTLS, TlsChannelCredentials$Feature.CUSTOM_MANAGERS);
    private C7632HISPj7KHQ7 connectionSpec = HISPj7KHQ7;
    private int flowControlWindow = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    private final boolean freezeSecurityConfiguration;
    private HostnameVerifier hostnameVerifier;
    private long keepAliveTimeNanos = Long.MAX_VALUE;
    private long keepAliveTimeoutNanos = oo000o.OooO00o;
    private boolean keepAliveWithoutCalls;
    private final C9669o0000oo0 managedChannelImplBuilder;
    private int maxInboundMessageSize = PdfFormField.FF_DONOTSPELLCHECK;
    private int maxInboundMetadataSize = Integer.MAX_VALUE;
    private OkHttpChannelBuilder$NegotiationType negotiationType = OkHttpChannelBuilder$NegotiationType.TLS;
    private o000O scheduledExecutorServicePool = new oo0o0O0(oo000o.OooO0o0);
    private SocketFactory socketFactory;
    private SSLSocketFactory sslSocketFactory;
    private o000O transportExecutorPool = Wja3o2vx62;
    private C9721o00O0OoO transportTracerFactory = C9724o00O0o00.HISPj7KHQ7();
    private final boolean useGetForSafeMethods = false;

    static {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(C7632HISPj7KHQ7.eyd3OXAZgV);
        hISPj7KHQ7.BsUTWEAMAI(CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        hISPj7KHQ7.SJowARcXwM(TlsVersion.TLS_1_2);
        hISPj7KHQ7.cWbN6pumKk();
        HISPj7KHQ7 = new C7632HISPj7KHQ7(hISPj7KHQ7);
        C6668Wja3o2vx62 wja3o2vx62 = new C6668Wja3o2vx62(27);
        SHARED_EXECUTOR = wja3o2vx62;
        Wja3o2vx62 = new oo0o0O0(wja3o2vx62);
    }

    public eyd3OXAZgV(String str) {
        this.managedChannelImplBuilder = new C9669o0000oo0(str, new C7659cWbN6pumKk(this), new C7659cWbN6pumKk(this));
        this.freezeSecurityConfiguration = false;
    }

    public final int DxDJysLV5r() {
        int i = Wja3o2vx62.Wja3o2vx62[this.negotiationType.ordinal()];
        if (i == 1) {
            return 80;
        }
        if (i == 2) {
            return 443;
        }
        throw new AssertionError(this.negotiationType + " not handled");
    }

    public final C9669o0000oo0 Wja3o2vx62() {
        return this.managedChannelImplBuilder;
    }

    public final C7657SJowARcXwM eyd3OXAZgV() {
        SSLSocketFactory sSLSocketFactory;
        boolean z = this.keepAliveTimeNanos != Long.MAX_VALUE;
        o000O o000o = this.transportExecutorPool;
        o000O o000o2 = this.scheduledExecutorServicePool;
        SocketFactory socketFactory2 = this.socketFactory;
        int i = Wja3o2vx62.Wja3o2vx62[this.negotiationType.ordinal()];
        if (i == 1) {
            sSLSocketFactory = null;
        } else if (i == 2) {
            try {
                if (this.sslSocketFactory == null) {
                    this.sslSocketFactory = SSLContext.getInstance("Default", C7635OooO0OO.DxDJysLV5r().BsUTWEAMAI()).getSocketFactory();
                }
                sSLSocketFactory = this.sslSocketFactory;
            } catch (GeneralSecurityException e) {
                throw new RuntimeException("TLS Provider failure", e);
            }
        } else {
            throw new RuntimeException("Unknown negotiation type: " + this.negotiationType);
        }
        return new C7657SJowARcXwM(o000o, o000o2, socketFactory2, sSLSocketFactory, this.hostnameVerifier, this.connectionSpec, this.maxInboundMessageSize, z, this.keepAliveTimeNanos, this.keepAliveTimeoutNanos, this.flowControlWindow, this.keepAliveWithoutCalls, this.maxInboundMetadataSize, this.transportTracerFactory);
    }
}
