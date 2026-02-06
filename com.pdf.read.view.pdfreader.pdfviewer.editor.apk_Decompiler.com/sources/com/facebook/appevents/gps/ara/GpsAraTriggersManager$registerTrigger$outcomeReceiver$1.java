package com.facebook.appevents.gps.ara;

import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import com.facebook.appevents.gps.GpsDebugLogger;
import com.facebook.appevents.internal.Constants;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class GpsAraTriggersManager$registerTrigger$outcomeReceiver$1 implements OutcomeReceiver {
    public void onResult(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "result");
        Log.d(GpsAraTriggersManager.access$getTAG$p(), "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
        GpsDebugLogger access$getGpsDebugLogger$p = GpsAraTriggersManager.access$getGpsDebugLogger$p();
        if (access$getGpsDebugLogger$p != null) {
            access$getGpsDebugLogger$p.log(Constants.GPS_ARA_SUCCEED, (Bundle) null);
        } else {
            C8255OooO0o0.Ooooo00("gpsDebugLogger");
            throw null;
        }
    }

    public void onError(@NotNull Exception exc) {
        C8255OooO0o0.OooOOO0(exc, "error");
        Log.d(GpsAraTriggersManager.access$getTAG$p(), "OUTCOME_RECEIVER_TRIGGER_FAILURE");
        GpsDebugLogger access$getGpsDebugLogger$p = GpsAraTriggersManager.access$getGpsDebugLogger$p();
        if (access$getGpsDebugLogger$p != null) {
            Bundle bundle = new Bundle();
            bundle.putString(Constants.GPS_ARA_FAILED_REASON, exc.toString());
            Unit unit = Unit.INSTANCE;
            access$getGpsDebugLogger$p.log(Constants.GPS_ARA_FAILED, bundle);
            return;
        }
        C8255OooO0o0.Ooooo00("gpsDebugLogger");
        throw null;
    }
}
