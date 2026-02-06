package oOOO0O0O.o0OOo0Oo;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import okhttp3.internal.ws.RealWebSocket;

/* renamed from: oOOO0O0O.o0OOo0Oo.OoooO00  reason: case insensitive filesystem */
public final class C4262OoooO00 implements C4232OooO0Oo {
    private static final float CLOSE_THRESHOLD = 1.0E-4f;
    private static final int MIN_BYTES_FOR_DURATION_SCALING_CALCULATION = 1024;
    private ByteBuffer buffer;
    private C4231OooO0OO inputAudioFormat;
    private long inputBytes;
    private boolean inputEnded;
    private C4231OooO0OO outputAudioFormat;
    private ByteBuffer outputBuffer;
    private long outputBytes;
    private C4231OooO0OO pendingInputAudioFormat;
    private C4231OooO0OO pendingOutputAudioFormat;
    private int pendingOutputSampleRate;
    private boolean pendingSonicRecreation;
    private float pitch = 1.0f;
    private ShortBuffer shortBuffer;
    @Nullable
    private C4252Oooo sonic;
    private float speed = 1.0f;

    public C4262OoooO00() {
        C4231OooO0OO oooO0OO = C4231OooO0OO.BsUTWEAMAI;
        this.pendingInputAudioFormat = oooO0OO;
        this.pendingOutputAudioFormat = oooO0OO;
        this.inputAudioFormat = oooO0OO;
        this.outputAudioFormat = oooO0OO;
        ByteBuffer byteBuffer = C4232OooO0Oo.HISPj7KHQ7;
        this.buffer = byteBuffer;
        this.shortBuffer = byteBuffer.asShortBuffer();
        this.outputBuffer = byteBuffer;
        this.pendingOutputSampleRate = -1;
    }

    public final void DxDJysLV5r(float f) {
        if (this.speed != f) {
            this.speed = f;
            this.pendingSonicRecreation = true;
        }
    }

    public final C4231OooO0OO HISPj7KHQ7(C4231OooO0OO oooO0OO) {
        if (oooO0OO.eyd3OXAZgV == 2) {
            int i = this.pendingOutputSampleRate;
            if (i == -1) {
                i = oooO0OO.HISPj7KHQ7;
            }
            this.pendingInputAudioFormat = oooO0OO;
            C4231OooO0OO oooO0OO2 = new C4231OooO0OO(i, oooO0OO.Wja3o2vx62, 2);
            this.pendingOutputAudioFormat = oooO0OO2;
            this.pendingSonicRecreation = true;
            return oooO0OO2;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(oooO0OO);
    }

    public final long Wja3o2vx62(long j) {
        if (this.outputBytes < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return (long) (((double) this.speed) * ((double) j));
        }
        long j2 = this.inputBytes;
        C4252Oooo oooo = this.sonic;
        oooo.getClass();
        long SJowARcXwM = j2 - ((long) oooo.SJowARcXwM());
        int i = this.outputAudioFormat.HISPj7KHQ7;
        int i2 = this.inputAudioFormat.HISPj7KHQ7;
        if (i == i2) {
            return C4650Oooo0o0.OooOoO0(j, SJowARcXwM, this.outputBytes);
        }
        return C4650Oooo0o0.OooOoO0(j, SJowARcXwM * ((long) i), this.outputBytes * ((long) i2));
    }

    public final void eyd3OXAZgV(float f) {
        if (this.pitch != f) {
            this.pitch = f;
            this.pendingSonicRecreation = true;
        }
    }

    public final void flush() {
        if (isActive()) {
            C4231OooO0OO oooO0OO = this.pendingInputAudioFormat;
            this.inputAudioFormat = oooO0OO;
            C4231OooO0OO oooO0OO2 = this.pendingOutputAudioFormat;
            this.outputAudioFormat = oooO0OO2;
            if (this.pendingSonicRecreation) {
                this.sonic = new C4252Oooo(oooO0OO.HISPj7KHQ7, oooO0OO.Wja3o2vx62, this.speed, this.pitch, oooO0OO2.HISPj7KHQ7);
            } else {
                C4252Oooo oooo = this.sonic;
                if (oooo != null) {
                    oooo.BsUTWEAMAI();
                }
            }
        }
        this.outputBuffer = C4232OooO0Oo.HISPj7KHQ7;
        this.inputBytes = 0;
        this.outputBytes = 0;
        this.inputEnded = false;
    }

    public final ByteBuffer getOutput() {
        int cWbN6pumKk;
        C4252Oooo oooo = this.sonic;
        if (oooo != null && (cWbN6pumKk = oooo.cWbN6pumKk()) > 0) {
            if (this.buffer.capacity() < cWbN6pumKk) {
                ByteBuffer order = ByteBuffer.allocateDirect(cWbN6pumKk).order(ByteOrder.nativeOrder());
                this.buffer = order;
                this.shortBuffer = order.asShortBuffer();
            } else {
                this.buffer.clear();
                this.shortBuffer.clear();
            }
            oooo.R7N8DF4OVS(this.shortBuffer);
            this.outputBytes += (long) cWbN6pumKk;
            this.buffer.limit(cWbN6pumKk);
            this.outputBuffer = this.buffer;
        }
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = C4232OooO0Oo.HISPj7KHQ7;
        return byteBuffer;
    }

    public final boolean isActive() {
        return this.pendingOutputAudioFormat.HISPj7KHQ7 != -1 && (Math.abs(this.speed - 1.0f) >= CLOSE_THRESHOLD || Math.abs(this.pitch - 1.0f) >= CLOSE_THRESHOLD || this.pendingOutputAudioFormat.HISPj7KHQ7 != this.pendingInputAudioFormat.HISPj7KHQ7);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.sonic;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isEnded() {
        /*
            r1 = this;
            boolean r0 = r1.inputEnded
            if (r0 == 0) goto L_0x0010
            oOOO0O0O.o0OOo0Oo.Oooo r0 = r1.sonic
            if (r0 == 0) goto L_0x000e
            int r0 = r0.cWbN6pumKk()
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0Oo.C4262OoooO00.isEnded():boolean");
    }

    public final void queueEndOfStream() {
        C4252Oooo oooo = this.sonic;
        if (oooo != null) {
            oooo.OooO0O0();
        }
        this.inputEnded = true;
    }

    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C4252Oooo oooo = this.sonic;
            oooo.getClass();
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.inputBytes += (long) remaining;
            oooo.OooO0OO(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    public final void reset() {
        this.speed = 1.0f;
        this.pitch = 1.0f;
        C4231OooO0OO oooO0OO = C4231OooO0OO.BsUTWEAMAI;
        this.pendingInputAudioFormat = oooO0OO;
        this.pendingOutputAudioFormat = oooO0OO;
        this.inputAudioFormat = oooO0OO;
        this.outputAudioFormat = oooO0OO;
        ByteBuffer byteBuffer = C4232OooO0Oo.HISPj7KHQ7;
        this.buffer = byteBuffer;
        this.shortBuffer = byteBuffer.asShortBuffer();
        this.outputBuffer = byteBuffer;
        this.pendingOutputSampleRate = -1;
        this.pendingSonicRecreation = false;
        this.sonic = null;
        this.inputBytes = 0;
        this.outputBytes = 0;
        this.inputEnded = false;
    }
}
