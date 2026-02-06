package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8805SJowARcXwM;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Settings;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WebSocketReader implements Closeable {
    private boolean closed;
    @NotNull
    private final C8803OyIbF7L6XB controlFrameBuffer = new Object();
    @NotNull
    private final FrameCallback frameCallback;
    private long frameLength;
    private final boolean isClient;
    private boolean isControlFrame;
    private boolean isFinalFrame;
    @Nullable
    private final C8805SJowARcXwM maskCursor;
    @Nullable
    private final byte[] maskKey;
    @NotNull
    private final C8803OyIbF7L6XB messageFrameBuffer = new Object();
    @Nullable
    private MessageInflater messageInflater;
    private final boolean noContextTakeover;
    private int opcode;
    private final boolean perMessageDeflate;
    private boolean readingCompressedMessage;
    @NotNull
    private final C8770OooO0O0 source;

    public interface FrameCallback {
        void onReadClose(int i, @NotNull String str);

        void onReadMessage(@NotNull String str) throws IOException;

        void onReadMessage(@NotNull ByteString byteString) throws IOException;

        void onReadPing(@NotNull ByteString byteString);

        void onReadPong(@NotNull ByteString byteString);
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public WebSocketReader(boolean z, @NotNull C8770OooO0O0 oooO0O0, @NotNull FrameCallback frameCallback2, boolean z2, boolean z3) {
        C8255OooO0o0.OooOOO0(oooO0O0, "source");
        C8255OooO0o0.OooOOO0(frameCallback2, "frameCallback");
        this.isClient = z;
        this.source = oooO0O0;
        this.frameCallback = frameCallback2;
        this.perMessageDeflate = z2;
        this.noContextTakeover = z3;
        C8805SJowARcXwM sJowARcXwM = null;
        this.maskKey = z ? null : new byte[4];
        this.maskCursor = !z ? new C8805SJowARcXwM() : sJowARcXwM;
    }

    private final void readControlFrame() throws IOException {
        String str;
        short s;
        long j = this.frameLength;
        if (j > 0) {
            this.source.Oooo0OO(this.controlFrameBuffer, j);
            if (!this.isClient) {
                C8803OyIbF7L6XB oyIbF7L6XB = this.controlFrameBuffer;
                C8805SJowARcXwM sJowARcXwM = this.maskCursor;
                C8255OooO0o0.OooOO0(sJowARcXwM);
                oyIbF7L6XB.OooOOoo(sJowARcXwM);
                this.maskCursor.eyd3OXAZgV(0);
                WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                C8805SJowARcXwM sJowARcXwM2 = this.maskCursor;
                byte[] bArr = this.maskKey;
                C8255OooO0o0.OooOO0(bArr);
                webSocketProtocol.toggleMask(sJowARcXwM2, bArr);
                this.maskCursor.close();
            }
        }
        switch (this.opcode) {
            case 8:
                long o000oOoO = this.controlFrameBuffer.o000oOoO();
                if (o000oOoO != 1) {
                    if (o000oOoO != 0) {
                        s = this.controlFrameBuffer.readShort();
                        str = this.controlFrameBuffer.Oooo0o0();
                        String closeCodeExceptionMessage = WebSocketProtocol.INSTANCE.closeCodeExceptionMessage(s);
                        if (closeCodeExceptionMessage != null) {
                            throw new ProtocolException(closeCodeExceptionMessage);
                        }
                    } else {
                        s = 1005;
                        str = "";
                    }
                    this.frameCallback.onReadClose(s, str);
                    this.closed = true;
                    return;
                }
                throw new ProtocolException("Malformed close payload length of 1.");
            case 9:
                this.frameCallback.onReadPing(this.controlFrameBuffer.o0ooOOo());
                return;
            case 10:
                this.frameCallback.onReadPong(this.controlFrameBuffer.o0ooOOo());
                return;
            default:
                throw new ProtocolException(C8255OooO0o0.OoooOoO(Util.toHexString(this.opcode), "Unknown control opcode: "));
        }
    }

    /* JADX INFO: finally extract failed */
    private final void readHeader() throws IOException, ProtocolException {
        boolean z;
        if (!this.closed) {
            long timeoutNanos = this.source.timeout().timeoutNanos();
            this.source.timeout().clearTimeout();
            try {
                int and = Util.and(this.source.readByte(), 255);
                this.source.timeout().timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                int i = and & 15;
                this.opcode = i;
                boolean z2 = false;
                boolean z3 = (and & 128) != 0;
                this.isFinalFrame = z3;
                boolean z4 = (and & 8) != 0;
                this.isControlFrame = z4;
                if (!z4 || z3) {
                    boolean z5 = (and & 64) != 0;
                    if (i == 1 || i == 2) {
                        if (!z5) {
                            z = false;
                        } else if (this.perMessageDeflate) {
                            z = true;
                        } else {
                            throw new ProtocolException("Unexpected rsv1 flag");
                        }
                        this.readingCompressedMessage = z;
                    } else if (z5) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    if ((and & 32) != 0) {
                        throw new ProtocolException("Unexpected rsv2 flag");
                    } else if ((and & 16) == 0) {
                        int and2 = Util.and(this.source.readByte(), 255);
                        if ((and2 & 128) != 0) {
                            z2 = true;
                        }
                        if (z2 == this.isClient) {
                            throw new ProtocolException(this.isClient ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
                        }
                        long j = (long) (and2 & 127);
                        this.frameLength = j;
                        if (j == 126) {
                            this.frameLength = (long) Util.and(this.source.readShort(), (int) Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        } else if (j == 127) {
                            long readLong = this.source.readLong();
                            this.frameLength = readLong;
                            if (readLong < 0) {
                                throw new ProtocolException("Frame length 0x" + Util.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                            }
                        }
                        if (this.isControlFrame && this.frameLength > 125) {
                            throw new ProtocolException("Control frame must be less than 125B.");
                        } else if (z2) {
                            C8770OooO0O0 oooO0O0 = this.source;
                            byte[] bArr = this.maskKey;
                            C8255OooO0o0.OooOO0(bArr);
                            oooO0O0.readFully(bArr);
                        }
                    } else {
                        throw new ProtocolException("Unexpected rsv3 flag");
                    }
                } else {
                    throw new ProtocolException("Control frames must be final.");
                }
            } catch (Throwable th) {
                this.source.timeout().timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                throw th;
            }
        } else {
            throw new IOException("closed");
        }
    }

    private final void readMessage() throws IOException {
        while (!this.closed) {
            long j = this.frameLength;
            if (j > 0) {
                this.source.Oooo0OO(this.messageFrameBuffer, j);
                if (!this.isClient) {
                    C8803OyIbF7L6XB oyIbF7L6XB = this.messageFrameBuffer;
                    C8805SJowARcXwM sJowARcXwM = this.maskCursor;
                    C8255OooO0o0.OooOO0(sJowARcXwM);
                    oyIbF7L6XB.OooOOoo(sJowARcXwM);
                    this.maskCursor.eyd3OXAZgV(this.messageFrameBuffer.o000oOoO() - this.frameLength);
                    WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                    C8805SJowARcXwM sJowARcXwM2 = this.maskCursor;
                    byte[] bArr = this.maskKey;
                    C8255OooO0o0.OooOO0(bArr);
                    webSocketProtocol.toggleMask(sJowARcXwM2, bArr);
                    this.maskCursor.close();
                }
            }
            if (!this.isFinalFrame) {
                readUntilNonControlFrame();
                if (this.opcode != 0) {
                    throw new ProtocolException(C8255OooO0o0.OoooOoO(Util.toHexString(this.opcode), "Expected continuation opcode. Got: "));
                }
            } else {
                return;
            }
        }
        throw new IOException("closed");
    }

    private final void readMessageFrame() throws IOException {
        int i = this.opcode;
        if (i == 1 || i == 2) {
            readMessage();
            if (this.readingCompressedMessage) {
                MessageInflater messageInflater2 = this.messageInflater;
                if (messageInflater2 == null) {
                    messageInflater2 = new MessageInflater(this.noContextTakeover);
                    this.messageInflater = messageInflater2;
                }
                messageInflater2.inflate(this.messageFrameBuffer);
            }
            if (i == 1) {
                this.frameCallback.onReadMessage(this.messageFrameBuffer.Oooo0o0());
            } else {
                this.frameCallback.onReadMessage(this.messageFrameBuffer.o0ooOOo());
            }
        } else {
            throw new ProtocolException(C8255OooO0o0.OoooOoO(Util.toHexString(i), "Unknown opcode: "));
        }
    }

    private final void readUntilNonControlFrame() throws IOException {
        while (!this.closed) {
            readHeader();
            if (this.isControlFrame) {
                readControlFrame();
            } else {
                return;
            }
        }
    }

    public void close() throws IOException {
        MessageInflater messageInflater2 = this.messageInflater;
        if (messageInflater2 != null) {
            messageInflater2.close();
        }
    }

    @NotNull
    public final C8770OooO0O0 getSource() {
        return this.source;
    }

    public final void processNextFrame() throws IOException {
        readHeader();
        if (this.isControlFrame) {
            readControlFrame();
        } else {
            readMessageFrame();
        }
    }
}
