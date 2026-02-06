package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.internal.platform.BouncyCastlePlatform;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import org.jetbrains.annotations.NotNull;

public final class BouncyCastleSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter.Factory {
    @NotNull
    public SocketAdapter create(@NotNull SSLSocket sSLSocket) {
        C8255OooO0o0.OooOOO0(sSLSocket, "sslSocket");
        return new BouncyCastleSocketAdapter();
    }

    public boolean matchesSocket(@NotNull SSLSocket sSLSocket) {
        C8255OooO0o0.OooOOO0(sSLSocket, "sslSocket");
        boolean isSupported = BouncyCastlePlatform.Companion.isSupported();
        return false;
    }
}
