package oOOO0O0O.o00O0Oo;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.C1973OooOoO0;
import oOOO0O0O.o00O00o0.SJowARcXwM;
import oOOO0O0O.o00O00o0.o00O0O;

public final class Wja3o2vx62 extends SJowARcXwM {
    private static final int SAMPLE_WINDOW_DURATION_US = 100000;
    private static final String TAG = "CameraMotionRenderer";
    private final C1930R7N8DF4OVS buffer = new C1930R7N8DF4OVS(1);
    private long lastTimestampUs;
    private C2144HISPj7KHQ7 listener;
    private long offsetUs;
    private final C1913OooOOOo scratch = new C1913OooOOOo();

    public Wja3o2vx62() {
        super(6);
    }

    public final int BsUTWEAMAI(androidx.media3.common.Wja3o2vx62 wja3o2vx62) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(wja3o2vx62.OooO0o0) ? o00O0O.SJowARcXwM(4, 0, 0, 0) : o00O0O.SJowARcXwM(0, 0, 0, 0);
    }

    public final void OooOo(long j, boolean z) {
        this.lastTimestampUs = Long.MIN_VALUE;
        C2144HISPj7KHQ7 hISPj7KHQ7 = this.listener;
        if (hISPj7KHQ7 != null) {
            ((C1973OooOoO0) hISPj7KHQ7).DxDJysLV5r();
        }
    }

    public final void OooOo0O() {
        C2144HISPj7KHQ7 hISPj7KHQ7 = this.listener;
        if (hISPj7KHQ7 != null) {
            ((C1973OooOoO0) hISPj7KHQ7).DxDJysLV5r();
        }
    }

    public final void OooOooO(androidx.media3.common.Wja3o2vx62[] wja3o2vx62Arr, long j, long j2) {
        this.offsetUs = j2;
    }

    public final String getName() {
        return TAG;
    }

    public final void handleMessage(int i, Object obj) {
        if (i == 8) {
            this.listener = (C2144HISPj7KHQ7) obj;
        }
    }

    public final boolean isReady() {
        return true;
    }

    public final void render(long j, long j2) {
        float[] fArr;
        while (!OooOOo0() && this.lastTimestampUs < 100000 + j) {
            this.buffer.Wja3o2vx62();
            if (OooOooo(OooO(), this.buffer, 0) == -4 && !this.buffer.eyd3OXAZgV(4)) {
                long j3 = this.buffer.o0000Oo0;
                this.lastTimestampUs = j3;
                boolean z = j3 < OooOO0();
                if (this.listener != null && !z) {
                    this.buffer.cWbN6pumKk();
                    ByteBuffer byteBuffer = this.buffer.o0000OOO;
                    int i = C1919OooOo0o.HISPj7KHQ7;
                    if (byteBuffer.remaining() != 16) {
                        fArr = null;
                    } else {
                        this.scratch.OooOoo0(byteBuffer.array(), byteBuffer.limit());
                        this.scratch.OooOooO(byteBuffer.arrayOffset() + 4);
                        float[] fArr2 = new float[3];
                        for (int i2 = 0; i2 < 3; i2++) {
                            fArr2[i2] = Float.intBitsToFloat(this.scratch.OooO0o());
                        }
                        fArr = fArr2;
                    }
                    if (fArr != null) {
                        ((C1973OooOoO0) this.listener).HISPj7KHQ7(fArr, this.lastTimestampUs - this.offsetUs);
                    }
                }
            } else {
                return;
            }
        }
    }
}
