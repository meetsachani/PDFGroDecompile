package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public interface kh {

    public interface a {
        void a(@NotNull JSONObject jSONObject);
    }

    @Nullable
    JSONObject a(@NotNull String str);

    @Nullable
    Integer b(@NotNull String str);

    @Nullable
    Boolean c(@NotNull String str);

    @Nullable
    String d(@NotNull String str);
}
