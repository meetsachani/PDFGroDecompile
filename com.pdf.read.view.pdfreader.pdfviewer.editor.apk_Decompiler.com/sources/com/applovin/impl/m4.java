package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class m4 {
    protected final k a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f3365b;
    protected final SharedPreferences c;
    private final Map d = new HashMap();
    private final Object e = new Object();

    public m4(k kVar) {
        this.a = kVar;
        Context o = k.o();
        this.f3365b = o;
        this.c = o.getSharedPreferences("com.applovin.sdk.1", 0);
        try {
            Class.forName(l4.class.getName());
            Class.forName(g3.class.getName());
        } catch (Throwable unused) {
        }
        d();
    }

    public Object a(l4 l4Var) {
        if (l4Var != null) {
            synchronized (this.e) {
                try {
                    Object obj = this.d.get(l4Var.b());
                    if (obj == null) {
                        Object a2 = l4Var.a();
                        return a2;
                    }
                    Object a3 = l4Var.a(obj);
                    return a3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            throw new IllegalArgumentException("No setting type specified");
        }
    }

    public List b(l4 l4Var) {
        ArrayList arrayList = new ArrayList(6);
        for (String formatFromString : c(l4Var)) {
            arrayList.add(MaxAdFormat.formatFromString(formatFromString));
        }
        return arrayList;
    }

    public List c(l4 l4Var) {
        return CollectionUtils.explode((String) a(l4Var));
    }

    public void d() {
        String b2 = b();
        synchronized (this.e) {
            try {
                for (l4 l4Var : l4.c()) {
                    String b3 = l4Var.b();
                    Object a2 = this.a.a(b2 + b3, (Object) null, l4Var.a().getClass(), this.c);
                    if (a2 != null) {
                        this.d.put(l4Var.b(), a2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        String b2 = b();
        synchronized (this.e) {
            try {
                SharedPreferences.Editor edit = this.c.edit();
                for (l4 l4Var : l4.c()) {
                    Object obj = this.d.get(l4Var.b());
                    if (obj != null) {
                        this.a.a(b2 + l4Var.b(), obj, edit);
                    }
                }
                if (((Boolean) this.a.a(l4.b6)).booleanValue()) {
                    o4.a(edit);
                } else {
                    edit.apply();
                }
            } finally {
            }
        }
    }

    public boolean c() {
        return this.a.n0().isVerboseLoggingEnabled() || ((Boolean) a(l4.k)).booleanValue();
    }

    private String b() {
        return "com.applovin.sdk." + a7.f(this.a.i0()) + ".";
    }

    public void a(l4 l4Var, Object obj) {
        if (l4Var == null) {
            throw new IllegalArgumentException("No setting type specified");
        } else if (obj != null) {
            synchronized (this.e) {
                this.d.put(l4Var.b(), obj);
            }
        } else {
            throw new IllegalArgumentException("No new value specified");
        }
    }

    public void a(JSONObject jSONObject) {
        synchronized (this.e) {
            try {
                boolean booleanValue = JsonUtils.getBoolean(jSONObject, l4.v.b(), Boolean.FALSE).booleanValue();
                HashMap hashMap = booleanValue ? new HashMap() : null;
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (next != null && next.length() > 0) {
                        l4 a2 = l4.a(next);
                        if (a2 != null) {
                            Object a3 = booleanValue ? a(a2) : null;
                            Object a4 = a(next, jSONObject, a2.a());
                            this.d.put(a2.b(), a4);
                            if (a2 == l4.h5) {
                                this.d.put(l4.i5.b(), Long.valueOf(System.currentTimeMillis()));
                            }
                            if (booleanValue && !a4.equals(a3)) {
                                hashMap.put(a2, a3);
                            }
                        }
                    }
                }
                if (booleanValue && hashMap.size() > 0) {
                    n2 n2Var = new n2();
                    n2Var.a("========== UPDATED SETTINGS ==========");
                    for (l4 l4Var : hashMap.keySet()) {
                        String b2 = l4Var.b();
                        n2Var.a(b2, a(l4Var) + " (" + hashMap.get(l4Var) + ")");
                    }
                    n2Var.a("========== END ==========");
                    this.a.O();
                    if (o.a()) {
                        this.a.O().a("SettingsManager", n2Var.toString());
                    }
                }
            } catch (JSONException e2) {
                o.c("SettingsManager", "Unable to parse JSON settingsValues array", e2);
                this.a.E().a("SettingsManager", "loadSettingsException", (Throwable) e2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        synchronized (this.e) {
            this.d.clear();
        }
        this.a.a(this.c);
    }

    private static Object a(String str, JSONObject jSONObject, Object obj) {
        if (obj instanceof Boolean) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        if (obj instanceof Float) {
            return Float.valueOf((float) jSONObject.getDouble(str));
        }
        if (obj instanceof Double) {
            return Double.valueOf(jSONObject.getDouble(str));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(jSONObject.getInt(str));
        }
        if (obj instanceof Long) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        if (obj instanceof String) {
            return jSONObject.getString(str);
        }
        throw new RuntimeException("SDK Error: unknown value type: " + obj.getClass());
    }
}
