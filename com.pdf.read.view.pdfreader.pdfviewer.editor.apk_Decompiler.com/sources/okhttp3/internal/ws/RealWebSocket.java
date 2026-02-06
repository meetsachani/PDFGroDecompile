package okhttp3.internal.ws;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.ko;
import com.ironsource.qt;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.ws.WebSocketReader;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {
    private static final long CANCEL_AFTER_CLOSE_MILLIS = 60000;
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final long DEFAULT_MINIMUM_DEFLATE_SIZE = 1024;
    private static final long MAX_QUEUE_SIZE = 16777216;
    @NotNull
    private static final List<Protocol> ONLY_HTTP1 = C8368OooOo0o.Oooo0o0(Protocol.HTTP_1_1);
    private boolean awaitingPong;
    @Nullable
    private Call call;
    private boolean enqueuedClose;
    /* access modifiers changed from: private */
    @Nullable
    public WebSocketExtensions extensions;
    private boolean failed;
    @NotNull
    private final String key;
    @NotNull
    private final WebSocketListener listener;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayDeque<Object> messageAndCloseQueue = new ArrayDeque<>();
    private long minimumDeflateSize;
    /* access modifiers changed from: private */
    @Nullable
    public String name;
    @NotNull
    private final Request originalRequest;
    private final long pingIntervalMillis;
    @NotNull
    private final ArrayDeque<ByteString> pongQueue = new ArrayDeque<>();
    private long queueSize;
    @NotNull
    private final Random random;
    @Nullable
    private WebSocketReader reader;
    private int receivedCloseCode = -1;
    @Nullable
    private String receivedCloseReason;
    private int receivedPingCount;
    private int receivedPongCount;
    private int sentPingCount;
    @Nullable
    private Streams streams;
    @NotNull
    private TaskQueue taskQueue;
    @Nullable
    private WebSocketWriter writer;
    @Nullable
    private Task writerTask;

    public static final class Close {
        private final long cancelAfterCloseMillis;
        private final int code;
        @Nullable
        private final ByteString reason;

        public Close(int i, @Nullable ByteString byteString, long j) {
            this.code = i;
            this.reason = byteString;
            this.cancelAfterCloseMillis = j;
        }

        public final long getCancelAfterCloseMillis() {
            return this.cancelAfterCloseMillis;
        }

        public final int getCode() {
            return this.code;
        }

        @Nullable
        public final ByteString getReason() {
            return this.reason;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class Message {
        @NotNull
        private final ByteString data;
        private final int formatOpcode;

        public Message(int i, @NotNull ByteString byteString) {
            C8255OooO0o0.OooOOO0(byteString, "data");
            this.formatOpcode = i;
            this.data = byteString;
        }

        @NotNull
        public final ByteString getData() {
            return this.data;
        }

        public final int getFormatOpcode() {
            return this.formatOpcode;
        }
    }

    public static abstract class Streams implements Closeable {
        private final boolean client;
        @NotNull
        private final C8769OooO00o sink;
        @NotNull
        private final C8770OooO0O0 source;

        public Streams(boolean z, @NotNull C8770OooO0O0 oooO0O0, @NotNull C8769OooO00o oooO00o) {
            C8255OooO0o0.OooOOO0(oooO0O0, "source");
            C8255OooO0o0.OooOOO0(oooO00o, "sink");
            this.client = z;
            this.source = oooO0O0;
            this.sink = oooO00o;
        }

        public final boolean getClient() {
            return this.client;
        }

        @NotNull
        public final C8769OooO00o getSink() {
            return this.sink;
        }

        @NotNull
        public final C8770OooO0O0 getSource() {
            return this.source;
        }
    }

    public final class WriterTask extends Task {
        final /* synthetic */ RealWebSocket this$0;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public WriterTask(RealWebSocket realWebSocket) {
            super(C8255OooO0o0.OoooOoO(" writer", realWebSocket.name), false, 2, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(realWebSocket, "this$0");
            this.this$0 = realWebSocket;
        }

        public long runOnce() {
            try {
                return this.this$0.writeOneFrame$okhttp() ? 0 : -1;
            } catch (IOException e) {
                this.this$0.failWebSocket(e, (Response) null);
                return -1;
            }
        }
    }

    public RealWebSocket(@NotNull TaskRunner taskRunner, @NotNull Request request, @NotNull WebSocketListener webSocketListener, @NotNull Random random2, long j, @Nullable WebSocketExtensions webSocketExtensions, long j2) {
        C8255OooO0o0.OooOOO0(taskRunner, "taskRunner");
        C8255OooO0o0.OooOOO0(request, "originalRequest");
        C8255OooO0o0.OooOOO0(webSocketListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C8255OooO0o0.OooOOO0(random2, "random");
        this.originalRequest = request;
        this.listener = webSocketListener;
        this.random = random2;
        this.pingIntervalMillis = j;
        this.extensions = webSocketExtensions;
        this.minimumDeflateSize = j2;
        this.taskQueue = taskRunner.newQueue();
        if (ko.a.equals(request.method())) {
            C8771OooO0OO oooO0OO = ByteString.Companion;
            byte[] bArr = new byte[16];
            random2.nextBytes(bArr);
            Unit unit = Unit.INSTANCE;
            this.key = C8771OooO0OO.DxDJysLV5r(oooO0OO, bArr).base64();
            return;
        }
        throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(request.method(), "Request must be GET: ").toString());
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* access modifiers changed from: private */
    public final boolean isValid(WebSocketExtensions webSocketExtensions) {
        if (!webSocketExtensions.unknownValues && webSocketExtensions.clientMaxWindowBits == null) {
            return webSocketExtensions.serverMaxWindowBits == null || new C8301R7N8DF4OVS(8, 15, 1).SJowARcXwM(webSocketExtensions.serverMaxWindowBits.intValue());
        }
        return false;
    }

    private final void runWriter() {
        if (!Util.assertionsEnabled || Thread.holdsLock(this)) {
            Task task = this.writerTask;
            if (task != null) {
                TaskQueue.schedule$default(this.taskQueue, task, 0, 2, (Object) null);
                return;
            }
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    public final void awaitTermination(long j, @NotNull TimeUnit timeUnit) throws InterruptedException {
        C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
        this.taskQueue.idleLatch().await(j, timeUnit);
    }

    public void cancel() {
        Call call2 = this.call;
        C8255OooO0o0.OooOO0(call2);
        call2.cancel();
    }

    public final void checkUpgradeSuccess$okhttp(@NotNull Response response, @Nullable Exchange exchange) throws IOException {
        C8255OooO0o0.OooOOO0(response, qt.n);
        if (response.code() == 101) {
            String header$default = Response.header$default(response, "Connection", (String) null, 2, (Object) null);
            if ("Upgrade".equalsIgnoreCase(header$default)) {
                String header$default2 = Response.header$default(response, "Upgrade", (String) null, 2, (Object) null);
                if ("websocket".equalsIgnoreCase(header$default2)) {
                    String header$default3 = Response.header$default(response, "Sec-WebSocket-Accept", (String) null, 2, (Object) null);
                    C8771OooO0OO oooO0OO = ByteString.Companion;
                    String OoooOoO = C8255OooO0o0.OoooOoO(WebSocketProtocol.ACCEPT_MAGIC, this.key);
                    oooO0OO.getClass();
                    String base64 = C8771OooO0OO.eyd3OXAZgV(OoooOoO).sha1().base64();
                    if (!C8255OooO0o0.OooO0o(base64, header$default3)) {
                        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + base64 + "' but was '" + header$default3 + '\'');
                    } else if (exchange == null) {
                        throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
                    }
                } else {
                    throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + header$default2 + '\'');
                }
            } else {
                throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + header$default + '\'');
            }
        } else {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.code() + ' ' + response.message() + '\'');
        }
    }

    public boolean close(int i, @Nullable String str) {
        return close(i, str, 60000);
    }

    public final void connect(@NotNull OkHttpClient okHttpClient) {
        C8255OooO0o0.OooOOO0(okHttpClient, "client");
        if (this.originalRequest.header("Sec-WebSocket-Extensions") != null) {
            failWebSocket(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), (Response) null);
            return;
        }
        OkHttpClient build = okHttpClient.newBuilder().eventListener(EventListener.NONE).protocols(ONLY_HTTP1).build();
        Request build2 = this.originalRequest.newBuilder().header("Upgrade", "websocket").header("Connection", "Upgrade").header("Sec-WebSocket-Key", this.key).header("Sec-WebSocket-Version", "13").header("Sec-WebSocket-Extensions", "permessage-deflate").build();
        RealCall realCall = new RealCall(build, build2, true);
        this.call = realCall;
        realCall.enqueue(new RealWebSocket$connect$1(this, build2));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r4.listener.onFailure(r4, r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003c, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003d, code lost:
        if (r0 != null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0040, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0043, code lost:
        if (r2 != null) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0046, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0049, code lost:
        if (r3 != null) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004c, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004f, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void failWebSocket(@org.jetbrains.annotations.NotNull java.lang.Exception r5, @org.jetbrains.annotations.Nullable okhttp3.Response r6) {
        /*
            r4 = this;
            java.lang.String r0 = "e"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            monitor-enter(r4)
            boolean r0 = r4.failed     // Catch:{ all -> 0x0050 }
            if (r0 == 0) goto L_0x000c
            monitor-exit(r4)
            return
        L_0x000c:
            r0 = 1
            r4.failed = r0     // Catch:{ all -> 0x0050 }
            okhttp3.internal.ws.RealWebSocket$Streams r0 = r4.streams     // Catch:{ all -> 0x0050 }
            r1 = 0
            r4.streams = r1     // Catch:{ all -> 0x0050 }
            okhttp3.internal.ws.WebSocketReader r2 = r4.reader     // Catch:{ all -> 0x0050 }
            r4.reader = r1     // Catch:{ all -> 0x0050 }
            okhttp3.internal.ws.WebSocketWriter r3 = r4.writer     // Catch:{ all -> 0x0050 }
            r4.writer = r1     // Catch:{ all -> 0x0050 }
            okhttp3.internal.concurrent.TaskQueue r1 = r4.taskQueue     // Catch:{ all -> 0x0050 }
            r1.shutdown()     // Catch:{ all -> 0x0050 }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0050 }
            monitor-exit(r4)
            okhttp3.WebSocketListener r1 = r4.listener     // Catch:{ all -> 0x003c }
            r1.onFailure(r4, r5, r6)     // Catch:{ all -> 0x003c }
            if (r0 != 0) goto L_0x002c
            goto L_0x002f
        L_0x002c:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r0)
        L_0x002f:
            if (r2 != 0) goto L_0x0032
            goto L_0x0035
        L_0x0032:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r2)
        L_0x0035:
            if (r3 != 0) goto L_0x0038
            goto L_0x003b
        L_0x0038:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r3)
        L_0x003b:
            return
        L_0x003c:
            r5 = move-exception
            if (r0 != 0) goto L_0x0040
            goto L_0x0043
        L_0x0040:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r0)
        L_0x0043:
            if (r2 != 0) goto L_0x0046
            goto L_0x0049
        L_0x0046:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r2)
        L_0x0049:
            if (r3 != 0) goto L_0x004c
            goto L_0x004f
        L_0x004c:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r3)
        L_0x004f:
            throw r5
        L_0x0050:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.failWebSocket(java.lang.Exception, okhttp3.Response):void");
    }

    @NotNull
    public final WebSocketListener getListener$okhttp() {
        return this.listener;
    }

    public final void initReaderAndWriter(@NotNull String str, @NotNull Streams streams2) throws IOException {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(streams2, "streams");
        WebSocketExtensions webSocketExtensions = this.extensions;
        C8255OooO0o0.OooOO0(webSocketExtensions);
        synchronized (this) {
            try {
                this.name = str;
                this.streams = streams2;
                this.writer = new WebSocketWriter(streams2.getClient(), streams2.getSink(), this.random, webSocketExtensions.perMessageDeflate, webSocketExtensions.noContextTakeover(streams2.getClient()), this.minimumDeflateSize);
                this.writerTask = new WriterTask(this);
                long j = this.pingIntervalMillis;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.taskQueue.schedule(new RealWebSocket$initReaderAndWriter$lambda3$$inlined$schedule$1(C8255OooO0o0.OoooOoO(" ping", str), this, nanos), nanos);
                }
                if (!this.messageAndCloseQueue.isEmpty()) {
                    runWriter();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.reader = new WebSocketReader(streams2.getClient(), streams2.getSource(), this, webSocketExtensions.perMessageDeflate, webSocketExtensions.noContextTakeover(!streams2.getClient()));
    }

    public final void loopReader() throws IOException {
        while (this.receivedCloseCode == -1) {
            WebSocketReader webSocketReader = this.reader;
            C8255OooO0o0.OooOO0(webSocketReader);
            webSocketReader.processNextFrame();
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [okhttp3.internal.ws.WebSocketWriter, okhttp3.internal.ws.WebSocketReader, okhttp3.internal.ws.RealWebSocket$Streams] */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onReadClose(int r5, @org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "reason"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            r0 = -1
            if (r5 == r0) goto L_0x007b
            monitor-enter(r4)
            int r1 = r4.receivedCloseCode     // Catch:{ all -> 0x0031 }
            if (r1 != r0) goto L_0x006d
            r4.receivedCloseCode = r5     // Catch:{ all -> 0x0031 }
            r4.receivedCloseReason = r6     // Catch:{ all -> 0x0031 }
            boolean r0 = r4.enqueuedClose     // Catch:{ all -> 0x0031 }
            r1 = 0
            if (r0 == 0) goto L_0x0033
            java.util.ArrayDeque<java.lang.Object> r0 = r4.messageAndCloseQueue     // Catch:{ all -> 0x0031 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x0033
            okhttp3.internal.ws.RealWebSocket$Streams r0 = r4.streams     // Catch:{ all -> 0x0031 }
            r4.streams = r1     // Catch:{ all -> 0x0031 }
            okhttp3.internal.ws.WebSocketReader r2 = r4.reader     // Catch:{ all -> 0x0031 }
            r4.reader = r1     // Catch:{ all -> 0x0031 }
            okhttp3.internal.ws.WebSocketWriter r3 = r4.writer     // Catch:{ all -> 0x0031 }
            r4.writer = r1     // Catch:{ all -> 0x0031 }
            okhttp3.internal.concurrent.TaskQueue r1 = r4.taskQueue     // Catch:{ all -> 0x0031 }
            r1.shutdown()     // Catch:{ all -> 0x0031 }
            r1 = r0
            goto L_0x0035
        L_0x0031:
            r5 = move-exception
            goto L_0x0079
        L_0x0033:
            r2 = r1
            r3 = r2
        L_0x0035:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0031 }
            monitor-exit(r4)
            okhttp3.WebSocketListener r0 = r4.listener     // Catch:{ all -> 0x0045 }
            r0.onClosing(r4, r5, r6)     // Catch:{ all -> 0x0045 }
            if (r1 == 0) goto L_0x0047
            okhttp3.WebSocketListener r0 = r4.listener     // Catch:{ all -> 0x0045 }
            r0.onClosed(r4, r5, r6)     // Catch:{ all -> 0x0045 }
            goto L_0x0047
        L_0x0045:
            r5 = move-exception
            goto L_0x005a
        L_0x0047:
            if (r1 != 0) goto L_0x004a
            goto L_0x004d
        L_0x004a:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r1)
        L_0x004d:
            if (r2 != 0) goto L_0x0050
            goto L_0x0053
        L_0x0050:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r2)
        L_0x0053:
            if (r3 != 0) goto L_0x0056
            goto L_0x0059
        L_0x0056:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r3)
        L_0x0059:
            return
        L_0x005a:
            if (r1 != 0) goto L_0x005d
            goto L_0x0060
        L_0x005d:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r1)
        L_0x0060:
            if (r2 != 0) goto L_0x0063
            goto L_0x0066
        L_0x0063:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r2)
        L_0x0066:
            if (r3 != 0) goto L_0x0069
            goto L_0x006c
        L_0x0069:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r3)
        L_0x006c:
            throw r5
        L_0x006d:
            java.lang.String r5 = "already closed"
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0031 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0031 }
            r6.<init>(r5)     // Catch:{ all -> 0x0031 }
            throw r6     // Catch:{ all -> 0x0031 }
        L_0x0079:
            monitor-exit(r4)
            throw r5
        L_0x007b:
            java.lang.String r5 = "Failed requirement."
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.onReadClose(int, java.lang.String):void");
    }

    public void onReadMessage(@NotNull String str) throws IOException {
        C8255OooO0o0.OooOOO0(str, "text");
        this.listener.onMessage((WebSocket) this, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void onReadPing(@org.jetbrains.annotations.NotNull okio.ByteString r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "payload"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)     // Catch:{ all -> 0x0017 }
            boolean r0 = r1.failed     // Catch:{ all -> 0x0017 }
            if (r0 != 0) goto L_0x0029
            boolean r0 = r1.enqueuedClose     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x0019
            java.util.ArrayDeque<java.lang.Object> r0 = r1.messageAndCloseQueue     // Catch:{ all -> 0x0017 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x0019
            goto L_0x0029
        L_0x0017:
            r2 = move-exception
            goto L_0x002b
        L_0x0019:
            java.util.ArrayDeque<okio.ByteString> r0 = r1.pongQueue     // Catch:{ all -> 0x0017 }
            r0.add(r2)     // Catch:{ all -> 0x0017 }
            r1.runWriter()     // Catch:{ all -> 0x0017 }
            int r2 = r1.receivedPingCount     // Catch:{ all -> 0x0017 }
            int r2 = r2 + 1
            r1.receivedPingCount = r2     // Catch:{ all -> 0x0017 }
            monitor-exit(r1)
            return
        L_0x0029:
            monitor-exit(r1)
            return
        L_0x002b:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.onReadPing(okio.ByteString):void");
    }

    public synchronized void onReadPong(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "payload");
        this.receivedPongCount++;
        this.awaitingPong = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0025, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean pong(@org.jetbrains.annotations.NotNull okio.ByteString r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "payload"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)     // Catch:{ all -> 0x0017 }
            boolean r0 = r1.failed     // Catch:{ all -> 0x0017 }
            if (r0 != 0) goto L_0x0024
            boolean r0 = r1.enqueuedClose     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x0019
            java.util.ArrayDeque<java.lang.Object> r0 = r1.messageAndCloseQueue     // Catch:{ all -> 0x0017 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x0019
            goto L_0x0024
        L_0x0017:
            r2 = move-exception
            goto L_0x0027
        L_0x0019:
            java.util.ArrayDeque<okio.ByteString> r0 = r1.pongQueue     // Catch:{ all -> 0x0017 }
            r0.add(r2)     // Catch:{ all -> 0x0017 }
            r1.runWriter()     // Catch:{ all -> 0x0017 }
            monitor-exit(r1)
            r2 = 1
            return r2
        L_0x0024:
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x0027:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.pong(okio.ByteString):boolean");
    }

    public final boolean processNextFrame() throws IOException {
        try {
            WebSocketReader webSocketReader = this.reader;
            C8255OooO0o0.OooOO0(webSocketReader);
            webSocketReader.processNextFrame();
            return this.receivedCloseCode == -1;
        } catch (Exception e) {
            failWebSocket(e, (Response) null);
            return false;
        }
    }

    public synchronized long queueSize() {
        return this.queueSize;
    }

    public final synchronized int receivedPingCount() {
        return this.receivedPingCount;
    }

    public final synchronized int receivedPongCount() {
        return this.receivedPongCount;
    }

    @NotNull
    public Request request() {
        return this.originalRequest;
    }

    public boolean send(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "text");
        ByteString.Companion.getClass();
        return send(C8771OooO0OO.eyd3OXAZgV(str), 1);
    }

    public final synchronized int sentPingCount() {
        return this.sentPingCount;
    }

    public final void tearDown() throws InterruptedException {
        this.taskQueue.shutdown();
        this.taskQueue.idleLatch().await(10, TimeUnit.SECONDS);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0070, code lost:
        if (r2 == null) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
        r0.writePong(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007f, code lost:
        if ((r4 instanceof okhttp3.internal.ws.RealWebSocket.Message) == false) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0081, code lost:
        r4 = (okhttp3.internal.ws.RealWebSocket.Message) r4;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
        r0.writeMessageFrame(r4.getFormatOpcode(), r4.getData());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0091, code lost:
        monitor-enter(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r12.queueSize -= (long) r4.getData().size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        monitor-exit(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a7, code lost:
        if ((r4 instanceof okhttp3.internal.ws.RealWebSocket.Close) == false) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00a9, code lost:
        r4 = (okhttp3.internal.ws.RealWebSocket.Close) r4;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
        r0.writeClose(r4.getCode(), r4.getReason());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b9, code lost:
        if (r5 == null) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00bb, code lost:
        r0 = r12.listener;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7);
        r0.onClosed(r12, r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c3, code lost:
        if (r5 != null) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00c6, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00c9, code lost:
        if (r8 != null) goto L_0x00cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00cc, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00cf, code lost:
        if (r9 != null) goto L_0x00d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00d2, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00d5, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00db, code lost:
        throw new java.lang.AssertionError();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00dc, code lost:
        if (r5 != null) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00df, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00e2, code lost:
        if (r8 != null) goto L_0x00e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00e5, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00e8, code lost:
        if (r9 != null) goto L_0x00eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00eb, code lost:
        okhttp3.internal.Util.closeQuietly((java.io.Closeable) r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00ee, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean writeOneFrame$okhttp() throws java.io.IOException {
        /*
            r12 = this;
            monitor-enter(r12)
            boolean r0 = r12.failed     // Catch:{ all -> 0x0038 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r12)
            return r1
        L_0x0008:
            okhttp3.internal.ws.WebSocketWriter r0 = r12.writer     // Catch:{ all -> 0x0038 }
            java.util.ArrayDeque<okio.ByteString> r2 = r12.pongQueue     // Catch:{ all -> 0x0038 }
            java.lang.Object r2 = r2.poll()     // Catch:{ all -> 0x0038 }
            r3 = 1
            r4 = 0
            r5 = -1
            if (r2 != 0) goto L_0x0068
            java.util.ArrayDeque<java.lang.Object> r6 = r12.messageAndCloseQueue     // Catch:{ all -> 0x0038 }
            java.lang.Object r6 = r6.poll()     // Catch:{ all -> 0x0038 }
            boolean r7 = r6 instanceof okhttp3.internal.ws.RealWebSocket.Close     // Catch:{ all -> 0x0038 }
            if (r7 == 0) goto L_0x005e
            int r1 = r12.receivedCloseCode     // Catch:{ all -> 0x0038 }
            java.lang.String r7 = r12.receivedCloseReason     // Catch:{ all -> 0x0038 }
            if (r1 == r5) goto L_0x003b
            okhttp3.internal.ws.RealWebSocket$Streams r5 = r12.streams     // Catch:{ all -> 0x0038 }
            r12.streams = r4     // Catch:{ all -> 0x0038 }
            okhttp3.internal.ws.WebSocketReader r8 = r12.reader     // Catch:{ all -> 0x0038 }
            r12.reader = r4     // Catch:{ all -> 0x0038 }
            okhttp3.internal.ws.WebSocketWriter r9 = r12.writer     // Catch:{ all -> 0x0038 }
            r12.writer = r4     // Catch:{ all -> 0x0038 }
            okhttp3.internal.concurrent.TaskQueue r4 = r12.taskQueue     // Catch:{ all -> 0x0038 }
            r4.shutdown()     // Catch:{ all -> 0x0038 }
        L_0x0036:
            r4 = r6
            goto L_0x006d
        L_0x0038:
            r0 = move-exception
            goto L_0x00ef
        L_0x003b:
            r5 = r6
            okhttp3.internal.ws.RealWebSocket$Close r5 = (okhttp3.internal.ws.RealWebSocket.Close) r5     // Catch:{ all -> 0x0038 }
            long r8 = r5.getCancelAfterCloseMillis()     // Catch:{ all -> 0x0038 }
            okhttp3.internal.concurrent.TaskQueue r5 = r12.taskQueue     // Catch:{ all -> 0x0038 }
            java.lang.String r10 = r12.name     // Catch:{ all -> 0x0038 }
            java.lang.String r11 = " cancel"
            java.lang.String r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r11, r10)     // Catch:{ all -> 0x0038 }
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x0038 }
            long r8 = r11.toNanos(r8)     // Catch:{ all -> 0x0038 }
            okhttp3.internal.ws.RealWebSocket$writeOneFrame$lambda-8$$inlined$execute$default$1 r11 = new okhttp3.internal.ws.RealWebSocket$writeOneFrame$lambda-8$$inlined$execute$default$1     // Catch:{ all -> 0x0038 }
            r11.<init>(r10, r3, r12)     // Catch:{ all -> 0x0038 }
            r5.schedule(r11, r8)     // Catch:{ all -> 0x0038 }
            r5 = r4
            r8 = r5
            r9 = r8
            goto L_0x0036
        L_0x005e:
            if (r6 != 0) goto L_0x0062
            monitor-exit(r12)
            return r1
        L_0x0062:
            r7 = r4
            r8 = r7
            r9 = r8
            r1 = r5
            r5 = r9
            goto L_0x0036
        L_0x0068:
            r7 = r4
            r8 = r7
            r9 = r8
            r1 = r5
            r5 = r9
        L_0x006d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0038 }
            monitor-exit(r12)
            if (r2 == 0) goto L_0x007d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x007b }
            okio.ByteString r2 = (okio.ByteString) r2     // Catch:{ all -> 0x007b }
            r0.writePong(r2)     // Catch:{ all -> 0x007b }
            goto L_0x00c3
        L_0x007b:
            r0 = move-exception
            goto L_0x00dc
        L_0x007d:
            boolean r2 = r4 instanceof okhttp3.internal.ws.RealWebSocket.Message     // Catch:{ all -> 0x007b }
            if (r2 == 0) goto L_0x00a5
            okhttp3.internal.ws.RealWebSocket$Message r4 = (okhttp3.internal.ws.RealWebSocket.Message) r4     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x007b }
            int r1 = r4.getFormatOpcode()     // Catch:{ all -> 0x007b }
            okio.ByteString r2 = r4.getData()     // Catch:{ all -> 0x007b }
            r0.writeMessageFrame(r1, r2)     // Catch:{ all -> 0x007b }
            monitor-enter(r12)     // Catch:{ all -> 0x007b }
            long r0 = r12.queueSize     // Catch:{ all -> 0x00a2 }
            okio.ByteString r2 = r4.getData()     // Catch:{ all -> 0x00a2 }
            int r2 = r2.size()     // Catch:{ all -> 0x00a2 }
            long r6 = (long) r2     // Catch:{ all -> 0x00a2 }
            long r0 = r0 - r6
            r12.queueSize = r0     // Catch:{ all -> 0x00a2 }
            monitor-exit(r12)     // Catch:{ all -> 0x007b }
            goto L_0x00c3
        L_0x00a2:
            r0 = move-exception
            monitor-exit(r12)     // Catch:{ all -> 0x007b }
            throw r0     // Catch:{ all -> 0x007b }
        L_0x00a5:
            boolean r2 = r4 instanceof okhttp3.internal.ws.RealWebSocket.Close     // Catch:{ all -> 0x007b }
            if (r2 == 0) goto L_0x00d6
            okhttp3.internal.ws.RealWebSocket$Close r4 = (okhttp3.internal.ws.RealWebSocket.Close) r4     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x007b }
            int r2 = r4.getCode()     // Catch:{ all -> 0x007b }
            okio.ByteString r4 = r4.getReason()     // Catch:{ all -> 0x007b }
            r0.writeClose(r2, r4)     // Catch:{ all -> 0x007b }
            if (r5 == 0) goto L_0x00c3
            okhttp3.WebSocketListener r0 = r12.listener     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ all -> 0x007b }
            r0.onClosed(r12, r1, r7)     // Catch:{ all -> 0x007b }
        L_0x00c3:
            if (r5 != 0) goto L_0x00c6
            goto L_0x00c9
        L_0x00c6:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r5)
        L_0x00c9:
            if (r8 != 0) goto L_0x00cc
            goto L_0x00cf
        L_0x00cc:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r8)
        L_0x00cf:
            if (r9 != 0) goto L_0x00d2
            goto L_0x00d5
        L_0x00d2:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r9)
        L_0x00d5:
            return r3
        L_0x00d6:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch:{ all -> 0x007b }
            r0.<init>()     // Catch:{ all -> 0x007b }
            throw r0     // Catch:{ all -> 0x007b }
        L_0x00dc:
            if (r5 != 0) goto L_0x00df
            goto L_0x00e2
        L_0x00df:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r5)
        L_0x00e2:
            if (r8 != 0) goto L_0x00e5
            goto L_0x00e8
        L_0x00e5:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r8)
        L_0x00e8:
            if (r9 != 0) goto L_0x00eb
            goto L_0x00ee
        L_0x00eb:
            okhttp3.internal.Util.closeQuietly((java.io.Closeable) r9)
        L_0x00ee:
            throw r0
        L_0x00ef:
            monitor-exit(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.writeOneFrame$okhttp():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0024, code lost:
        if (r1 == -1) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0026, code lost:
        r2 = new java.lang.StringBuilder("sent ping but didn't receive pong within ");
        r2.append(r7.pingIntervalMillis);
        r2.append("ms (after ");
        failWebSocket(new java.net.SocketTimeoutException(oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0o0(r2, r1 - 1, " successful ping/pongs)")), (okhttp3.Response) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0046, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r0.writePing(okio.ByteString.EMPTY);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004e, code lost:
        failWebSocket(r0, (okhttp3.Response) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void writePingFrame$okhttp() {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.failed     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r7)
            return
        L_0x0007:
            okhttp3.internal.ws.WebSocketWriter r0 = r7.writer     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x000d
            monitor-exit(r7)
            return
        L_0x000d:
            boolean r1 = r7.awaitingPong     // Catch:{ all -> 0x0015 }
            r2 = -1
            if (r1 == 0) goto L_0x0017
            int r1 = r7.sentPingCount     // Catch:{ all -> 0x0015 }
            goto L_0x0018
        L_0x0015:
            r0 = move-exception
            goto L_0x0052
        L_0x0017:
            r1 = r2
        L_0x0018:
            int r3 = r7.sentPingCount     // Catch:{ all -> 0x0015 }
            r4 = 1
            int r3 = r3 + r4
            r7.sentPingCount = r3     // Catch:{ all -> 0x0015 }
            r7.awaitingPong = r4     // Catch:{ all -> 0x0015 }
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0015 }
            monitor-exit(r7)
            r3 = 0
            if (r1 == r2) goto L_0x0047
            java.net.SocketTimeoutException r0 = new java.net.SocketTimeoutException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "sent ping but didn't receive pong within "
            r2.<init>(r5)
            long r5 = r7.pingIntervalMillis
            r2.append(r5)
            java.lang.String r5 = "ms (after "
            r2.append(r5)
            int r1 = r1 - r4
            java.lang.String r4 = " successful ping/pongs)"
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0o0(r2, r1, r4)
            r0.<init>(r1)
            r7.failWebSocket(r0, r3)
            return
        L_0x0047:
            okio.ByteString r1 = okio.ByteString.EMPTY     // Catch:{ IOException -> 0x004d }
            r0.writePing(r1)     // Catch:{ IOException -> 0x004d }
            goto L_0x0051
        L_0x004d:
            r0 = move-exception
            r7.failWebSocket(r0, r3)
        L_0x0051:
            return
        L_0x0052:
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.writePingFrame$okhttp():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004c, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean close(int r6, @org.jetbrains.annotations.Nullable java.lang.String r7, long r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            okhttp3.internal.ws.WebSocketProtocol r0 = okhttp3.internal.ws.WebSocketProtocol.INSTANCE     // Catch:{ all -> 0x002d }
            r0.validateCloseCode(r6)     // Catch:{ all -> 0x002d }
            if (r7 == 0) goto L_0x002f
            oOOO0O0O.oO0oooOO.OooO0OO r0 = okio.ByteString.Companion     // Catch:{ all -> 0x002d }
            r0.getClass()     // Catch:{ all -> 0x002d }
            okio.ByteString r0 = oOOO0O0O.oO0oooOO.C8771OooO0OO.eyd3OXAZgV(r7)     // Catch:{ all -> 0x002d }
            int r1 = r0.size()     // Catch:{ all -> 0x002d }
            long r1 = (long) r1     // Catch:{ all -> 0x002d }
            r3 = 123(0x7b, double:6.1E-322)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x001d
            goto L_0x0030
        L_0x001d:
            java.lang.String r6 = "reason.size() > 123: "
            java.lang.String r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r7, r6)     // Catch:{ all -> 0x002d }
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x002d }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x002d }
            r7.<init>(r6)     // Catch:{ all -> 0x002d }
            throw r7     // Catch:{ all -> 0x002d }
        L_0x002d:
            r6 = move-exception
            goto L_0x004e
        L_0x002f:
            r0 = 0
        L_0x0030:
            boolean r7 = r5.failed     // Catch:{ all -> 0x002d }
            if (r7 != 0) goto L_0x004b
            boolean r7 = r5.enqueuedClose     // Catch:{ all -> 0x002d }
            if (r7 == 0) goto L_0x0039
            goto L_0x004b
        L_0x0039:
            r7 = 1
            r5.enqueuedClose = r7     // Catch:{ all -> 0x002d }
            java.util.ArrayDeque<java.lang.Object> r1 = r5.messageAndCloseQueue     // Catch:{ all -> 0x002d }
            okhttp3.internal.ws.RealWebSocket$Close r2 = new okhttp3.internal.ws.RealWebSocket$Close     // Catch:{ all -> 0x002d }
            r2.<init>(r6, r0, r8)     // Catch:{ all -> 0x002d }
            r1.add(r2)     // Catch:{ all -> 0x002d }
            r5.runWriter()     // Catch:{ all -> 0x002d }
            monitor-exit(r5)
            return r7
        L_0x004b:
            monitor-exit(r5)
            r6 = 0
            return r6
        L_0x004e:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.close(int, java.lang.String, long):boolean");
    }

    public void onReadMessage(@NotNull ByteString byteString) throws IOException {
        C8255OooO0o0.OooOOO0(byteString, "bytes");
        this.listener.onMessage((WebSocket) this, byteString);
    }

    public boolean send(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "bytes");
        return send(byteString, 2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003f, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean send(okio.ByteString r7, int r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.failed     // Catch:{ all -> 0x0022 }
            r1 = 0
            if (r0 != 0) goto L_0x003e
            boolean r0 = r6.enqueuedClose     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x000b
            goto L_0x003e
        L_0x000b:
            long r2 = r6.queueSize     // Catch:{ all -> 0x0022 }
            int r0 = r7.size()     // Catch:{ all -> 0x0022 }
            long r4 = (long) r0     // Catch:{ all -> 0x0022 }
            long r2 = r2 + r4
            r4 = 16777216(0x1000000, double:8.289046E-317)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0024
            r7 = 1001(0x3e9, float:1.403E-42)
            r8 = 0
            r6.close(r7, r8)     // Catch:{ all -> 0x0022 }
            monitor-exit(r6)
            return r1
        L_0x0022:
            r7 = move-exception
            goto L_0x0040
        L_0x0024:
            long r0 = r6.queueSize     // Catch:{ all -> 0x0022 }
            int r2 = r7.size()     // Catch:{ all -> 0x0022 }
            long r2 = (long) r2     // Catch:{ all -> 0x0022 }
            long r0 = r0 + r2
            r6.queueSize = r0     // Catch:{ all -> 0x0022 }
            java.util.ArrayDeque<java.lang.Object> r0 = r6.messageAndCloseQueue     // Catch:{ all -> 0x0022 }
            okhttp3.internal.ws.RealWebSocket$Message r1 = new okhttp3.internal.ws.RealWebSocket$Message     // Catch:{ all -> 0x0022 }
            r1.<init>(r8, r7)     // Catch:{ all -> 0x0022 }
            r0.add(r1)     // Catch:{ all -> 0x0022 }
            r6.runWriter()     // Catch:{ all -> 0x0022 }
            monitor-exit(r6)
            r7 = 1
            return r7
        L_0x003e:
            monitor-exit(r6)
            return r1
        L_0x0040:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.RealWebSocket.send(okio.ByteString, int):boolean");
    }
}
