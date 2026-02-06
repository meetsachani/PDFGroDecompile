package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import org.jetbrains.annotations.NotNull;

public final class AndroidSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter.Factory {
    final /* synthetic */ String $packageName;

    public AndroidSocketAdapter$Companion$factory$1(String str) {
        this.$packageName = str;
    }

    @NotNull
    public SocketAdapter create(@NotNull SSLSocket sSLSocket) {
        C8255OooO0o0.OooOOO0(sSLSocket, "sslSocket");
        return AndroidSocketAdapter.Companion.build(sSLSocket.getClass());
    }

    public boolean matchesSocket(@NotNull SSLSocket sSLSocket) {
        C8255OooO0o0.OooOOO0(sSLSocket, "sslSocket");
        return C8337OooOOo0.o0ooOOo(sSLSocket.getClass().getName(), C8255OooO0o0.OoooOoO(".", this.$packageName), false);
    }
}
