package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.tracker.a;
import com.mbridge.msdk.tracker.e;
import com.mbridge.msdk.tracker.i;
import com.mbridge.msdk.tracker.m;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class d implements com.mbridge.msdk.tracker.d {
    private static void a(Map<String, String> map, StringBuilder sb) {
    }

    public static String b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> keys = jSONObject.keys();
        int i = 0;
        while (keys.hasNext()) {
            String next = keys.next();
            i++;
            if (i <= jSONObject.length() - 1) {
                sb.append(next);
                sb.append(d9.i.f4696b);
                sb.append(a(String.valueOf(jSONObject.opt(next))));
                sb.append(d9.i.c);
            } else {
                sb.append(next);
                sb.append(d9.i.f4696b);
                sb.append(a(String.valueOf(jSONObject.opt(next))));
            }
        }
        return sb.toString();
    }

    public Map<String, String> a(m mVar, List<i> list, JSONObject jSONObject) {
        Map<String, String> map;
        StringBuilder sb;
        if (list != null && !list.isEmpty()) {
            try {
                c.a(jSONObject);
                map = a(jSONObject);
                if (map == null) {
                    try {
                        map = new HashMap<>();
                    } catch (Exception unused) {
                        sb = null;
                        a(map, sb);
                        return null;
                    } catch (Throwable unused2) {
                        sb = null;
                        a(map, sb);
                        return null;
                    }
                }
                sb = a(list);
            } catch (Exception unused3) {
                sb = null;
                map = null;
                a(map, sb);
                return null;
            } catch (Throwable unused4) {
                sb = null;
                map = null;
                a(map, sb);
                return null;
            }
            try {
                map.put("tun", String.valueOf(k0.z()));
                map.put("data", sb.toString());
                return map;
            } catch (Exception unused5) {
                a(map, sb);
                return null;
            } catch (Throwable unused6) {
                a(map, sb);
                return null;
            }
        }
        return null;
    }

    public static Map<String, String> a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, String.valueOf(jSONObject.opt(next)));
        }
        return hashMap;
    }

    private static StringBuilder a(List<i> list) {
        e a;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            i iVar = list.get(i);
            if (!(iVar == null || (a = iVar.a()) == null)) {
                JSONObject d = a.d();
                c.a(d);
                if (d == null) {
                    d = new JSONObject();
                }
                try {
                    d.put("ts", a.g());
                    d.put("rts", System.currentTimeMillis());
                    String d2 = iVar.d();
                    if (!TextUtils.isEmpty(d2)) {
                        d.put("reason_lib", d2);
                    }
                    int c = iVar.c() - 1;
                    if (c >= 1) {
                        d.put("retryed", c);
                    }
                    long a2 = a.a();
                    if (a2 > 0) {
                        d.put(IronSourceConstants.EVENTS_DURATION, a2);
                    }
                } catch (Exception e) {
                    if (a.a) {
                        Log.e("TrackManager", "decorateRequestParams: ", e);
                    }
                } catch (Throwable th) {
                    sb.append(b(d));
                    throw th;
                }
                sb.append(b(d));
                if (i < list.size() - 1) {
                    sb.append("\n");
                }
            }
        }
        return sb;
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, dc.N);
        } catch (Exception unused) {
            return str;
        }
    }
}
