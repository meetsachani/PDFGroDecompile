package oOOO0O0O.o0O00o00;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import oOOO0O0O.o0O00O0o.C3609OooO0o0;
import oOOO0O0O.o0O00Ooo.C3670OooOOo;
import oOOO0O0O.o0O00Ooo.C3679OooOoo;
import oOOO0O0O.o0O00Ooo.C3680OooOoo0;
import oOOO0O0O.o0O00Ooo.C3681OooOooO;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4733cWbN6pumKk;

public final class Wja3o2vx62 implements C3681OooOooO {
    public static final C4733cWbN6pumKk HISPj7KHQ7 = C4733cWbN6pumKk.Wja3o2vx62(Integer.valueOf(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS), "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");
    @Nullable
    private final C3680OooOoo0 modelCache;

    public Wja3o2vx62(C3680OooOoo0 oooOoo0) {
        this.modelCache = oooOoo0;
    }

    public final /* bridge */ /* synthetic */ boolean HISPj7KHQ7(Object obj) {
        C3670OooOOo oooOOo = (C3670OooOOo) obj;
        return true;
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        C3670OooOOo oooOOo = (C3670OooOOo) obj;
        C3680OooOoo0 oooOoo0 = this.modelCache;
        if (oooOoo0 != null) {
            C3670OooOOo oooOOo2 = (C3670OooOOo) oooOoo0.HISPj7KHQ7(oooOOo);
            if (oooOOo2 == null) {
                this.modelCache.Wja3o2vx62(oooOOo, oooOOo);
            } else {
                oooOOo = oooOOo2;
            }
        }
        return new C3679OooOoo(oooOOo, new C3609OooO0o0(oooOOo, ((Integer) sJowARcXwM.eyd3OXAZgV(HISPj7KHQ7)).intValue()));
    }
}
