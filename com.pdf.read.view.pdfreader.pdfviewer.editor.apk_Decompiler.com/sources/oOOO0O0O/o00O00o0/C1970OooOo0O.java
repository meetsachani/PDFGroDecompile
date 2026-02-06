package oOOO0O0O.o00O00o0;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00o.C1938OooO;
import oOOO0O0O.o00O00o.C1949OooOO0o;
import oOOO0O0O.o00O00o.C1953OooOOOo;

/* renamed from: oOOO0O0O.o00O00o0.OooOo0O  reason: case insensitive filesystem */
public abstract class C1970OooOo0O {
    public static C1953OooOOOo HISPj7KHQ7(Context context, C1974OooOoOO oooOoOO, boolean z, String str) {
        MediaMetricsManager SJowARcXwM = C1938OooO.SJowARcXwM(context.getSystemService("media_metrics"));
        C1949OooOO0o oooOO0o = SJowARcXwM == null ? null : new C1949OooOO0o(context, SJowARcXwM.createPlaybackSession());
        if (oooOO0o == null) {
            OooO.R7N8DF4OVS("ExoPlayerImpl", "MediaMetricsService unavailable.");
            return new C1953OooOOOo(LogSessionId.LOG_SESSION_ID_NONE, str);
        }
        if (z) {
            oooOoOO.Oooo0o(oooOO0o);
        }
        return new C1953OooOOOo(oooOO0o.eyd3OXAZgV(), str);
    }
}
