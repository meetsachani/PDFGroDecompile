package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.ironsource.s;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.videocommon.entity.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private Map<String, Integer> a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, c> f6255b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;
    private int i = 0;
    private String j;
    private String k = "";
    private String l = "";

    public String a() {
        return this.j;
    }

    public void b(String str) {
        this.j = str;
    }

    public void c(String str) {
        this.l = str;
    }

    public void d(String str) {
        this.k = str;
    }

    public void e(long j2) {
        this.d = j2;
    }

    public String f() {
        return this.l;
    }

    public Map<String, c> g() {
        return this.f6255b;
    }

    public long h() {
        return this.d * 1000;
    }

    public long i() {
        return this.g;
    }

    public String j() {
        return this.k;
    }

    public JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Integer> map = this.a;
            if (map != null && map.size() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry next : this.a.entrySet()) {
                        jSONObject2.put((String) next.getKey(), ((Integer) next.getValue()).intValue());
                    }
                    jSONObject.put("caplist", jSONObject2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            Map<String, c> map2 = this.f6255b;
            if (map2 != null && map2.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry next2 : this.f6255b.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        String str = (String) next2.getKey();
                        c cVar = (c) next2.getValue();
                        if (cVar != null) {
                            jSONObject3.put("name", cVar.c());
                            jSONObject3.put("amount", cVar.a());
                            jSONObject3.put("id", str);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put(s.j, jSONArray);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            jSONObject.put("getpf", this.c);
            jSONObject.put("ruct", this.d);
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, this.e);
            jSONObject.put("dlct", this.f);
            jSONObject.put("vcct", this.g);
            jSONObject.put("current_time", this.h);
            jSONObject.put("vtag", this.k);
            jSONObject.put("isDefault", this.i);
            return jSONObject;
        } catch (Exception e4) {
            e4.printStackTrace();
            return jSONObject;
        }
    }

    public void a(long j2) {
        this.h = j2;
    }

    public void b(long j2) {
        this.f = j2;
    }

    public void c(long j2) {
        this.c = j2;
    }

    public long d() {
        return this.c * 1000;
    }

    public long e() {
        return this.e * 1000;
    }

    public void f(long j2) {
        this.g = j2;
    }

    public void a(Map<String, Integer> map) {
        this.a = map;
    }

    public long b() {
        return this.h;
    }

    public long c() {
        return this.f;
    }

    public void d(long j2) {
        this.e = j2;
    }

    public void a(int i2) {
        this.i = i2;
    }

    public void b(Map<String, c> map) {
        this.f6255b = map;
    }

    public static a a(String str) {
        a aVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                a aVar2 = new a();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject optJSONObject = jSONObject.optJSONObject("caplist");
                    aVar2.b(jSONObject.optString("ab_id", ""));
                    aVar2.c(jSONObject.optString("rid", ""));
                    if (optJSONObject != null && optJSONObject.length() > 0) {
                        HashMap hashMap = new HashMap();
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys != null && keys.hasNext()) {
                            String next = keys.next();
                            int optInt = optJSONObject.optInt(next, 1000);
                            if (!TextUtils.isEmpty(next)) {
                                if (TextUtils.isEmpty(next) || optInt != 0) {
                                    hashMap.put(next, Integer.valueOf(optInt));
                                } else {
                                    hashMap.put(next, 1000);
                                }
                            }
                        }
                        aVar2.a((Map<String, Integer>) hashMap);
                    }
                    aVar2.b(c.a(jSONObject.optJSONArray(s.j)));
                    aVar2.c(jSONObject.optLong("getpf", 43200));
                    aVar2.e(jSONObject.optLong("ruct", 5400));
                    aVar2.d(jSONObject.optLong(CampaignEx.JSON_KEY_PLCT, 3600));
                    aVar2.b(jSONObject.optLong("dlct", 3600));
                    aVar2.f(jSONObject.optLong("vcct", 5));
                    aVar2.a(jSONObject.optLong("current_time"));
                    aVar2.d(jSONObject.optString("vtag", ""));
                    return aVar2;
                } catch (Exception e2) {
                    e = e2;
                    aVar = aVar2;
                    e.printStackTrace();
                    return aVar;
                }
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                return aVar;
            }
        }
        return aVar;
    }
}
