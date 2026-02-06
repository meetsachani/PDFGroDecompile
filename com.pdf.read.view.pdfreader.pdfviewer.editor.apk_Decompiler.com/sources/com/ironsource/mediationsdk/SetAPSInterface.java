package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.IronSource;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public interface SetAPSInterface {
    void setAPSData(@NotNull IronSource.AD_UNIT ad_unit, @NotNull JSONObject jSONObject);
}
