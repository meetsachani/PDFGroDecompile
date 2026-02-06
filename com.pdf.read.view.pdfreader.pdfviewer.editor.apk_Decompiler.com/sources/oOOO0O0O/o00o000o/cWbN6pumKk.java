package oOOO0O0O.o00O000o;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import okhttp3.internal.ws.RealWebSocket;

public final class cWbN6pumKk implements eyd3OXAZgV {
    private static final float CLOSE_THRESHOLD = 1.0E-4f;
    private static final int MIN_BYTES_FOR_DURATION_SCALING_CALCULATION = 1024;
    private ByteBuffer buffer;
    private Wja3o2vx62 inputAudioFormat;
    private long inputBytes;
    private boolean inputEnded;
    private Wja3o2vx62 outputAudioFormat;
    private ByteBuffer outputBuffer;
    private long outputBytes;
    private Wja3o2vx62 pendingInputAudioFormat;
    private Wja3o2vx62 pendingOutputAudioFormat;
    private int pendingOutputSampleRate;
    private boolean pendingSonicRecreation;
    private float pitch = 1.0f;
    private ShortBuffer shortBuffer;
    private R7N8DF4OVS sonic;
    private float speed = 1.0f;

    public cWbN6pumKk() {
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.BsUTWEAMAI;
        this.pendingInputAudioFormat = wja3o2vx62;
        this.pendingOutputAudioFormat = wja3o2vx62;
        this.inputAudioFormat = wja3o2vx62;
        this.outputAudioFormat = wja3o2vx62;
        ByteBuffer byteBuffer = eyd3OXAZgV.HISPj7KHQ7;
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

    public final Wja3o2vx62 HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62.eyd3OXAZgV == 2) {
            int i = this.pendingOutputSampleRate;
            if (i == -1) {
                i = wja3o2vx62.HISPj7KHQ7;
            }
            this.pendingInputAudioFormat = wja3o2vx62;
            Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(i, wja3o2vx62.Wja3o2vx62, 2);
            this.pendingOutputAudioFormat = wja3o2vx622;
            this.pendingSonicRecreation = true;
            return wja3o2vx622;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(wja3o2vx62);
    }

    public final long Wja3o2vx62(long j) {
        if (this.outputBytes < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return (long) (((double) this.speed) * ((double) j));
        }
        long j2 = this.inputBytes;
        R7N8DF4OVS r7n8df4ovs = this.sonic;
        r7n8df4ovs.getClass();
        long SJowARcXwM = j2 - ((long) r7n8df4ovs.SJowARcXwM());
        int i = this.outputAudioFormat.HISPj7KHQ7;
        int i2 = this.inputAudioFormat.HISPj7KHQ7;
        if (i == i2) {
            return C1919OooOo0o.OooOoo0(j, SJowARcXwM, this.outputBytes, RoundingMode.FLOOR);
        }
        return C1919OooOo0o.OooOoo0(j, SJowARcXwM * ((long) i), this.outputBytes * ((long) i2), RoundingMode.FLOOR);
    }

    public final void eyd3OXAZgV(float f) {
        if (this.pitch != f) {
            this.pitch = f;
            this.pendingSonicRecreation = true;
        }
    }

    public final void flush() {
        if (isActive()) {
            Wja3o2vx62 wja3o2vx62 = this.pendingInputAudioFormat;
            this.inputAudioFormat = wja3o2vx62;
            Wja3o2vx62 wja3o2vx622 = this.pendingOutputAudioFormat;
            this.outputAudioFormat = wja3o2vx622;
            if (this.pendingSonicRecreation) {
                this.sonic = new R7N8DF4OVS(wja3o2vx62.HISPj7KHQ7, wja3o2vx62.Wja3o2vx62, this.speed, this.pitch, wja3o2vx622.HISPj7KHQ7);
            } else {
                R7N8DF4OVS r7n8df4ovs = this.sonic;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.BsUTWEAMAI();
                }
            }
        }
        this.outputBuffer = eyd3OXAZgV.HISPj7KHQ7;
        this.inputBytes = 0;
        this.outputBytes = 0;
        this.inputEnded = false;
    }

    public final ByteBuffer getOutput() {
        int cWbN6pumKk;
        R7N8DF4OVS r7n8df4ovs = this.sonic;
        if (r7n8df4ovs != null && (cWbN6pumKk = r7n8df4ovs.cWbN6pumKk()) > 0) {
            if (this.buffer.capacity() < cWbN6pumKk) {
                ByteBuffer order = ByteBuffer.allocateDirect(cWbN6pumKk).order(ByteOrder.nativeOrder());
                this.buffer = order;
                this.shortBuffer = order.asShortBuffer();
            } else {
                this.buffer.clear();
                this.shortBuffer.clear();
            }
            r7n8df4ovs.R7N8DF4OVS(this.shortBuffer);
            this.outputBytes += (long) cWbN6pumKk;
            this.buffer.limit(cWbN6pumKk);
            this.outputBuffer = this.buffer;
        }
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = eyd3OXAZgV.HISPj7KHQ7;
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
            oOOO0O0O.o00O000o.R7N8DF4OVS r0 = r1.sonic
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O000o.cWbN6pumKk.isEnded():boolean");
    }

    public final void queueEndOfStream() {
        R7N8DF4OVS r7n8df4ovs = this.sonic;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.OooO0O0();
        }
        this.inputEnded = true;
    }

    public final void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            R7N8DF4OVS r7n8df4ovs = this.sonic;
            r7n8df4ovs.getClass();
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.inputBytes += (long) remaining;
            r7n8df4ovs.OooO0OO(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    public final void reset() {
        this.speed = 1.0f;
        this.pitch = 1.0f;
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.BsUTWEAMAI;
        this.pendingInputAudioFormat = wja3o2vx62;
        this.pendingOutputAudioFormat = wja3o2vx62;
        this.inputAudioFormat = wja3o2vx62;
        this.outputAudioFormat = wja3o2vx62;
        ByteBuffer byteBuffer = eyd3OXAZgV.HISPj7KHQ7;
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
