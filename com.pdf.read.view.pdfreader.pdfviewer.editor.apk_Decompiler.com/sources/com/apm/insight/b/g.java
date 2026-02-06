package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.runtime.p;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.logging.type.LogSeverity;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Settings;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class g {
    /* access modifiers changed from: private */
    public static int r = 2;
    private c a;

    /* renamed from: b  reason: collision with root package name */
    private int f3161b;
    /* access modifiers changed from: private */
    public volatile int c;
    private int d;
    private int e;
    private f f;
    private long g;
    private long h;
    private int i;
    private long j;
    /* access modifiers changed from: private */
    public String k;
    /* access modifiers changed from: private */
    public String l;
    private e m;
    private volatile boolean n;
    private boolean o;
    private final p p;
    /* access modifiers changed from: private */
    public volatile boolean q;
    /* access modifiers changed from: private */
    public Runnable s;

    public static class a {
        long a;

        /* renamed from: b  reason: collision with root package name */
        long f3163b;
        long c;
        boolean d;
        int e;
        StackTraceElement[] f;

        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    public static class b {
        a a;

        /* renamed from: b  reason: collision with root package name */
        private int f3164b;

        public final void a(a aVar) {
            throw null;
        }
    }

    public interface c {
    }

    public static class d {
    }

    public static class e {
        public long a;

        /* renamed from: b  reason: collision with root package name */
        long f3165b;
        long c;
        int d;
        int e;
        long f;
        long g;
        String h;
        public String i;
        private String j;
        private d k;

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", g.a(this.h));
                jSONObject.put("cpuDuration", this.g);
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f);
                jSONObject.put("type", this.d);
                jSONObject.put("count", this.e);
                jSONObject.put("messageCount", this.e);
                jSONObject.put("lastDuration", this.f3165b - this.c);
                jSONObject.put("start", this.a);
                jSONObject.put(TtmlNode.END, this.f3165b);
                jSONObject.put("block_uuid", (Object) null);
                jSONObject.put("sblock_uuid", (Object) null);
                jSONObject.put("belong_frame", false);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }

        public final void b() {
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.h = null;
            this.j = null;
            this.k = null;
            this.i = null;
        }
    }

    public g() {
        this((byte) 0);
    }

    public static /* synthetic */ b c() {
        return null;
    }

    public static /* synthetic */ p e() {
        return null;
    }

    private g(byte b2) {
        this.f3161b = 0;
        this.c = 0;
        this.d = 100;
        this.e = 200;
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.n = false;
        this.o = false;
        this.q = false;
        this.s = new Runnable() {
            private long a = 0;

            /* renamed from: b  reason: collision with root package name */
            private long f3162b;
            private int c = -1;
            private int d = 0;
            private int e = 0;

            public final void run() {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (g.c().a == null) {
                    a aVar = new a((byte) 0);
                    if (this.c == g.this.c) {
                        this.d++;
                    } else {
                        this.d = 0;
                        this.e = 0;
                        this.f3162b = uptimeMillis;
                    }
                    this.c = g.this.c;
                    int i = this.d;
                    if (i > 0 && i - this.e >= g.r && this.a != 0 && uptimeMillis - this.f3162b > 700 && g.this.q) {
                        aVar.f = Looper.getMainLooper().getThread().getStackTrace();
                        this.e = this.d;
                    }
                    aVar.d = g.this.q;
                    aVar.c = (uptimeMillis - this.a) - 300;
                    aVar.a = uptimeMillis;
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    this.a = uptimeMillis2;
                    aVar.f3163b = uptimeMillis2 - uptimeMillis;
                    aVar.e = g.this.c;
                    g.e().a(g.this.s, 300);
                    g.c().a(aVar);
                    return;
                }
                throw null;
            }
        };
        this.a = new c() {
        };
        this.p = null;
    }

    public static /* synthetic */ int d(g gVar) {
        int i2 = gVar.f3161b;
        gVar.f3161b = i2 + 1;
        return i2;
    }

    public final JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        try {
            int i2 = 0;
            for (e next : this.f.a()) {
                if (next != null) {
                    i2++;
                    jSONArray.put(next.a().put("id", i2));
                }
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    public final void a() {
        if (!this.n) {
            this.n = true;
            this.d = 100;
            this.e = LogSeverity.NOTICE_VALUE;
            this.f = new f(100);
            this.m = new e() {
                public final boolean a() {
                    return true;
                }

                public final void b(String str) {
                    super.b(str);
                    g.d(g.this);
                    g.a(g.this, false, e.a);
                    g gVar = g.this;
                    String unused = gVar.k = gVar.l;
                    String unused2 = g.this.l = "no message running";
                    boolean unused3 = g.this.q = false;
                }

                public final void a(String str) {
                    boolean unused = g.this.q = true;
                    String unused2 = g.this.l = str;
                    super.a(str);
                    g.a(g.this, true, e.a);
                }
            };
            h.a();
            h.a(this.m);
            j.a(j.a());
        }
    }

    public static class f {
        private int a;

        /* renamed from: b  reason: collision with root package name */
        private int f3166b;
        private e c;
        private List<e> d = new ArrayList();

        public f(int i) {
            this.a = i;
        }

        public final e a(int i) {
            e eVar = this.c;
            if (eVar != null) {
                eVar.d = i;
                this.c = null;
                return eVar;
            }
            e eVar2 = new e();
            eVar2.d = i;
            return eVar2;
        }

        public final void a(e eVar) {
            int size = this.d.size();
            int i = this.a;
            if (size < i) {
                this.d.add(eVar);
                this.f3166b = this.d.size();
                return;
            }
            int i2 = this.f3166b % i;
            this.f3166b = i2;
            e eVar2 = this.d.set(i2, eVar);
            eVar2.b();
            this.c = eVar2;
            this.f3166b++;
        }

        public final List<e> a() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (this.d.size() == this.a) {
                for (int i2 = this.f3166b; i2 < this.d.size(); i2++) {
                    arrayList.add(this.d.get(i2));
                }
                while (i < this.f3166b - 1) {
                    arrayList.add(this.d.get(i));
                    i++;
                }
            } else {
                while (i < this.d.size()) {
                    arrayList.add(this.d.get(i));
                    i++;
                }
            }
            return arrayList;
        }
    }

    private void a(int i2, long j2, String str) {
        a(i2, j2, str, true);
    }

    private void a(int i2, long j2, String str, boolean z) {
        this.o = true;
        e a2 = this.f.a(i2);
        a2.f = j2 - this.g;
        if (z) {
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            a2.g = currentThreadTimeMillis - this.j;
            this.j = currentThreadTimeMillis;
        } else {
            a2.g = -1;
        }
        a2.e = this.f3161b;
        a2.h = str;
        a2.i = this.k;
        a2.a = this.g;
        a2.f3165b = j2;
        a2.c = this.h;
        this.f.a(a2);
        this.f3161b = 0;
        this.g = j2;
    }

    public final e a(long j2) {
        e eVar = new e();
        eVar.h = this.l;
        eVar.i = this.k;
        eVar.f = j2 - this.h;
        eVar.g = 0 - this.j;
        eVar.e = this.f3161b;
        return eVar;
    }

    public static String a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] split = str.split(":");
            if (split.length == 2) {
                str2 = split[1];
            } else {
                str2 = "";
            }
            if (!str.contains("{") || !str.contains("}")) {
                String str3 = str;
            } else {
                String str4 = str.split("\\{")[0];
                try {
                    str = str4 + str.split("\\}")[1];
                } catch (Throwable unused) {
                    return str4;
                }
            }
            if (str.contains("@")) {
                String[] split2 = str.split("@");
                if (split2.length > 1) {
                    str = split2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] split3 = str.split("\\(");
                if (split3.length > 1) {
                    str = split3[1];
                }
                str = str.replace(")", "");
            }
            if (str.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                str = str.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "");
            }
            return str + str2;
        } catch (Throwable unused2) {
            return str;
        }
    }

    public static /* synthetic */ void a(g gVar, boolean z, long j2) {
        int i2 = gVar.c + 1;
        gVar.c = i2;
        gVar.c = i2 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        gVar.o = false;
        if (gVar.g < 0) {
            gVar.g = j2;
        }
        if (gVar.h < 0) {
            gVar.h = j2;
        }
        if (gVar.i < 0) {
            gVar.i = Process.myTid();
            gVar.j = SystemClock.currentThreadTimeMillis();
        }
        int i3 = gVar.e;
        if (j2 - gVar.g > ((long) i3)) {
            long j3 = gVar.h;
            if (j2 - j3 <= ((long) i3)) {
                gVar.a(9, j2, gVar.l);
            } else if (z) {
                if (gVar.f3161b == 0) {
                    gVar.a(1, j2, "no message running");
                } else {
                    gVar.a(9, j3, gVar.k);
                    gVar.a(1, j2, "no message running", false);
                }
            } else if (gVar.f3161b == 0) {
                gVar.a(8, j2, gVar.l, true);
            } else {
                g gVar2 = gVar;
                gVar2.a(9, j3, gVar.k, false);
                gVar2.a(8, j2, gVar.l, true);
            }
        }
        gVar.h = j2;
    }
}
