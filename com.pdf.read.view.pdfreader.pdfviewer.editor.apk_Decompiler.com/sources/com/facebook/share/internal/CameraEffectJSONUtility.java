package com.facebook.share.internal;

import com.facebook.share.model.CameraEffectArguments;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import oOOO0O0O.o0OO00Oo.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class CameraEffectJSONUtility {
    @NotNull
    public static final CameraEffectJSONUtility INSTANCE = new Object();
    @NotNull
    private static final HashMap<Class<?>, HISPj7KHQ7> SETTERS = kotlin.collections.HISPj7KHQ7.cWbN6pumKk(new Pair(String.class, new Object()), new Pair(String[].class, new Object()), new Pair(JSONArray.class, new Object()));

    @Nullable
    public static final CameraEffectArguments convertToCameraEffectArguments(@Nullable JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        CameraEffectArguments.Builder builder = new CameraEffectArguments.Builder();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj != JSONObject.NULL) {
                HISPj7KHQ7 hISPj7KHQ7 = SETTERS.get(obj.getClass());
                if (hISPj7KHQ7 != null) {
                    C8255OooO0o0.OooOO0o(next, "key");
                    hISPj7KHQ7.setOnArgumentsBuilder(builder, next, obj);
                } else {
                    throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
                }
            }
        }
        return builder.build();
    }

    @Nullable
    public static final JSONObject convertToJSON(@Nullable CameraEffectArguments cameraEffectArguments) throws JSONException {
        if (cameraEffectArguments == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String next : cameraEffectArguments.keySet()) {
            Object obj = cameraEffectArguments.get(next);
            if (obj != null) {
                HISPj7KHQ7 hISPj7KHQ7 = SETTERS.get(obj.getClass());
                if (hISPj7KHQ7 != null) {
                    hISPj7KHQ7.setOnJSON(jSONObject, next, obj);
                } else {
                    throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
                }
            }
        }
        return jSONObject;
    }
}
