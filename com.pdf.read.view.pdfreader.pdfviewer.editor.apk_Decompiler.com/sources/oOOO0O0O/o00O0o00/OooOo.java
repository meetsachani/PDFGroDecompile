package oOOO0O0O.o00O0O00;

import android.media.MediaCodec;
import android.os.Bundle;
import oOOO0O0O.o00O00Oo.C1926DxDJysLV5r;

public final class OooOo implements C2067OooO0o0 {
    private final MediaCodec codec;

    public OooOo(MediaCodec mediaCodec) {
        this.codec = mediaCodec;
    }

    public final void HISPj7KHQ7(Bundle bundle) {
        this.codec.setParameters(bundle);
    }

    public final void R7N8DF4OVS(int i, C1926DxDJysLV5r dxDJysLV5r, long j, int i2) {
        this.codec.queueSecureInputBuffer(i, 0, dxDJysLV5r.HISPj7KHQ7(), j, i2);
    }

    public final void Wja3o2vx62(int i, int i2, int i3, long j) {
        this.codec.queueInputBuffer(i, 0, i2, j, i3);
    }

    public final void eyd3OXAZgV() {
    }

    public final void flush() {
    }

    public final void shutdown() {
    }

    public final void start() {
    }
}
