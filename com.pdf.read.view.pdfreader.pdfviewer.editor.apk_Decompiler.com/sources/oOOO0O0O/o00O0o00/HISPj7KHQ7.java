package oOOO0O0O.o00O0O00;

import android.media.MediaCodec;
import android.os.Handler;
import oOOO0O0O.o0OOoo0O.C4481OooOOOo;
import oOOO0O0O.o0OOoo0O.C4483Wja3o2vx62;
import oOOO0O0O.o0Oo0OoO.C4700SJowARcXwM;
import oOOO0O0O.oo0oOO0.C3534OooO0Oo;

public final /* synthetic */ class HISPj7KHQ7 implements MediaCodec.OnFrameRenderedListener {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Handler.Callback Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ HISPj7KHQ7(Object obj, Handler.Callback callback, int i) {
        this.HISPj7KHQ7 = i;
        this.eyd3OXAZgV = obj;
        this.Wja3o2vx62 = callback;
    }

    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((DxDJysLV5r) this.eyd3OXAZgV).getClass();
                ((C3534OooO0Oo) this.Wja3o2vx62).Wja3o2vx62(j);
                return;
            case 1:
                ((C2077OooOo0o) this.eyd3OXAZgV).getClass();
                ((C3534OooO0Oo) this.Wja3o2vx62).Wja3o2vx62(j);
                return;
            case 2:
                ((C4483Wja3o2vx62) this.eyd3OXAZgV).getClass();
                ((C4700SJowARcXwM) this.Wja3o2vx62).HISPj7KHQ7(j);
                return;
            default:
                ((C4481OooOOOo) this.eyd3OXAZgV).getClass();
                ((C4700SJowARcXwM) this.Wja3o2vx62).HISPj7KHQ7(j);
                return;
        }
    }
}
