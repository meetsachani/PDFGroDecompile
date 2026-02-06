package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.unity3d.mediation.impression.LevelPlayImpressionData;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class jm implements ImpressionDataListener {
    @NotNull
    private final LevelPlayImpressionDataListener a;

    public jm(@NotNull LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        C8255OooO0o0.OooOOO0(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = levelPlayImpressionDataListener;
    }

    @NotNull
    public final LevelPlayImpressionDataListener a() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.a, ((jm) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void onImpressionSuccess(@NotNull ImpressionData impressionData) {
        C8255OooO0o0.OooOOO0(impressionData, "impressionData");
        if (impressionData.getAllData() != null) {
            JSONObject allData = impressionData.getAllData();
            C8255OooO0o0.OooOO0o(allData, "impressionData.allData");
            this.a.onImpressionSuccess(new LevelPlayImpressionData(allData));
        }
    }
}
