package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.c;
import com.apm.insight.e;
import com.apm.insight.entity.b;
import com.apm.insight.k.c;
import com.apm.insight.l.j;
import com.apm.insight.l.k;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.f;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.o;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.fl;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public final class b {

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f3196b;
    /* access modifiers changed from: private */
    public Context a;
    private List<File> c = new ArrayList();
    private List<File> d = new ArrayList();
    private int e = -1;
    private C0001b f;
    private HashMap<String, C0001b> g;
    private volatile boolean h = false;
    private Runnable i = new Runnable() {
        public final void run() {
            b.this.f();
        }
    };
    private Runnable j = new Runnable() {
        public final void run() {
            b.this.d();
        }
    };

    /* renamed from: com.apm.insight.k.b$b  reason: collision with other inner class name */
    public static class C0001b {
        String a;

        /* renamed from: b  reason: collision with root package name */
        List<a> f3200b = new ArrayList();
        List<a> c = new ArrayList();
        a d;
        a e;
        boolean f = false;
        int g = 0;

        public C0001b(String str) {
            this.a = str;
        }
    }

    private b(Context context) {
        this.a = context;
    }

    /* access modifiers changed from: private */
    public void d() {
        if (!this.h && this.g != null) {
            if (!k.b(this.a)) {
                e();
            }
            boolean z = false;
            if (this.e == -1) {
                if (!com.apm.insight.runtime.a.a() || !com.apm.insight.runtime.a.f()) {
                    this.e = 0;
                } else {
                    this.e = 1;
                }
            }
            if (this.e == 1) {
                z = true;
            }
            f fVar = new f(this.a);
            for (C0001b b2 : this.g.values()) {
                b(b2, z, fVar);
            }
            for (C0001b a2 : this.g.values()) {
                a(a2, z, fVar);
            }
            for (C0001b bVar : this.g.values()) {
                com.apm.insight.l.f.a(j.a(this.a, bVar.a));
            }
            fVar.a();
            com.apm.insight.runtime.b.a();
            e();
        }
    }

    private void e() {
        this.h = true;
        this.g = null;
        NativeImpl.j();
    }

    /* access modifiers changed from: private */
    public void f() {
        if (!this.h) {
            if (!k.b(this.a) || (System.currentTimeMillis() - e.j() <= 5000 && e.i().isApmExists() && !Npth.hasCrash())) {
                m.a().a(this.i, 5000);
            } else {
                d();
            }
        }
    }

    private void g() {
        File[] listFiles = j.i(this.a).listFiles();
        if (listFiles != null) {
            int i2 = 0;
            while (i2 < listFiles.length && i2 < 5) {
                File file = listFiles[i2];
                if (file.getName().endsWith(".atmp")) {
                    com.apm.insight.a.a.a();
                    file.getAbsolutePath();
                } else {
                    try {
                        com.apm.insight.f.b c2 = com.apm.insight.l.f.c(file.getAbsolutePath());
                        if (c2 != null) {
                            if (c2.b() != null) {
                                c2.b().put("upload_scene", "launch_scan");
                            }
                            if (e.a(e.d(), c2.e(), c2.d(), c2.f(), c2.g())) {
                                com.apm.insight.l.f.a(file);
                                String c3 = c2.c();
                                if (!TextUtils.isEmpty(c3)) {
                                    com.apm.insight.l.f.a(new File(c3));
                                }
                            }
                        } else {
                            com.apm.insight.l.f.a(file);
                        }
                    } catch (Throwable th) {
                        c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                    }
                }
                i2++;
            }
        }
    }

    public static b a() {
        if (f3196b == null) {
            synchronized (b.class) {
                try {
                    if (f3196b == null) {
                        f3196b = new b(e.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f3196b;
    }

    public final void b() {
        try {
            if (this.h) {
                return;
            }
            if (com.apm.insight.l.a.b(e.g())) {
                m.a().a(this.j);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        return this.h;
    }

    private void b(HashMap<String, C0001b> hashMap) {
        File[] listFiles = j.d(this.a).listFiles();
        if (listFiles != null && listFiles.length != 0) {
            int i2 = 0;
            while (i2 < listFiles.length && i2 < 5) {
                File file = listFiles[i2];
                try {
                    if (!file.isDirectory()) {
                        com.apm.insight.l.f.a(file);
                    } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                        String name = file.getName();
                        C0001b bVar = hashMap.get(name);
                        if (bVar == null) {
                            bVar = new C0001b(name);
                            hashMap.put(name, bVar);
                        }
                        bVar.c.add(new a(file, CrashType.NATIVE));
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                } catch (Throwable th) {
                    c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                    com.apm.insight.l.f.a(file);
                }
                i2++;
            }
        }
    }

    public static class a {
        File a;

        /* renamed from: b  reason: collision with root package name */
        long f3199b;
        long c;
        CrashType d;
        String e;

        public a(File file, CrashType crashType) {
            this.f3199b = -1;
            this.c = -1;
            this.a = file;
            this.d = crashType;
            this.e = file.getName();
        }

        public a(File file, long j, CrashType crashType) {
            this.c = -1;
            this.a = file;
            this.f3199b = j;
            this.d = crashType;
            this.e = file.getName();
        }
    }

    public final void a(boolean z) {
        if (!Npth.isStopUpload() && z) {
            if (this.f == null) {
                this.f = new C0001b("old_uuid");
                HashMap<String, C0001b> hashMap = new HashMap<>();
                this.g = hashMap;
                a(hashMap);
                a(this.g, this.f);
                com.apm.insight.l.f.a(j.b(this.a));
                b(this.g);
                b(this.f, true, (f) null);
                a(this.f, true, (f) null);
                this.f = null;
                if (this.g.isEmpty()) {
                    e();
                } else {
                    f();
                }
            }
            g();
            com.apm.insight.a.c();
        }
    }

    private void b(C0001b bVar, boolean z, f fVar) {
        Iterator<a> it2;
        Iterator<a> it3;
        Iterator<a> it4;
        boolean z2;
        boolean z3;
        boolean z4;
        Iterator<a> it5;
        final C0001b bVar2 = bVar;
        f fVar2 = fVar;
        if (bVar2.c.size() > 1 || !bVar2.c.isEmpty()) {
            boolean b2 = k.b(this.a);
            bVar2.e = bVar2.d;
            com.apm.insight.nativecrash.a aVar = new com.apm.insight.nativecrash.a(this.a);
            Iterator<a> it6 = bVar2.c.iterator();
            while (it6.hasNext()) {
                a next = it6.next();
                final File file = next.a;
                try {
                    Iterator<a> it7 = it6;
                    aVar.a(file);
                    JSONObject a2 = a(aVar);
                    if (a2 == null || a2.length() == 0) {
                        it2 = it6;
                        z2 = b2;
                        aVar.i();
                        b2 = z2;
                        it3 = it2;
                        it6 = it3;
                    } else {
                        if (a2.length() != 0) {
                            if (!z) {
                                long optLong = a2.optLong("crash_time");
                                try {
                                    a aVar2 = bVar2.e;
                                    if (aVar2 == null) {
                                        bVar2.e = next;
                                        bVar2.f = true;
                                        if (fVar2 == null || fVar2.a("default")) {
                                            it2 = it6;
                                            z2 = b2;
                                        } else {
                                            aVar.i();
                                            it5 = it6;
                                        }
                                    } else {
                                        it2 = it6;
                                        try {
                                            it7 = it6;
                                            if (!bVar2.f) {
                                                boolean z5 = b2;
                                                try {
                                                    z4 = z5;
                                                    if (optLong < aVar2.f3199b) {
                                                        bVar2.e = next;
                                                        if (fVar2 == null || fVar2.a("default")) {
                                                            a(file);
                                                            it7 = z5;
                                                            bVar2.f = true;
                                                            z2 = z5;
                                                        } else {
                                                            aVar.i();
                                                            b2 = z5;
                                                            it5 = it2;
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    z3 = z5;
                                                    it4 = z3;
                                                    c.a();
                                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                    com.apm.insight.l.f.a(file);
                                                    z2 = it4;
                                                    b2 = z2;
                                                    it3 = it2;
                                                    it6 = it3;
                                                }
                                            } else {
                                                z4 = b2;
                                            }
                                            com.apm.insight.entity.a.a(a2, "filters", fl.f4760b, String.valueOf(a2.optJSONObject("header").opt(fl.f4760b)));
                                            a2.optJSONObject("header").put(fl.f4760b, 2010);
                                            z2 = z4;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            it4 = it7;
                                            c.a();
                                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                            com.apm.insight.l.f.a(file);
                                            z2 = it4;
                                            b2 = z2;
                                            it3 = it2;
                                            it6 = it3;
                                        }
                                    }
                                    it3 = it5;
                                } catch (Throwable th3) {
                                    th = th3;
                                    it2 = it6;
                                    it4 = b2;
                                    c.a();
                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                    com.apm.insight.l.f.a(file);
                                    z2 = it4;
                                    b2 = z2;
                                    it3 = it2;
                                    it6 = it3;
                                }
                                it6 = it3;
                            } else {
                                it2 = it6;
                                z2 = b2;
                                if (fVar2 != null && !fVar2.a("default")) {
                                    aVar.i();
                                }
                            }
                            com.apm.insight.entity.a.a(a2, "filters", "start_uuid", bVar2.a);
                            com.apm.insight.entity.a.a(a2, "filters", "crash_thread_name", a2.optString("crash_thread_name", "unknown"));
                            if (z2) {
                                c.a aVar3 = new c.a(a2, CrashType.NATIVE);
                                com.apm.insight.entity.b.a(a2, com.apm.insight.entity.b.a(aVar3.c(), aVar3.a(), o.a().b(aVar3.b() == -1 ? System.currentTimeMillis() : aVar3.b())), (b.a) new b.a() {
                                    public final void a(JSONObject jSONObject) {
                                        d.a();
                                        d.a(jSONObject, file, j.a(b.this.a, bVar2.a));
                                    }
                                });
                                if (!aVar.i()) {
                                    aVar.f();
                                }
                            }
                            c.a(CrashType.NATIVE, a2);
                        } else {
                            it2 = it6;
                            z2 = b2;
                        }
                        b2 = z2;
                        it3 = it2;
                        it6 = it3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    it2 = it6;
                    it4 = b2;
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                    com.apm.insight.l.f.a(file);
                    z2 = it4;
                    b2 = z2;
                    it3 = it2;
                    it6 = it3;
                }
            }
            return;
        }
        bVar2.e = bVar2.d;
    }

    private void a(HashMap<String, C0001b> hashMap) {
        File[] listFiles = j.f(this.a).listFiles();
        if (listFiles != null && listFiles.length != 0) {
            int i2 = 0;
            while (i2 < listFiles.length && i2 < 5) {
                File file = listFiles[i2];
                try {
                    if (!file.isDirectory()) {
                        com.apm.insight.l.f.a(file);
                    } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                        String name = file.getName();
                        C0001b bVar = hashMap.get(name);
                        if (bVar == null) {
                            bVar = new C0001b(name);
                            hashMap.put(name, bVar);
                        }
                        JSONArray a2 = com.apm.insight.nativecrash.b.a(j.l(file), j.m(file));
                        int length = a2.length();
                        bVar.g = length;
                        if (length > 0) {
                            try {
                                com.apm.insight.l.f.a(j.n(file), a2);
                            } catch (Throwable unused) {
                            }
                        }
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                    com.apm.insight.l.f.a(file);
                }
                i2++;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c7 A[Catch:{ all -> 0x0110, all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00d5 A[Catch:{ all -> 0x0110, all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00df A[Catch:{ all -> 0x0110, all -> 0x0036 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.util.HashMap<java.lang.String, com.apm.insight.k.b.C0001b> r17, com.apm.insight.k.b.C0001b r18) {
        /*
            r16 = this;
            r1 = r17
            r2 = r18
            java.lang.String r3 = "NPTH_CATCH"
            r4 = r16
            android.content.Context r0 = r4.a
            java.io.File r0 = com.apm.insight.l.j.a((android.content.Context) r0)
            java.io.File[] r5 = r0.listFiles()
            if (r5 != 0) goto L_0x0015
            return
        L_0x0015:
            java.util.Comparator r0 = java.util.Collections.reverseOrder()
            java.util.Arrays.sort(r5, r0)
            r6 = 0
            r7 = r6
        L_0x001e:
            int r0 = r5.length
            if (r7 >= r0) goto L_0x013c
            r0 = r5[r7]
            com.apm.insight.e.a r8 = com.apm.insight.e.a.a()     // Catch:{ all -> 0x0036 }
            java.lang.String r9 = r0.getAbsolutePath()     // Catch:{ all -> 0x0036 }
            boolean r8 = r8.a((java.lang.String) r9)     // Catch:{ all -> 0x0036 }
            if (r8 == 0) goto L_0x0039
            com.apm.insight.l.f.a((java.io.File) r0)     // Catch:{ all -> 0x0036 }
            goto L_0x0137
        L_0x0036:
            r0 = move-exception
            goto L_0x0131
        L_0x0039:
            boolean r8 = com.apm.insight.l.f.e(r0)     // Catch:{ all -> 0x0036 }
            if (r8 == 0) goto L_0x0041
            goto L_0x0137
        L_0x0041:
            com.apm.insight.g.a r8 = com.apm.insight.g.a.a()     // Catch:{ all -> 0x0036 }
            java.lang.String r9 = r0.getName()     // Catch:{ all -> 0x0036 }
            boolean r8 = r8.b((java.lang.String) r9)     // Catch:{ all -> 0x0036 }
            if (r8 == 0) goto L_0x0051
            goto L_0x0137
        L_0x0051:
            boolean r8 = r0.isFile()     // Catch:{ all -> 0x0036 }
            if (r8 == 0) goto L_0x005c
            com.apm.insight.l.f.a((java.io.File) r0)     // Catch:{ all -> 0x0036 }
            goto L_0x0137
        L_0x005c:
            java.lang.String r8 = r0.getName()     // Catch:{ all -> 0x0036 }
            java.lang.String r9 = "G"
            boolean r9 = r8.endsWith(r9)     // Catch:{ all -> 0x0036 }
            if (r9 == 0) goto L_0x012d
            java.lang.String r9 = "_"
            java.lang.String[] r9 = r8.split(r9)     // Catch:{ all -> 0x0036 }
            int r10 = r9.length     // Catch:{ all -> 0x0036 }
            r11 = 5
            r12 = 0
            if (r10 >= r11) goto L_0x007f
            java.util.List<com.apm.insight.k.b$a> r8 = r2.f3200b     // Catch:{ all -> 0x0036 }
            com.apm.insight.k.b$a r9 = new com.apm.insight.k.b$a     // Catch:{ all -> 0x0036 }
            r9.<init>(r0, r12)     // Catch:{ all -> 0x0036 }
            r8.add(r9)     // Catch:{ all -> 0x0036 }
            goto L_0x0137
        L_0x007f:
            r10 = r9[r6]     // Catch:{ all -> 0x0110 }
            long r10 = java.lang.Long.parseLong(r10)     // Catch:{ all -> 0x0110 }
            r13 = 4
            r13 = r9[r13]     // Catch:{ all -> 0x0110 }
            long r13 = java.lang.Long.parseLong(r13)     // Catch:{ all -> 0x0110 }
            r15 = 2
            r6 = r9[r15]     // Catch:{ all -> 0x0036 }
            r12 = 1
            r9 = r9[r12]     // Catch:{ all -> 0x0036 }
            int r15 = r9.hashCode()     // Catch:{ all -> 0x0036 }
            r12 = -1109843021(0xffffffffbdd923b3, float:-0.10602512)
            if (r15 == r12) goto L_0x00ba
            r12 = 96741(0x179e5, float:1.35563E-40)
            if (r15 == r12) goto L_0x00b0
            r12 = 3254818(0x31aa22, float:4.560971E-39)
            if (r15 == r12) goto L_0x00a6
            goto L_0x00c4
        L_0x00a6:
            java.lang.String r12 = "java"
            boolean r9 = r9.equals(r12)     // Catch:{ all -> 0x0036 }
            if (r9 == 0) goto L_0x00c4
            r9 = 1
            goto L_0x00c5
        L_0x00b0:
            java.lang.String r12 = "anr"
            boolean r9 = r9.equals(r12)     // Catch:{ all -> 0x0036 }
            if (r9 == 0) goto L_0x00c4
            r9 = 2
            goto L_0x00c5
        L_0x00ba:
            java.lang.String r12 = "launch"
            boolean r9 = r9.equals(r12)     // Catch:{ all -> 0x0036 }
            if (r9 == 0) goto L_0x00c4
            r9 = 0
            goto L_0x00c5
        L_0x00c4:
            r9 = -1
        L_0x00c5:
            if (r9 == 0) goto L_0x00d5
            r12 = 1
            if (r9 == r12) goto L_0x00d2
            r12 = 2
            if (r9 == r12) goto L_0x00cf
            r12 = 0
            goto L_0x00d7
        L_0x00cf:
            com.apm.insight.CrashType r12 = com.apm.insight.CrashType.ANR     // Catch:{ all -> 0x0036 }
            goto L_0x00d7
        L_0x00d2:
            com.apm.insight.CrashType r12 = com.apm.insight.CrashType.JAVA     // Catch:{ all -> 0x0036 }
            goto L_0x00d7
        L_0x00d5:
            com.apm.insight.CrashType r12 = com.apm.insight.CrashType.LAUNCH     // Catch:{ all -> 0x0036 }
        L_0x00d7:
            java.lang.Object r9 = r1.get(r6)     // Catch:{ all -> 0x0036 }
            com.apm.insight.k.b$b r9 = (com.apm.insight.k.b.C0001b) r9     // Catch:{ all -> 0x0036 }
            if (r9 != 0) goto L_0x00e7
            com.apm.insight.k.b$b r9 = new com.apm.insight.k.b$b     // Catch:{ all -> 0x0036 }
            r9.<init>(r6)     // Catch:{ all -> 0x0036 }
            r1.put(r6, r9)     // Catch:{ all -> 0x0036 }
        L_0x00e7:
            com.apm.insight.k.b$a r6 = new com.apm.insight.k.b$a     // Catch:{ all -> 0x0036 }
            r6.<init>(r0, r10, r12)     // Catch:{ all -> 0x0036 }
            r6.c = r13     // Catch:{ all -> 0x0036 }
            com.apm.insight.k.b$a r0 = r9.d     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x00fa
            long r10 = r0.f3199b     // Catch:{ all -> 0x0036 }
            long r13 = r6.f3199b     // Catch:{ all -> 0x0036 }
            int r0 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r0 <= 0) goto L_0x010a
        L_0x00fa:
            if (r12 == 0) goto L_0x010a
            com.apm.insight.CrashType r0 = com.apm.insight.CrashType.ANR     // Catch:{ all -> 0x0036 }
            if (r12 == r0) goto L_0x010a
            java.lang.String r0 = "ignore"
            boolean r0 = r8.contains(r0)     // Catch:{ all -> 0x0036 }
            if (r0 != 0) goto L_0x010a
            r9.d = r6     // Catch:{ all -> 0x0036 }
        L_0x010a:
            java.util.List<com.apm.insight.k.b$a> r0 = r9.f3200b     // Catch:{ all -> 0x0036 }
            r0.add(r6)     // Catch:{ all -> 0x0036 }
            goto L_0x0137
        L_0x0110:
            java.util.List<com.apm.insight.k.b$a> r6 = r2.f3200b     // Catch:{ all -> 0x0036 }
            com.apm.insight.k.b$a r9 = new com.apm.insight.k.b$a     // Catch:{ all -> 0x0036 }
            r10 = 0
            r9.<init>(r0, r10)     // Catch:{ all -> 0x0036 }
            r6.add(r9)     // Catch:{ all -> 0x0036 }
            com.apm.insight.c.a()     // Catch:{ all -> 0x0036 }
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x0036 }
            java.lang.String r6 = "err format crashTime:"
            java.lang.String r6 = r6.concat(r8)     // Catch:{ all -> 0x0036 }
            r0.<init>(r6)     // Catch:{ all -> 0x0036 }
            com.apm.insight.runtime.j.a(r0, r3)     // Catch:{ all -> 0x0036 }
            goto L_0x0137
        L_0x012d:
            com.apm.insight.l.f.a((java.io.File) r0)     // Catch:{ all -> 0x0036 }
            goto L_0x0137
        L_0x0131:
            com.apm.insight.c.a()
            com.apm.insight.runtime.j.a(r0, r3)
        L_0x0137:
            int r7 = r7 + 1
            r6 = 0
            goto L_0x001e
        L_0x013c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(java.util.HashMap, com.apm.insight.k.b$b):void");
    }

    private static JSONObject a(com.apm.insight.nativecrash.a aVar) {
        JSONObject b2 = aVar.b();
        if (b2 != null && b2.length() != 0) {
            return b2;
        }
        if (e.d()) {
            aVar.j();
        }
        if (!aVar.a()) {
            aVar.i();
            return null;
        } else if (!aVar.d()) {
            aVar.i();
            return null;
        } else if (aVar.e()) {
            aVar.i();
            return null;
        } else {
            aVar.c();
            return aVar.h();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d9, code lost:
        if (r1.e == r7) goto L_0x00db;
     */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0155 A[Catch:{ all -> 0x0167 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.apm.insight.k.b.C0001b r21, boolean r22, com.apm.insight.runtime.f r23) {
        /*
            r20 = this;
            r1 = r21
            r2 = r23
            java.lang.String r3 = "crash_thread_name"
            java.lang.String r4 = "NPTH_CATCH"
            java.lang.String r5 = "aid"
            java.util.List<com.apm.insight.k.b$a> r0 = r1.f3200b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0013
            return
        L_0x0013:
            com.apm.insight.k.b$a r0 = r1.e
            if (r0 != 0) goto L_0x001b
            com.apm.insight.k.b$a r0 = r1.d
            r1.e = r0
        L_0x001b:
            java.util.List<com.apm.insight.k.b$a> r0 = r1.f3200b
            java.util.Iterator r6 = r0.iterator()
        L_0x0021:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0184
            java.lang.Object r0 = r6.next()
            r7 = r0
            com.apm.insight.k.b$a r7 = (com.apm.insight.k.b.a) r7
            java.io.File r14 = r7.a     // Catch:{ all -> 0x0172 }
            com.apm.insight.CrashType r15 = r7.d     // Catch:{ all -> 0x0172 }
            java.lang.String r11 = r1.a     // Catch:{ all -> 0x0172 }
            long r12 = r7.f3199b     // Catch:{ all -> 0x0172 }
            long r9 = r7.c     // Catch:{ all -> 0x0172 }
            r8 = r20
            r16 = r9
            r9 = r14
            r10 = r15
            r19 = r6
            r18 = r14
            r6 = r15
            r14 = r16
            com.apm.insight.f.b r8 = r8.a(r9, r10, r11, r12, r14)     // Catch:{ all -> 0x0051 }
            if (r8 != 0) goto L_0x0056
            com.apm.insight.l.f.a((java.io.File) r18)     // Catch:{ all -> 0x0051 }
        L_0x004e:
            r6 = r19
            goto L_0x0021
        L_0x0051:
            r0 = move-exception
        L_0x0052:
            r6 = r20
            goto L_0x0177
        L_0x0056:
            org.json.JSONObject r9 = r8.b()     // Catch:{ all -> 0x0051 }
            if (r9 != 0) goto L_0x0060
            com.apm.insight.l.f.a((java.io.File) r18)     // Catch:{ all -> 0x0051 }
            goto L_0x004e
        L_0x0060:
            java.lang.String r0 = "header"
            org.json.JSONObject r0 = r9.optJSONObject(r0)     // Catch:{ all -> 0x0051 }
            if (r0 != 0) goto L_0x006c
            com.apm.insight.l.f.a((java.io.File) r18)     // Catch:{ all -> 0x0051 }
            goto L_0x004e
        L_0x006c:
            if (r6 != 0) goto L_0x00a3
            java.io.File r10 = new java.io.File     // Catch:{ all -> 0x0051 }
            java.lang.String r11 = r18.getName()     // Catch:{ all -> 0x0051 }
            r12 = r18
            r10.<init>(r12, r11)     // Catch:{ all -> 0x0051 }
            boolean r10 = r10.exists()     // Catch:{ all -> 0x0051 }
            if (r10 != 0) goto L_0x008d
            java.lang.String r10 = r12.getName()     // Catch:{ all -> 0x0051 }
            java.lang.String r11 = "_"
            java.lang.String[] r10 = r10.split(r11)     // Catch:{ all -> 0x0051 }
            int r10 = r10.length     // Catch:{ all -> 0x0051 }
            r11 = 5
            if (r10 >= r11) goto L_0x00a5
        L_0x008d:
            java.lang.String r0 = r8.a()     // Catch:{ all -> 0x0051 }
            java.lang.String r6 = r9.toString()     // Catch:{ all -> 0x0051 }
            com.apm.insight.l.f r0 = com.apm.insight.k.e.b(r0, r6)     // Catch:{ all -> 0x0051 }
            boolean r0 = r0.a()     // Catch:{ all -> 0x0051 }
            if (r0 == 0) goto L_0x004e
            com.apm.insight.l.f.a((java.io.File) r12)     // Catch:{ all -> 0x0051 }
            goto L_0x004e
        L_0x00a3:
            r12 = r18
        L_0x00a5:
            java.io.File r10 = com.apm.insight.entity.b.a((java.io.File) r12)     // Catch:{ all -> 0x0051 }
            boolean r11 = r10.exists()     // Catch:{ all -> 0x0051 }
            if (r11 != 0) goto L_0x00b3
            com.apm.insight.l.f.a((java.io.File) r12)     // Catch:{ all -> 0x0051 }
            goto L_0x004e
        L_0x00b3:
            org.json.JSONArray r11 = new org.json.JSONArray     // Catch:{ all -> 0x016e }
            java.lang.String r13 = "\n"
            java.lang.String r10 = com.apm.insight.l.f.a((java.io.File) r10, (java.lang.String) r13)     // Catch:{ all -> 0x016e }
            r11.<init>(r10)     // Catch:{ all -> 0x016e }
            com.apm.insight.CrashType r10 = com.apm.insight.CrashType.LAUNCH     // Catch:{ all -> 0x0051 }
            if (r6 != r10) goto L_0x00d0
            java.lang.String r10 = "data"
            java.lang.Object r10 = r9.opt(r10)     // Catch:{ all -> 0x0051 }
            org.json.JSONArray r10 = (org.json.JSONArray) r10     // Catch:{ all -> 0x0051 }
            r13 = 0
            org.json.JSONObject r10 = r10.optJSONObject(r13)     // Catch:{ all -> 0x0051 }
            goto L_0x00d1
        L_0x00d0:
            r10 = r9
        L_0x00d1:
            java.lang.String r13 = "ignore"
            java.lang.String r14 = "filters"
            if (r22 != 0) goto L_0x00db
            com.apm.insight.k.b$a r15 = r1.e     // Catch:{ all -> 0x0051 }
            if (r15 != r7) goto L_0x00e3
        L_0x00db:
            java.lang.String r15 = r7.e     // Catch:{ all -> 0x0051 }
            boolean r15 = r15.contains(r13)     // Catch:{ all -> 0x0051 }
            if (r15 == 0) goto L_0x0111
        L_0x00e3:
            java.lang.Object r15 = r0.opt(r5)     // Catch:{ all -> 0x0107 }
            java.lang.String r15 = java.lang.String.valueOf(r15)     // Catch:{ all -> 0x0107 }
            com.apm.insight.entity.a.a(r10, r14, r5, r15)     // Catch:{ all -> 0x0107 }
            java.lang.String r15 = "has_ignore"
            r16 = r6
            java.lang.String r6 = r7.e     // Catch:{ all -> 0x0105 }
            boolean r6 = r6.contains(r13)     // Catch:{ all -> 0x0105 }
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x0105 }
            com.apm.insight.entity.a.a(r10, r14, r15, r6)     // Catch:{ all -> 0x0105 }
            r6 = 2010(0x7da, float:2.817E-42)
            r0.put(r5, r6)     // Catch:{ all -> 0x0105 }
            goto L_0x012a
        L_0x0105:
            r0 = move-exception
            goto L_0x010a
        L_0x0107:
            r0 = move-exception
            r16 = r6
        L_0x010a:
            com.apm.insight.c.a()     // Catch:{ all -> 0x0051 }
            com.apm.insight.runtime.j.a(r0, r4)     // Catch:{ all -> 0x0051 }
            goto L_0x012a
        L_0x0111:
            r16 = r6
            if (r2 == 0) goto L_0x012a
            java.lang.String r0 = "crash_md5"
            java.lang.String r6 = "default"
            java.lang.String r0 = r10.optString(r0, r6)     // Catch:{ all -> 0x0051 }
            boolean r0 = r2.a(r0)     // Catch:{ all -> 0x0051 }
            if (r0 != 0) goto L_0x012a
            java.io.File r0 = r7.a     // Catch:{ all -> 0x0051 }
            com.apm.insight.l.f.a((java.io.File) r0)     // Catch:{ all -> 0x0051 }
            goto L_0x004e
        L_0x012a:
            java.lang.String r0 = "start_uuid"
            java.lang.String r6 = r1.a     // Catch:{ all -> 0x0051 }
            com.apm.insight.entity.a.a(r10, r14, r0, r6)     // Catch:{ all -> 0x0051 }
            java.lang.String r0 = "leak_threads_count"
            int r6 = r1.g     // Catch:{ all -> 0x0051 }
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x0051 }
            com.apm.insight.entity.a.a(r10, r14, r0, r6)     // Catch:{ all -> 0x0051 }
            java.lang.String r0 = "unknown"
            java.lang.String r0 = r10.optString(r3, r0)     // Catch:{ all -> 0x0051 }
            com.apm.insight.entity.a.a(r10, r14, r3, r0)     // Catch:{ all -> 0x0051 }
            com.apm.insight.k.b$3 r0 = new com.apm.insight.k.b$3     // Catch:{ all -> 0x0051 }
            r6 = r20
            r0.<init>(r8, r12, r1)     // Catch:{ all -> 0x0167 }
            com.apm.insight.entity.b.a((org.json.JSONObject) r9, (org.json.JSONArray) r11, (com.apm.insight.entity.b.a) r0)     // Catch:{ all -> 0x0167 }
            boolean r0 = com.apm.insight.l.f.a((java.io.File) r12)     // Catch:{ all -> 0x0167 }
            if (r0 != 0) goto L_0x0164
            com.apm.insight.e.a r0 = com.apm.insight.e.a.a()     // Catch:{ all -> 0x0167 }
            java.lang.String r8 = r12.getAbsolutePath()     // Catch:{ all -> 0x0167 }
            com.apm.insight.d.a r8 = com.apm.insight.d.a.b(r8)     // Catch:{ all -> 0x0167 }
            r0.a((com.apm.insight.d.a) r8)     // Catch:{ all -> 0x0167 }
        L_0x0164:
            r8 = r16
            goto L_0x0169
        L_0x0167:
            r0 = move-exception
            goto L_0x0177
        L_0x0169:
            com.apm.insight.k.c.a(r8, r9)     // Catch:{ all -> 0x0167 }
            goto L_0x004e
        L_0x016e:
            r6 = r20
            goto L_0x004e
        L_0x0172:
            r0 = move-exception
            r19 = r6
            goto L_0x0052
        L_0x0177:
            com.apm.insight.c.a()
            com.apm.insight.runtime.j.a(r0, r4)
            java.io.File r0 = r7.a
            com.apm.insight.l.f.a((java.io.File) r0)
            goto L_0x004e
        L_0x0184:
            r6 = r20
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(com.apm.insight.k.b$b, boolean, com.apm.insight.runtime.f):void");
    }

    private static boolean a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:59|60) */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        r12.put("lastAliveTime", "unknown");
        com.apm.insight.entity.a.a(r12, "filters", "lastAliveTime", "unknown");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x0166 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.apm.insight.f.b a(java.io.File r20, com.apm.insight.CrashType r21, java.lang.String r22, long r23, long r25) {
        /*
            r19 = this;
            r0 = r21
            r1 = r23
            java.lang.String r3 = "data"
            java.lang.String r4 = "unauthentic_version"
            java.lang.String r5 = "unknown"
            java.lang.String r6 = "true"
            java.lang.String r7 = "has_dump"
            java.lang.String r8 = "logcat"
            java.lang.String r9 = "header"
            java.lang.String r10 = "lastAliveTime"
            java.lang.String r11 = "filters"
            boolean r13 = r20.isFile()     // Catch:{ all -> 0x01d7 }
            if (r13 == 0) goto L_0x002a
            com.apm.insight.l.f.a((java.io.File) r20)     // Catch:{ all -> 0x0024 }
            r12 = 0
            r8 = r19
            goto L_0x01e7
        L_0x0024:
            r0 = move-exception
        L_0x0025:
            r12 = 0
            r8 = r19
            goto L_0x01dc
        L_0x002a:
            com.apm.insight.CrashType r13 = com.apm.insight.CrashType.LAUNCH     // Catch:{ all -> 0x01d7 }
            r14 = 0
            if (r0 != r13) goto L_0x0030
            r14 = 1
        L_0x0030:
            if (r0 != 0) goto L_0x004a
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x0046 }
            java.lang.String r1 = r20.getName()     // Catch:{ all -> 0x0046 }
            r13 = r20
            r0.<init>(r13, r1)     // Catch:{ all -> 0x0024 }
            java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ all -> 0x0024 }
            com.apm.insight.f.b r0 = com.apm.insight.l.f.b((java.lang.String) r0)     // Catch:{ all -> 0x0024 }
            return r0
        L_0x0046:
            r0 = move-exception
            r13 = r20
            goto L_0x0025
        L_0x004a:
            r13 = r20
            com.apm.insight.f.b r15 = com.apm.insight.l.f.a((java.io.File) r20, (com.apm.insight.CrashType) r21)     // Catch:{ all -> 0x01d7 }
            org.json.JSONObject r12 = r15.b()     // Catch:{ all -> 0x007d }
            org.json.JSONObject r16 = r15.b()     // Catch:{ all -> 0x007d }
            if (r16 == 0) goto L_0x01d0
            com.apm.insight.CrashType r13 = com.apm.insight.CrashType.ANR     // Catch:{ all -> 0x007d }
            if (r0 != r13) goto L_0x005f
            return r15
        L_0x005f:
            java.lang.String r0 = "crash_time"
            r12.put(r0, r1)     // Catch:{ all -> 0x007d }
            java.lang.String r0 = "app_start_time"
            r13 = r3
            r16 = r4
            r3 = r25
            r12.put(r0, r3)     // Catch:{ all -> 0x007d }
            org.json.JSONObject r0 = r12.optJSONObject(r9)     // Catch:{ all -> 0x007d }
            if (r0 != 0) goto L_0x0083
            com.apm.insight.entity.Header r0 = com.apm.insight.entity.Header.a((long) r23)     // Catch:{ all -> 0x007d }
            org.json.JSONObject r0 = r0.f()     // Catch:{ all -> 0x007d }
            goto L_0x0088
        L_0x007d:
            r0 = move-exception
            r8 = r19
        L_0x0080:
            r12 = r15
            goto L_0x01dc
        L_0x0083:
            if (r14 == 0) goto L_0x0088
            r12.remove(r9)     // Catch:{ all -> 0x007d }
        L_0x0088:
            java.lang.String r3 = "sdk_version_name"
            r4 = 0
            java.lang.String r3 = r0.optString(r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r4 = "sdk_version"
            if (r3 != 0) goto L_0x0095
            java.lang.String r3 = "2008-20250701130429"
        L_0x0095:
            com.apm.insight.entity.a.a(r12, r11, r4, r3)     // Catch:{ all -> 0x007d }
            org.json.JSONArray r3 = r12.optJSONArray(r8)     // Catch:{ all -> 0x007d }
            if (r3 == 0) goto L_0x00a4
            int r3 = r3.length()     // Catch:{ all -> 0x007d }
            if (r3 != 0) goto L_0x00ab
        L_0x00a4:
            org.json.JSONArray r3 = com.apm.insight.runtime.h.a((java.lang.String) r22)     // Catch:{ all -> 0x007d }
            r12.put(r8, r3)     // Catch:{ all -> 0x007d }
        L_0x00ab:
            com.apm.insight.entity.a.a(r12, r11, r7, r6)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "has_logcat"
            boolean r4 = com.apm.insight.a.a((org.json.JSONObject) r12, (java.lang.String) r8)     // Catch:{ all -> 0x007d }
            r8 = 1
            r4 = r4 ^ r8
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "memory_leak"
            boolean r4 = com.apm.insight.entity.a.a((java.lang.String) r22)     // Catch:{ all -> 0x007d }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "fd_leak"
            boolean r4 = com.apm.insight.entity.a.b((java.lang.String) r22)     // Catch:{ all -> 0x007d }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "threads_leak"
            boolean r4 = com.apm.insight.entity.a.c((java.lang.String) r22)     // Catch:{ all -> 0x007d }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "is_64_devices"
            boolean r4 = com.apm.insight.entity.Header.a()     // Catch:{ all -> 0x007d }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "is_64_runtime"
            boolean r4 = com.apm.insight.nativecrash.NativeImpl.f()     // Catch:{ all -> 0x007d }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "is_x86_devices"
            boolean r4 = com.apm.insight.entity.Header.b()     // Catch:{ all -> 0x007d }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "has_meminfo_file"
            java.io.File r4 = com.apm.insight.l.j.d((java.lang.String) r22)     // Catch:{ all -> 0x007d }
            boolean r4 = r4.exists()     // Catch:{ all -> 0x007d }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "is_root"
            boolean r4 = com.apm.insight.nativecrash.a.k()     // Catch:{ all -> 0x007d }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x007d }
            com.apm.insight.entity.a.a(r12, r11, r3, r4)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "launch_did"
            r8 = r19
            android.content.Context r4 = r8.a     // Catch:{ all -> 0x0182 }
            java.lang.String r4 = com.apm.insight.i.a.a(r4)     // Catch:{ all -> 0x0182 }
            r12.put(r3, r4)     // Catch:{ all -> 0x0182 }
            java.lang.String r3 = "crash_uuid"
            java.lang.String r4 = r20.getName()     // Catch:{ all -> 0x0182 }
            r12.put(r3, r4)     // Catch:{ all -> 0x0182 }
            r3 = r22
            java.lang.String r3 = com.apm.insight.runtime.b.a(r1, r3)     // Catch:{ all -> 0x0166 }
            long r3 = java.lang.Long.parseLong(r3)     // Catch:{ all -> 0x0166 }
            long r1 = r3 - r1
            long r1 = java.lang.Math.abs(r1)     // Catch:{ all -> 0x0166 }
            r17 = 60000(0xea60, double:2.9644E-319)
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r1 >= 0) goto L_0x0159
            java.lang.String r1 = "< 60s"
            goto L_0x015b
        L_0x0159:
            java.lang.String r1 = "> 60s"
        L_0x015b:
            com.apm.insight.entity.a.a(r12, r11, r10, r1)     // Catch:{ all -> 0x0166 }
            java.lang.String r1 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0166 }
            r12.put(r10, r1)     // Catch:{ all -> 0x0166 }
            goto L_0x016c
        L_0x0166:
            r12.put(r10, r5)     // Catch:{ all -> 0x0182 }
            com.apm.insight.entity.a.a(r12, r11, r10, r5)     // Catch:{ all -> 0x0182 }
        L_0x016c:
            r12.put(r7, r6)     // Catch:{ all -> 0x0182 }
            java.lang.String r1 = "storage"
            java.lang.Object r1 = r12.opt(r1)     // Catch:{ all -> 0x0182 }
            if (r1 != 0) goto L_0x0185
            com.apm.insight.e.g()     // Catch:{ all -> 0x0182 }
            org.json.JSONObject r1 = com.apm.insight.l.n.a()     // Catch:{ all -> 0x0182 }
            com.apm.insight.entity.a.a((org.json.JSONObject) r12, (org.json.JSONObject) r1)     // Catch:{ all -> 0x0182 }
            goto L_0x0185
        L_0x0182:
            r0 = move-exception
            goto L_0x0080
        L_0x0185:
            boolean r1 = com.apm.insight.entity.Header.b((org.json.JSONObject) r0)     // Catch:{ all -> 0x0182 }
            if (r1 == 0) goto L_0x0190
            r1 = r16
            com.apm.insight.entity.a.a(r12, r11, r1, r1)     // Catch:{ all -> 0x0182 }
        L_0x0190:
            com.apm.insight.entity.d.b(r12)     // Catch:{ all -> 0x0182 }
            org.json.JSONObject r1 = r15.b()     // Catch:{ all -> 0x0182 }
            java.lang.String r2 = "upload_scene"
            java.lang.String r3 = "launch_scan"
            r1.put(r2, r3)     // Catch:{ all -> 0x0182 }
            if (r14 == 0) goto L_0x01c9
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x0182 }
            r1.<init>()     // Catch:{ all -> 0x0182 }
            java.lang.String r2 = "event_type"
            java.lang.String r3 = "start_crash"
            r12.put(r2, r3)     // Catch:{ all -> 0x0182 }
            java.lang.String r2 = "stack"
            r3 = r13
            java.lang.Object r4 = r12.remove(r3)     // Catch:{ all -> 0x0182 }
            r12.put(r2, r4)     // Catch:{ all -> 0x0182 }
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch:{ all -> 0x0182 }
            r2.<init>()     // Catch:{ all -> 0x0182 }
            org.json.JSONArray r2 = r2.put(r12)     // Catch:{ all -> 0x0182 }
            r1.put(r3, r2)     // Catch:{ all -> 0x0182 }
            r1.put(r9, r0)     // Catch:{ all -> 0x0182 }
            r15.a((org.json.JSONObject) r1)     // Catch:{ all -> 0x0182 }
            goto L_0x01d5
        L_0x01c9:
            java.lang.String r0 = "isJava"
            r1 = 1
            r12.put(r0, r1)     // Catch:{ all -> 0x0182 }
            goto L_0x01d5
        L_0x01d0:
            r8 = r19
            com.apm.insight.l.f.a((java.io.File) r20)     // Catch:{ all -> 0x0182 }
        L_0x01d5:
            r12 = r15
            goto L_0x01e7
        L_0x01d7:
            r0 = move-exception
            r8 = r19
            r4 = 0
            r12 = r4
        L_0x01dc:
            com.apm.insight.l.f.a((java.io.File) r20)
            com.apm.insight.c.a()
            java.lang.String r1 = "NPTH_CATCH"
            com.apm.insight.runtime.j.a(r0, r1)
        L_0x01e7:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(java.io.File, com.apm.insight.CrashType, java.lang.String, long, long):com.apm.insight.f.b");
    }
}
