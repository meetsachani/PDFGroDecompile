package oOOO0O0O.o00O00oO;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O000o.BsUTWEAMAI;
import oOOO0O0O.o00O000o.Wja3o2vx62;

public final class OooOo00 extends BsUTWEAMAI {
    private int[] outputChannels;
    private int[] pendingOutputChannels;

    public final void DxDJysLV5r() {
        this.outputChannels = this.pendingOutputChannels;
    }

    public final void R7N8DF4OVS() {
        this.outputChannels = null;
        this.pendingOutputChannels = null;
    }

    public final void SJowARcXwM(int[] iArr) {
        this.pendingOutputChannels = iArr;
    }

    public final Wja3o2vx62 eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        int[] iArr = this.pendingOutputChannels;
        if (iArr == null) {
            return Wja3o2vx62.BsUTWEAMAI;
        }
        if (wja3o2vx62.eyd3OXAZgV == 2) {
            int length = iArr.length;
            int i = wja3o2vx62.Wja3o2vx62;
            boolean z = i != length;
            int i2 = 0;
            while (i2 < iArr.length) {
                int i3 = iArr[i2];
                if (i3 < i) {
                    z |= i3 != i2;
                    i2++;
                } else {
                    throw new AudioProcessor$UnhandledAudioFormatException(wja3o2vx62);
                }
            }
            return z ? new Wja3o2vx62(wja3o2vx62.HISPj7KHQ7, iArr.length, 2) : Wja3o2vx62.BsUTWEAMAI;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(wja3o2vx62);
    }

    public final void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = this.outputChannels;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer cWbN6pumKk = cWbN6pumKk(((limit - position) / this.Wja3o2vx62.DxDJysLV5r) * this.eyd3OXAZgV.DxDJysLV5r);
        while (position < limit) {
            for (int i : iArr) {
                cWbN6pumKk.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.Wja3o2vx62.DxDJysLV5r;
        }
        byteBuffer.position(limit);
        cWbN6pumKk.flip();
    }
}
