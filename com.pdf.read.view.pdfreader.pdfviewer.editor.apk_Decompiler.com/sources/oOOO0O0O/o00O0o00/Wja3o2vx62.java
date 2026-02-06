package oOOO0O0O.o00O0O00;

import android.os.HandlerThread;
import oOOO0O0O.o0OOoo0O.C4483Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

public final /* synthetic */ class Wja3o2vx62 implements C5382OooOo {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OO = i;
    }

    public final Object get() {
        switch (this.o0000OO0) {
            case 0:
                return new HandlerThread(DxDJysLV5r.OooO0o(this.o0000OO, "ExoPlayer:MediaCodecAsyncAdapter:"));
            case 1:
                return new HandlerThread(DxDJysLV5r.OooO0o(this.o0000OO, "ExoPlayer:MediaCodecQueueingThread:"));
            case 2:
                return new HandlerThread(C4483Wja3o2vx62.OooO0o0(this.o0000OO, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(C4483Wja3o2vx62.OooO0o0(this.o0000OO, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
