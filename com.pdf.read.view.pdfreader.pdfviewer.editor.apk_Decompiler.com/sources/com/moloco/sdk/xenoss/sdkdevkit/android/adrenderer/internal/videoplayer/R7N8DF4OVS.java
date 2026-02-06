package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import com.google.android.exoplayer2.PlaybackException;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6953OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4207o00oO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS implements C4207o00oO0o {
    public final /* synthetic */ cWbN6pumKk o0000OO0;

    public R7N8DF4OVS(cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = cwbn6pumkk;
    }

    public final void OooOo0(PlaybackException playbackException) {
        DxDJysLV5r dxDJysLV5r;
        C8255OooO0o0.OooOOO0(playbackException, "error");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        cwbn6pumkk.getClass();
        StringBuilder sb = new StringBuilder("Exoplayer error (streaming enabled = ");
        boolean z = cwbn6pumkk.o0000OO;
        MolocoLogger.error$default(molocoLogger, "SimplifiedExoPlayer", C2371HISPj7KHQ7.OooO0oo(sb, z, ')'), playbackException, false, 8, (Object) null);
        if (z && (dxDJysLV5r = cwbn6pumkk.o0000ooO) != null && dxDJysLV5r.R7N8DF4OVS) {
            C6955OooO0oO oooO0oO = (C6955OooO0oO) cwbn6pumkk.o0000Oo0.getValue();
            if ((oooO0oO instanceof OooO0OO) || (oooO0oO instanceof C6954OooO0o0)) {
                MolocoLogger.info$default(molocoLogger, "SimplifiedExoPlayer", "Ignoring exoplayer streaming error as the user has viewed some of the ad already", (Throwable) null, false, 12, (Object) null);
                return;
            } else if ((oooO0oO instanceof OooO0o) || C8255OooO0o0.OooO0o(oooO0oO, C6953OooO0Oo.HISPj7KHQ7)) {
                MolocoLogger.info$default(molocoLogger, "SimplifiedExoPlayer", "Exoplayer streaming failed before any playback started, so report that as error", (Throwable) null, false, 12, (Object) null);
            }
        }
        cwbn6pumkk.o0000o0O.OooO0Oo(l.VAST_AD_EXOPLAYER_VIDEO_LAYER_ERROR);
    }

    public final void OyIbF7L6XB(boolean z) {
        cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        C4159OooOo0o oooOo0o = cwbn6pumkk.o0000oo0;
        long o0OoOo0 = oooOo0o != null ? oooOo0o.o0OoOo0() : 0;
        C4159OooOo0o oooOo0o2 = cwbn6pumkk.o0000oo0;
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(z, true, o0OoOo0 - (oooOo0o2 != null ? oooOo0o2.OooooOo() : 0) > 0);
        C7031OooOo0o oooOo0o3 = cwbn6pumkk.o0000OoO;
        oooOo0o3.getClass();
        oooOo0o3.OooO0o0((Object) null, eyd3oxazgv);
    }

    public final void Wja3o2vx62(int i) {
        if (i == 4) {
            cWbN6pumKk cwbn6pumkk = this.o0000OO0;
            C4159OooOo0o oooOo0o = cwbn6pumkk.o0000oo0;
            OooO0OO oooO0OO = new OooO0OO(oooOo0o != null ? oooOo0o.o0OoOo0() : 1);
            C7031OooOo0o oooOo0o2 = cwbn6pumkk.o0000Oo0;
            oooOo0o2.getClass();
            oooOo0o2.OooO0o0((Object) null, oooO0OO);
            cwbn6pumkk.o000 = false;
            cwbn6pumkk.o000O0o = 0;
        }
    }
}
