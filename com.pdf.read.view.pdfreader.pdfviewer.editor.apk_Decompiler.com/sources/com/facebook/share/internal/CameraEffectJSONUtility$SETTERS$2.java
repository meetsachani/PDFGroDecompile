package com.facebook.share.internal;

import com.facebook.share.model.CameraEffectArguments;
import oOOO0O0O.o0OO00Oo.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class CameraEffectJSONUtility$SETTERS$2 implements HISPj7KHQ7 {
    public void setOnArgumentsBuilder(@NotNull CameraEffectArguments.Builder builder, @NotNull String str, @Nullable Object obj) throws JSONException {
        C8255OooO0o0.OooOOO0(builder, "builder");
        C8255OooO0o0.OooOOO0(str, "key");
        throw new IllegalArgumentException("Unexpected type from JSON");
    }

    public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @Nullable Object obj) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "json");
        C8255OooO0o0.OooOOO0(str, "key");
        JSONArray jSONArray = new JSONArray();
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
        for (String put : (String[]) obj) {
            jSONArray.put(put);
        }
        jSONObject.put(str, jSONArray);
    }
}
