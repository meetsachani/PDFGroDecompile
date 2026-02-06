package com.ironsource;

import java.util.Map;
import org.json.JSONObject;

public class ke {

    /* renamed from: b  reason: collision with root package name */
    public static final String f4876b = "userId";
    public static final String c = "appKey";
    private static ke d;
    private JSONObject a = new JSONObject();

    private ke() {
    }

    public static synchronized ke a() {
        ke keVar;
        synchronized (ke.class) {
            try {
                if (d == null) {
                    d = new ke();
                }
                keVar = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return keVar;
    }

    public synchronized JSONObject b() {
        return this.a;
    }

    public synchronized String a(String str) {
        return this.a.optString(str);
    }

    public synchronized void a(String str, Object obj) {
        try {
            this.a.put(str, obj);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
        }
        return;
    }

    public synchronized void a(Map<String, Object> map) {
        if (map != null) {
            for (String next : map.keySet()) {
                a(next, map.get(next));
            }
        }
    }
}
