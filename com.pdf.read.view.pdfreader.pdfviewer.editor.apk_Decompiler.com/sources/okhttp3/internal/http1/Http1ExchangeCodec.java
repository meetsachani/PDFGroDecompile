package okhttp3.internal.http1;

import com.ironsource.qt;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8781OooOOO0;
import oOOO0O0O.oO0oooOO.C8797OooOooO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo0;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Http1ExchangeCodec implements ExchangeCodec {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final long NO_CHUNK_YET = -1;
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    /* access modifiers changed from: private */
    @Nullable
    public final OkHttpClient client;
    @NotNull
    private final RealConnection connection;
    /* access modifiers changed from: private */
    @NotNull
    public final HeadersReader headersReader;
    /* access modifiers changed from: private */
    @NotNull
    public final C8769OooO00o sink;
    /* access modifiers changed from: private */
    @NotNull
    public final C8770OooO0O0 source;
    /* access modifiers changed from: private */
    public int state;
    /* access modifiers changed from: private */
    @Nullable
    public Headers trailers;

    public abstract class AbstractSource implements Oooo000 {
        private boolean closed;
        final /* synthetic */ Http1ExchangeCodec this$0;
        @NotNull
        private final C8781OooOOO0 timeout;

        public AbstractSource(Http1ExchangeCodec http1ExchangeCodec) {
            C8255OooO0o0.OooOOO0(http1ExchangeCodec, "this$0");
            this.this$0 = http1ExchangeCodec;
            this.timeout = new C8781OooOOO0(http1ExchangeCodec.source.timeout());
        }

        public abstract /* synthetic */ void close() throws IOException;

        public final boolean getClosed() {
            return this.closed;
        }

        @NotNull
        public final C8781OooOOO0 getTimeout() {
            return this.timeout;
        }

        public long read(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) {
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
            try {
                return this.this$0.source.read(oyIbF7L6XB, j);
            } catch (IOException e) {
                this.this$0.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
                throw e;
            }
        }

        public final void responseBodyComplete() {
            if (this.this$0.state != 6) {
                if (this.this$0.state == 5) {
                    this.this$0.detachTimeout(this.timeout);
                    this.this$0.state = 6;
                    return;
                }
                throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(this.this$0.state), "state: "));
            }
        }

        public final void setClosed(boolean z) {
            this.closed = z;
        }

        @NotNull
        public Oooo0 timeout() {
            return this.timeout;
        }
    }

    public final class ChunkedSink implements C8797OooOooO {
        private boolean closed;
        final /* synthetic */ Http1ExchangeCodec this$0;
        @NotNull
        private final C8781OooOOO0 timeout;

        public ChunkedSink(Http1ExchangeCodec http1ExchangeCodec) {
            C8255OooO0o0.OooOOO0(http1ExchangeCodec, "this$0");
            this.this$0 = http1ExchangeCodec;
            this.timeout = new C8781OooOOO0(http1ExchangeCodec.sink.timeout());
        }

        public synchronized void close() {
            if (!this.closed) {
                this.closed = true;
                this.this$0.sink.OooOoO("0\r\n\r\n");
                this.this$0.detachTimeout(this.timeout);
                this.this$0.state = 3;
            }
        }

        public synchronized void flush() {
            if (!this.closed) {
                this.this$0.sink.flush();
            }
        }

        @NotNull
        public Oooo0 timeout() {
            return this.timeout;
        }

        public void write(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) {
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
            if (!(!this.closed)) {
                throw new IllegalStateException("closed".toString());
            } else if (j != 0) {
                this.this$0.sink.o0ooOO0(j);
                this.this$0.sink.OooOoO("\r\n");
                this.this$0.sink.write(oyIbF7L6XB, j);
                this.this$0.sink.OooOoO("\r\n");
            }
        }
    }

    public final class ChunkedSource extends AbstractSource {
        private long bytesRemainingInChunk = -1;
        private boolean hasMoreChunks = true;
        final /* synthetic */ Http1ExchangeCodec this$0;
        @NotNull
        private final HttpUrl url;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ChunkedSource(@NotNull Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
            super(http1ExchangeCodec);
            C8255OooO0o0.OooOOO0(http1ExchangeCodec, "this$0");
            C8255OooO0o0.OooOOO0(httpUrl, "url");
            this.this$0 = http1ExchangeCodec;
            this.url = httpUrl;
        }

        private final void readChunkSize() {
            if (this.bytesRemainingInChunk != -1) {
                this.this$0.source.Oooo00o();
            }
            try {
                this.bytesRemainingInChunk = this.this$0.source.o00000oO();
                String obj = OooOO0.o0000ooO(this.this$0.source.Oooo00o()).toString();
                if (this.bytesRemainingInChunk < 0 || (obj.length() > 0 && !C8337OooOOo0.o0ooOOo(obj, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + obj + '\"');
                } else if (this.bytesRemainingInChunk == 0) {
                    this.hasMoreChunks = false;
                    Http1ExchangeCodec http1ExchangeCodec = this.this$0;
                    http1ExchangeCodec.trailers = http1ExchangeCodec.headersReader.readHeaders();
                    OkHttpClient access$getClient$p = this.this$0.client;
                    C8255OooO0o0.OooOO0(access$getClient$p);
                    CookieJar cookieJar = access$getClient$p.cookieJar();
                    HttpUrl httpUrl = this.url;
                    Headers access$getTrailers$p = this.this$0.trailers;
                    C8255OooO0o0.OooOO0(access$getTrailers$p);
                    HttpHeaders.receiveHeaders(cookieJar, httpUrl, access$getTrailers$p);
                    responseBodyComplete();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        public void close() {
            if (!getClosed()) {
                if (this.hasMoreChunks && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    this.this$0.getConnection().noNewExchanges$okhttp();
                    responseBodyComplete();
                }
                setClosed(true);
            }
        }

        public long read(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) {
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Long.valueOf(j), "byteCount < 0: ").toString());
            } else if (!(!getClosed())) {
                throw new IllegalStateException("closed".toString());
            } else if (!this.hasMoreChunks) {
                return -1;
            } else {
                long j2 = this.bytesRemainingInChunk;
                if (j2 == 0 || j2 == -1) {
                    readChunkSize();
                    if (!this.hasMoreChunks) {
                        return -1;
                    }
                }
                long read = super.read(oyIbF7L6XB, Math.min(j, this.bytesRemainingInChunk));
                if (read != -1) {
                    this.bytesRemainingInChunk -= read;
                    return read;
                }
                this.this$0.getConnection().noNewExchanges$okhttp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                responseBodyComplete();
                throw protocolException;
            }
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public final class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;
        final /* synthetic */ Http1ExchangeCodec this$0;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public FixedLengthSource(Http1ExchangeCodec http1ExchangeCodec, long j) {
            super(http1ExchangeCodec);
            C8255OooO0o0.OooOOO0(http1ExchangeCodec, "this$0");
            this.this$0 = http1ExchangeCodec;
            this.bytesRemaining = j;
            if (j == 0) {
                responseBodyComplete();
            }
        }

        public void close() {
            if (!getClosed()) {
                if (this.bytesRemaining != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    this.this$0.getConnection().noNewExchanges$okhttp();
                    responseBodyComplete();
                }
                setClosed(true);
            }
        }

        public long read(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) {
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Long.valueOf(j), "byteCount < 0: ").toString());
            } else if (!getClosed()) {
                long j2 = this.bytesRemaining;
                if (j2 == 0) {
                    return -1;
                }
                long read = super.read(oyIbF7L6XB, Math.min(j2, j));
                if (read != -1) {
                    long j3 = this.bytesRemaining - read;
                    this.bytesRemaining = j3;
                    if (j3 == 0) {
                        responseBodyComplete();
                    }
                    return read;
                }
                this.this$0.getConnection().noNewExchanges$okhttp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                responseBodyComplete();
                throw protocolException;
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }
    }

    public final class KnownLengthSink implements C8797OooOooO {
        private boolean closed;
        final /* synthetic */ Http1ExchangeCodec this$0;
        @NotNull
        private final C8781OooOOO0 timeout;

        public KnownLengthSink(Http1ExchangeCodec http1ExchangeCodec) {
            C8255OooO0o0.OooOOO0(http1ExchangeCodec, "this$0");
            this.this$0 = http1ExchangeCodec;
            this.timeout = new C8781OooOOO0(http1ExchangeCodec.sink.timeout());
        }

        public void close() {
            if (!this.closed) {
                this.closed = true;
                this.this$0.detachTimeout(this.timeout);
                this.this$0.state = 3;
            }
        }

        public void flush() {
            if (!this.closed) {
                this.this$0.sink.flush();
            }
        }

        @NotNull
        public Oooo0 timeout() {
            return this.timeout;
        }

        public void write(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) {
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
            if (!this.closed) {
                Util.checkOffsetAndCount(oyIbF7L6XB.o000oOoO(), 0, j);
                this.this$0.sink.write(oyIbF7L6XB, j);
                return;
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    public final class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;
        final /* synthetic */ Http1ExchangeCodec this$0;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public UnknownLengthSource(Http1ExchangeCodec http1ExchangeCodec) {
            super(http1ExchangeCodec);
            C8255OooO0o0.OooOOO0(http1ExchangeCodec, "this$0");
            this.this$0 = http1ExchangeCodec;
        }

        public void close() {
            if (!getClosed()) {
                if (!this.inputExhausted) {
                    responseBodyComplete();
                }
                setClosed(true);
            }
        }

        public long read(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) {
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Long.valueOf(j), "byteCount < 0: ").toString());
            } else if (!(!getClosed())) {
                throw new IllegalStateException("closed".toString());
            } else if (this.inputExhausted) {
                return -1;
            } else {
                long read = super.read(oyIbF7L6XB, j);
                if (read != -1) {
                    return read;
                }
                this.inputExhausted = true;
                responseBodyComplete();
                return -1;
            }
        }
    }

    public Http1ExchangeCodec(@Nullable OkHttpClient okHttpClient, @NotNull RealConnection realConnection, @NotNull C8770OooO0O0 oooO0O0, @NotNull C8769OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(realConnection, "connection");
        C8255OooO0o0.OooOOO0(oooO0O0, "source");
        C8255OooO0o0.OooOOO0(oooO00o, "sink");
        this.client = okHttpClient;
        this.connection = realConnection;
        this.source = oooO0O0;
        this.sink = oooO00o;
        this.headersReader = new HeadersReader(oooO0O0);
    }

    /* access modifiers changed from: private */
    public final void detachTimeout(C8781OooOOO0 oooOOO0) {
        Oooo0 HISPj7KHQ7 = oooOOO0.HISPj7KHQ7();
        oooOOO0.Wja3o2vx62(Oooo0.NONE);
        HISPj7KHQ7.clearDeadline();
        HISPj7KHQ7.clearTimeout();
    }

    private final boolean isChunked(Response response) {
        return "chunked".equalsIgnoreCase(Response.header$default(response, "Transfer-Encoding", (String) null, 2, (Object) null));
    }

    private final C8797OooOooO newChunkedSink() {
        int i = this.state;
        if (i == 1) {
            this.state = 2;
            return new ChunkedSink(this);
        }
        throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "state: ").toString());
    }

    private final Oooo000 newChunkedSource(HttpUrl httpUrl) {
        int i = this.state;
        if (i == 4) {
            this.state = 5;
            return new ChunkedSource(this, httpUrl);
        }
        throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "state: ").toString());
    }

    private final Oooo000 newFixedLengthSource(long j) {
        int i = this.state;
        if (i == 4) {
            this.state = 5;
            return new FixedLengthSource(this, j);
        }
        throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "state: ").toString());
    }

    private final C8797OooOooO newKnownLengthSink() {
        int i = this.state;
        if (i == 1) {
            this.state = 2;
            return new KnownLengthSink(this);
        }
        throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "state: ").toString());
    }

    private final Oooo000 newUnknownLengthSource() {
        int i = this.state;
        if (i == 4) {
            this.state = 5;
            getConnection().noNewExchanges$okhttp();
            return new UnknownLengthSource(this);
        }
        throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "state: ").toString());
    }

    public void cancel() {
        getConnection().cancel();
    }

    @NotNull
    public C8797OooOooO createRequestBody(@NotNull Request request, long j) {
        C8255OooO0o0.OooOOO0(request, "request");
        if (request.body() != null && request.body().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        } else if (isChunked(request)) {
            return newChunkedSink();
        } else {
            if (j != -1) {
                return newKnownLengthSink();
            }
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    public void finishRequest() {
        this.sink.flush();
    }

    public void flushRequest() {
        this.sink.flush();
    }

    @NotNull
    public RealConnection getConnection() {
        return this.connection;
    }

    public final boolean isClosed() {
        return this.state == 6;
    }

    @NotNull
    public Oooo000 openResponseBodySource(@NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, qt.n);
        if (!HttpHeaders.promisesBody(response)) {
            return newFixedLengthSource(0);
        }
        if (isChunked(response)) {
            return newChunkedSource(response.request().url());
        }
        long headersContentLength = Util.headersContentLength(response);
        return headersContentLength != -1 ? newFixedLengthSource(headersContentLength) : newUnknownLengthSource();
    }

    @Nullable
    public Response.Builder readResponseHeaders(boolean z) {
        int i = this.state;
        if (i == 1 || i == 2 || i == 3) {
            try {
                StatusLine parse = StatusLine.Companion.parse(this.headersReader.readLine());
                Response.Builder headers = new Response.Builder().protocol(parse.protocol).code(parse.code).message(parse.message).headers(this.headersReader.readHeaders());
                if (z && parse.code == 100) {
                    return null;
                }
                int i2 = parse.code;
                if (i2 == 100) {
                    this.state = 3;
                    return headers;
                } else if (102 > i2 || i2 >= 200) {
                    this.state = 4;
                    return headers;
                } else {
                    this.state = 3;
                    return headers;
                }
            } catch (EOFException e) {
                throw new IOException(C8255OooO0o0.OoooOoO(getConnection().route().address().url().redact(), "unexpected end of stream on "), e);
            }
        } else {
            throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "state: ").toString());
        }
    }

    public long reportedContentLength(@NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, qt.n);
        if (!HttpHeaders.promisesBody(response)) {
            return 0;
        }
        if (isChunked(response)) {
            return -1;
        }
        return Util.headersContentLength(response);
    }

    public final void skipConnectBody(@NotNull Response response) {
        C8255OooO0o0.OooOOO0(response, qt.n);
        long headersContentLength = Util.headersContentLength(response);
        if (headersContentLength != -1) {
            Oooo000 newFixedLengthSource = newFixedLengthSource(headersContentLength);
            Util.skipAll(newFixedLengthSource, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            newFixedLengthSource.close();
        }
    }

    @NotNull
    public Headers trailers() {
        if (this.state == 6) {
            Headers headers = this.trailers;
            return headers == null ? Util.EMPTY_HEADERS : headers;
        }
        throw new IllegalStateException("too early; can't read the trailers yet".toString());
    }

    public final void writeRequest(@NotNull Headers headers, @NotNull String str) {
        C8255OooO0o0.OooOOO0(headers, "headers");
        C8255OooO0o0.OooOOO0(str, "requestLine");
        int i = this.state;
        if (i == 0) {
            this.sink.OooOoO(str).OooOoO("\r\n");
            int size = headers.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.sink.OooOoO(headers.name(i2)).OooOoO(": ").OooOoO(headers.value(i2)).OooOoO("\r\n");
            }
            this.sink.OooOoO("\r\n");
            this.state = 1;
            return;
        }
        throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "state: ").toString());
    }

    public void writeRequestHeaders(@NotNull Request request) {
        C8255OooO0o0.OooOOO0(request, "request");
        RequestLine requestLine = RequestLine.INSTANCE;
        Proxy.Type type = getConnection().route().proxy().type();
        C8255OooO0o0.OooOO0o(type, "connection.route().proxy.type()");
        writeRequest(request.headers(), requestLine.get(request, type));
    }

    private final boolean isChunked(Request request) {
        return "chunked".equalsIgnoreCase(request.header("Transfer-Encoding"));
    }
}
