package oOOO0O0O.o0OOo0Oo;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooOOo  reason: case insensitive filesystem */
public final class C4239OooOOo extends C4240OooOOo0 {
    @Nullable
    private int[] outputChannels;
    @Nullable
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

    public final C4231OooO0OO eyd3OXAZgV(C4231OooO0OO oooO0OO) {
        int[] iArr = this.pendingOutputChannels;
        if (iArr == null) {
            return C4231OooO0OO.BsUTWEAMAI;
        }
        if (oooO0OO.eyd3OXAZgV == 2) {
            int length = iArr.length;
            int i = oooO0OO.Wja3o2vx62;
            boolean z = i != length;
            int i2 = 0;
            while (i2 < iArr.length) {
                int i3 = iArr[i2];
                if (i3 < i) {
                    z |= i3 != i2;
                    i2++;
                } else {
                    throw new AudioProcessor$UnhandledAudioFormatException(oooO0OO);
                }
            }
            return z ? new C4231OooO0OO(oooO0OO.HISPj7KHQ7, iArr.length, 2) : C4231OooO0OO.BsUTWEAMAI;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(oooO0OO);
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
