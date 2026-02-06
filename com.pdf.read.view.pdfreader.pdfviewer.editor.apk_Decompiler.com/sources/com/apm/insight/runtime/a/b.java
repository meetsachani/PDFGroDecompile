package com.apm.insight.runtime.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.apm.insight.e;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    /* access modifiers changed from: private */
    public static boolean a = true;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static boolean f3229b = false;
    /* access modifiers changed from: private */
    public static boolean c = false;
    /* access modifiers changed from: private */
    public static int d = 1;
    private static boolean e = false;
    /* access modifiers changed from: private */
    public static long f = -1;
    private static volatile b z;
    private int A = 50;
    /* access modifiers changed from: private */
    public int B;
    private Application g;
    private Context h;
    /* access modifiers changed from: private */
    public List<String> i = new ArrayList();
    /* access modifiers changed from: private */
    public List<Long> j = new ArrayList();
    /* access modifiers changed from: private */
    public List<String> k = new ArrayList();
    /* access modifiers changed from: private */
    public List<Long> l = new ArrayList();
    private LinkedList<a> m = new LinkedList<>();
    /* access modifiers changed from: private */
    public String n;
    /* access modifiers changed from: private */
    public long o;
    /* access modifiers changed from: private */
    public String p;
    /* access modifiers changed from: private */
    public long q;
    /* access modifiers changed from: private */
    public String r;
    /* access modifiers changed from: private */
    public long s;
    /* access modifiers changed from: private */
    public String t;
    /* access modifiers changed from: private */
    public long u;
    /* access modifiers changed from: private */
    public String v;
    /* access modifiers changed from: private */
    public long w;
    /* access modifiers changed from: private */
    public boolean x = false;
    /* access modifiers changed from: private */
    public long y = -1;

    public static class a {
        String a;

        /* renamed from: b  reason: collision with root package name */
        String f3230b;
        long c;

        public a(String str, String str2, long j) {
            this.f3230b = str2;
            this.c = j;
            this.a = str;
        }

        public final String toString() {
            return com.apm.insight.l.b.a().format(new Date(this.c)) + " : " + this.a + ' ' + this.f3230b;
        }
    }

    private b(Application application) {
        this.h = application;
        this.g = application;
        if (application != null) {
            try {
                this.g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        String unused = b.this.n = activity.getClass().getName();
                        long unused2 = b.this.o = System.currentTimeMillis();
                        boolean unused3 = b.f3229b = bundle != null;
                        boolean unused4 = b.c = true;
                        b.this.i.add(b.this.n);
                        b.this.j.add(Long.valueOf(b.this.o));
                        b bVar = b.this;
                        b.a(bVar, bVar.n, b.this.o, "onCreate");
                    }

                    public final void onActivityDestroyed(Activity activity) {
                        String name = activity.getClass().getName();
                        int indexOf = b.this.i.indexOf(name);
                        if (indexOf >= 0 && indexOf < b.this.i.size()) {
                            b.this.i.remove(indexOf);
                            b.this.j.remove(indexOf);
                        }
                        b.this.k.add(name);
                        long currentTimeMillis = System.currentTimeMillis();
                        b.this.l.add(Long.valueOf(currentTimeMillis));
                        b.a(b.this, name, currentTimeMillis, "onDestroy");
                    }

                    public final void onActivityPaused(Activity activity) {
                        String unused = b.this.t = activity.getClass().getName();
                        long unused2 = b.this.u = System.currentTimeMillis();
                        b.l(b.this);
                        if (b.this.B == 0) {
                            boolean unused3 = b.this.x = false;
                            boolean unused4 = b.c = false;
                            long unused5 = b.this.y = SystemClock.uptimeMillis();
                        } else if (b.this.B < 0) {
                            int unused6 = b.this.B = 0;
                            boolean unused7 = b.this.x = false;
                            boolean unused8 = b.c = false;
                            long unused9 = b.this.y = SystemClock.uptimeMillis();
                        }
                        b bVar = b.this;
                        b.a(bVar, bVar.t, b.this.u, d9.h.t0);
                    }

                    public final void onActivityResumed(Activity activity) {
                        String unused = b.this.r = activity.getClass().getName();
                        long unused2 = b.this.s = System.currentTimeMillis();
                        b.g(b.this);
                        if (!b.this.x) {
                            if (b.a) {
                                boolean unused3 = b.a = false;
                                int unused4 = b.d = 1;
                                long unused5 = b.f = b.this.s;
                            }
                            if (b.this.r.equals(b.this.t)) {
                                if (b.c && !b.f3229b) {
                                    int unused6 = b.d = 4;
                                    long unused7 = b.f = b.this.s;
                                    return;
                                } else if (!b.c) {
                                    int unused8 = b.d = 3;
                                    long unused9 = b.f = b.this.s;
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        boolean unused10 = b.this.x = true;
                        b bVar = b.this;
                        b.a(bVar, bVar.r, b.this.s, d9.h.u0);
                    }

                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    public final void onActivityStarted(Activity activity) {
                        String unused = b.this.p = activity.getClass().getName();
                        long unused2 = b.this.q = System.currentTimeMillis();
                        b bVar = b.this;
                        b.a(bVar, bVar.p, b.this.q, "onStart");
                    }

                    public final void onActivityStopped(Activity activity) {
                        String unused = b.this.v = activity.getClass().getName();
                        long unused2 = b.this.w = System.currentTimeMillis();
                        b bVar = b.this;
                        b.a(bVar, bVar.v, b.this.w, "onStop");
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public static /* synthetic */ int g(b bVar) {
        int i2 = bVar.B;
        bVar.B = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int l(b bVar) {
        int i2 = bVar.B;
        bVar.B = i2 - 1;
        return i2;
    }

    private JSONArray n() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.i;
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            while (i2 < this.i.size()) {
                try {
                    jSONArray.put(a(this.i.get(i2), this.j.get(i2).longValue()));
                    i2++;
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray o() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.k;
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            while (i2 < this.k.size()) {
                try {
                    jSONArray.put(a(this.k.get(i2), this.l.get(i2).longValue()));
                    i2++;
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public final JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        if (e.w()) {
            try {
                jSONObject.put("last_create_activity", a(this.n, this.o));
                jSONObject.put("last_start_activity", a(this.p, this.q));
                jSONObject.put("last_resume_activity", a(this.r, this.s));
                jSONObject.put("last_pause_activity", a(this.t, this.u));
                jSONObject.put("last_stop_activity", a(this.v, this.w));
                jSONObject.put("alive_activities", n());
                jSONObject.put("finish_activities", o());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public final String h() {
        return String.valueOf(this.r);
    }

    public final JSONArray i() {
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = new ArrayList(this.m).iterator();
        while (it2.hasNext()) {
            jSONArray.put(((a) it2.next()).toString());
        }
        return jSONArray;
    }

    public final boolean f() {
        return this.x;
    }

    public static long c() {
        return f;
    }

    public static b d() {
        if (z == null) {
            synchronized (b.class) {
                try {
                    if (z == null) {
                        z = new b(e.h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return z;
    }

    public final long e() {
        return SystemClock.uptimeMillis() - this.y;
    }

    public static int b() {
        int i2 = d;
        if (i2 != 1) {
            return i2;
        }
        if (e) {
            return 2;
        }
        return 1;
    }

    public static void a() {
        e = true;
    }

    private static JSONObject a(String str, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static /* synthetic */ void a(b bVar, String str, long j2, String str2) {
        a aVar;
        if (e.w()) {
            try {
                if (bVar.m.size() >= bVar.A) {
                    aVar = bVar.m.poll();
                    if (aVar != null) {
                        bVar.m.add(aVar);
                    }
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    aVar = new a(str, str2, j2);
                    bVar.m.add(aVar);
                }
                aVar.f3230b = str2;
                aVar.a = str;
                aVar.c = j2;
            } catch (Throwable unused) {
            }
        }
    }
}
