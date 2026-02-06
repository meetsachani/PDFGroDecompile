package okhttp3;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.HISPj7KHQ7;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Handshake {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final CipherSuite cipherSuite;
    @NotNull
    private final List<Certificate> localCertificates;
    @NotNull
    private final C8218SJowARcXwM peerCertificates$delegate;
    @NotNull
    private final TlsVersion tlsVersion;

    public static final class Companion {
        private Companion() {
        }

        private final List<Certificate> toImmutableList(Certificate[] certificateArr) {
            return certificateArr != null ? Util.immutableListOf(Arrays.copyOf(certificateArr, certificateArr.length)) : EmptyList.INSTANCE;
        }

        @C8197BsUTWEAMAI
        @NotNull
        /* renamed from: -deprecated_get  reason: not valid java name */
        public final Handshake m4504deprecated_get(@NotNull SSLSession sSLSession) throws IOException {
            C8255OooO0o0.OooOOO0(sSLSession, "sslSession");
            return get(sSLSession);
        }

        @NotNull
        public final Handshake get(@NotNull SSLSession sSLSession) throws IOException {
            List list;
            C8255OooO0o0.OooOOO0(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite != null) {
                if (!(cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL"))) {
                    CipherSuite forJavaName = CipherSuite.Companion.forJavaName(cipherSuite);
                    String protocol = sSLSession.getProtocol();
                    if (protocol == null) {
                        throw new IllegalStateException("tlsVersion == null".toString());
                    } else if (!"NONE".equals(protocol)) {
                        TlsVersion forJavaName2 = TlsVersion.Companion.forJavaName(protocol);
                        try {
                            list = toImmutableList(sSLSession.getPeerCertificates());
                        } catch (SSLPeerUnverifiedException unused) {
                            list = EmptyList.INSTANCE;
                        }
                        return new Handshake(forJavaName2, forJavaName, toImmutableList(sSLSession.getLocalCertificates()), new Handshake$Companion$handshake$1(list));
                    } else {
                        throw new IOException("tlsVersion == NONE");
                    }
                } else {
                    throw new IOException(C8255OooO0o0.OoooOoO(cipherSuite, "cipherSuite == "));
                }
            } else {
                throw new IllegalStateException("cipherSuite == null".toString());
            }
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        @NotNull
        public final Handshake get(@NotNull TlsVersion tlsVersion, @NotNull CipherSuite cipherSuite, @NotNull List<? extends Certificate> list, @NotNull List<? extends Certificate> list2) {
            C8255OooO0o0.OooOOO0(tlsVersion, "tlsVersion");
            C8255OooO0o0.OooOOO0(cipherSuite, "cipherSuite");
            C8255OooO0o0.OooOOO0(list, "peerCertificates");
            C8255OooO0o0.OooOOO0(list2, "localCertificates");
            return new Handshake(tlsVersion, cipherSuite, Util.toImmutableList(list2), new Handshake$Companion$get$1(Util.toImmutableList(list)));
        }
    }

    public Handshake(@NotNull TlsVersion tlsVersion2, @NotNull CipherSuite cipherSuite2, @NotNull List<? extends Certificate> list, @NotNull Function0<? extends List<? extends Certificate>> function0) {
        C8255OooO0o0.OooOOO0(tlsVersion2, "tlsVersion");
        C8255OooO0o0.OooOOO0(cipherSuite2, "cipherSuite");
        C8255OooO0o0.OooOOO0(list, "localCertificates");
        C8255OooO0o0.OooOOO0(function0, "peerCertificatesFn");
        this.tlsVersion = tlsVersion2;
        this.cipherSuite = cipherSuite2;
        this.localCertificates = list;
        this.peerCertificates$delegate = HISPj7KHQ7.Wja3o2vx62(new Handshake$peerCertificates$2(function0));
    }

    @NotNull
    public static final Handshake get(@NotNull SSLSession sSLSession) throws IOException {
        return Companion.get(sSLSession);
    }

    private final String getName(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        C8255OooO0o0.OooOO0o(type, "type");
        return type;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_cipherSuite  reason: not valid java name */
    public final CipherSuite m4498deprecated_cipherSuite() {
        return this.cipherSuite;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_localCertificates  reason: not valid java name */
    public final List<Certificate> m4499deprecated_localCertificates() {
        return this.localCertificates;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_localPrincipal  reason: not valid java name */
    public final Principal m4500deprecated_localPrincipal() {
        return localPrincipal();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_peerCertificates  reason: not valid java name */
    public final List<Certificate> m4501deprecated_peerCertificates() {
        return peerCertificates();
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_peerPrincipal  reason: not valid java name */
    public final Principal m4502deprecated_peerPrincipal() {
        return peerPrincipal();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_tlsVersion  reason: not valid java name */
    public final TlsVersion m4503deprecated_tlsVersion() {
        return this.tlsVersion;
    }

    @NotNull
    public final CipherSuite cipherSuite() {
        return this.cipherSuite;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Handshake) {
            Handshake handshake = (Handshake) obj;
            return handshake.tlsVersion == this.tlsVersion && C8255OooO0o0.OooO0o(handshake.cipherSuite, this.cipherSuite) && C8255OooO0o0.OooO0o(handshake.peerCertificates(), peerCertificates()) && C8255OooO0o0.OooO0o(handshake.localCertificates, this.localCertificates);
        }
    }

    public int hashCode() {
        int hashCode = this.cipherSuite.hashCode();
        int hashCode2 = peerCertificates().hashCode();
        return this.localCertificates.hashCode() + ((hashCode2 + ((hashCode + ((this.tlsVersion.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31)) * 31);
    }

    @NotNull
    public final List<Certificate> localCertificates() {
        return this.localCertificates;
    }

    @Nullable
    public final Principal localPrincipal() {
        Object o0000 = OooOO0.o0000(this.localCertificates);
        X509Certificate x509Certificate = o0000 instanceof X509Certificate ? (X509Certificate) o0000 : null;
        if (x509Certificate == null) {
            return null;
        }
        return x509Certificate.getSubjectX500Principal();
    }

    @NotNull
    public final List<Certificate> peerCertificates() {
        return (List) this.peerCertificates$delegate.getValue();
    }

    @Nullable
    public final Principal peerPrincipal() {
        Object o0000 = OooOO0.o0000(peerCertificates());
        X509Certificate x509Certificate = o0000 instanceof X509Certificate ? (X509Certificate) o0000 : null;
        if (x509Certificate == null) {
            return null;
        }
        return x509Certificate.getSubjectX500Principal();
    }

    @NotNull
    public final TlsVersion tlsVersion() {
        return this.tlsVersion;
    }

    @NotNull
    public String toString() {
        Iterable<Certificate> peerCertificates = peerCertificates();
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(peerCertificates, 10));
        for (Certificate name : peerCertificates) {
            arrayList.add(getName(name));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.tlsVersion);
        sb.append(" cipherSuite=");
        sb.append(this.cipherSuite);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        Iterable<Certificate> iterable = this.localCertificates;
        ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (Certificate name2 : iterable) {
            arrayList2.add(getName(name2));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }

    @NotNull
    public static final Handshake get(@NotNull TlsVersion tlsVersion2, @NotNull CipherSuite cipherSuite2, @NotNull List<? extends Certificate> list, @NotNull List<? extends Certificate> list2) {
        return Companion.get(tlsVersion2, cipherSuite2, list, list2);
    }
}
