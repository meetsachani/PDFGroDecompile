package oOOO0O0O.oo0oOO0;

import android.content.Context;
import oOOO0O0O.o00O000.C1892Oooo0oO;
import oOOO0O0O.o00O000.C1905Ooooo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class Wja3o2vx62 {
    private boolean built;
    /* access modifiers changed from: private */
    public oOOO0O0O.o00O00O.Wja3o2vx62 clock = oOOO0O0O.o00O00O.Wja3o2vx62.HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final Context context;
    /* access modifiers changed from: private */
    public C1892Oooo0oO previewingVideoGraphFactory;
    private C1905Ooooo0o videoFrameProcessorFactory;
    /* access modifiers changed from: private */
    public final OooOO0 videoFrameReleaseControl;

    public Wja3o2vx62(Context context2, OooOO0 oooOO0) {
        this.context = context2.getApplicationContext();
        this.videoFrameReleaseControl = oooOO0;
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.Object, oOOO0O0O.o00O000.Ooooo0o] */
    public final SJowARcXwM BsUTWEAMAI() {
        C8253OooO0Oo.OooOOO0(!this.built);
        if (this.previewingVideoGraphFactory == null) {
            if (this.videoFrameProcessorFactory == null) {
                this.videoFrameProcessorFactory = new Object();
            }
            this.previewingVideoGraphFactory = new DxDJysLV5r(this.videoFrameProcessorFactory);
        }
        SJowARcXwM sJowARcXwM = new SJowARcXwM(this);
        this.built = true;
        return sJowARcXwM;
    }

    public final void R7N8DF4OVS(oOOO0O0O.o00O00O.Wja3o2vx62 wja3o2vx62) {
        this.clock = wja3o2vx62;
    }
}
