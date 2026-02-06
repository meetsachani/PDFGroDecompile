package okhttp3;

import androidx.core.app.NotificationCompat;
import com.ironsource.qt;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class EventListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final EventListener NONE = new EventListener$Companion$NONE$1();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public interface Factory {
        @NotNull
        EventListener create(@NotNull Call call);
    }

    public void cacheConditionalHit(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, "cachedResponse");
    }

    public void cacheHit(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, qt.n);
    }

    public void cacheMiss(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void callEnd(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void callFailed(@NotNull Call call, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(iOException, "ioe");
    }

    public void callStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void canceled(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void connectEnd(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(inetSocketAddress, "inetSocketAddress");
        C8255OooO0o0.OooOOO0(proxy, "proxy");
    }

    public void connectFailed(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(inetSocketAddress, "inetSocketAddress");
        C8255OooO0o0.OooOOO0(proxy, "proxy");
        C8255OooO0o0.OooOOO0(iOException, "ioe");
    }

    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(inetSocketAddress, "inetSocketAddress");
        C8255OooO0o0.OooOOO0(proxy, "proxy");
    }

    public void connectionAcquired(@NotNull Call call, @NotNull Connection connection) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(connection, "connection");
    }

    public void connectionReleased(@NotNull Call call, @NotNull Connection connection) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(connection, "connection");
    }

    public void dnsEnd(@NotNull Call call, @NotNull String str, @NotNull List<InetAddress> list) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(str, "domainName");
        C8255OooO0o0.OooOOO0(list, "inetAddressList");
    }

    public void dnsStart(@NotNull Call call, @NotNull String str) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(str, "domainName");
    }

    public void proxySelectEnd(@NotNull Call call, @NotNull HttpUrl httpUrl, @NotNull List<Proxy> list) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(httpUrl, "url");
        C8255OooO0o0.OooOOO0(list, "proxies");
    }

    public void proxySelectStart(@NotNull Call call, @NotNull HttpUrl httpUrl) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(httpUrl, "url");
    }

    public void requestBodyEnd(@NotNull Call call, long j) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void requestBodyStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void requestFailed(@NotNull Call call, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(iOException, "ioe");
    }

    public void requestHeadersEnd(@NotNull Call call, @NotNull Request request) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(request, "request");
    }

    public void requestHeadersStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void responseBodyEnd(@NotNull Call call, long j) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void responseBodyStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void responseFailed(@NotNull Call call, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(iOException, "ioe");
    }

    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, qt.n);
    }

    public void responseHeadersStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void satisfactionFailure(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, qt.n);
    }

    public void secureConnectEnd(@NotNull Call call, @Nullable Handshake handshake) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }

    public void secureConnectStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
    }
}
