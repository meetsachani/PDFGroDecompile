package com.facebook.share.internal;

import com.facebook.share.model.CameraEffectArguments;
import java.util.ArrayList;
import oOOO0O0O.o0OO00Oo.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class CameraEffectJSONUtility$SETTERS$3 implements HISPj7KHQ7 {
    public void setOnArgumentsBuilder(@NotNull CameraEffectArguments.Builder builder, @NotNull String str, @Nullable Object obj) throws JSONException {
        C8255OooO0o0.OooOOO0(builder, "builder");
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type org.json.JSONArray");
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        int i = 0;
        while (i < length) {
            Object obj2 = jSONArray.get(i);
            if (obj2 instanceof String) {
                arrayList.add(obj2);
                i++;
            } else {
                throw new IllegalArgumentException("Unexpected type in an array: " + obj2.getClass());
            }
        }
        builder.putArgument(str, (String[]) arrayList.toArray(new String[0]));
    }

    public void setOnJSON(@NotNull JSONObject jSONObject, @NotNull String str, @Nullable Object obj) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "json");
        C8255OooO0o0.OooOOO0(str, "key");
        throw new IllegalArgumentException("JSONArray's are not supported in bundles.");
    }
}
