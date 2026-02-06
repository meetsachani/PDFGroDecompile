package oOOO0O0O.o0Oo0oOo;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import oOOO0O0O.o0OOo0O.C4197SJowARcXwM;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o000OOo;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0oOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4721Wja3o2vx62 extends C4197SJowARcXwM {
    private static final int SAMPLE_WINDOW_DURATION_US = 100000;
    private static final String TAG = "CameraMotionRenderer";
    private final C4306cWbN6pumKk buffer = new C4306cWbN6pumKk(1);
    private long lastTimestampUs;
    @Nullable
    private C4709HISPj7KHQ7 listener;
    private long offsetUs;
    private final C4643OooOoo0 scratch = new C4643OooOoo0();

    public C4721Wja3o2vx62() {
        super(6);
    }

    public final int DxDJysLV5r(Oooo000 oooo000) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(oooo000.o0000oO0) ? o000OOo.BsUTWEAMAI(4, 0, 0) : o000OOo.BsUTWEAMAI(0, 0, 0);
    }

    public final void OooOOOO() {
        C4709HISPj7KHQ7 hISPj7KHQ7 = this.listener;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.DxDJysLV5r();
        }
    }

    public final void OooOOo0(long j, boolean z) {
        this.lastTimestampUs = Long.MIN_VALUE;
        C4709HISPj7KHQ7 hISPj7KHQ7 = this.listener;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.DxDJysLV5r();
        }
    }

    public final void OooOo0(Oooo000[] oooo000Arr, long j, long j2) {
        this.offsetUs = j2;
    }

    public final String getName() {
        return TAG;
    }

    public final void handleMessage(int i, Object obj) {
        if (i == 8) {
            this.listener = (C4709HISPj7KHQ7) obj;
        }
    }

    public final boolean isReady() {
        return true;
    }

    public final void render(long j, long j2) {
        float[] fArr;
        while (!OooOO0() && this.lastTimestampUs < 100000 + j) {
            this.buffer.Wja3o2vx62();
            if (OooOo0O(OooO0OO(), this.buffer, 0) == -4 && !this.buffer.DxDJysLV5r(4)) {
                C4306cWbN6pumKk cwbn6pumkk = this.buffer;
                this.lastTimestampUs = cwbn6pumkk.o0000OOo;
                if (this.listener != null && !cwbn6pumkk.DxDJysLV5r(Integer.MIN_VALUE)) {
                    this.buffer.SJowARcXwM();
                    ByteBuffer byteBuffer = this.buffer.o0000OO;
                    int i = C4650Oooo0o0.HISPj7KHQ7;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        this.scratch.OooOoO0(byteBuffer.array(), byteBuffer.limit());
                        this.scratch.OooOoOO(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i2 = 0; i2 < 3; i2++) {
                            fArr2[i2] = Float.intBitsToFloat(this.scratch.OooO0Oo());
                        }
                        fArr = fArr2;
                    }
                    if (fArr != null) {
                        this.listener.HISPj7KHQ7(fArr, this.lastTimestampUs - this.offsetUs);
                    }
                }
            } else {
                return;
            }
        }
    }
}
