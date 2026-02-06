package com.apm.insight.entity;

import android.content.Context;
import com.apm.insight.e;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.b;
import com.ironsource.d9;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private Header f3179b;

    public a() {
        JSONObject jSONObject = new JSONObject();
        this.a = jSONObject;
        try {
            jSONObject.put("apm_id", "20000001");
        } catch (JSONException unused) {
        }
    }

    public static a a(long j, Context context, Throwable th) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        a aVar = new a();
        aVar.a("isJava", (Object) 1);
        aVar.a("data", (Object) m.a(th));
        aVar.a("crash_time", (Object) Long.valueOf(j));
        aVar.a("process_name", (Object) com.apm.insight.l.a.b());
        if (!com.apm.insight.l.a.b(context)) {
            aVar.a("remote_process", (Object) 1);
        }
        return aVar;
    }

    public static boolean c(String str) {
        return b.b(str) > 350;
    }

    public final void b() {
        a("has_logcat", String.valueOf(a()));
    }

    public final Header d() {
        if (this.f3179b == null) {
            Header header = new Header(e.g());
            this.f3179b = header;
            a(header);
        }
        return this.f3179b;
    }

    public static boolean b(String str) {
        return b.a(str) > 960;
    }

    public final JSONObject c() {
        return this.a;
    }

    public final a b(Map<Integer, String> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            for (Integer next : map.keySet()) {
                try {
                    jSONObject.put(String.valueOf(next), map.get(next));
                } catch (JSONException e) {
                    com.apm.insight.a.b((Throwable) e);
                }
            }
            try {
                this.a.put("sdk_info", jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return this;
    }

    public final void c(JSONObject jSONObject) {
        b(this.a, jSONObject);
    }

    public a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final a c(Map<? extends String, ? extends String> map) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (map != null) {
            Object opt = this.a.opt("data");
            if (opt instanceof JSONArray) {
                jSONObject = ((JSONArray) opt).optJSONObject(0);
            } else {
                jSONObject = this.a;
            }
            if (jSONObject == null) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = jSONObject.optJSONObject("filters");
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                    a("filters", (Object) jSONObject2);
                }
            }
            for (Map.Entry next : map.entrySet()) {
                try {
                    jSONObject2.put((String) next.getKey(), next.getValue());
                } catch (JSONException unused) {
                }
            }
            a("filters", (Object) jSONObject2);
        }
        return this;
    }

    public static boolean a(String str) {
        return ((long) b.c(str)) > com.apm.insight.nativecrash.a.g();
    }

    public final a a(Header header) {
        a("header", (Object) header.f());
        this.f3179b = header;
        return this;
    }

    public final a b(JSONObject jSONObject) {
        a(this.a, jSONObject);
        return this;
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null && jSONObject2.length() > 0) {
            try {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = jSONObject.opt(next);
                    if (opt == null) {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } else if (opt instanceof JSONObject) {
                        b(jSONObject.getJSONObject(next), jSONObject2.getJSONObject(next));
                    } else if (opt instanceof JSONArray) {
                        JSONArray optJSONArray = jSONObject2.optJSONArray(next);
                        if (optJSONArray != null) {
                            JSONArray jSONArray = (JSONArray) opt;
                            if (jSONArray.length() != 1 || !(jSONArray.opt(0) instanceof JSONObject) || !(optJSONArray.opt(0) instanceof JSONObject)) {
                                for (int i = 0; i < optJSONArray.length(); i++) {
                                    jSONArray.put(optJSONArray.get(i));
                                }
                            } else {
                                b(jSONArray.getJSONObject(0), optJSONArray.getJSONObject(0));
                            }
                        }
                    } else {
                        jSONObject.put(next, jSONObject2.opt(next));
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public final a a(JSONObject jSONObject) {
        a("header", (Object) jSONObject);
        return this;
    }

    public static void a(JSONObject jSONObject, Map<? extends String, ? extends String> map) {
        if (map != null) {
            try {
                for (Map.Entry next : map.entrySet()) {
                    jSONObject.put((String) next.getKey(), next.getValue());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(JSONObject jSONObject, Throwable th) {
        if (jSONObject.opt("npth_err_info") == null) {
            try {
                jSONObject.put("npth_err_info", m.a(th));
            } catch (Throwable unused) {
            }
        } else {
            int i = 0;
            while (i < 5) {
                if (jSONObject.opt("npth_err_info" + i) == null) {
                    try {
                        jSONObject.put("npth_err_info" + i, m.a(th));
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                } else {
                    i++;
                }
            }
        }
    }

    public final a a(long j) {
        try {
            a("app_start_time", (Object) Long.valueOf(j));
            a("app_start_time_readable", (Object) new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(j)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public final a a(com.apm.insight.runtime.a.b bVar) {
        a("activity_trace", (Object) bVar.g());
        a("activity_track", bVar.i());
        return this;
    }

    public final a a(Map<String, Integer> map) {
        JSONArray jSONArray = new JSONArray();
        if (map == null) {
            try {
                this.a.put("plugin_info", jSONArray);
                return this;
            } catch (Exception unused) {
            }
        } else {
            for (String next : map.keySet()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("package_name", next);
                jSONObject.put("version_code", map.get(next));
                jSONArray.put(jSONObject);
            }
            this.a.put("plugin_info", jSONArray);
            return this;
        }
    }

    public final a b(String str, String str2) {
        Object opt = this.a.opt("data");
        if (opt instanceof JSONArray) {
            a(((JSONArray) opt).optJSONObject(0), "custom", str, str2);
        } else {
            a(this.a, "custom", str, str2);
        }
        return this;
    }

    public final a a(int i, String str) {
        try {
            this.a.put("miniapp_id", i);
            this.a.put("miniapp_version", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this;
    }

    public final a a(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null || list.isEmpty()) {
            a("patch_info", (Object) jSONArray);
            return this;
        }
        for (String put : list) {
            jSONArray.put(put);
        }
        a("patch_info", (Object) jSONArray);
        return this;
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = jSONObject;
        JSONObject jSONObject4 = jSONObject2;
        try {
            jSONObject3.put(d9.a.k, jSONObject4);
        } catch (Throwable unused) {
        }
        long optLong = jSONObject4.optLong("inner_free");
        long optLong2 = jSONObject4.optLong("sdcard_free");
        long optLong3 = jSONObject4.optLong("inner_free_real");
        String str = "64M - ";
        String str2 = optLong <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE ? "0 - 1K" : optLong <= 65536 ? "1K - 64K" : optLong <= 524288 ? "64K - 512K" : optLong <= 1048576 ? "512K - 1M" : optLong <= 67108864 ? "1M - 64M" : str;
        String str3 = optLong3 <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE ? "0 - 1K" : optLong3 <= 65536 ? "1K - 64K" : optLong3 <= 524288 ? "64K - 512K" : optLong3 <= 1048576 ? "512K - 1M" : optLong3 <= 67108864 ? "1M - 64M" : str;
        if (optLong2 <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            str = "0 - 1K";
        } else if (optLong2 <= 65536) {
            str = "1K - 64K";
        } else if (optLong2 <= 524288) {
            str = "64K - 512K";
        } else if (optLong2 <= 1048576) {
            str = "512K - 1M";
        } else if (optLong2 <= 67108864) {
            str = "1M - 64M";
        }
        a(jSONObject3, "filters", "inner_free", str2);
        a(jSONObject3, "filters", "inner_free_real", str3);
        a(jSONObject3, "filters", "sdcard_free", str);
    }

    public static void a(JSONObject jSONObject, String str, String str2, String str3) {
        if (jSONObject != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject(str);
            if (optJSONObject == null) {
                try {
                    optJSONObject = new JSONObject();
                    jSONObject.put(str, optJSONObject);
                } catch (Throwable unused) {
                    return;
                }
            }
            optJSONObject.put(str2, str3);
        }
    }

    public final void a(String str, Object obj) {
        try {
            this.a.put(str, obj);
        } catch (Exception e) {
            com.apm.insight.a.b((Throwable) e);
        }
    }

    public final boolean a() {
        Object opt = this.a.opt("data");
        return opt instanceof JSONArray ? !com.apm.insight.a.a(((JSONArray) opt).optJSONObject(0), "logcat") : !com.apm.insight.a.a(this.a, "logcat");
    }

    private a a(String str, JSONArray jSONArray) {
        JSONObject optJSONObject = this.a.optJSONObject("custom_long");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            a("custom_long", (Object) optJSONObject);
        }
        try {
            optJSONObject.put(str, jSONArray);
        } catch (JSONException unused) {
        }
        return this;
    }

    public final a a(String str, String str2) {
        Object opt = this.a.opt("data");
        if (opt instanceof JSONArray) {
            a(((JSONArray) opt).optJSONObject(0), "filters", str, str2);
        } else {
            a(this.a, "filters", str, str2);
        }
        return this;
    }
}
