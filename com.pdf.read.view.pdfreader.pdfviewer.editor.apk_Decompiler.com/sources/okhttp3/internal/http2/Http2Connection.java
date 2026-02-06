package okhttp3.internal.http2;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskQueue$execute$1;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2Reader;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Http2Connection implements Closeable {
    public static final int AWAIT_PING = 3;
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final Settings DEFAULT_SETTINGS;
    public static final int DEGRADED_PING = 2;
    public static final int DEGRADED_PONG_TIMEOUT_NS = 1000000000;
    public static final int INTERVAL_PING = 1;
    public static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
    private long awaitPingsSent;
    /* access modifiers changed from: private */
    public long awaitPongsReceived;
    private final boolean client;
    @NotNull
    private final String connectionName;
    /* access modifiers changed from: private */
    @NotNull
    public final Set<Integer> currentPushRequests;
    private long degradedPingsSent;
    private long degradedPongDeadlineNs;
    /* access modifiers changed from: private */
    public long degradedPongsReceived;
    /* access modifiers changed from: private */
    public long intervalPingsSent;
    /* access modifiers changed from: private */
    public long intervalPongsReceived;
    /* access modifiers changed from: private */
    public boolean isShutdown;
    private int lastGoodStreamId;
    @NotNull
    private final Listener listener;
    private int nextStreamId;
    @NotNull
    private final Settings okHttpSettings;
    @NotNull
    private Settings peerSettings;
    /* access modifiers changed from: private */
    @NotNull
    public final PushObserver pushObserver;
    @NotNull
    private final TaskQueue pushQueue;
    private long readBytesAcknowledged;
    private long readBytesTotal;
    @NotNull
    private final ReaderRunnable readerRunnable;
    /* access modifiers changed from: private */
    @NotNull
    public final TaskQueue settingsListenerQueue;
    @NotNull
    private final Socket socket;
    @NotNull
    private final Map<Integer, Http2Stream> streams = new LinkedHashMap();
    /* access modifiers changed from: private */
    @NotNull
    public final TaskRunner taskRunner;
    /* access modifiers changed from: private */
    public long writeBytesMaximum;
    private long writeBytesTotal;
    @NotNull
    private final Http2Writer writer;
    /* access modifiers changed from: private */
    @NotNull
    public final TaskQueue writerQueue;

    public static final class Builder {
        private boolean client;
        public String connectionName;
        @NotNull
        private Listener listener = Listener.REFUSE_INCOMING_STREAMS;
        private int pingIntervalMillis;
        @NotNull
        private PushObserver pushObserver = PushObserver.CANCEL;
        public C8769OooO00o sink;
        public Socket socket;
        public C8770OooO0O0 source;
        @NotNull
        private final TaskRunner taskRunner;

        public Builder(boolean z, @NotNull TaskRunner taskRunner2) {
            C8255OooO0o0.OooOOO0(taskRunner2, "taskRunner");
            this.client = z;
            this.taskRunner = taskRunner2;
        }

        public static /* synthetic */ Builder socket$default(Builder builder, Socket socket2, String str, C8770OooO0O0 oooO0O0, C8769OooO00o oooO00o, int i, Object obj) throws IOException {
            if ((i & 2) != 0) {
                str = Util.peerName(socket2);
            }
            if ((i & 4) != 0) {
                oooO0O0 = SJowARcXwM.OooO0Oo(SJowARcXwM.Oooo000(socket2));
            }
            if ((i & 8) != 0) {
                oooO00o = SJowARcXwM.OooO0OO(SJowARcXwM.OooOoo0(socket2));
            }
            return builder.socket(socket2, str, oooO0O0, oooO00o);
        }

        @NotNull
        public final Http2Connection build() {
            return new Http2Connection(this);
        }

        public final boolean getClient$okhttp() {
            return this.client;
        }

        @NotNull
        public final String getConnectionName$okhttp() {
            String str = this.connectionName;
            if (str != null) {
                return str;
            }
            C8255OooO0o0.Ooooo00("connectionName");
            throw null;
        }

        @NotNull
        public final Listener getListener$okhttp() {
            return this.listener;
        }

        public final int getPingIntervalMillis$okhttp() {
            return this.pingIntervalMillis;
        }

        @NotNull
        public final PushObserver getPushObserver$okhttp() {
            return this.pushObserver;
        }

        @NotNull
        public final C8769OooO00o getSink$okhttp() {
            C8769OooO00o oooO00o = this.sink;
            if (oooO00o != null) {
                return oooO00o;
            }
            C8255OooO0o0.Ooooo00("sink");
            throw null;
        }

        @NotNull
        public final Socket getSocket$okhttp() {
            Socket socket2 = this.socket;
            if (socket2 != null) {
                return socket2;
            }
            C8255OooO0o0.Ooooo00("socket");
            throw null;
        }

        @NotNull
        public final C8770OooO0O0 getSource$okhttp() {
            C8770OooO0O0 oooO0O0 = this.source;
            if (oooO0O0 != null) {
                return oooO0O0;
            }
            C8255OooO0o0.Ooooo00("source");
            throw null;
        }

        @NotNull
        public final TaskRunner getTaskRunner$okhttp() {
            return this.taskRunner;
        }

        @NotNull
        public final Builder listener(@NotNull Listener listener2) {
            C8255OooO0o0.OooOOO0(listener2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            setListener$okhttp(listener2);
            return this;
        }

        @NotNull
        public final Builder pingIntervalMillis(int i) {
            setPingIntervalMillis$okhttp(i);
            return this;
        }

        @NotNull
        public final Builder pushObserver(@NotNull PushObserver pushObserver2) {
            C8255OooO0o0.OooOOO0(pushObserver2, "pushObserver");
            setPushObserver$okhttp(pushObserver2);
            return this;
        }

        public final void setClient$okhttp(boolean z) {
            this.client = z;
        }

        public final void setConnectionName$okhttp(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.connectionName = str;
        }

        public final void setListener$okhttp(@NotNull Listener listener2) {
            C8255OooO0o0.OooOOO0(listener2, "<set-?>");
            this.listener = listener2;
        }

        public final void setPingIntervalMillis$okhttp(int i) {
            this.pingIntervalMillis = i;
        }

        public final void setPushObserver$okhttp(@NotNull PushObserver pushObserver2) {
            C8255OooO0o0.OooOOO0(pushObserver2, "<set-?>");
            this.pushObserver = pushObserver2;
        }

        public final void setSink$okhttp(@NotNull C8769OooO00o oooO00o) {
            C8255OooO0o0.OooOOO0(oooO00o, "<set-?>");
            this.sink = oooO00o;
        }

        public final void setSocket$okhttp(@NotNull Socket socket2) {
            C8255OooO0o0.OooOOO0(socket2, "<set-?>");
            this.socket = socket2;
        }

        public final void setSource$okhttp(@NotNull C8770OooO0O0 oooO0O0) {
            C8255OooO0o0.OooOOO0(oooO0O0, "<set-?>");
            this.source = oooO0O0;
        }

        @NotNull
        public final Builder socket(@NotNull Socket socket2) throws IOException {
            C8255OooO0o0.OooOOO0(socket2, "socket");
            return socket$default(this, socket2, (String) null, (C8770OooO0O0) null, (C8769OooO00o) null, 14, (Object) null);
        }

        @NotNull
        public final Builder socket(@NotNull Socket socket2, @NotNull String str) throws IOException {
            C8255OooO0o0.OooOOO0(socket2, "socket");
            C8255OooO0o0.OooOOO0(str, "peerName");
            return socket$default(this, socket2, str, (C8770OooO0O0) null, (C8769OooO00o) null, 12, (Object) null);
        }

        @NotNull
        public final Builder socket(@NotNull Socket socket2, @NotNull String str, @NotNull C8770OooO0O0 oooO0O0) throws IOException {
            C8255OooO0o0.OooOOO0(socket2, "socket");
            C8255OooO0o0.OooOOO0(str, "peerName");
            C8255OooO0o0.OooOOO0(oooO0O0, "source");
            return socket$default(this, socket2, str, oooO0O0, (C8769OooO00o) null, 8, (Object) null);
        }

        @NotNull
        public final Builder socket(@NotNull Socket socket2, @NotNull String str, @NotNull C8770OooO0O0 oooO0O0, @NotNull C8769OooO00o oooO00o) throws IOException {
            String str2;
            C8255OooO0o0.OooOOO0(socket2, "socket");
            C8255OooO0o0.OooOOO0(str, "peerName");
            C8255OooO0o0.OooOOO0(oooO0O0, "source");
            C8255OooO0o0.OooOOO0(oooO00o, "sink");
            setSocket$okhttp(socket2);
            if (getClient$okhttp()) {
                str2 = Util.okHttpName + ' ' + str;
            } else {
                str2 = C8255OooO0o0.OoooOoO(str, "MockWebServer ");
            }
            setConnectionName$okhttp(str2);
            setSource$okhttp(oooO0O0);
            setSink$okhttp(oooO00o);
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Settings getDEFAULT_SETTINGS() {
            return Http2Connection.DEFAULT_SETTINGS;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static abstract class Listener {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @NotNull
        public static final Listener REFUSE_INCOMING_STREAMS = new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        public void onSettings(@NotNull Http2Connection http2Connection, @NotNull Settings settings) {
            C8255OooO0o0.OooOOO0(http2Connection, "connection");
            C8255OooO0o0.OooOOO0(settings, "settings");
        }

        public abstract void onStream(@NotNull Http2Stream http2Stream) throws IOException;
    }

    public final class ReaderRunnable implements Http2Reader.Handler, Function0<Unit> {
        @NotNull
        private final Http2Reader reader;
        final /* synthetic */ Http2Connection this$0;

        public ReaderRunnable(@NotNull Http2Connection http2Connection, Http2Reader http2Reader) {
            C8255OooO0o0.OooOOO0(http2Connection, "this$0");
            C8255OooO0o0.OooOOO0(http2Reader, "reader");
            this.this$0 = http2Connection;
            this.reader = http2Reader;
        }

        public void ackSettings() {
        }

        public void alternateService(int i, @NotNull String str, @NotNull ByteString byteString, @NotNull String str2, int i2, long j) {
            C8255OooO0o0.OooOOO0(str, "origin");
            C8255OooO0o0.OooOOO0(byteString, d9.i.C);
            C8255OooO0o0.OooOOO0(str2, "host");
        }

        public final void applyAndAckSettings(boolean z, @NotNull T t) {
            long initialWindowSize;
            int i;
            Http2Stream[] http2StreamArr;
            C8255OooO0o0.OooOOO0(t, "settings");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Http2Writer writer = this.this$0.getWriter();
            Http2Connection http2Connection = this.this$0;
            synchronized (writer) {
                synchronized (http2Connection) {
                    try {
                        Settings peerSettings = http2Connection.getPeerSettings();
                        if (!z) {
                            T settings = new Settings();
                            settings.merge(peerSettings);
                            settings.merge(t);
                            t = settings;
                        }
                        ref$ObjectRef.element = t;
                        initialWindowSize = ((long) t.getInitialWindowSize()) - ((long) peerSettings.getInitialWindowSize());
                        i = 0;
                        if (initialWindowSize != 0) {
                            if (!http2Connection.getStreams$okhttp().isEmpty()) {
                                Object[] array = http2Connection.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                                if (array != null) {
                                    http2StreamArr = (Http2Stream[]) array;
                                    http2Connection.setPeerSettings((Settings) ref$ObjectRef.element);
                                    http2Connection.settingsListenerQueue.schedule(new Http2Connection$ReaderRunnable$applyAndAckSettings$lambda7$lambda6$$inlined$execute$default$1(C8255OooO0o0.OoooOoO(" onSettings", http2Connection.getConnectionName$okhttp()), true, http2Connection, ref$ObjectRef), 0);
                                    Unit unit = Unit.INSTANCE;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                                }
                            }
                        }
                        http2StreamArr = null;
                        http2Connection.setPeerSettings((Settings) ref$ObjectRef.element);
                        http2Connection.settingsListenerQueue.schedule(new Http2Connection$ReaderRunnable$applyAndAckSettings$lambda7$lambda6$$inlined$execute$default$1(C8255OooO0o0.OoooOoO(" onSettings", http2Connection.getConnectionName$okhttp()), true, http2Connection, ref$ObjectRef), 0);
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    http2Connection.getWriter().applyAndAckSettings((Settings) ref$ObjectRef.element);
                } catch (IOException e) {
                    http2Connection.failConnection(e);
                }
                Unit unit3 = Unit.INSTANCE;
            }
            if (http2StreamArr != null) {
                int length = http2StreamArr.length;
                while (i < length) {
                    Http2Stream http2Stream = http2StreamArr[i];
                    i++;
                    synchronized (http2Stream) {
                        http2Stream.addBytesToWriteWindow(initialWindowSize);
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
            }
        }

        public void data(boolean z, int i, @NotNull C8770OooO0O0 oooO0O0, int i2) throws IOException {
            C8255OooO0o0.OooOOO0(oooO0O0, "source");
            if (this.this$0.pushedStream$okhttp(i)) {
                this.this$0.pushDataLater$okhttp(i, oooO0O0, i2, z);
                return;
            }
            Http2Stream stream = this.this$0.getStream(i);
            if (stream == null) {
                this.this$0.writeSynResetLater$okhttp(i, ErrorCode.PROTOCOL_ERROR);
                long j = (long) i2;
                this.this$0.updateConnectionFlowControl$okhttp(j);
                oooO0O0.skip(j);
                return;
            }
            stream.receiveData(oooO0O0, i2);
            if (z) {
                stream.receiveHeaders(Util.EMPTY_HEADERS, true);
            }
        }

        @NotNull
        public final Http2Reader getReader$okhttp() {
            return this.reader;
        }

        public void goAway(int i, @NotNull ErrorCode errorCode, @NotNull ByteString byteString) {
            int i2;
            Object[] array;
            C8255OooO0o0.OooOOO0(errorCode, IronSourceConstants.EVENTS_ERROR_CODE);
            C8255OooO0o0.OooOOO0(byteString, "debugData");
            byteString.size();
            Http2Connection http2Connection = this.this$0;
            synchronized (http2Connection) {
                i2 = 0;
                array = http2Connection.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                if (array != null) {
                    http2Connection.isShutdown = true;
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
            Http2Stream[] http2StreamArr = (Http2Stream[]) array;
            int length = http2StreamArr.length;
            while (i2 < length) {
                Http2Stream http2Stream = http2StreamArr[i2];
                i2++;
                if (http2Stream.getId() > i && http2Stream.isLocallyInitiated()) {
                    http2Stream.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    this.this$0.removeStream$okhttp(http2Stream.getId());
                }
            }
        }

        public void headers(boolean z, int i, int i2, @NotNull List<Header> list) {
            C8255OooO0o0.OooOOO0(list, "headerBlock");
            if (this.this$0.pushedStream$okhttp(i)) {
                this.this$0.pushHeadersLater$okhttp(i, list, z);
                return;
            }
            Http2Connection http2Connection = this.this$0;
            synchronized (http2Connection) {
                Http2Stream stream = http2Connection.getStream(i);
                if (stream != null) {
                    Unit unit = Unit.INSTANCE;
                    stream.receiveHeaders(Util.toHeaders(list), z);
                } else if (!http2Connection.isShutdown) {
                    if (i > http2Connection.getLastGoodStreamId$okhttp()) {
                        if (i % 2 != http2Connection.getNextStreamId$okhttp() % 2) {
                            Http2Stream http2Stream = new Http2Stream(i, http2Connection, false, z, Util.toHeaders(list));
                            http2Connection.setLastGoodStreamId$okhttp(i);
                            http2Connection.getStreams$okhttp().put(Integer.valueOf(i), http2Stream);
                            TaskQueue newQueue = http2Connection.taskRunner.newQueue();
                            newQueue.schedule(new Http2Connection$ReaderRunnable$headers$lambda2$$inlined$execute$default$1(http2Connection.getConnectionName$okhttp() + '[' + i + "] onStream", true, http2Connection, http2Stream), 0);
                        }
                    }
                }
            }
        }

        public void ping(boolean z, int i, int i2) {
            if (z) {
                Http2Connection http2Connection = this.this$0;
                synchronized (http2Connection) {
                    if (i == 1) {
                        http2Connection.intervalPongsReceived = http2Connection.intervalPongsReceived + 1;
                    } else if (i != 2) {
                        if (i == 3) {
                            http2Connection.awaitPongsReceived = http2Connection.awaitPongsReceived + 1;
                            http2Connection.notifyAll();
                        }
                        try {
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else {
                        http2Connection.degradedPongsReceived = http2Connection.degradedPongsReceived + 1;
                    }
                }
                return;
            }
            this.this$0.writerQueue.schedule(new Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1(C8255OooO0o0.OoooOoO(" ping", this.this$0.getConnectionName$okhttp()), true, this.this$0, i, i2), 0);
        }

        public void priority(int i, int i2, int i3, boolean z) {
        }

        public void pushPromise(int i, int i2, @NotNull List<Header> list) {
            C8255OooO0o0.OooOOO0(list, "requestHeaders");
            this.this$0.pushRequestLater$okhttp(i2, list);
        }

        public void rstStream(int i, @NotNull ErrorCode errorCode) {
            C8255OooO0o0.OooOOO0(errorCode, IronSourceConstants.EVENTS_ERROR_CODE);
            if (this.this$0.pushedStream$okhttp(i)) {
                this.this$0.pushResetLater$okhttp(i, errorCode);
                return;
            }
            Http2Stream removeStream$okhttp = this.this$0.removeStream$okhttp(i);
            if (removeStream$okhttp != null) {
                removeStream$okhttp.receiveRstStream(errorCode);
            }
        }

        public void settings(boolean z, @NotNull Settings settings) {
            C8255OooO0o0.OooOOO0(settings, "settings");
            this.this$0.writerQueue.schedule(new Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(C8255OooO0o0.OoooOoO(" applyAndAckSettings", this.this$0.getConnectionName$okhttp()), true, this, z, settings), 0);
        }

        public void windowUpdate(int i, long j) {
            if (i == 0) {
                Http2Connection http2Connection = this.this$0;
                synchronized (http2Connection) {
                    http2Connection.writeBytesMaximum = http2Connection.getWriteBytesMaximum() + j;
                    http2Connection.notifyAll();
                    Unit unit = Unit.INSTANCE;
                }
                return;
            }
            Http2Stream stream = this.this$0.getStream(i);
            if (stream != null) {
                synchronized (stream) {
                    stream.addBytesToWriteWindow(j);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }

        public void invoke() {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            e = null;
            try {
                this.reader.readConnectionPreface(this);
                while (this.reader.nextFrame(false, this)) {
                }
                errorCode = ErrorCode.NO_ERROR;
                try {
                    this.this$0.close$okhttp(errorCode, ErrorCode.CANCEL, (IOException) null);
                } catch (IOException e) {
                    e = e;
                    try {
                        ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                        this.this$0.close$okhttp(errorCode3, errorCode3, e);
                        Util.closeQuietly((Closeable) this.reader);
                    } catch (Throwable th) {
                        th = th;
                        this.this$0.close$okhttp(errorCode, errorCode2, e);
                        Util.closeQuietly((Closeable) this.reader);
                        throw th;
                    }
                }
            } catch (IOException e2) {
                e = e2;
                errorCode = errorCode2;
                ErrorCode errorCode32 = ErrorCode.PROTOCOL_ERROR;
                this.this$0.close$okhttp(errorCode32, errorCode32, e);
                Util.closeQuietly((Closeable) this.reader);
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode2;
                this.this$0.close$okhttp(errorCode, errorCode2, e);
                Util.closeQuietly((Closeable) this.reader);
                throw th;
            }
            Util.closeQuietly((Closeable) this.reader);
        }
    }

    static {
        Settings settings = new Settings();
        settings.set(7, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        settings.set(5, 16384);
        DEFAULT_SETTINGS = settings;
    }

    public Http2Connection(@NotNull Builder builder) {
        C8255OooO0o0.OooOOO0(builder, "builder");
        boolean client$okhttp = builder.getClient$okhttp();
        this.client = client$okhttp;
        this.listener = builder.getListener$okhttp();
        String connectionName$okhttp = builder.getConnectionName$okhttp();
        this.connectionName = connectionName$okhttp;
        this.nextStreamId = builder.getClient$okhttp() ? 3 : 2;
        TaskRunner taskRunner$okhttp = builder.getTaskRunner$okhttp();
        this.taskRunner = taskRunner$okhttp;
        TaskQueue newQueue = taskRunner$okhttp.newQueue();
        this.writerQueue = newQueue;
        this.pushQueue = taskRunner$okhttp.newQueue();
        this.settingsListenerQueue = taskRunner$okhttp.newQueue();
        this.pushObserver = builder.getPushObserver$okhttp();
        Settings settings = new Settings();
        if (builder.getClient$okhttp()) {
            settings.set(7, 16777216);
        }
        this.okHttpSettings = settings;
        Settings settings2 = DEFAULT_SETTINGS;
        this.peerSettings = settings2;
        this.writeBytesMaximum = (long) settings2.getInitialWindowSize();
        this.socket = builder.getSocket$okhttp();
        this.writer = new Http2Writer(builder.getSink$okhttp(), client$okhttp);
        this.readerRunnable = new ReaderRunnable(this, new Http2Reader(builder.getSource$okhttp(), client$okhttp));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis$okhttp() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos((long) builder.getPingIntervalMillis$okhttp());
            newQueue.schedule(new Http2Connection$special$$inlined$schedule$1(C8255OooO0o0.OoooOoO(" ping", connectionName$okhttp), this, nanos), nanos);
        }
    }

    /* access modifiers changed from: private */
    public final void failConnection(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        close$okhttp(errorCode, errorCode, iOException);
    }

    public static /* synthetic */ void start$default(Http2Connection http2Connection, boolean z, TaskRunner taskRunner2, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            taskRunner2 = TaskRunner.INSTANCE;
        }
        http2Connection.start(z, taskRunner2);
    }

    public final synchronized void awaitPong() throws InterruptedException {
        while (this.awaitPongsReceived < this.awaitPingsSent) {
            wait();
        }
    }

    public void close() {
        close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, (IOException) null);
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:34:0x0087 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void close$okhttp(@org.jetbrains.annotations.NotNull okhttp3.internal.http2.ErrorCode r4, @org.jetbrains.annotations.NotNull okhttp3.internal.http2.ErrorCode r5, @org.jetbrains.annotations.Nullable java.io.IOException r6) {
        /*
            r3 = this;
            java.lang.String r0 = "connectionCode"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "streamCode"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            boolean r0 = okhttp3.internal.Util.assertionsEnabled
            if (r0 == 0) goto L_0x0039
            boolean r0 = java.lang.Thread.holdsLock(r3)
            if (r0 != 0) goto L_0x0015
            goto L_0x0039
        L_0x0015:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Thread "
            r5.<init>(r6)
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            java.lang.String r6 = r6.getName()
            r5.append(r6)
            java.lang.String r6 = " MUST NOT hold lock on "
            r5.append(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L_0x0039:
            r3.shutdown(r4)     // Catch:{ IOException -> 0x003c }
        L_0x003c:
            monitor-enter(r3)
            java.util.Map r4 = r3.getStreams$okhttp()     // Catch:{ all -> 0x0062 }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x0062 }
            r4 = r4 ^ 1
            r0 = 0
            if (r4 == 0) goto L_0x006c
            java.util.Map r4 = r3.getStreams$okhttp()     // Catch:{ all -> 0x0062 }
            java.util.Collection r4 = r4.values()     // Catch:{ all -> 0x0062 }
            okhttp3.internal.http2.Http2Stream[] r1 = new okhttp3.internal.http2.Http2Stream[r0]     // Catch:{ all -> 0x0062 }
            java.lang.Object[] r4 = r4.toArray(r1)     // Catch:{ all -> 0x0062 }
            if (r4 == 0) goto L_0x0064
            java.util.Map r1 = r3.getStreams$okhttp()     // Catch:{ all -> 0x0062 }
            r1.clear()     // Catch:{ all -> 0x0062 }
            goto L_0x006d
        L_0x0062:
            r4 = move-exception
            goto L_0x009e
        L_0x0064:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException     // Catch:{ all -> 0x0062 }
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            r4.<init>(r5)     // Catch:{ all -> 0x0062 }
            throw r4     // Catch:{ all -> 0x0062 }
        L_0x006c:
            r4 = 0
        L_0x006d:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0062 }
            monitor-exit(r3)
            okhttp3.internal.http2.Http2Stream[] r4 = (okhttp3.internal.http2.Http2Stream[]) r4
            if (r4 != 0) goto L_0x0075
            goto L_0x0080
        L_0x0075:
            int r1 = r4.length
        L_0x0076:
            if (r0 >= r1) goto L_0x0080
            r2 = r4[r0]
            r2.close(r5, r6)     // Catch:{ IOException -> 0x007d }
        L_0x007d:
            int r0 = r0 + 1
            goto L_0x0076
        L_0x0080:
            okhttp3.internal.http2.Http2Writer r4 = r3.getWriter()     // Catch:{ IOException -> 0x0087 }
            r4.close()     // Catch:{ IOException -> 0x0087 }
        L_0x0087:
            java.net.Socket r4 = r3.getSocket$okhttp()     // Catch:{ IOException -> 0x008e }
            r4.close()     // Catch:{ IOException -> 0x008e }
        L_0x008e:
            okhttp3.internal.concurrent.TaskQueue r4 = r3.writerQueue
            r4.shutdown()
            okhttp3.internal.concurrent.TaskQueue r4 = r3.pushQueue
            r4.shutdown()
            okhttp3.internal.concurrent.TaskQueue r4 = r3.settingsListenerQueue
            r4.shutdown()
            return
        L_0x009e:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.close$okhttp(okhttp3.internal.http2.ErrorCode, okhttp3.internal.http2.ErrorCode, java.io.IOException):void");
    }

    public final void flush() throws IOException {
        this.writer.flush();
    }

    public final boolean getClient$okhttp() {
        return this.client;
    }

    @NotNull
    public final String getConnectionName$okhttp() {
        return this.connectionName;
    }

    public final int getLastGoodStreamId$okhttp() {
        return this.lastGoodStreamId;
    }

    @NotNull
    public final Listener getListener$okhttp() {
        return this.listener;
    }

    public final int getNextStreamId$okhttp() {
        return this.nextStreamId;
    }

    @NotNull
    public final Settings getOkHttpSettings() {
        return this.okHttpSettings;
    }

    @NotNull
    public final Settings getPeerSettings() {
        return this.peerSettings;
    }

    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    @NotNull
    public final ReaderRunnable getReaderRunnable() {
        return this.readerRunnable;
    }

    @NotNull
    public final Socket getSocket$okhttp() {
        return this.socket;
    }

    @Nullable
    public final synchronized Http2Stream getStream(int i) {
        return this.streams.get(Integer.valueOf(i));
    }

    @NotNull
    public final Map<Integer, Http2Stream> getStreams$okhttp() {
        return this.streams;
    }

    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    @NotNull
    public final Http2Writer getWriter() {
        return this.writer;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001b, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean isHealthy(long r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.isShutdown     // Catch:{ all -> 0x0018 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r6)
            return r1
        L_0x0008:
            long r2 = r6.degradedPongsReceived     // Catch:{ all -> 0x0018 }
            long r4 = r6.degradedPingsSent     // Catch:{ all -> 0x0018 }
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x001a
            long r2 = r6.degradedPongDeadlineNs     // Catch:{ all -> 0x0018 }
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 < 0) goto L_0x001a
            monitor-exit(r6)
            return r1
        L_0x0018:
            r7 = move-exception
            goto L_0x001d
        L_0x001a:
            monitor-exit(r6)
            r7 = 1
            return r7
        L_0x001d:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.isHealthy(long):boolean");
    }

    @NotNull
    public final Http2Stream newStream(@NotNull List<Header> list, boolean z) throws IOException {
        C8255OooO0o0.OooOOO0(list, "requestHeaders");
        return newStream(0, list, z);
    }

    public final synchronized int openStreamCount() {
        return this.streams.size();
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final void pushDataLater$okhttp(int i, @NotNull C8770OooO0O0 oooO0O0, int i2, boolean z) throws IOException {
        C8255OooO0o0.OooOOO0(oooO0O0, "source");
        ? obj = new Object();
        long j = (long) i2;
        oooO0O0.OoooO0(j);
        oooO0O0.read(obj, j);
        TaskQueue taskQueue = this.pushQueue;
        taskQueue.schedule(new Http2Connection$pushDataLater$$inlined$execute$default$1(this.connectionName + '[' + i + "] onData", true, this, i, obj, i2, z), 0);
    }

    public final void pushHeadersLater$okhttp(int i, @NotNull List<Header> list, boolean z) {
        C8255OooO0o0.OooOOO0(list, "requestHeaders");
        TaskQueue taskQueue = this.pushQueue;
        taskQueue.schedule(new Http2Connection$pushHeadersLater$$inlined$execute$default$1(this.connectionName + '[' + i + "] onHeaders", true, this, i, list, z), 0);
    }

    public final void pushRequestLater$okhttp(int i, @NotNull List<Header> list) {
        C8255OooO0o0.OooOOO0(list, "requestHeaders");
        synchronized (this) {
            if (this.currentPushRequests.contains(Integer.valueOf(i))) {
                writeSynResetLater$okhttp(i, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.currentPushRequests.add(Integer.valueOf(i));
            TaskQueue taskQueue = this.pushQueue;
            taskQueue.schedule(new Http2Connection$pushRequestLater$$inlined$execute$default$1(this.connectionName + '[' + i + "] onRequest", true, this, i, list), 0);
        }
    }

    public final void pushResetLater$okhttp(int i, @NotNull ErrorCode errorCode) {
        C8255OooO0o0.OooOOO0(errorCode, IronSourceConstants.EVENTS_ERROR_CODE);
        TaskQueue taskQueue = this.pushQueue;
        taskQueue.schedule(new Http2Connection$pushResetLater$$inlined$execute$default$1(this.connectionName + '[' + i + "] onReset", true, this, i, errorCode), 0);
    }

    @NotNull
    public final Http2Stream pushStream(int i, @NotNull List<Header> list, boolean z) throws IOException {
        C8255OooO0o0.OooOOO0(list, "requestHeaders");
        if (!this.client) {
            return newStream(i, list, z);
        }
        throw new IllegalStateException("Client cannot push requests.".toString());
    }

    public final boolean pushedStream$okhttp(int i) {
        return i != 0 && (i & 1) == 0;
    }

    @Nullable
    public final synchronized Http2Stream removeStream$okhttp(int i) {
        Http2Stream remove;
        remove = this.streams.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    public final void sendDegradedPingLater$okhttp() {
        synchronized (this) {
            long j = this.degradedPongsReceived;
            long j2 = this.degradedPingsSent;
            if (j >= j2) {
                this.degradedPingsSent = j2 + 1;
                this.degradedPongDeadlineNs = System.nanoTime() + ((long) DEGRADED_PONG_TIMEOUT_NS);
                Unit unit = Unit.INSTANCE;
                this.writerQueue.schedule(new Http2Connection$sendDegradedPingLater$$inlined$execute$default$1(C8255OooO0o0.OoooOoO(" ping", this.connectionName), true, this), 0);
            }
        }
    }

    public final void setLastGoodStreamId$okhttp(int i) {
        this.lastGoodStreamId = i;
    }

    public final void setNextStreamId$okhttp(int i) {
        this.nextStreamId = i;
    }

    public final void setPeerSettings(@NotNull Settings settings) {
        C8255OooO0o0.OooOOO0(settings, "<set-?>");
        this.peerSettings = settings;
    }

    public final void setSettings(@NotNull Settings settings) throws IOException {
        C8255OooO0o0.OooOOO0(settings, "settings");
        synchronized (this.writer) {
            synchronized (this) {
                if (!this.isShutdown) {
                    getOkHttpSettings().merge(settings);
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new ConnectionShutdownException();
                }
            }
            getWriter().settings(settings);
        }
    }

    public final void shutdown(@NotNull ErrorCode errorCode) throws IOException {
        C8255OooO0o0.OooOOO0(errorCode, "statusCode");
        synchronized (this.writer) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            synchronized (this) {
                if (!this.isShutdown) {
                    this.isShutdown = true;
                    ref$IntRef.element = getLastGoodStreamId$okhttp();
                    Unit unit = Unit.INSTANCE;
                    getWriter().goAway(ref$IntRef.element, errorCode, Util.EMPTY_BYTE_ARRAY);
                }
            }
        }
    }

    public final void start() throws IOException {
        start$default(this, false, (TaskRunner) null, 3, (Object) null);
    }

    public final synchronized void updateConnectionFlowControl$okhttp(long j) {
        long j2 = this.readBytesTotal + j;
        this.readBytesTotal = j2;
        long j3 = j2 - this.readBytesAcknowledged;
        if (j3 >= ((long) (this.okHttpSettings.getInitialWindowSize() / 2))) {
            writeWindowUpdateLater$okhttp(0, j3);
            this.readBytesAcknowledged += j3;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:27|28|29) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, getWriteBytesMaximum() - getWriteBytesTotal()), getWriter().maxDataLength());
        r6 = (long) r2;
        r8.writeBytesTotal = getWriteBytesTotal() + r6;
        r4 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x007b, code lost:
        throw new java.io.InterruptedIOException();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void writeData(int r9, boolean r10, @org.jetbrains.annotations.Nullable oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto L_0x000d
            okhttp3.internal.http2.Http2Writer r12 = r8.writer
            r12.data(r10, r9, r11, r3)
            return
        L_0x000d:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x007e
            monitor-enter(r8)
        L_0x0012:
            long r4 = r8.getWriteBytesTotal()     // Catch:{ InterruptedException -> 0x006f }
            long r6 = r8.getWriteBytesMaximum()     // Catch:{ InterruptedException -> 0x006f }
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x003a
            java.util.Map r2 = r8.getStreams$okhttp()     // Catch:{ InterruptedException -> 0x006f }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch:{ InterruptedException -> 0x006f }
            boolean r2 = r2.containsKey(r4)     // Catch:{ InterruptedException -> 0x006f }
            if (r2 == 0) goto L_0x0032
            r8.wait()     // Catch:{ InterruptedException -> 0x006f }
            goto L_0x0012
        L_0x0030:
            r9 = move-exception
            goto L_0x007c
        L_0x0032:
            java.io.IOException r9 = new java.io.IOException     // Catch:{ InterruptedException -> 0x006f }
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch:{ InterruptedException -> 0x006f }
            throw r9     // Catch:{ InterruptedException -> 0x006f }
        L_0x003a:
            long r4 = r8.getWriteBytesMaximum()     // Catch:{ all -> 0x0030 }
            long r6 = r8.getWriteBytesTotal()     // Catch:{ all -> 0x0030 }
            long r4 = r4 - r6
            long r4 = java.lang.Math.min(r12, r4)     // Catch:{ all -> 0x0030 }
            int r2 = (int) r4     // Catch:{ all -> 0x0030 }
            okhttp3.internal.http2.Http2Writer r4 = r8.getWriter()     // Catch:{ all -> 0x0030 }
            int r4 = r4.maxDataLength()     // Catch:{ all -> 0x0030 }
            int r2 = java.lang.Math.min(r2, r4)     // Catch:{ all -> 0x0030 }
            long r4 = r8.getWriteBytesTotal()     // Catch:{ all -> 0x0030 }
            long r6 = (long) r2     // Catch:{ all -> 0x0030 }
            long r4 = r4 + r6
            r8.writeBytesTotal = r4     // Catch:{ all -> 0x0030 }
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0030 }
            monitor-exit(r8)
            long r12 = r12 - r6
            okhttp3.internal.http2.Http2Writer r4 = r8.writer
            if (r10 == 0) goto L_0x006a
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L_0x006a
            r5 = 1
            goto L_0x006b
        L_0x006a:
            r5 = r3
        L_0x006b:
            r4.data(r5, r9, r11, r2)
            goto L_0x000d
        L_0x006f:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0030 }
            r9.interrupt()     // Catch:{ all -> 0x0030 }
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch:{ all -> 0x0030 }
            r9.<init>()     // Catch:{ all -> 0x0030 }
            throw r9     // Catch:{ all -> 0x0030 }
        L_0x007c:
            monitor-exit(r8)
            throw r9
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.writeData(int, boolean, oOOO0O0O.oO0oooOO.OyIbF7L6XB, long):void");
    }

    public final void writeHeaders$okhttp(int i, boolean z, @NotNull List<Header> list) throws IOException {
        C8255OooO0o0.OooOOO0(list, "alternating");
        this.writer.headers(z, i, list);
    }

    public final void writePing(boolean z, int i, int i2) {
        try {
            this.writer.ping(z, i, i2);
        } catch (IOException e) {
            failConnection(e);
        }
    }

    public final void writePingAndAwaitPong() throws InterruptedException {
        writePing();
        awaitPong();
    }

    public final void writeSynReset$okhttp(int i, @NotNull ErrorCode errorCode) throws IOException {
        C8255OooO0o0.OooOOO0(errorCode, "statusCode");
        this.writer.rstStream(i, errorCode);
    }

    public final void writeSynResetLater$okhttp(int i, @NotNull ErrorCode errorCode) {
        C8255OooO0o0.OooOOO0(errorCode, IronSourceConstants.EVENTS_ERROR_CODE);
        TaskQueue taskQueue = this.writerQueue;
        taskQueue.schedule(new Http2Connection$writeSynResetLater$$inlined$execute$default$1(this.connectionName + '[' + i + "] writeSynReset", true, this, i, errorCode), 0);
    }

    public final void writeWindowUpdateLater$okhttp(int i, long j) {
        TaskQueue taskQueue = this.writerQueue;
        taskQueue.schedule(new Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1(this.connectionName + '[' + i + "] windowUpdate", true, this, i, j), 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0059 A[Catch:{ all -> 0x0016, all -> 0x0071 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final okhttp3.internal.http2.Http2Stream newStream(int r12, java.util.List<okhttp3.internal.http2.Header> r13, boolean r14) throws java.io.IOException {
        /*
            r11 = this;
            r0 = 1
            r7 = r14 ^ 1
            okhttp3.internal.http2.Http2Writer r8 = r11.writer
            monitor-enter(r8)
            monitor-enter(r11)     // Catch:{ all -> 0x0071 }
            int r1 = r11.getNextStreamId$okhttp()     // Catch:{ all -> 0x0016 }
            r2 = 1073741823(0x3fffffff, float:1.9999999)
            if (r1 <= r2) goto L_0x0019
            okhttp3.internal.http2.ErrorCode r1 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch:{ all -> 0x0016 }
            r11.shutdown(r1)     // Catch:{ all -> 0x0016 }
            goto L_0x0019
        L_0x0016:
            r12 = move-exception
            goto L_0x009c
        L_0x0019:
            boolean r1 = r11.isShutdown     // Catch:{ all -> 0x0016 }
            if (r1 != 0) goto L_0x0096
            int r9 = r11.getNextStreamId$okhttp()     // Catch:{ all -> 0x0016 }
            int r1 = r11.getNextStreamId$okhttp()     // Catch:{ all -> 0x0016 }
            int r1 = r1 + 2
            r11.setNextStreamId$okhttp(r1)     // Catch:{ all -> 0x0016 }
            okhttp3.internal.http2.Http2Stream r10 = new okhttp3.internal.http2.Http2Stream     // Catch:{ all -> 0x0016 }
            r6 = 0
            r5 = 0
            r1 = r10
            r2 = r9
            r3 = r11
            r4 = r7
            r1.<init>(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0016 }
            if (r14 == 0) goto L_0x0052
            long r1 = r11.getWriteBytesTotal()     // Catch:{ all -> 0x0016 }
            long r3 = r11.getWriteBytesMaximum()     // Catch:{ all -> 0x0016 }
            int r14 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r14 >= 0) goto L_0x0052
            long r1 = r10.getWriteBytesTotal()     // Catch:{ all -> 0x0016 }
            long r3 = r10.getWriteBytesMaximum()     // Catch:{ all -> 0x0016 }
            int r14 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r14 < 0) goto L_0x0050
            goto L_0x0052
        L_0x0050:
            r14 = 0
            goto L_0x0053
        L_0x0052:
            r14 = r0
        L_0x0053:
            boolean r1 = r10.isOpen()     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x0064
            java.util.Map r1 = r11.getStreams$okhttp()     // Catch:{ all -> 0x0016 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0016 }
            r1.put(r2, r10)     // Catch:{ all -> 0x0016 }
        L_0x0064:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0016 }
            monitor-exit(r11)     // Catch:{ all -> 0x0071 }
            if (r12 != 0) goto L_0x0073
            okhttp3.internal.http2.Http2Writer r12 = r11.getWriter()     // Catch:{ all -> 0x0071 }
            r12.headers(r7, r9, r13)     // Catch:{ all -> 0x0071 }
            goto L_0x0081
        L_0x0071:
            r12 = move-exception
            goto L_0x009e
        L_0x0073:
            boolean r1 = r11.getClient$okhttp()     // Catch:{ all -> 0x0071 }
            r0 = r0 ^ r1
            if (r0 == 0) goto L_0x008a
            okhttp3.internal.http2.Http2Writer r0 = r11.getWriter()     // Catch:{ all -> 0x0071 }
            r0.pushPromise(r12, r9, r13)     // Catch:{ all -> 0x0071 }
        L_0x0081:
            monitor-exit(r8)
            if (r14 == 0) goto L_0x0089
            okhttp3.internal.http2.Http2Writer r12 = r11.writer
            r12.flush()
        L_0x0089:
            return r10
        L_0x008a:
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0071 }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x0071 }
            r13.<init>(r12)     // Catch:{ all -> 0x0071 }
            throw r13     // Catch:{ all -> 0x0071 }
        L_0x0096:
            okhttp3.internal.http2.ConnectionShutdownException r12 = new okhttp3.internal.http2.ConnectionShutdownException     // Catch:{ all -> 0x0016 }
            r12.<init>()     // Catch:{ all -> 0x0016 }
            throw r12     // Catch:{ all -> 0x0016 }
        L_0x009c:
            monitor-exit(r11)     // Catch:{ all -> 0x0071 }
            throw r12     // Catch:{ all -> 0x0071 }
        L_0x009e:
            monitor-exit(r8)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.newStream(int, java.util.List, boolean):okhttp3.internal.http2.Http2Stream");
    }

    public final void start(boolean z) throws IOException {
        start$default(this, z, (TaskRunner) null, 2, (Object) null);
    }

    public final void start(boolean z, @NotNull TaskRunner taskRunner2) throws IOException {
        C8255OooO0o0.OooOOO0(taskRunner2, "taskRunner");
        if (z) {
            this.writer.connectionPreface();
            this.writer.settings(this.okHttpSettings);
            int initialWindowSize = this.okHttpSettings.getInitialWindowSize();
            if (initialWindowSize != 65535) {
                this.writer.windowUpdate(0, (long) (initialWindowSize - Settings.DEFAULT_INITIAL_WINDOW_SIZE));
            }
        }
        taskRunner2.newQueue().schedule(new TaskQueue$execute$1(this.connectionName, true, this.readerRunnable), 0);
    }

    public final void writePing() throws InterruptedException {
        synchronized (this) {
            this.awaitPingsSent++;
        }
        writePing(false, 3, 1330343787);
    }
}
