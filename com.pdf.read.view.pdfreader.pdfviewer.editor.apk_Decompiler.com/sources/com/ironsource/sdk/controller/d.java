package com.ironsource.sdk.controller;

import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.gb;
import com.ironsource.hs;
import com.ironsource.oh;
import com.ironsource.q9;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.th;
import com.ironsource.vh;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

class d {
    static final String h = "controllerSourceData";
    private static final String i = "next_";
    private static final String j = "fallback_";
    private static final String k = "controllerSourceCode";
    private long a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f5135b;
    private c c;
    /* access modifiers changed from: private */
    public C0143d d = C0143d.NONE;
    private String e;
    private String f;
    private gb g;

    public class a extends JSONObject {
        public a() throws JSONException {
            putOpt(d9.a.j, Integer.valueOf(d.this.f5135b));
            putOpt(d.k, Integer.valueOf(d.this.d.a()));
        }
    }

    public static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.ironsource.sdk.controller.d$c[] r0 = com.ironsource.sdk.controller.d.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.ironsource.sdk.controller.d$c r1 = com.ironsource.sdk.controller.d.c.FETCH_FROM_SERVER_NO_FALLBACK     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ironsource.sdk.controller.d$c r1 = com.ironsource.sdk.controller.d.c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.ironsource.sdk.controller.d$c r1 = com.ironsource.sdk.controller.d.c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.d.b.<clinit>():void");
        }
    }

    public enum c {
        FETCH_FROM_SERVER_NO_FALLBACK,
        FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK,
        FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL
    }

    /* renamed from: com.ironsource.sdk.controller.d$d  reason: collision with other inner class name */
    public enum C0143d {
        NONE(0),
        PREPARED_CONTROLLER_LOADED(1),
        CONTROLLER_FROM_SERVER(2),
        MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(3),
        FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(4),
        FALLBACK_CONTROLLER_RECOVERY(5);
        
        private int a;

        private C0143d(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    public d(JSONObject jSONObject, String str, String str2, gb gbVar) {
        int optInt = jSONObject.optInt(d9.a.j, -1);
        this.f5135b = optInt;
        this.c = a(optInt);
        this.e = str;
        this.f = str2;
        this.g = gbVar;
    }

    private void c() {
        try {
            vh g2 = g();
            if (g2.exists()) {
                vh h2 = h();
                if (h2.exists()) {
                    h2.delete();
                }
                IronSourceStorageUtils.renameFile(g2.getPath(), h2.getPath());
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
        }
    }

    private void d() {
        IronSourceStorageUtils.deleteFile(h());
    }

    private void e() {
        IronSourceStorageUtils.deleteFile(g());
    }

    private vh h() {
        return new vh(this.e, "fallback_mobileController.html");
    }

    private vh i() {
        return new vh(this.e, "next_mobileController.html");
    }

    private boolean j() {
        return h().exists();
    }

    private void l() {
        oh a2 = new oh().a(dc.y, Integer.valueOf(this.f5135b));
        if (this.a > 0) {
            a2.a(dc.B, Long.valueOf(System.currentTimeMillis() - this.a));
        }
        th.a(hs.x, (Map<String, Object>) a2.a());
    }

    public JSONObject f() throws JSONException {
        return new a();
    }

    public vh g() {
        return new vh(this.e, d9.f);
    }

    public boolean k() {
        vh vhVar;
        int i2 = b.a[this.c.ordinal()];
        if (i2 == 1) {
            e();
            vhVar = new vh(this.e, SDKUtils.getFileName(this.f));
        } else if (i2 != 2) {
            if (i2 == 3) {
                try {
                    vh g2 = g();
                    vh i3 = i();
                    if (!i3.exists() && !g2.exists()) {
                        a(new vh(this.e, SDKUtils.getFileName(this.f)));
                        return false;
                    } else if (i3.exists() || !g2.exists()) {
                        c();
                        if (b()) {
                            C0143d dVar = C0143d.PREPARED_CONTROLLER_LOADED;
                            this.d = dVar;
                            a(dVar);
                            d();
                            a(new vh(this.e, i3.getName()));
                            return true;
                        } else if (a()) {
                            C0143d dVar2 = C0143d.FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                            this.d = dVar2;
                            a(dVar2);
                            a(new vh(this.e, i3.getName()));
                            return true;
                        } else {
                            a(new vh(this.e, SDKUtils.getFileName(this.f)));
                            return false;
                        }
                    } else {
                        C0143d dVar3 = C0143d.MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                        this.d = dVar3;
                        a(dVar3);
                        a(new vh(this.e, i3.getName()));
                        return true;
                    }
                } catch (Exception e2) {
                    q9.d().a((Throwable) e2);
                }
            }
            return false;
        } else {
            c();
            vhVar = new vh(this.e, SDKUtils.getFileName(this.f));
        }
        a(vhVar);
        return false;
    }

    public boolean m() {
        return this.d != C0143d.NONE;
    }

    private c a(int i2) {
        if (i2 != 1) {
            return i2 != 2 ? c.FETCH_FROM_SERVER_NO_FALLBACK : c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL;
        }
        return c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK;
    }

    private boolean b() throws Exception {
        return IronSourceStorageUtils.renameFile(i().getPath(), g().getPath());
    }

    public void a(oh ohVar) {
        ohVar.a(dc.y, Integer.valueOf(this.f5135b));
        th.a(hs.v, (Map<String, Object>) ohVar.a());
        this.a = System.currentTimeMillis();
    }

    private void a(C0143d dVar) {
        oh a2 = new oh().a(dc.y, Integer.valueOf(this.f5135b)).a(dc.z, Integer.valueOf(dVar.a()));
        if (this.a > 0) {
            a2.a(dc.B, Long.valueOf(System.currentTimeMillis() - this.a));
        }
        th.a(hs.w, (Map<String, Object>) a2.a());
    }

    private void a(vh vhVar) {
        if (!this.g.c()) {
            this.g.a(vhVar, this.f);
        }
    }

    public void a(Runnable runnable) {
        if (!m()) {
            if (this.c == c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK) {
                d();
            }
            C0143d dVar = C0143d.CONTROLLER_FROM_SERVER;
            this.d = dVar;
            a(dVar);
            runnable.run();
        }
    }

    public void a(Runnable runnable, Runnable runnable2) {
        if (!m()) {
            if (this.c != c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK || !a()) {
                l();
                runnable2.run();
                return;
            }
            C0143d dVar = C0143d.FALLBACK_CONTROLLER_RECOVERY;
            this.d = dVar;
            a(dVar);
            runnable.run();
        }
    }

    private boolean a() {
        try {
            if (!j()) {
                return false;
            }
            return IronSourceStorageUtils.renameFile(h().getPath(), g().getPath());
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            return false;
        }
    }
}
