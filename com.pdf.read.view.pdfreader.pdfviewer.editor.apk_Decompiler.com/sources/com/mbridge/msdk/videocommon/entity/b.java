package com.mbridge.msdk.videocommon.entity;

import com.ironsource.e4;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private int f6250b;
    private a c;

    public b(int i, int i2, a aVar) {
        this.a = i;
        this.f6250b = i2;
        this.c = aVar;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.f6250b;
    }

    public static List<b> a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < jSONArray.length()) {
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    int optInt = optJSONObject.optInt("id");
                    int optInt2 = optJSONObject.optInt(e4.f);
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("params");
                    arrayList.add(new b(optInt, optInt2, optJSONObject2 != null ? a.a(optJSONObject2) : null));
                    i++;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return arrayList;
        }
        return null;
    }
}
