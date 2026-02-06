package oOOO0O0O.o0Oo0Oo;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooOOoo  reason: case insensitive filesystem */
public abstract class C4635OooOOoo {
    private static final int MAX_POWER_OF_TWO_INT = 1073741824;

    public static void HISPj7KHQ7(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static void Wja3o2vx62(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(C2371HISPj7KHQ7.cWbN6pumKk(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }
}
