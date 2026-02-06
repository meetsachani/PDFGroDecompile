package oOOO0O0O.o0OOo0Oo;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* renamed from: oOOO0O0O.o0OOo0Oo.Oooo00o  reason: case insensitive filesystem */
public final class C4254Oooo00o extends C4240OooOOo0 {
    private static final int FLOAT_NAN_AS_INT = Float.floatToIntBits(Float.NaN);
    private static final double PCM_32_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR = 4.656612875245797E-10d;

    public final C4231OooO0OO eyd3OXAZgV(C4231OooO0OO oooO0OO) {
        int i = oooO0OO.eyd3OXAZgV;
        if (i == 536870912 || i == 805306368 || i == 4) {
            return i != 4 ? new C4231OooO0OO(oooO0OO.HISPj7KHQ7, oooO0OO.Wja3o2vx62, 4) : C4231OooO0OO.BsUTWEAMAI;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(oooO0OO);
    }

    public final void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int i2 = this.Wja3o2vx62.eyd3OXAZgV;
        if (i2 == 536870912) {
            byteBuffer2 = cWbN6pumKk((i / 3) * 4);
            while (position < limit) {
                int floatToIntBits = Float.floatToIntBits((float) (((double) (((byteBuffer.get(position) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((byteBuffer.get(position + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((byteBuffer.get(position + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24))) * PCM_32_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR));
                if (floatToIntBits == FLOAT_NAN_AS_INT) {
                    floatToIntBits = Float.floatToIntBits(0.0f);
                }
                byteBuffer2.putInt(floatToIntBits);
                position += 3;
            }
        } else if (i2 == 805306368) {
            byteBuffer2 = cWbN6pumKk(i);
            while (position < limit) {
                int floatToIntBits2 = Float.floatToIntBits((float) (((double) ((byteBuffer.get(position) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((byteBuffer.get(position + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((byteBuffer.get(position + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((byteBuffer.get(position + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24))) * PCM_32_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR));
                if (floatToIntBits2 == FLOAT_NAN_AS_INT) {
                    floatToIntBits2 = Float.floatToIntBits(0.0f);
                }
                byteBuffer2.putInt(floatToIntBits2);
                position += 4;
            }
        } else {
            throw new IllegalStateException();
        }
        byteBuffer.position(byteBuffer.limit());
        byteBuffer2.flip();
    }
}
