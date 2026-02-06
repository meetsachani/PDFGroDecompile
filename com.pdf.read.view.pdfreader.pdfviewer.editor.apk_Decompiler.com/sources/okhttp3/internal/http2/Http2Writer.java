package okhttp3.internal.http2;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Http2Writer implements Closeable {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private boolean closed;
    @NotNull
    private final C8803OyIbF7L6XB hpackBuffer;
    @NotNull
    private final Hpack.Writer hpackWriter;
    private int maxFrameSize = 16384;
    @NotNull
    private final C8769OooO00o sink;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public Http2Writer(@NotNull C8769OooO00o oooO00o, boolean z) {
        C8255OooO0o0.OooOOO0(oooO00o, "sink");
        this.sink = oooO00o;
        this.client = z;
        ? obj = new Object();
        this.hpackBuffer = obj;
        this.hpackWriter = new Hpack.Writer(0, false, obj, 3, (C8263OyIbF7L6XB) null);
    }

    private final void writeContinuationFrames(int i, long j) throws IOException {
        while (j > 0) {
            long min = Math.min((long) this.maxFrameSize, j);
            j -= min;
            frameHeader(i, (int) min, 9, j == 0 ? 4 : 0);
            this.sink.write(this.hpackBuffer, min);
        }
    }

    public final synchronized void applyAndAckSettings(@NotNull Settings settings) throws IOException {
        try {
            C8255OooO0o0.OooOOO0(settings, "peerSettings");
            if (!this.closed) {
                this.maxFrameSize = settings.getMaxFrameSize(this.maxFrameSize);
                if (settings.getHeaderTableSize() != -1) {
                    this.hpackWriter.resizeHeaderTable(settings.getHeaderTableSize());
                }
                frameHeader(0, 0, 4, 1);
                this.sink.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void close() throws IOException {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void connectionPreface() throws IOException {
        try {
            if (this.closed) {
                throw new IOException("closed");
            } else if (this.client) {
                Logger logger2 = logger;
                if (logger2.isLoggable(Level.FINE)) {
                    logger2.fine(Util.format(C8255OooO0o0.OoooOoO(Http2.CONNECTION_PREFACE.hex(), ">> CONNECTION "), new Object[0]));
                }
                this.sink.o000000O(Http2.CONNECTION_PREFACE);
                this.sink.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void data(boolean z, int i, @Nullable C8803OyIbF7L6XB oyIbF7L6XB, int i2) throws IOException {
        if (!this.closed) {
            dataFrame(i, z ? 1 : 0, oyIbF7L6XB, i2);
        } else {
            throw new IOException("closed");
        }
    }

    public final void dataFrame(int i, int i2, @Nullable C8803OyIbF7L6XB oyIbF7L6XB, int i3) throws IOException {
        frameHeader(i, i3, 0, i2);
        if (i3 > 0) {
            C8769OooO00o oooO00o = this.sink;
            C8255OooO0o0.OooOO0(oyIbF7L6XB);
            oooO00o.write(oyIbF7L6XB, (long) i3);
        }
    }

    public final synchronized void flush() throws IOException {
        if (!this.closed) {
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final void frameHeader(int i, int i2, int i3, int i4) throws IOException {
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Http2.INSTANCE.frameLog(false, i, i2, i3, i4));
        }
        if (i2 > this.maxFrameSize) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i2).toString());
        } else if ((Integer.MIN_VALUE & i) == 0) {
            Util.writeMedium(this.sink, i2);
            this.sink.writeByte(i3 & 255);
            this.sink.writeByte(i4 & 255);
            this.sink.writeInt(i & Integer.MAX_VALUE);
        } else {
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "reserved bit set: ").toString());
        }
    }

    @NotNull
    public final Hpack.Writer getHpackWriter() {
        return this.hpackWriter;
    }

    public final synchronized void goAway(int i, @NotNull ErrorCode errorCode, @NotNull byte[] bArr) throws IOException {
        try {
            C8255OooO0o0.OooOOO0(errorCode, IronSourceConstants.EVENTS_ERROR_CODE);
            C8255OooO0o0.OooOOO0(bArr, "debugData");
            if (this.closed) {
                throw new IOException("closed");
            } else if (errorCode.getHttpCode() != -1) {
                boolean z = false;
                frameHeader(0, bArr.length + 8, 7, 0);
                this.sink.writeInt(i);
                this.sink.writeInt(errorCode.getHttpCode());
                if (bArr.length == 0) {
                    z = true;
                }
                if (!z) {
                    this.sink.write(bArr);
                }
                this.sink.flush();
            } else {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void headers(boolean z, int i, @NotNull List<Header> list) throws IOException {
        C8255OooO0o0.OooOOO0(list, "headerBlock");
        if (!this.closed) {
            this.hpackWriter.writeHeaders(list);
            long o000oOoO = this.hpackBuffer.o000oOoO();
            long min = Math.min((long) this.maxFrameSize, o000oOoO);
            int i2 = (o000oOoO > min ? 1 : (o000oOoO == min ? 0 : -1));
            int i3 = i2 == 0 ? 4 : 0;
            if (z) {
                i3 |= 1;
            }
            frameHeader(i, (int) min, 1, i3);
            this.sink.write(this.hpackBuffer, min);
            if (i2 > 0) {
                writeContinuationFrames(i, o000oOoO - min);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final int maxDataLength() {
        return this.maxFrameSize;
    }

    public final synchronized void ping(boolean z, int i, int i2) throws IOException {
        if (!this.closed) {
            frameHeader(0, 8, 6, z ? 1 : 0);
            this.sink.writeInt(i);
            this.sink.writeInt(i2);
            this.sink.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void pushPromise(int i, int i2, @NotNull List<Header> list) throws IOException {
        C8255OooO0o0.OooOOO0(list, "requestHeaders");
        if (!this.closed) {
            this.hpackWriter.writeHeaders(list);
            long o000oOoO = this.hpackBuffer.o000oOoO();
            int min = (int) Math.min(((long) this.maxFrameSize) - 4, o000oOoO);
            int i3 = min + 4;
            long j = (long) min;
            int i4 = (o000oOoO > j ? 1 : (o000oOoO == j ? 0 : -1));
            frameHeader(i, i3, 5, i4 == 0 ? 4 : 0);
            this.sink.writeInt(i2 & Integer.MAX_VALUE);
            this.sink.write(this.hpackBuffer, j);
            if (i4 > 0) {
                writeContinuationFrames(i, o000oOoO - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void rstStream(int i, @NotNull ErrorCode errorCode) throws IOException {
        C8255OooO0o0.OooOOO0(errorCode, IronSourceConstants.EVENTS_ERROR_CODE);
        if (this.closed) {
            throw new IOException("closed");
        } else if (errorCode.getHttpCode() != -1) {
            frameHeader(i, 4, 3, 0);
            this.sink.writeInt(errorCode.getHttpCode());
            this.sink.flush();
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final synchronized void settings(@NotNull Settings settings) throws IOException {
        try {
            C8255OooO0o0.OooOOO0(settings, "settings");
            if (!this.closed) {
                int i = 0;
                frameHeader(0, settings.size() * 6, 4, 0);
                while (i < 10) {
                    int i2 = i + 1;
                    if (settings.isSet(i)) {
                        this.sink.writeShort(i != 4 ? i != 7 ? i : 4 : 3);
                        this.sink.writeInt(settings.get(i));
                    }
                    i = i2;
                }
                this.sink.flush();
            } else {
                throw new IOException("closed");
            }
        } finally {
        }
    }

    public final synchronized void windowUpdate(int i, long j) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Long.valueOf(j), "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ").toString());
        } else {
            frameHeader(i, 4, 8, 0);
            this.sink.writeInt((int) j);
            this.sink.flush();
        }
    }
}
