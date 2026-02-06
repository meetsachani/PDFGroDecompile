package com.bytedance.sdk.component.Is;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class Da {
    private eAq Is;

    private Da(eAq eaq) {
        this.Is = eaq;
    }

    public static Da Is(eAq eaq) {
        return new Da(eaq);
    }

    public <T> T Is(String str, Type type) throws JSONException {
        Is(str);
        Class<JSONObject> cls = JSONObject.class;
        if (type.equals(cls) || ((type instanceof Class) && cls.isAssignableFrom((Class) type))) {
            return new JSONObject(str);
        }
        return this.Is.Is(str, type);
    }

    public <T> String Is(T t) {
        String str;
        if (t == null) {
            return JsonUtils.EMPTY_JSON;
        }
        if ((t instanceof JSONObject) || (t instanceof JSONArray)) {
            str = t.toString();
        } else {
            str = this.Is.Is(t);
        }
        Is(str);
        return str;
    }

    private static void Is(String str) {
        if (!str.startsWith("{") || !str.endsWith("}")) {
            VH.Is(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
        }
    }
}
