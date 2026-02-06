package com.mbridge.msdk.foundation.same.buffer;

import android.text.TextUtils;
import com.ironsource.s;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.c;
import com.mbridge.msdk.foundation.entity.d;
import com.mbridge.msdk.foundation.same.metadata.a;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.y0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    private static final String a = "b";

    /* renamed from: b  reason: collision with root package name */
    public static Map<String, List<a>> f5566b = new HashMap();
    public static Map<String, List<a>> c = new HashMap();
    public static Map<String, List<a>> d = new HashMap();
    public static ConcurrentHashMap<String, ConcurrentHashMap<String, c>> e;
    public static ConcurrentHashMap<String, ConcurrentHashMap<String, String>> f;
    public static ConcurrentHashMap<String, CopyOnWriteArrayList<String>> g;
    public static Map<String, List<a>> h = new HashMap();
    public static Map<String, List<a>> i = new HashMap();
    public static Map<String, List<a>> j = new HashMap();
    public static Map<String, List<a>> k = new HashMap();
    public static Map<String, Long> l = new HashMap();
    public static Map<String, List<a>> m = new HashMap();
    public static Map<String, List<a>> n = new HashMap();

    public static void a(String str, String str2, String str3, long j2, long j3, long j4, String str4) {
        if (e == null) {
            e = new ConcurrentHashMap<>();
        }
        try {
            if (e.containsKey(str)) {
                Map map = e.get(str);
                if (map != null) {
                    c cVar = (c) map.get(str2);
                    if (cVar == null) {
                        c cVar2 = new c();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str3);
                        cVar2.a((List<String>) arrayList);
                        cVar2.a(j2);
                        cVar2.b(j3);
                        cVar2.c(j4);
                        cVar2.c(str4);
                        map.put(str2, cVar2);
                    } else if (cVar.c() != null) {
                        cVar.a(j2);
                        cVar.b(j3);
                        cVar.c(j4);
                        cVar.c().add(str3);
                        cVar.c(str4);
                    }
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str3);
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                c cVar3 = new c();
                cVar3.a((List<String>) arrayList2);
                cVar3.a(j2);
                cVar3.b(j3);
                cVar3.c(j4);
                cVar3.c(str4);
                concurrentHashMap.put(str2, cVar3);
                e.put(str, concurrentHashMap);
            }
        } catch (Throwable th) {
            o0.b(a, th.getMessage());
        }
    }

    private static Map<String, List<a>> b(String str) {
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1396342996:
                if (str.equals("banner")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1052618729:
                if (str.equals("native")) {
                    c2 = 1;
                    break;
                }
                break;
            case -934326481:
                if (str.equals(s.j)) {
                    c2 = 2;
                    break;
                }
                break;
            case -895866265:
                if (str.equals("splash")) {
                    c2 = 3;
                    break;
                }
                break;
            case 538816457:
                if (str.equals("h5_native")) {
                    c2 = 4;
                    break;
                }
                break;
            case 604727084:
                if (str.equals("interstitial")) {
                    c2 = 5;
                    break;
                }
                break;
            case 1844104930:
                if (str.equals("interactive")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return c;
            case 1:
                return j;
            case 2:
                return k;
            case 3:
                return m;
            case 4:
                return d;
            case 5:
                return i;
            case 6:
                return h;
            default:
                return null;
        }
    }

    public static ConcurrentHashMap<String, c> c(String str) {
        ConcurrentHashMap<String, ConcurrentHashMap<String, c>> concurrentHashMap = e;
        if (concurrentHashMap == null) {
            e a2 = e.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
            if (a2 != null) {
                a2.b(str, "");
                e = new ConcurrentHashMap<>();
            }
        } else if (concurrentHashMap.containsKey(str)) {
            return e.get(str);
        }
        return null;
    }

    public static String d(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (!TextUtils.isEmpty(str) && (concurrentHashMap = g) != null && concurrentHashMap.containsKey(str) && (copyOnWriteArrayList = g.get(str)) != null && copyOnWriteArrayList.size() > 0) {
            return (String) copyOnWriteArrayList.get(0);
        }
        return "";
    }

    public static void e(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (!TextUtils.isEmpty(str) && (concurrentHashMap = g) != null && concurrentHashMap.containsKey(str) && (copyOnWriteArrayList = g.get(str)) != null && copyOnWriteArrayList.size() > 0) {
            copyOnWriteArrayList.remove(0);
        }
    }

    public static void d(String str, String str2) {
        ConcurrentHashMap concurrentHashMap;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                ConcurrentHashMap<String, ConcurrentHashMap<String, String>> concurrentHashMap2 = f;
                if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(str) && (concurrentHashMap = f.get(str2)) != null && concurrentHashMap.containsKey(str2)) {
                    concurrentHashMap.remove(str2);
                }
            } catch (Exception e2) {
                o0.a(a, e2.getMessage());
            }
        }
    }

    public static void c(String str, String str2) {
        ConcurrentHashMap<String, ConcurrentHashMap<String, c>> concurrentHashMap;
        c cVar;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = e) == null || !concurrentHashMap.containsKey(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            e.remove(str);
            return;
        }
        Map map = e.get(str);
        if (map != null && map.containsKey(str2) && (cVar = (c) map.remove(str2)) != null) {
            try {
                String d2 = cVar.d();
                if (!TextUtils.isEmpty(d2)) {
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        if (d2.equals(((c) ((Map.Entry) it2.next()).getValue()).d())) {
                            it2.remove();
                        }
                    }
                }
            } catch (Exception e2) {
                o0.a(a, e2.getMessage());
            }
        }
    }

    public static d b(String str, String str2) {
        ConcurrentHashMap concurrentHashMap;
        d dVar = new d();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return dVar;
        }
        try {
            ConcurrentHashMap<String, ConcurrentHashMap<String, String>> concurrentHashMap2 = f;
            if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(str) && (concurrentHashMap = f.get(str)) != null && concurrentHashMap.containsKey(str2)) {
                dVar.a(1);
                dVar.c((String) concurrentHashMap.get(str2));
            }
        } catch (Exception e2) {
            o0.a(a, e2.getMessage());
        }
        return dVar;
    }

    public static void a(String str, String str2, int i2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            if (g == null) {
                g = new ConcurrentHashMap<>();
            }
            try {
                if (g.containsKey(str)) {
                    copyOnWriteArrayList = g.get(str);
                    copyOnWriteArrayList.add(str2);
                } else {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                    copyOnWriteArrayList2.add(str2);
                    g.put(str, copyOnWriteArrayList2);
                    copyOnWriteArrayList = copyOnWriteArrayList2;
                }
                int size = copyOnWriteArrayList.size() - i2;
                if (size >= 0) {
                    for (int i3 = 0; i3 < size; i3++) {
                        copyOnWriteArrayList.remove(i3);
                    }
                }
            } catch (Exception e2) {
                o0.a(a, e2.getMessage());
            }
        }
    }

    public static void a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if (f == null) {
                    f = new ConcurrentHashMap<>();
                }
                if (!f.containsKey(str)) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    concurrentHashMap.put(str2, str3);
                    f.put(str, concurrentHashMap);
                } else if (f.get(str) == null) {
                    ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                    concurrentHashMap2.put(str2, str3);
                    f.put(str, concurrentHashMap2);
                }
            } catch (Exception e2) {
                o0.a(a, e2.getMessage());
            }
        }
    }

    public static String a(String str, String str2) {
        Map<String, List<a>> map;
        List list;
        JSONArray jSONArray = new JSONArray();
        if (TextUtils.isEmpty(str2)) {
            map = a(str);
        } else {
            map = b(str2);
        }
        if (map != null) {
            try {
                if (y0.b(str) && map.containsKey(str) && (list = map.get(str)) != null && list.size() > 0) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("2", ((a) list.get(i2)).a());
                        jSONObject.put("1", ((a) list.get(i2)).c());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    private static Map<String, List<a>> a(String str) {
        if (j.containsKey(str)) {
            return j;
        }
        if (k.containsKey(str)) {
            return k;
        }
        if (h.containsKey(str)) {
            return h;
        }
        if (n.containsKey(str)) {
            return n;
        }
        if (i.containsKey(str)) {
            return i;
        }
        if (c.containsKey(str)) {
            return c;
        }
        if (m.containsKey(str)) {
            return m;
        }
        if (d.containsKey(str)) {
            return d;
        }
        return null;
    }

    public static void a(String str, CampaignEx campaignEx, String str2) {
        Map<String, List<a>> b2 = b(str2);
        if (campaignEx != null && b2 != null) {
            try {
                if (!TextUtils.isEmpty(campaignEx.getId())) {
                    a aVar = new a(campaignEx.getId(), campaignEx.getRequestIdNotice());
                    if (b2.containsKey(str)) {
                        List list = b2.get(str);
                        if (list != null && list.size() == 20) {
                            list.remove(0);
                        }
                        if (list != null) {
                            list.add(aVar);
                            return;
                        }
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aVar);
                    b2.put(str, arrayList);
                }
            } catch (Throwable th) {
                o0.b(a, th.getMessage(), th);
            }
        }
    }
}
