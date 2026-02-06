package com.facebook.appevents.gps.topics;

import android.os.OutcomeReceiver;
import android.util.Log;
import com.ironsource.qt;
import oOOO0O0O.eyd3OXAZgV.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class GpsTopicsManager$getTopics$callback$1 implements OutcomeReceiver {
    public void onResult(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, qt.n);
        throw null;
    }

    public void onError(@NotNull Exception exc) {
        C8255OooO0o0.OooOOO0(exc, "error");
        Log.w(GpsTopicsManager.access$getTAG$p(), "GPS_TOPICS_OBSERVATION_FAILURE", exc);
        throw null;
    }

    public /* bridge */ /* synthetic */ void onResult(Object obj) {
        C2371HISPj7KHQ7.OooOo00(obj);
        onResult((Wja3o2vx62) null);
    }
}
