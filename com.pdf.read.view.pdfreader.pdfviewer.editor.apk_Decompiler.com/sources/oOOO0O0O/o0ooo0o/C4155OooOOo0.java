package oOOO0O0O.o0OOo0O;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import oOOO0O0O.o00O00o.C1938OooO;
import oOOO0O0O.o0OOo0OO.C4220OooO0Oo;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;

/* renamed from: oOOO0O0O.o0OOo0O.OooOOo0  reason: case insensitive filesystem */
public abstract class C4155OooOOo0 {
    public static C4223OooO0oo HISPj7KHQ7(Context context, C4159OooOo0o oooOo0o, boolean z) {
        MediaMetricsManager SJowARcXwM = C1938OooO.SJowARcXwM(context.getSystemService("media_metrics"));
        C4220OooO0Oo oooO0Oo = SJowARcXwM == null ? null : new C4220OooO0Oo(context, SJowARcXwM.createPlaybackSession());
        if (oooO0Oo == null) {
            C4632OooOOOo.R7N8DF4OVS("ExoPlayerImpl", "MediaMetricsService unavailable.");
            return new C4223OooO0oo(LogSessionId.LOG_SESSION_ID_NONE);
        }
        if (z) {
            oooOo0o.Oooo(oooO0Oo);
        }
        return new C4223OooO0oo(oooO0Oo.eyd3OXAZgV());
    }
}
