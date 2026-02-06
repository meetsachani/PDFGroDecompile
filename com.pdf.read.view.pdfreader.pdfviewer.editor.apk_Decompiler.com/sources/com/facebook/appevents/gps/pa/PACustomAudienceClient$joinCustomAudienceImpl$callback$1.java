package com.facebook.appevents.gps.pa;

import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import com.facebook.appevents.gps.GpsDebugLogger;
import com.facebook.appevents.internal.Constants;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class PACustomAudienceClient$joinCustomAudienceImpl$callback$1 implements OutcomeReceiver {
    public void onResult(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "result");
        Log.i(PACustomAudienceClient.access$getTAG$p(), "Successfully joined custom audience");
        GpsDebugLogger access$getGpsDebugLogger$p = PACustomAudienceClient.access$getGpsDebugLogger$p();
        if (access$getGpsDebugLogger$p != null) {
            access$getGpsDebugLogger$p.log(Constants.GPS_PA_SUCCEED, (Bundle) null);
        } else {
            C8255OooO0o0.Ooooo00("gpsDebugLogger");
            throw null;
        }
    }

    public void onError(@NotNull Exception exc) {
        C8255OooO0o0.OooOOO0(exc, "error");
        Log.e(PACustomAudienceClient.access$getTAG$p(), exc.toString());
        GpsDebugLogger access$getGpsDebugLogger$p = PACustomAudienceClient.access$getGpsDebugLogger$p();
        if (access$getGpsDebugLogger$p != null) {
            Bundle bundle = new Bundle();
            bundle.putString(Constants.GPS_PA_FAILED_REASON, exc.toString());
            Unit unit = Unit.INSTANCE;
            access$getGpsDebugLogger$p.log(Constants.GPS_PA_FAILED, bundle);
            return;
        }
        C8255OooO0o0.Ooooo00("gpsDebugLogger");
        throw null;
    }
}
