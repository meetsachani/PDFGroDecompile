package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public interface xf extends rb {

    public interface a {
        void a(@Nullable JSONObject jSONObject);
    }

    @NotNull
    JSONObject config();
}
