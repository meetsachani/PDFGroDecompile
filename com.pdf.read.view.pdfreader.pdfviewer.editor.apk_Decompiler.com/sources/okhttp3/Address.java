package okhttp3;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Address {
    @Nullable
    private final CertificatePinner certificatePinner;
    @NotNull
    private final List<ConnectionSpec> connectionSpecs;
    @NotNull
    private final Dns dns;
    @Nullable
    private final HostnameVerifier hostnameVerifier;
    @NotNull
    private final List<Protocol> protocols;
    @Nullable
    private final Proxy proxy;
    @NotNull
    private final Authenticator proxyAuthenticator;
    @NotNull
    private final ProxySelector proxySelector;
    @NotNull
    private final SocketFactory socketFactory;
    @Nullable
    private final SSLSocketFactory sslSocketFactory;
    @NotNull
    private final HttpUrl url;

    public Address(@NotNull String str, int i, @NotNull Dns dns2, @NotNull SocketFactory socketFactory2, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier2, @Nullable CertificatePinner certificatePinner2, @NotNull Authenticator authenticator, @Nullable Proxy proxy2, @NotNull List<? extends Protocol> list, @NotNull List<ConnectionSpec> list2, @NotNull ProxySelector proxySelector2) {
        C8255OooO0o0.OooOOO0(str, "uriHost");
        C8255OooO0o0.OooOOO0(dns2, "dns");
        C8255OooO0o0.OooOOO0(socketFactory2, "socketFactory");
        C8255OooO0o0.OooOOO0(authenticator, "proxyAuthenticator");
        C8255OooO0o0.OooOOO0(list, "protocols");
        C8255OooO0o0.OooOOO0(list2, "connectionSpecs");
        C8255OooO0o0.OooOOO0(proxySelector2, "proxySelector");
        this.dns = dns2;
        this.socketFactory = socketFactory2;
        this.sslSocketFactory = sSLSocketFactory;
        this.hostnameVerifier = hostnameVerifier2;
        this.certificatePinner = certificatePinner2;
        this.proxyAuthenticator = authenticator;
        this.proxy = proxy2;
        this.proxySelector = proxySelector2;
        this.url = new HttpUrl.Builder().scheme(sSLSocketFactory != null ? TournamentShareDialogURIBuilder.scheme : "http").host(str).port(i).build();
        this.protocols = Util.toImmutableList(list);
        this.connectionSpecs = Util.toImmutableList(list2);
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_certificatePinner  reason: not valid java name */
    public final CertificatePinner m4457deprecated_certificatePinner() {
        return this.certificatePinner;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_connectionSpecs  reason: not valid java name */
    public final List<ConnectionSpec> m4458deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_dns  reason: not valid java name */
    public final Dns m4459deprecated_dns() {
        return this.dns;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_hostnameVerifier  reason: not valid java name */
    public final HostnameVerifier m4460deprecated_hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_protocols  reason: not valid java name */
    public final List<Protocol> m4461deprecated_protocols() {
        return this.protocols;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_proxy  reason: not valid java name */
    public final Proxy m4462deprecated_proxy() {
        return this.proxy;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_proxyAuthenticator  reason: not valid java name */
    public final Authenticator m4463deprecated_proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_proxySelector  reason: not valid java name */
    public final ProxySelector m4464deprecated_proxySelector() {
        return this.proxySelector;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_socketFactory  reason: not valid java name */
    public final SocketFactory m4465deprecated_socketFactory() {
        return this.socketFactory;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_sslSocketFactory  reason: not valid java name */
    public final SSLSocketFactory m4466deprecated_sslSocketFactory() {
        return this.sslSocketFactory;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_url  reason: not valid java name */
    public final HttpUrl m4467deprecated_url() {
        return this.url;
    }

    @Nullable
    public final CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }

    @NotNull
    public final List<ConnectionSpec> connectionSpecs() {
        return this.connectionSpecs;
    }

    @NotNull
    public final Dns dns() {
        return this.dns;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Address) {
            Address address = (Address) obj;
            return C8255OooO0o0.OooO0o(this.url, address.url) && equalsNonHost$okhttp(address);
        }
    }

    public final boolean equalsNonHost$okhttp(@NotNull Address address) {
        C8255OooO0o0.OooOOO0(address, "that");
        return C8255OooO0o0.OooO0o(this.dns, address.dns) && C8255OooO0o0.OooO0o(this.proxyAuthenticator, address.proxyAuthenticator) && C8255OooO0o0.OooO0o(this.protocols, address.protocols) && C8255OooO0o0.OooO0o(this.connectionSpecs, address.connectionSpecs) && C8255OooO0o0.OooO0o(this.proxySelector, address.proxySelector) && C8255OooO0o0.OooO0o(this.proxy, address.proxy) && C8255OooO0o0.OooO0o(this.sslSocketFactory, address.sslSocketFactory) && C8255OooO0o0.OooO0o(this.hostnameVerifier, address.hostnameVerifier) && C8255OooO0o0.OooO0o(this.certificatePinner, address.certificatePinner) && this.url.port() == address.url.port();
    }

    public int hashCode() {
        int hashCode = this.dns.hashCode();
        int BsUTWEAMAI = C0810OooO0o.BsUTWEAMAI(C0810OooO0o.BsUTWEAMAI((this.proxyAuthenticator.hashCode() + ((hashCode + ((this.url.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31)) * 31, 31, this.protocols), 31, this.connectionSpecs);
        int hashCode2 = Objects.hashCode(this.proxy);
        int hashCode3 = Objects.hashCode(this.sslSocketFactory);
        int hashCode4 = Objects.hashCode(this.hostnameVerifier);
        return Objects.hashCode(this.certificatePinner) + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((this.proxySelector.hashCode() + BsUTWEAMAI) * 31)) * 31)) * 31)) * 31);
    }

    @Nullable
    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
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

    @NotNull
    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }

    @Nullable
    public final SSLSocketFactory sslSocketFactory() {
        return this.sslSocketFactory;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.url.host());
        sb.append(':');
        sb.append(this.url.port());
        sb.append(", ");
        Proxy proxy2 = this.proxy;
        return OooOOO0.OooO0OO(sb, proxy2 != null ? C8255OooO0o0.OoooOoO(proxy2, "proxy=") : C8255OooO0o0.OoooOoO(this.proxySelector, "proxySelector="), '}');
    }

    @NotNull
    public final HttpUrl url() {
        return this.url;
    }
}
