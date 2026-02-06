package oOOO0O0O.oO0OoooO;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoooO.OooOOo0  reason: case insensitive filesystem */
public final class C8049OooOOo0 extends ProxySelector {
    public void connectFailed(@Nullable URI uri, @Nullable SocketAddress socketAddress, @Nullable IOException iOException) {
        try {
            ProxySelector.getDefault().connectFailed(uri, socketAddress, iOException);
        } catch (Exception unused) {
        }
    }

    @NotNull
    public List<Proxy> select(@Nullable URI uri) {
        try {
            List<Proxy> select = ProxySelector.getDefault().select(uri);
            C8255OooO0o0.OooOO0o(select, "{\n                      …ri)\n                    }");
            return select;
        } catch (Exception unused) {
            return C8368OooOo0o.Oooo0o0(Proxy.NO_PROXY);
        }
    }
}
