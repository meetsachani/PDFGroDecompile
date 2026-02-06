package okhttp3;

import com.facebook.appevents.integrity.IntegrityManager;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.net.InetSocketAddress;
import java.net.Proxy;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Route {
    @NotNull
    private final Address address;
    @NotNull
    private final Proxy proxy;
    @NotNull
    private final InetSocketAddress socketAddress;

    public Route(@NotNull Address address2, @NotNull Proxy proxy2, @NotNull InetSocketAddress inetSocketAddress) {
        C8255OooO0o0.OooOOO0(address2, IntegrityManager.INTEGRITY_TYPE_ADDRESS);
        C8255OooO0o0.OooOOO0(proxy2, "proxy");
        C8255OooO0o0.OooOOO0(inetSocketAddress, "socketAddress");
        this.address = address2;
        this.proxy = proxy2;
        this.socketAddress = inetSocketAddress;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_address  reason: not valid java name */
    public final Address m4587deprecated_address() {
        return this.address;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_proxy  reason: not valid java name */
    public final Proxy m4588deprecated_proxy() {
        return this.proxy;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_socketAddress  reason: not valid java name */
    public final InetSocketAddress m4589deprecated_socketAddress() {
        return this.socketAddress;
    }

    @NotNull
    public final Address address() {
        return this.address;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Route) {
            Route route = (Route) obj;
            return C8255OooO0o0.OooO0o(route.address, this.address) && C8255OooO0o0.OooO0o(route.proxy, this.proxy) && C8255OooO0o0.OooO0o(route.socketAddress, this.socketAddress);
        }
    }

    public int hashCode() {
        int hashCode = this.proxy.hashCode();
        return this.socketAddress.hashCode() + ((hashCode + ((this.address.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31);
    }

    @NotNull
    public final Proxy proxy() {
        return this.proxy;
    }

    public final boolean requiresTunnel() {
        return this.address.sslSocketFactory() != null && this.proxy.type() == Proxy.Type.HTTP;
    }

    @NotNull
    public final InetSocketAddress socketAddress() {
        return this.socketAddress;
    }

    @NotNull
    public String toString() {
        return "Route{" + this.socketAddress + '}';
    }
}
