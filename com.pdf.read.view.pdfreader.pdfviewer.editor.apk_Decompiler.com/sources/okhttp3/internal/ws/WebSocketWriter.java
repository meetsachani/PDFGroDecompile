package okhttp3.internal.ws;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8805SJowARcXwM;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WebSocketWriter implements Closeable {
    private final boolean isClient;
    @Nullable
    private final C8805SJowARcXwM maskCursor;
    @Nullable
    private final byte[] maskKey;
    @NotNull
    private final C8803OyIbF7L6XB messageBuffer = new Object();
    @Nullable
    private MessageDeflater messageDeflater;
    private final long minimumDeflateSize;
    private final boolean noContextTakeover;
    private final boolean perMessageDeflate;
    @NotNull
    private final Random random;
    @NotNull
    private final C8769OooO00o sink;
    @NotNull
    private final C8803OyIbF7L6XB sinkBuffer;
    private boolean writerClosed;

    /* JADX WARNING: type inference failed for: r4v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public WebSocketWriter(boolean z, @NotNull C8769OooO00o oooO00o, @NotNull Random random2, boolean z2, boolean z3, long j) {
        C8255OooO0o0.OooOOO0(oooO00o, "sink");
        C8255OooO0o0.OooOOO0(random2, "random");
        this.isClient = z;
        this.sink = oooO00o;
        this.random = random2;
        this.perMessageDeflate = z2;
        this.noContextTakeover = z3;
        this.minimumDeflateSize = j;
        this.sinkBuffer = oooO00o.HISPj7KHQ7();
        C8805SJowARcXwM sJowARcXwM = null;
        this.maskKey = z ? new byte[4] : null;
        this.maskCursor = z ? new C8805SJowARcXwM() : sJowARcXwM;
    }

    private final void writeControlFrame(int i, ByteString byteString) throws IOException {
        if (!this.writerClosed) {
            int size = byteString.size();
            if (((long) size) <= 125) {
                this.sinkBuffer.o00000o0(i | 128);
                if (this.isClient) {
                    this.sinkBuffer.o00000o0(size | 128);
                    Random random2 = this.random;
                    byte[] bArr = this.maskKey;
                    C8255OooO0o0.OooOO0(bArr);
                    random2.nextBytes(bArr);
                    this.sinkBuffer.o0O0O00(this.maskKey);
                    if (size > 0) {
                        long o000oOoO = this.sinkBuffer.o000oOoO();
                        this.sinkBuffer.o0Oo0oo(byteString);
                        C8803OyIbF7L6XB oyIbF7L6XB = this.sinkBuffer;
                        C8805SJowARcXwM sJowARcXwM = this.maskCursor;
                        C8255OooO0o0.OooOO0(sJowARcXwM);
                        oyIbF7L6XB.OooOOoo(sJowARcXwM);
                        this.maskCursor.eyd3OXAZgV(o000oOoO);
                        WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                        this.maskCursor.close();
                    }
                } else {
                    this.sinkBuffer.o00000o0(size);
                    this.sinkBuffer.o0Oo0oo(byteString);
                }
                this.sink.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        throw new IOException("closed");
    }

    public void close() {
        MessageDeflater messageDeflater2 = this.messageDeflater;
        if (messageDeflater2 != null) {
            messageDeflater2.close();
        }
    }

    @NotNull
    public final Random getRandom() {
        return this.random;
    }

    @NotNull
    public final C8769OooO00o getSink() {
        return this.sink;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final void writeClose(int i, @Nullable ByteString byteString) throws IOException {
        ByteString byteString2 = ByteString.EMPTY;
        if (!(i == 0 && byteString == null)) {
            if (i != 0) {
                WebSocketProtocol.INSTANCE.validateCloseCode(i);
            }
            ? obj = new Object();
            obj.o0000O(i);
            if (byteString != null) {
                obj.o0Oo0oo(byteString);
            }
            byteString2 = obj.o0ooOOo();
        }
        try {
            writeControlFrame(8, byteString2);
        } finally {
            this.writerClosed = true;
        }
    }

    public final void writeMessageFrame(int i, @NotNull ByteString byteString) throws IOException {
        C8255OooO0o0.OooOOO0(byteString, "data");
        if (!this.writerClosed) {
            this.messageBuffer.o0Oo0oo(byteString);
            int i2 = i | 128;
            if (this.perMessageDeflate && ((long) byteString.size()) >= this.minimumDeflateSize) {
                MessageDeflater messageDeflater2 = this.messageDeflater;
                if (messageDeflater2 == null) {
                    messageDeflater2 = new MessageDeflater(this.noContextTakeover);
                    this.messageDeflater = messageDeflater2;
                }
                messageDeflater2.deflate(this.messageBuffer);
                i2 = i | PsExtractor.AUDIO_STREAM;
            }
            long o000oOoO = this.messageBuffer.o000oOoO();
            this.sinkBuffer.o00000o0(i2);
            int i3 = this.isClient ? 128 : 0;
            if (o000oOoO <= 125) {
                this.sinkBuffer.o00000o0(i3 | ((int) o000oOoO));
            } else if (o000oOoO <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                this.sinkBuffer.o00000o0(i3 | 126);
                this.sinkBuffer.o0000O((int) o000oOoO);
            } else {
                this.sinkBuffer.o00000o0(i3 | 127);
                this.sinkBuffer.o000OO(o000oOoO);
            }
            if (this.isClient) {
                Random random2 = this.random;
                byte[] bArr = this.maskKey;
                C8255OooO0o0.OooOO0(bArr);
                random2.nextBytes(bArr);
                this.sinkBuffer.o0O0O00(this.maskKey);
                if (o000oOoO > 0) {
                    C8803OyIbF7L6XB oyIbF7L6XB = this.messageBuffer;
                    C8805SJowARcXwM sJowARcXwM = this.maskCursor;
                    C8255OooO0o0.OooOO0(sJowARcXwM);
                    oyIbF7L6XB.OooOOoo(sJowARcXwM);
                    this.maskCursor.eyd3OXAZgV(0);
                    WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                    this.maskCursor.close();
                }
            }
            this.sinkBuffer.write(this.messageBuffer, o000oOoO);
            this.sink.OooO0o0();
            return;
        }
        throw new IOException("closed");
    }

    public final void writePing(@NotNull ByteString byteString) throws IOException {
        C8255OooO0o0.OooOOO0(byteString, "payload");
        writeControlFrame(9, byteString);
    }

    public final void writePong(@NotNull ByteString byteString) throws IOException {
        C8255OooO0o0.OooOOO0(byteString, "payload");
        writeControlFrame(10, byteString);
    }
}
