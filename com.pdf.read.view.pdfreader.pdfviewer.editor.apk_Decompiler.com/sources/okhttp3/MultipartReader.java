package okhttp3;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8790OooOo0O;
import oOOO0O0O.oO0oooOO.C8800Oooo00o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo0;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.internal.http1.HeadersReader;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MultipartReader implements Closeable {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8790OooOo0O afterBoundaryOptions = OooO0O0.OooOo0O(C8771OooO0OO.eyd3OXAZgV("\r\n"), C8771OooO0OO.eyd3OXAZgV("--"), C8771OooO0OO.eyd3OXAZgV(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR), C8771OooO0OO.eyd3OXAZgV("\t"));
    @NotNull
    private final String boundary;
    private boolean closed;
    @NotNull
    private final ByteString crlfDashDashBoundary;
    /* access modifiers changed from: private */
    @Nullable
    public PartSource currentPart;
    @NotNull
    private final ByteString dashDashBoundary;
    private boolean noMoreParts;
    private int partCount;
    /* access modifiers changed from: private */
    @NotNull
    public final C8770OooO0O0 source;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final C8790OooOo0O getAfterBoundaryOptions() {
            return MultipartReader.afterBoundaryOptions;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class Part implements Closeable {
        @NotNull
        private final C8770OooO0O0 body;
        @NotNull
        private final Headers headers;

        public Part(@NotNull Headers headers2, @NotNull C8770OooO0O0 oooO0O0) {
            C8255OooO0o0.OooOOO0(headers2, "headers");
            C8255OooO0o0.OooOOO0(oooO0O0, "body");
            this.headers = headers2;
            this.body = oooO0O0;
        }

        @NotNull
        public final C8770OooO0O0 body() {
            return this.body;
        }

        public void close() {
            this.body.close();
        }

        @NotNull
        public final Headers headers() {
            return this.headers;
        }
    }

    public final class PartSource implements Oooo000 {
        final /* synthetic */ MultipartReader this$0;
        @NotNull
        private final Oooo0 timeout = new Object();

        /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.oO0oooOO.Oooo0, java.lang.Object] */
        public PartSource(MultipartReader multipartReader) {
            C8255OooO0o0.OooOOO0(multipartReader, "this$0");
            this.this$0 = multipartReader;
        }

        public void close() {
            if (C8255OooO0o0.OooO0o(this.this$0.currentPart, this)) {
                this.this$0.currentPart = null;
            }
        }

        public long read(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) {
            long j2;
            C8803OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
            long j3 = j;
            C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "sink");
            if (j3 < 0) {
                throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Long.valueOf(j), "byteCount < 0: ").toString());
            } else if (C8255OooO0o0.OooO0o(this.this$0.currentPart, this)) {
                Oooo0 timeout2 = this.this$0.source.timeout();
                Oooo0 oooo0 = this.timeout;
                MultipartReader multipartReader = this.this$0;
                long timeoutNanos = timeout2.timeoutNanos();
                C8800Oooo00o oooo00o = Oooo0.Companion;
                long timeoutNanos2 = oooo0.timeoutNanos();
                long timeoutNanos3 = timeout2.timeoutNanos();
                oooo00o.getClass();
                if (timeoutNanos2 == 0 || (timeoutNanos3 != 0 && timeoutNanos2 >= timeoutNanos3)) {
                    timeoutNanos2 = timeoutNanos3;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                timeout2.timeout(timeoutNanos2, timeUnit);
                if (timeout2.hasDeadline()) {
                    long deadlineNanoTime = timeout2.deadlineNanoTime();
                    if (oooo0.hasDeadline()) {
                        j2 = deadlineNanoTime;
                        timeout2.deadlineNanoTime(Math.min(timeout2.deadlineNanoTime(), oooo0.deadlineNanoTime()));
                    } else {
                        j2 = deadlineNanoTime;
                    }
                    try {
                        long access$currentPartBytesRemaining = multipartReader.currentPartBytesRemaining(j3);
                        long read = access$currentPartBytesRemaining == 0 ? -1 : multipartReader.source.read(oyIbF7L6XB2, access$currentPartBytesRemaining);
                        timeout2.timeout(timeoutNanos, timeUnit);
                        if (oooo0.hasDeadline()) {
                            timeout2.deadlineNanoTime(j2);
                        }
                        return read;
                    } catch (Throwable th) {
                        long j4 = j2;
                        timeout2.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                        if (oooo0.hasDeadline()) {
                            timeout2.deadlineNanoTime(j4);
                        }
                        throw th;
                    }
                } else {
                    if (oooo0.hasDeadline()) {
                        timeout2.deadlineNanoTime(oooo0.deadlineNanoTime());
                    }
                    try {
                        long access$currentPartBytesRemaining2 = multipartReader.currentPartBytesRemaining(j3);
                        long read2 = access$currentPartBytesRemaining2 == 0 ? -1 : multipartReader.source.read(oyIbF7L6XB2, access$currentPartBytesRemaining2);
                        timeout2.timeout(timeoutNanos, timeUnit);
                        if (oooo0.hasDeadline()) {
                            timeout2.clearDeadline();
                        }
                        return read2;
                    } catch (Throwable th2) {
                        timeout2.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                        if (oooo0.hasDeadline()) {
                            timeout2.clearDeadline();
                        }
                        throw th2;
                    }
                }
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }

        @NotNull
        public Oooo0 timeout() {
            return this.timeout;
        }
    }

    static {
        ByteString.Companion.getClass();
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v3, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public MultipartReader(@NotNull C8770OooO0O0 oooO0O0, @NotNull String str) throws IOException {
        C8255OooO0o0.OooOOO0(oooO0O0, "source");
        C8255OooO0o0.OooOOO0(str, "boundary");
        this.source = oooO0O0;
        this.boundary = str;
        ? obj = new Object();
        obj.o0000OOo("--");
        obj.o0000OOo(str);
        this.dashDashBoundary = obj.o0ooOOo();
        ? obj2 = new Object();
        obj2.o0000OOo("\r\n--");
        obj2.o0000OOo(str);
        this.crlfDashDashBoundary = obj2.o0ooOOo();
    }

    /* access modifiers changed from: private */
    public final long currentPartBytesRemaining(long j) {
        this.source.OoooO0((long) this.crlfDashDashBoundary.size());
        C8803OyIbF7L6XB HISPj7KHQ7 = this.source.HISPj7KHQ7();
        ByteString byteString = this.crlfDashDashBoundary;
        HISPj7KHQ7.getClass();
        C8255OooO0o0.OooOOO0(byteString, "bytes");
        long OooOOO = HISPj7KHQ7.OooOOO(0, byteString);
        return OooOOO == -1 ? Math.min(j, (this.source.HISPj7KHQ7().o000oOoO() - ((long) this.crlfDashDashBoundary.size())) + 1) : Math.min(j, OooOOO);
    }

    @NotNull
    public final String boundary() {
        return this.boundary;
    }

    public void close() throws IOException {
        if (!this.closed) {
            this.closed = true;
            this.currentPart = null;
            this.source.close();
        }
    }

    @Nullable
    public final Part nextPart() throws IOException {
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        } else if (this.noMoreParts) {
            return null;
        } else {
            if (this.partCount != 0 || !this.source.OooOoo0(0, this.dashDashBoundary)) {
                while (true) {
                    long currentPartBytesRemaining = currentPartBytesRemaining(8192);
                    if (currentPartBytesRemaining == 0) {
                        break;
                    }
                    this.source.skip(currentPartBytesRemaining);
                }
                this.source.skip((long) this.crlfDashDashBoundary.size());
            } else {
                this.source.skip((long) this.dashDashBoundary.size());
            }
            boolean z = false;
            while (true) {
                int OooOO0o = this.source.OooOO0o(afterBoundaryOptions);
                if (OooOO0o == -1) {
                    throw new ProtocolException("unexpected characters after boundary");
                } else if (OooOO0o == 0) {
                    this.partCount++;
                    Headers readHeaders = new HeadersReader(this.source).readHeaders();
                    PartSource partSource = new PartSource(this);
                    this.currentPart = partSource;
                    return new Part(readHeaders, SJowARcXwM.OooO0Oo(partSource));
                } else if (OooOO0o != 1) {
                    if (OooOO0o == 2 || OooOO0o == 3) {
                        z = true;
                    }
                } else if (z) {
                    throw new ProtocolException("unexpected characters after boundary");
                } else if (this.partCount != 0) {
                    this.noMoreParts = true;
                    return null;
                } else {
                    throw new ProtocolException("expected at least 1 part");
                }
            }
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MultipartReader(@org.jetbrains.annotations.NotNull okhttp3.ResponseBody r3) throws java.io.IOException {
        /*
            r2 = this;
            java.lang.String r0 = "response"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            oOOO0O0O.oO0oooOO.OooO0O0 r0 = r3.source()
            okhttp3.MediaType r3 = r3.contentType()
            if (r3 != 0) goto L_0x0011
            r3 = 0
            goto L_0x0017
        L_0x0011:
            java.lang.String r1 = "boundary"
            java.lang.String r3 = r3.parameter(r1)
        L_0x0017:
            if (r3 == 0) goto L_0x001d
            r2.<init>(r0, r3)
            return
        L_0x001d:
            java.net.ProtocolException r3 = new java.net.ProtocolException
            java.lang.String r0 = "expected the Content-Type to have a boundary parameter"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.MultipartReader.<init>(okhttp3.ResponseBody):void");
    }
}
