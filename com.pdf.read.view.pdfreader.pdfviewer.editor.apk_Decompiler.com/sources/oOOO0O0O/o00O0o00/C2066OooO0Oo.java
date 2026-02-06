package oOOO0O0O.o00O0O00;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import oOOO0O0O.o00O00Oo.C1926DxDJysLV5r;
import oOOO0O0O.oo0oOO0.C3534OooO0Oo;

/* renamed from: oOOO0O0O.o00O0O00.OooO0Oo  reason: case insensitive filesystem */
public interface C2066OooO0Oo {
    void BsUTWEAMAI(Surface surface);

    ByteBuffer DxDJysLV5r(int i);

    void HISPj7KHQ7(Bundle bundle);

    void OooO00o(int i, boolean z);

    ByteBuffer OooO0O0(int i);

    void OooO0OO(C3534OooO0Oo oooO0Oo, Handler handler);

    boolean OooO0Oo(OooO0OO oooO0OO) {
        return false;
    }

    int OyIbF7L6XB(MediaCodec.BufferInfo bufferInfo);

    void R7N8DF4OVS(int i, C1926DxDJysLV5r dxDJysLV5r, long j, int i2);

    int SJowARcXwM();

    void Wja3o2vx62(int i, int i2, int i3, long j);

    void cWbN6pumKk(int i, long j);

    MediaFormat eyd3OXAZgV();

    void flush();

    void release();

    void setVideoScalingMode(int i);
}
