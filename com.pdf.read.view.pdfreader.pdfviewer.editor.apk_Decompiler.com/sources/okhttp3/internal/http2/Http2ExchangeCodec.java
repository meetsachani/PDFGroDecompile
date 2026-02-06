package okhttp3.internal.http2;

import com.ironsource.d9;
import com.ironsource.qt;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8797OooOooO;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Http2ExchangeCodec implements ExchangeCodec {
    @NotNull
    private static final String CONNECTION = "connection";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String ENCODING = "encoding";
    @NotNull
    private static final String HOST = "host";
    /* access modifiers changed from: private */
    @NotNull
    public static final List<String> HTTP_2_SKIPPED_REQUEST_HEADERS = Util.immutableListOf(CONNECTION, HOST, KEEP_ALIVE, PROXY_CONNECTION, TE, TRANSFER_ENCODING, ENCODING, UPGRADE, Header.TARGET_METHOD_UTF8, Header.TARGET_PATH_UTF8, Header.TARGET_SCHEME_UTF8, Header.TARGET_AUTHORITY_UTF8);
    /* access modifiers changed from: private */
    @NotNull
    public static final List<String> HTTP_2_SKIPPED_RESPONSE_HEADERS = Util.immutableListOf(CONNECTION, HOST, KEEP_ALIVE, PROXY_CONNECTION, TE, TRANSFER_ENCODING, ENCODING, UPGRADE);
    @NotNull
    private static final String KEEP_ALIVE = "keep-alive";
    @NotNull
    private static final String PROXY_CONNECTION = "proxy-connection";
    @NotNull
    private static final String TE = "te";
    @NotNull
    private static final String TRANSFER_ENCODING = "transfer-encoding";
    @NotNull
    private static final String UPGRADE = "upgrade";
    private volatile boolean canceled;
    @NotNull
    private final RealInterceptorChain chain;
    @NotNull
    private final RealConnection connection;
    @NotNull
    private final Http2Connection http2Connection;
    @NotNull
    private final Protocol protocol;
    @Nullable
    private volatile Http2Stream stream;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final List<Header> http2HeadersList(@NotNull Request request) {
            C8255OooO0o0.OooOOO0(request, "request");
            Headers headers = request.headers();
            ArrayList arrayList = new ArrayList(headers.size() + 4);
            arrayList.add(new Header(Header.TARGET_METHOD, request.method()));
            arrayList.add(new Header(Header.TARGET_PATH, RequestLine.INSTANCE.requestPath(request.url())));
            String header = request.header("Host");
            if (header != null) {
                arrayList.add(new Header(Header.TARGET_AUTHORITY, header));
            }
            arrayList.add(new Header(Header.TARGET_SCHEME, request.url().scheme()));
            int size = headers.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String name = headers.name(i);
                Locale locale = Locale.US;
                String OooO0o = OooOOO0.OooO0o(locale, "US", name, locale, "this as java.lang.String).toLowerCase(locale)");
                if (!Http2ExchangeCodec.HTTP_2_SKIPPED_REQUEST_HEADERS.contains(OooO0o) || (OooO0o.equals(Http2ExchangeCodec.TE) && C8255OooO0o0.OooO0o(headers.value(i), "trailers"))) {
                    arrayList.add(new Header(OooO0o, headers.value(i)));
                }
                i = i2;
            }
            return arrayList;
        }

        @NotNull
        public final Response.Builder readHttp2HeadersList(@NotNull Headers headers, @NotNull Protocol protocol) {
            C8255OooO0o0.OooOOO0(headers, "headerBlock");
            C8255OooO0o0.OooOOO0(protocol, d9.i.C);
            Headers.Builder builder = new Headers.Builder();
            int size = headers.size();
            StatusLine statusLine = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String name = headers.name(i);
                String value = headers.value(i);
                if (C8255OooO0o0.OooO0o(name, Header.RESPONSE_STATUS_UTF8)) {
                    statusLine = StatusLine.Companion.parse(C8255OooO0o0.OoooOoO(value, "HTTP/1.1 "));
                } else if (!Http2ExchangeCodec.HTTP_2_SKIPPED_RESPONSE_HEADERS.contains(name)) {
                    builder.addLenient$okhttp(name, value);
                }
                i = i2;
            }
            if (statusLine != null) {
                return new Response.Builder().protocol(protocol).code(statusLine.code).message(statusLine.message).headers(builder.build());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public Http2ExchangeCodec(@NotNull OkHttpClient okHttpClient, @NotNull RealConnection realConnection, @NotNull RealInterceptorChain realInterceptorChain, @NotNull Http2Connection http2Connection2) {
        C8255OooO0o0.OooOOO0(okHttpClient, "client");
        C8255OooO0o0.OooOOO0(realConnection, CONNECTION);
        C8255OooO0o0.OooOOO0(realInterceptorChain, "chain");
        C8255OooO0o0.OooOOO0(http2Connection2, "http2Connection");
        this.connection = realConnection;
        this.chain = realInterceptorChain;
        this.http2Connection = http2Connection2;
        List<Protocol> protocols = okHttpClient.protocols();
        Protocol protocol2 = Protocol.H2_PRIOR_KNOWLEDGE;
        this.protocol = !protocols.contains(protocol2) ? Protocol.HTTP_2 : protocol2;
    }

    public void cancel() {
        this.canceled = true;
        Http2Stream http2Stream = this.stream;
        if (http2Stream != null) {
            http2Stream.closeLater(ErrorCode.CANCEL);
        }
    }

    @NotNull
    public C8797OooOooO createRequestBody(@NotNull Request request, long j) {
        C8255OooO0o0.OooOOO0(request, "request");
        Http2Stream http2Stream = this.stream;
        C8255OooO0o0.OooOO0(http2Stream);
        return http2Stream.getSink();
    }

    public void finishRequest() {
        Http2Stream http2Stream = this.stream;
        C8255OooO0o0.OooOO0(http2Stream);
        http2Stream.getSink().close();
    }

    public void flushRequest() {
        this.http2Connection.flush();
    }

    @NotNull
    public RealConnection getConnection() {
        return this.connection;
    }

    @NotNull
    public Oooo000 openResponseBodySource(@NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, qt.n);
        Http2Stream http2Stream = this.stream;
        C8255OooO0o0.OooOO0(http2Stream);
        return http2Stream.getSource$okhttp();
    }

    @Nullable
    public Response.Builder readResponseHeaders(boolean z) {
        Http2Stream http2Stream = this.stream;
        if (http2Stream != null) {
            Response.Builder readHttp2HeadersList = Companion.readHttp2HeadersList(http2Stream.takeHeaders(), this.protocol);
            if (!z || readHttp2HeadersList.getCode$okhttp() != 100) {
                return readHttp2HeadersList;
            }
            return null;
        }
        throw new IOException("stream wasn't created");
    }

    public long reportedContentLength(@NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, qt.n);
        if (!HttpHeaders.promisesBody(response)) {
            return 0;
        }
        return Util.headersContentLength(response);
    }

    @NotNull
    public Headers trailers() {
        Http2Stream http2Stream = this.stream;
        C8255OooO0o0.OooOO0(http2Stream);
        return http2Stream.trailers();
    }

    public void writeRequestHeaders(@NotNull Request request) {
        C8255OooO0o0.OooOOO0(request, "request");
        if (this.stream == null) {
            this.stream = this.http2Connection.newStream(Companion.http2HeadersList(request), request.body() != null);
            if (!this.canceled) {
                Http2Stream http2Stream = this.stream;
                C8255OooO0o0.OooOO0(http2Stream);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                http2Stream.readTimeout().timeout((long) this.chain.getReadTimeoutMillis$okhttp(), timeUnit);
                Http2Stream http2Stream2 = this.stream;
                C8255OooO0o0.OooOO0(http2Stream2);
                http2Stream2.writeTimeout().timeout((long) this.chain.getWriteTimeoutMillis$okhttp(), timeUnit);
                return;
            }
            Http2Stream http2Stream3 = this.stream;
            C8255OooO0o0.OooOO0(http2Stream3);
            http2Stream3.closeLater(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
    }
}
