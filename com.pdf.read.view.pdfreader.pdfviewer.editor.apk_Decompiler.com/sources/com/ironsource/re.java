package com.ironsource;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.ne;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class re {
    private static final String a = "adunit_data";

    public void a(Context context) {
        oe.b().c(context);
    }

    public void a(@NotNull String str, @NotNull ne.a aVar) {
        JSONObject optJSONObject;
        try {
            String name = aVar.name();
            oe b2 = oe.b();
            JSONObject optJSONObject2 = b2.b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(a);
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject(name)) != null && optJSONObject.remove(str) != null) {
                b2.b(a, optJSONObject2.put(name, optJSONObject));
            }
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
        }
    }

    public void a(String str, Object obj) {
        oe.b().b(str, obj);
    }

    public void a(@NotNull String str, @NotNull Object obj, @NotNull ne.a aVar) {
        try {
            String name = aVar.name();
            oe b2 = oe.b();
            JSONObject optJSONObject = b2.b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(a);
            if (optJSONObject == null) {
                b2.b(a, new JSONObject().put(name, new JSONObject().put(str, obj)));
                return;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(name);
            if (optJSONObject2 == null) {
                b2.b(a, optJSONObject.put(name, new JSONObject().put(str, obj)));
            } else {
                b2.b(a, optJSONObject.put(name, optJSONObject2.put(str, obj)));
            }
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
        }
    }

    public void a(String str, JSONArray jSONArray) {
        oe.b().a(str, jSONArray);
    }

    public void a(String str, JSONObject jSONObject) {
        oe.b().a(str, jSONObject);
    }

    public void a(Map<String, Object> map) {
        oe.b().a(map);
    }
}
