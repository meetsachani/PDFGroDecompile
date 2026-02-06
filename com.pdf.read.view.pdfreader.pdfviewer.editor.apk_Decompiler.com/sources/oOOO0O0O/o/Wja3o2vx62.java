package oOOO0O0O.o;

import android.adservices.adid.AdId;
import android.adservices.adselection.AdSelectionConfig;
import android.adservices.adselection.AdSelectionManager;
import android.adservices.adselection.AdSelectionOutcome;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.LeaveCustomAudienceRequest;
import android.adservices.measurement.MeasurementManager;

public abstract /* synthetic */ class Wja3o2vx62 {
    public static /* synthetic */ AdSelectionConfig.Builder DxDJysLV5r() {
        return new AdSelectionConfig.Builder();
    }

    public static /* bridge */ /* synthetic */ AdSelectionOutcome OooO0OO(Object obj) {
        return (AdSelectionOutcome) obj;
    }

    public static /* bridge */ /* synthetic */ MeasurementManager OooO0o(Object obj) {
        return (MeasurementManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class OooO0oo() {
        return MeasurementManager.class;
    }

    public static /* synthetic */ void OooOO0() {
        new LeaveCustomAudienceRequest.Builder();
    }

    public static /* bridge */ /* synthetic */ void OooOOOo(Object obj) {
        AdSelectionManager adSelectionManager = (AdSelectionManager) obj;
    }

    public static /* synthetic */ void OooOo0() {
        new JoinCustomAudienceRequest.Builder();
    }

    public static /* bridge */ /* synthetic */ AdId Wja3o2vx62(Object obj) {
        return (AdId) obj;
    }
}
