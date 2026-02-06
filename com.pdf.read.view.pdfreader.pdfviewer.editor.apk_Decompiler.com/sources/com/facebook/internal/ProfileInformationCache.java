package com.facebook.internal;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class ProfileInformationCache {
    @NotNull
    public static final ProfileInformationCache INSTANCE = new Object();
    @NotNull
    private static final ConcurrentHashMap<String, JSONObject> infoCache = new ConcurrentHashMap<>();

    @Nullable
    public static final JSONObject getProfileInformation(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, SDKConstants.PARAM_ACCESS_TOKEN);
        return infoCache.get(str);
    }

    public static final void putProfileInformation(@NotNull String str, @NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(jSONObject, "value");
        infoCache.put(str, jSONObject);
    }
}
