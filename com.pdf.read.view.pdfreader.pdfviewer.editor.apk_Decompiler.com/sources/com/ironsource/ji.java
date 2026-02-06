package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public interface ji {

    public interface a {
        void a(@NotNull au auVar);
    }

    int a(@NotNull IronSource.AD_UNIT ad_unit);

    @NotNull
    List<String> a();

    @NotNull
    Map<String, JSONObject> a(@NotNull xt xtVar);

    @NotNull
    JSONObject a(@NotNull ju juVar);
}
