package com.facebook.share.internal;

import com.facebook.share.model.CameraEffectArguments;
import oOOO0O0O.o0OO00Oo.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class CameraEffectJSONUtility$SETTERS$1 implements HISPj7KHQ7 {
    public void setOnArgumentsBuilder(@NotNull CameraEffectArguments.Builder builder, @NotNull String str, @Nullable Object obj) throws JSONException {
        C8255OooO0o0.OooOOO0(builder, "builder");
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
        builder.putArgument(str, (String) obj);
    }

    public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @Nullable Object obj) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "json");
        C8255OooO0o0.OooOOO0(str, "key");
        jSONObject.put(str, obj);
    }
}
