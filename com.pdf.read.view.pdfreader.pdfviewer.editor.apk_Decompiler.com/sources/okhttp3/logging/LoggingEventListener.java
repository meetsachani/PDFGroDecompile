package okhttp3.logging;

import androidx.core.app.NotificationCompat;
import com.ironsource.d9;
import com.ironsource.qt;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LoggingEventListener extends EventListener {
    @NotNull
    private final HttpLoggingInterceptor.Logger logger;
    private long startNs;

    public static class Factory implements EventListener.Factory {
        @NotNull
        private final HttpLoggingInterceptor.Logger logger;

        public Factory() {
            this((HttpLoggingInterceptor.Logger) null, 1, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public EventListener create(@NotNull Call call) {
            C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
            return new LoggingEventListener(this.logger, (C8263OyIbF7L6XB) null);
        }

        public Factory(@NotNull HttpLoggingInterceptor.Logger logger2) {
            C8255OooO0o0.OooOOO0(logger2, "logger");
            this.logger = logger2;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Factory(HttpLoggingInterceptor.Logger logger2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? HttpLoggingInterceptor.Logger.DEFAULT : logger2);
        }
    }

    public /* synthetic */ LoggingEventListener(HttpLoggingInterceptor.Logger logger2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(logger2);
    }

    private final void logWithTime(String str) {
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.startNs);
        HttpLoggingInterceptor.Logger logger2 = this.logger;
        logger2.log(d9.i.d + millis + " ms] " + str);
    }

    public void cacheConditionalHit(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, "cachedResponse");
        logWithTime(C8255OooO0o0.OoooOoO(response, "cacheConditionalHit: "));
    }

    public void cacheHit(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, qt.n);
        logWithTime(C8255OooO0o0.OoooOoO(response, "cacheHit: "));
    }

    public void cacheMiss(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("cacheMiss");
    }

    public void callEnd(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("callEnd");
    }

    public void callFailed(@NotNull Call call, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(iOException, "ioe");
        logWithTime(C8255OooO0o0.OoooOoO(iOException, "callFailed: "));
    }

    public void callStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        this.startNs = System.nanoTime();
        logWithTime(C8255OooO0o0.OoooOoO(call.request(), "callStart: "));
    }

    public void canceled(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("canceled");
    }

    public void connectEnd(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(inetSocketAddress, "inetSocketAddress");
        C8255OooO0o0.OooOOO0(proxy, "proxy");
        logWithTime(C8255OooO0o0.OoooOoO(protocol, "connectEnd: "));
    }

    public void connectFailed(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(inetSocketAddress, "inetSocketAddress");
        C8255OooO0o0.OooOOO0(proxy, "proxy");
        C8255OooO0o0.OooOOO0(iOException, "ioe");
        logWithTime("connectFailed: " + protocol + ' ' + iOException);
    }

    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(inetSocketAddress, "inetSocketAddress");
        C8255OooO0o0.OooOOO0(proxy, "proxy");
        logWithTime("connectStart: " + inetSocketAddress + ' ' + proxy);
    }

    public void connectionAcquired(@NotNull Call call, @NotNull Connection connection) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(connection, "connection");
        logWithTime(C8255OooO0o0.OoooOoO(connection, "connectionAcquired: "));
    }

    public void connectionReleased(@NotNull Call call, @NotNull Connection connection) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(connection, "connection");
        logWithTime("connectionReleased");
    }

    public void dnsEnd(@NotNull Call call, @NotNull String str, @NotNull List<? extends InetAddress> list) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(str, "domainName");
        C8255OooO0o0.OooOOO0(list, "inetAddressList");
        logWithTime(C8255OooO0o0.OoooOoO(list, "dnsEnd: "));
    }

    public void dnsStart(@NotNull Call call, @NotNull String str) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(str, "domainName");
        logWithTime(C8255OooO0o0.OoooOoO(str, "dnsStart: "));
    }

    public void proxySelectEnd(@NotNull Call call, @NotNull HttpUrl httpUrl, @NotNull List<? extends Proxy> list) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(httpUrl, "url");
        C8255OooO0o0.OooOOO0(list, "proxies");
        logWithTime(C8255OooO0o0.OoooOoO(list, "proxySelectEnd: "));
    }

    public void proxySelectStart(@NotNull Call call, @NotNull HttpUrl httpUrl) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(httpUrl, "url");
        logWithTime(C8255OooO0o0.OoooOoO(httpUrl, "proxySelectStart: "));
    }

    public void requestBodyEnd(@NotNull Call call, long j) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime(C8255OooO0o0.OoooOoO(Long.valueOf(j), "requestBodyEnd: byteCount="));
    }

    public void requestBodyStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("requestBodyStart");
    }

    public void requestFailed(@NotNull Call call, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(iOException, "ioe");
        logWithTime(C8255OooO0o0.OoooOoO(iOException, "requestFailed: "));
    }

    public void requestHeadersEnd(@NotNull Call call, @NotNull Request request) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(request, "request");
        logWithTime("requestHeadersEnd");
    }

    public void requestHeadersStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("requestHeadersStart");
    }

    public void responseBodyEnd(@NotNull Call call, long j) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime(C8255OooO0o0.OoooOoO(Long.valueOf(j), "responseBodyEnd: byteCount="));
    }

    public void responseBodyStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("responseBodyStart");
    }

    public void responseFailed(@NotNull Call call, @NotNull IOException iOException) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(iOException, "ioe");
        logWithTime(C8255OooO0o0.OoooOoO(iOException, "responseFailed: "));
    }

    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, qt.n);
        logWithTime(C8255OooO0o0.OoooOoO(response, "responseHeadersEnd: "));
    }

    public void responseHeadersStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("responseHeadersStart");
    }

    public void satisfactionFailure(@NotNull Call call, @NotNull Response response) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(response, qt.n);
        logWithTime(C8255OooO0o0.OoooOoO(response, "satisfactionFailure: "));
    }

    public void secureConnectEnd(@NotNull Call call, @Nullable Handshake handshake) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime(C8255OooO0o0.OoooOoO(handshake, "secureConnectEnd: "));
    }

    public void secureConnectStart(@NotNull Call call) {
        C8255OooO0o0.OooOOO0(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("secureConnectStart");
    }

    private LoggingEventListener(HttpLoggingInterceptor.Logger logger2) {
        this.logger = logger2;
    }
}
