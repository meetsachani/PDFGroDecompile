package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Environment;
import com.apm.insight.ICrashFilter;
import com.apm.insight.entity.Header;
import com.apm.insight.runtime.j;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public final class a {
    private static Boolean d;
    private final Context a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f3222b = null;
    /* access modifiers changed from: private */
    public b c;

    /* renamed from: com.apm.insight.nativecrash.a$a  reason: collision with other inner class name */
    public static class C0002a {
        /* access modifiers changed from: private */
        public static String b(File file) {
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        com.apm.insight.a.a((Closeable) bufferedReader2);
                        return "";
                    } else if (!readLine.startsWith("[FATAL:jni_android.cc") || !readLine.contains("Please include Java exception stack in crash report ttwebview:")) {
                        com.apm.insight.a.a((Closeable) bufferedReader2);
                        return "";
                    } else {
                        StringBuilder sb = new StringBuilder();
                        int indexOf = readLine.indexOf(" ttwebview:");
                        sb.append("Caused by: ");
                        sb.append("Please include Java exception stack in crash report");
                        sb.append("\n");
                        sb.append(readLine.substring(indexOf + 11));
                        sb.append("\n");
                        while (true) {
                            String readLine2 = bufferedReader2.readLine();
                            if (readLine2 != null) {
                                sb.append(readLine2);
                                sb.append("\n");
                            } else {
                                String sb2 = sb.toString();
                                com.apm.insight.a.a((Closeable) bufferedReader2);
                                return sb2;
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    try {
                        com.apm.insight.c.a();
                        j.a(th, "NPTH_CATCH");
                        return "";
                    } finally {
                        com.apm.insight.a.a((Closeable) bufferedReader);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                com.apm.insight.c.a();
                j.a(th, "NPTH_CATCH");
                return "";
            }
        }
    }

    public class b {
        /* access modifiers changed from: private */
        public final c a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final com.apm.insight.h.b f3223b;
        /* access modifiers changed from: private */
        public final File c;
        private final File d;

        public b(File file) {
            this.c = file;
            this.d = com.apm.insight.l.j.a(com.apm.insight.e.g(), file.getName());
            com.apm.insight.h.b bVar = new com.apm.insight.h.b(file);
            this.f3223b = bVar;
            c cVar = new c(file);
            this.a = cVar;
            if (bVar.d() && cVar.a() == null) {
                cVar.a(file);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x001c A[Catch:{ all -> 0x0017 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final long a() {
            /*
                r2 = this;
                com.apm.insight.h.b r0 = r2.f3223b
                java.util.Map r0 = r0.f()
                if (r0 == 0) goto L_0x0019
                boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x0017 }
                if (r1 != 0) goto L_0x0019
                java.lang.String r1 = "start_time"
                java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0017 }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0017 }
                goto L_0x001a
            L_0x0017:
                r0 = move-exception
                goto L_0x0021
            L_0x0019:
                r0 = 0
            L_0x001a:
                if (r0 == 0) goto L_0x0029
                long r0 = java.lang.Long.parseLong(r0)     // Catch:{ all -> 0x0017 }
                return r0
            L_0x0021:
                com.apm.insight.c.a()
                java.lang.String r1 = "NPTH_CATCH"
                com.apm.insight.runtime.j.a(r0, r1)
            L_0x0029:
                long r0 = java.lang.System.currentTimeMillis()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.a.b.a():long");
        }

        public final File b() {
            return this.c;
        }

        public final boolean c() {
            return this.f3223b.d();
        }
    }

    public class c extends e {
        public c() {
            super();
            this.f3224b = "Total FD Count:";
            this.a = com.apm.insight.l.j.i(a.this.c.b());
            this.c = ":";
            this.d = -2;
        }
    }

    public class d extends e {
        public d() {
            super();
            this.f3224b = "VmSize:";
            this.a = com.apm.insight.l.j.k(a.this.c.b());
            this.c = "\\s+";
            this.d = -1;
        }
    }

    public class f extends e {
        public f() {
            super();
            this.f3224b = "Total Threads Count:";
            this.a = com.apm.insight.l.j.j(a.this.c.b());
            this.c = ":";
            this.d = -2;
        }
    }

    public a(Context context) {
        this.a = context;
    }

    public static long g() {
        if (NativeImpl.f()) {
            return Long.MAX_VALUE;
        }
        return Header.a() ? 3891200 : 2867200;
    }

    public static boolean k() {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        String[] strArr = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        int i = 0;
        while (i < 11) {
            try {
                if (new File(strArr[i]).exists()) {
                    d = Boolean.TRUE;
                    return true;
                }
                i++;
            } catch (Throwable th) {
                com.apm.insight.c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
        d = Boolean.FALSE;
        return false;
    }

    private String l() {
        b bVar = this.c;
        if (bVar == null) {
            return null;
        }
        String c2 = bVar.a.c();
        return (c2 == null || c2.isEmpty()) ? this.c.f3223b.e() : c2;
    }

    public final JSONObject b() {
        File f2 = com.apm.insight.l.j.f(this.c.b());
        if (!f2.exists()) {
            return null;
        }
        try {
            String a2 = com.apm.insight.l.f.a(f2.getAbsolutePath(), "\n");
            if (a2 != null && !a2.isEmpty()) {
                return new JSONObject(a2);
            }
        } catch (Throwable th) {
            com.apm.insight.c.a();
            j.a(th, "NPTH_CATCH");
        }
        return null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:49|52|53|55|56|47|48|57|58|(0)(0)) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:38:0x00de */
    /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0118 */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e4 A[Catch:{ all -> 0x0116, IOException -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0125 A[Catch:{ all -> 0x0116, IOException -> 0x0032 }, LOOP:2: B:60:0x0125->B:65:0x014f, LOOP_START, PHI: r6 
      PHI: (r6v1 int) = (r6v0 int), (r6v2 int) binds: [B:59:0x0123, B:65:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:82:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r12 = this;
            java.lang.String r0 = "err_write"
            java.lang.String r1 = "NPTH_CATCH"
            com.apm.insight.nativecrash.a$b r2 = r12.c     // Catch:{ IOException -> 0x0032 }
            java.io.File r2 = r2.b()     // Catch:{ IOException -> 0x0032 }
            java.io.File r2 = com.apm.insight.l.j.e((java.io.File) r2)     // Catch:{ IOException -> 0x0032 }
            java.io.File r3 = new java.io.File     // Catch:{ IOException -> 0x0032 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0032 }
            r4.<init>()     // Catch:{ IOException -> 0x0032 }
            java.lang.String r5 = r2.getAbsolutePath()     // Catch:{ IOException -> 0x0032 }
            r4.append(r5)     // Catch:{ IOException -> 0x0032 }
            java.lang.String r5 = ".tmp'"
            r4.append(r5)     // Catch:{ IOException -> 0x0032 }
            java.lang.String r4 = r4.toString()     // Catch:{ IOException -> 0x0032 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x0032 }
            boolean r4 = r3.exists()     // Catch:{ IOException -> 0x0032 }
            if (r4 == 0) goto L_0x0035
            r3.delete()     // Catch:{ IOException -> 0x0032 }
            goto L_0x0035
        L_0x0032:
            r0 = move-exception
            goto L_0x0157
        L_0x0035:
            boolean r4 = r2.exists()     // Catch:{ IOException -> 0x0032 }
            r5 = 46
            r6 = 0
            if (r4 == 0) goto L_0x006c
        L_0x003e:
            int r0 = com.apm.insight.nativecrash.NativeCrashCollector.a()     // Catch:{ IOException -> 0x0032 }
            if (r6 >= r0) goto L_0x006b
            java.io.File r0 = new java.io.File     // Catch:{ IOException -> 0x0032 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0032 }
            r3.<init>()     // Catch:{ IOException -> 0x0032 }
            java.lang.String r4 = r2.getAbsolutePath()     // Catch:{ IOException -> 0x0032 }
            r3.append(r4)     // Catch:{ IOException -> 0x0032 }
            r3.append(r5)     // Catch:{ IOException -> 0x0032 }
            r3.append(r6)     // Catch:{ IOException -> 0x0032 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0032 }
            r0.<init>(r3)     // Catch:{ IOException -> 0x0032 }
            boolean r3 = r0.exists()     // Catch:{ IOException -> 0x0032 }
            if (r3 == 0) goto L_0x0068
            r0.delete()     // Catch:{ IOException -> 0x0032 }
        L_0x0068:
            int r6 = r6 + 1
            goto L_0x003e
        L_0x006b:
            return
        L_0x006c:
            com.apm.insight.entity.a r4 = new com.apm.insight.entity.a     // Catch:{ IOException -> 0x0032 }
            r4.<init>()     // Catch:{ IOException -> 0x0032 }
            r7 = r6
        L_0x0072:
            int r8 = com.apm.insight.nativecrash.NativeCrashCollector.a()     // Catch:{ IOException -> 0x0032 }
            if (r7 >= r8) goto L_0x00c2
            java.io.File r8 = new java.io.File     // Catch:{ IOException -> 0x0032 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0032 }
            r9.<init>()     // Catch:{ IOException -> 0x0032 }
            java.lang.String r10 = r2.getAbsolutePath()     // Catch:{ IOException -> 0x0032 }
            r9.append(r10)     // Catch:{ IOException -> 0x0032 }
            r9.append(r5)     // Catch:{ IOException -> 0x0032 }
            r9.append(r7)     // Catch:{ IOException -> 0x0032 }
            java.lang.String r9 = r9.toString()     // Catch:{ IOException -> 0x0032 }
            r8.<init>(r9)     // Catch:{ IOException -> 0x0032 }
            boolean r9 = r8.exists()     // Catch:{ IOException -> 0x0032 }
            if (r9 == 0) goto L_0x00bf
            java.lang.String r8 = r8.getAbsolutePath()     // Catch:{ JSONException -> 0x00b8 }
            java.lang.String r9 = "\n"
            java.lang.String r8 = com.apm.insight.l.f.a((java.lang.String) r8, (java.lang.String) r9)     // Catch:{ JSONException -> 0x00b8 }
            boolean r9 = android.text.TextUtils.isEmpty(r8)     // Catch:{ JSONException -> 0x00b8 }
            if (r9 != 0) goto L_0x00bf
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00b8 }
            r9.<init>(r8)     // Catch:{ JSONException -> 0x00b8 }
            int r8 = r9.length()     // Catch:{ JSONException -> 0x00b8 }
            if (r8 <= 0) goto L_0x00bf
            r4.c((org.json.JSONObject) r9)     // Catch:{ JSONException -> 0x00b8 }
            goto L_0x00bf
        L_0x00b8:
            r8 = move-exception
            com.apm.insight.c.a()     // Catch:{ IOException -> 0x0032 }
            com.apm.insight.runtime.j.a(r8, r1)     // Catch:{ IOException -> 0x0032 }
        L_0x00bf:
            int r7 = r7 + 1
            goto L_0x0072
        L_0x00c2:
            org.json.JSONObject r4 = r4.c()     // Catch:{ IOException -> 0x0032 }
            int r7 = r4.length()     // Catch:{ all -> 0x00de }
            if (r7 == 0) goto L_0x00de
            java.lang.String r7 = "storage"
            java.lang.Object r7 = r4.opt(r7)     // Catch:{ all -> 0x00de }
            if (r7 != 0) goto L_0x00de
            com.apm.insight.e.g()     // Catch:{ all -> 0x00de }
            org.json.JSONObject r7 = com.apm.insight.l.n.a()     // Catch:{ all -> 0x00de }
            com.apm.insight.entity.a.a((org.json.JSONObject) r4, (org.json.JSONObject) r7)     // Catch:{ all -> 0x00de }
        L_0x00de:
            int r7 = r4.length()     // Catch:{ IOException -> 0x0032 }
            if (r7 == 0) goto L_0x0156
            r12.f3222b = r4     // Catch:{ IOException -> 0x0032 }
            java.io.File r7 = r3.getParentFile()     // Catch:{ IOException -> 0x0032 }
            r7.mkdirs()     // Catch:{ IOException -> 0x0032 }
            r7 = 0
            java.io.BufferedWriter r8 = new java.io.BufferedWriter     // Catch:{ all -> 0x0101 }
            java.io.FileWriter r9 = new java.io.FileWriter     // Catch:{ all -> 0x0101 }
            r9.<init>(r3)     // Catch:{ all -> 0x0101 }
            r8.<init>(r9)     // Catch:{ all -> 0x0101 }
            com.apm.insight.l.h.a((org.json.JSONObject) r4, (java.io.Writer) r8)     // Catch:{ all -> 0x00ff }
        L_0x00fb:
            com.apm.insight.a.a((java.io.Closeable) r8)     // Catch:{ IOException -> 0x0032 }
            goto L_0x011f
        L_0x00ff:
            r7 = move-exception
            goto L_0x0105
        L_0x0101:
            r8 = move-exception
            r11 = r8
            r8 = r7
            r7 = r11
        L_0x0105:
            java.lang.String r9 = r7.toString()     // Catch:{ JSONException -> 0x0118 }
            r4.put(r0, r9)     // Catch:{ JSONException -> 0x0118 }
            java.lang.String r9 = "filters"
            java.lang.String r10 = r7.getLocalizedMessage()     // Catch:{ JSONException -> 0x0118 }
            com.apm.insight.entity.a.a(r4, r9, r0, r10)     // Catch:{ JSONException -> 0x0118 }
            goto L_0x0118
        L_0x0116:
            r0 = move-exception
            goto L_0x0152
        L_0x0118:
            com.apm.insight.c.a()     // Catch:{ all -> 0x0116 }
            com.apm.insight.runtime.j.a(r7, r1)     // Catch:{ all -> 0x0116 }
            goto L_0x00fb
        L_0x011f:
            boolean r0 = r3.renameTo(r2)     // Catch:{ IOException -> 0x0032 }
            if (r0 == 0) goto L_0x0156
        L_0x0125:
            int r0 = com.apm.insight.nativecrash.NativeCrashCollector.a()     // Catch:{ IOException -> 0x0032 }
            if (r6 >= r0) goto L_0x0156
            java.io.File r0 = new java.io.File     // Catch:{ IOException -> 0x0032 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0032 }
            r3.<init>()     // Catch:{ IOException -> 0x0032 }
            java.lang.String r4 = r2.getAbsolutePath()     // Catch:{ IOException -> 0x0032 }
            r3.append(r4)     // Catch:{ IOException -> 0x0032 }
            r3.append(r5)     // Catch:{ IOException -> 0x0032 }
            r3.append(r6)     // Catch:{ IOException -> 0x0032 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0032 }
            r0.<init>(r3)     // Catch:{ IOException -> 0x0032 }
            boolean r3 = r0.exists()     // Catch:{ IOException -> 0x0032 }
            if (r3 == 0) goto L_0x014f
            r0.delete()     // Catch:{ IOException -> 0x0032 }
        L_0x014f:
            int r6 = r6 + 1
            goto L_0x0125
        L_0x0152:
            com.apm.insight.a.a((java.io.Closeable) r8)     // Catch:{ IOException -> 0x0032 }
            throw r0     // Catch:{ IOException -> 0x0032 }
        L_0x0156:
            return
        L_0x0157:
            com.apm.insight.c.a()
            com.apm.insight.runtime.j.a(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.a.c():void");
    }

    public final boolean d() {
        ICrashFilter b2 = com.apm.insight.e.b().b();
        if (b2 == null) {
            return true;
        }
        try {
            return b2.onNativeCrashFilter(l(), "");
        } catch (Throwable th) {
            com.apm.insight.c.a();
            j.a(th, "NPTH_CATCH");
            return true;
        }
    }

    public final boolean e() {
        return com.apm.insight.e.a.a().a(com.apm.insight.l.j.f(this.c.b()).getAbsolutePath());
    }

    public final void f() {
        com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(com.apm.insight.l.j.f(this.c.b()).getAbsolutePath()));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(58:0|1|2|(1:4)|7|(1:9)(1:10)|11|(12:13|14|(1:16)|17|(2:19|20)|24|(2:26|27)|31|(1:33)|34|(2:36|37)|41)|42|(4:44|(6:47|48|49|174|172|45)|173|53)|54|55|(3:57|58|(37:60|81|82|(2:84|85)|89|(2:91|(1:93)(1:94))|95|96|(1:98)|102|103|(2:105|106)(1:107)|108|(1:110)(1:111)|112|(1:117)(1:116)|118|(1:120)(1:121)|122|(1:124)(1:125)|126|(1:128)(1:129)|130|(1:132)(1:133)|134|(3:136|(2:138|139)(1:140)|141)|142|(3:144|(2:146|147)(1:148)|149)|150|(4:152|153|(2:155|156)(1:157)|158)|159|(1:161)(1:162)|163|(2:165|166)|167|168|169))|61|62|(1:64)|67|(1:69)|70|73|74|(1:78)|79|80|81|82|(0)|89|(0)|(3:95|96|(0))|102|103|(0)(0)|108|(0)(0)|112|(0)(0)|118|(0)(0)|122|(0)(0)|126|(0)(0)|130|(0)(0)|134|(0)|142|(0)|150|(0)|159|(0)(0)|163|(0)|167|168|169) */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:167:0x03ab */
    /* JADX WARNING: Missing exception handler attribute for start block: B:81:0x01cd */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0248 A[SYNTHETIC, Splitter:B:105:0x0248] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x024f A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0267 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0269 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0289 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x028b A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x02a1 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x02a3 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02b9 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x02bb A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x02d1 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x02d3 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x02e9 A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x02eb A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02fa  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x031b  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x033c A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x036a A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x036b A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x039e A[SYNTHETIC, Splitter:B:165:0x039e] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01df A[SYNTHETIC, Splitter:B:84:0x01df] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01ff A[Catch:{ all -> 0x0097, all -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0223 A[Catch:{ all -> 0x0227 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject h() {
        /*
            r20 = this;
            r1 = r20
            java.lang.String r2 = "java_data"
            java.lang.String r3 = "total_cost"
            java.lang.String r4 = "crash_thread_name"
            java.lang.String r5 = "pid"
            java.lang.String r0 = "process_name"
            java.lang.String r6 = "NPTH_CATCH"
            r7 = 0
            com.apm.insight.entity.a r8 = new com.apm.insight.entity.a     // Catch:{ all -> 0x0035 }
            r8.<init>()     // Catch:{ all -> 0x0035 }
            com.apm.insight.entity.Header r9 = new com.apm.insight.entity.Header     // Catch:{ all -> 0x0035 }
            android.content.Context r10 = r1.a     // Catch:{ all -> 0x0035 }
            r9.<init>(r10)     // Catch:{ all -> 0x0035 }
            com.apm.insight.runtime.o r10 = com.apm.insight.runtime.o.a()     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r11 = r1.c     // Catch:{ all -> 0x0035 }
            long r11 = r11.a()     // Catch:{ all -> 0x0035 }
            org.json.JSONObject r10 = r10.a((long) r11)     // Catch:{ all -> 0x0035 }
            if (r10 == 0) goto L_0x0038
            r9.a((org.json.JSONObject) r10)     // Catch:{ all -> 0x0035 }
            r9.d()     // Catch:{ all -> 0x0035 }
            r9.e()     // Catch:{ all -> 0x0035 }
            goto L_0x0038
        L_0x0035:
            r0 = move-exception
            goto L_0x03ea
        L_0x0038:
            com.apm.insight.entity.Header.b((com.apm.insight.entity.Header) r9)     // Catch:{ all -> 0x0035 }
            r8.a((com.apm.insight.entity.Header) r9)     // Catch:{ all -> 0x0035 }
            java.lang.String r9 = "is_native_crash"
            r10 = 1
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r9, (java.lang.Object) r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r9 = "repack_time"
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0035 }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r9, (java.lang.Object) r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r9 = "crash_uuid"
            com.apm.insight.nativecrash.a$b r11 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r11 = r11.b()     // Catch:{ all -> 0x0035 }
            java.lang.String r11 = r11.getName()     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r9, (java.lang.Object) r11)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r9 = r1.c     // Catch:{ all -> 0x0035 }
            if (r9 == 0) goto L_0x0071
            com.apm.insight.h.b r9 = r9.f3223b     // Catch:{ all -> 0x0035 }
            java.util.Map r9 = r9.f()     // Catch:{ all -> 0x0035 }
            goto L_0x0072
        L_0x0071:
            r9 = r7
        L_0x0072:
            java.lang.String r11 = "crash_time"
            if (r9 == 0) goto L_0x00e0
            java.lang.Object r12 = r9.get(r0)     // Catch:{ all -> 0x0035 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0035 }
            if (r12 == 0) goto L_0x0081
            r8.a((java.lang.String) r0, (java.lang.Object) r12)     // Catch:{ all -> 0x0035 }
        L_0x0081:
            java.lang.String r0 = "start_time"
            java.lang.Object r0 = r9.get(r0)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x009e
            java.lang.Long r0 = java.lang.Long.decode(r0)     // Catch:{ all -> 0x0097 }
            long r12 = r0.longValue()     // Catch:{ all -> 0x0097 }
            r8.a((long) r12)     // Catch:{ all -> 0x0097 }
            goto L_0x009e
        L_0x0097:
            r0 = move-exception
            com.apm.insight.c.a()     // Catch:{ all -> 0x0035 }
            com.apm.insight.runtime.j.a(r0, r6)     // Catch:{ all -> 0x0035 }
        L_0x009e:
            java.lang.Object r0 = r9.get(r5)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x00b5
            java.lang.Long r0 = java.lang.Long.decode(r0)     // Catch:{ all -> 0x00ae }
            r8.a((java.lang.String) r5, (java.lang.Object) r0)     // Catch:{ all -> 0x00ae }
            goto L_0x00b5
        L_0x00ae:
            r0 = move-exception
            com.apm.insight.c.a()     // Catch:{ all -> 0x0035 }
            com.apm.insight.runtime.j.a(r0, r6)     // Catch:{ all -> 0x0035 }
        L_0x00b5:
            java.lang.Object r0 = r9.get(r4)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x00c0
            r8.a((java.lang.String) r4, (java.lang.Object) r0)     // Catch:{ all -> 0x0035 }
        L_0x00c0:
            java.lang.Object r0 = r9.get(r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x00d7
            java.lang.Long r0 = java.lang.Long.decode(r0)     // Catch:{ all -> 0x00d0 }
            r8.a((java.lang.String) r11, (java.lang.Object) r0)     // Catch:{ all -> 0x00d0 }
            goto L_0x00d7
        L_0x00d0:
            r0 = move-exception
            com.apm.insight.c.a()     // Catch:{ all -> 0x0035 }
            com.apm.insight.runtime.j.a(r0, r6)     // Catch:{ all -> 0x0035 }
        L_0x00d7:
            java.lang.String r0 = "data"
            java.lang.String r4 = r20.l()     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r0, (java.lang.Object) r4)     // Catch:{ all -> 0x0035 }
        L_0x00e0:
            com.apm.insight.nativecrash.a$b r0 = r1.c     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.c r0 = r0.a     // Catch:{ all -> 0x0035 }
            java.util.Map r4 = r0.b()     // Catch:{ all -> 0x0035 }
            boolean r0 = r4.isEmpty()     // Catch:{ all -> 0x0035 }
            if (r0 != 0) goto L_0x0133
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch:{ all -> 0x0035 }
            r5.<init>()     // Catch:{ all -> 0x0035 }
            java.util.Set r0 = r4.keySet()     // Catch:{ all -> 0x0035 }
            java.util.Iterator r9 = r0.iterator()     // Catch:{ all -> 0x0035 }
        L_0x00fd:
            boolean r0 = r9.hasNext()     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x012e
            java.lang.Object r0 = r9.next()     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0035 }
            java.lang.Object r12 = r4.get(r0)     // Catch:{ all -> 0x0035 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0035 }
            java.lang.String r12 = a((java.lang.String) r12)     // Catch:{ all -> 0x0035 }
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0126 }
            r13.<init>()     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r14 = "lib_name"
            r13.put(r14, r0)     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r0 = "lib_uuid"
            r13.put(r0, r12)     // Catch:{ JSONException -> 0x0126 }
            r5.put(r13)     // Catch:{ JSONException -> 0x0126 }
            goto L_0x00fd
        L_0x0126:
            r0 = move-exception
            com.apm.insight.c.a()     // Catch:{ all -> 0x0035 }
            com.apm.insight.runtime.j.a(r0, r6)     // Catch:{ all -> 0x0035 }
            goto L_0x00fd
        L_0x012e:
            java.lang.String r0 = "crash_lib_uuid"
            r8.a((java.lang.String) r0, (java.lang.Object) r5)     // Catch:{ all -> 0x0035 }
        L_0x0133:
            com.apm.insight.nativecrash.a$b r0 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r0 = r0.b()     // Catch:{ all -> 0x0035 }
            java.io.File r0 = com.apm.insight.l.j.e((java.io.File) r0)     // Catch:{ all -> 0x0035 }
            boolean r4 = r0.exists()     // Catch:{ all -> 0x0035 }
            java.lang.String r5 = "\n"
            java.lang.String r9 = "has_callback"
            java.lang.String r12 = "true"
            java.lang.String r13 = "false"
            if (r4 != 0) goto L_0x015d
            org.json.JSONObject r4 = r1.f3222b     // Catch:{ all -> 0x0035 }
            if (r4 != 0) goto L_0x015d
            com.apm.insight.e.g()     // Catch:{ all -> 0x0035 }
            org.json.JSONObject r0 = com.apm.insight.l.n.a()     // Catch:{ all -> 0x0035 }
            r8.b((org.json.JSONObject) r0)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r9, (java.lang.String) r13)     // Catch:{ all -> 0x0035 }
            goto L_0x01cd
        L_0x015d:
            org.json.JSONObject r4 = r1.f3222b     // Catch:{ all -> 0x016f }
            if (r4 != 0) goto L_0x0171
            java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ all -> 0x016f }
            java.lang.String r0 = com.apm.insight.l.f.a((java.lang.String) r0, (java.lang.String) r5)     // Catch:{ all -> 0x016f }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ all -> 0x016f }
            r4.<init>(r0)     // Catch:{ all -> 0x016f }
            goto L_0x0171
        L_0x016f:
            r0 = move-exception
            goto L_0x0197
        L_0x0171:
            r8.c((org.json.JSONObject) r4)     // Catch:{ all -> 0x016f }
            r8.a((java.lang.String) r9, (java.lang.String) r12)     // Catch:{ all -> 0x016f }
            org.json.JSONObject r0 = r8.c()     // Catch:{ all -> 0x016f }
            java.lang.String r4 = "storage"
            java.lang.Object r0 = r0.opt(r4)     // Catch:{ all -> 0x016f }
            if (r0 != 0) goto L_0x018d
            com.apm.insight.e.g()     // Catch:{ all -> 0x016f }
            org.json.JSONObject r0 = com.apm.insight.l.n.a()     // Catch:{ all -> 0x016f }
            r8.b((org.json.JSONObject) r0)     // Catch:{ all -> 0x016f }
        L_0x018d:
            com.apm.insight.entity.Header r0 = r8.d()     // Catch:{ all -> 0x016f }
            com.apm.insight.CrashType r4 = com.apm.insight.CrashType.NATIVE     // Catch:{ all -> 0x016f }
            com.apm.insight.a.a((com.apm.insight.entity.a) r8, (com.apm.insight.entity.Header) r0, (com.apm.insight.CrashType) r4)     // Catch:{ all -> 0x016f }
            goto L_0x019d
        L_0x0197:
            com.apm.insight.c.a()     // Catch:{ all -> 0x0035 }
            com.apm.insight.runtime.j.a(r0, r6)     // Catch:{ all -> 0x0035 }
        L_0x019d:
            org.json.JSONObject r0 = r8.c()     // Catch:{ all -> 0x0035 }
            r14 = -1
            long r16 = r0.optLong(r11, r14)     // Catch:{ all -> 0x0035 }
            org.json.JSONObject r0 = r8.c()     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "java_end"
            long r18 = r0.optLong(r4, r14)     // Catch:{ all -> 0x0035 }
            int r0 = (r18 > r14 ? 1 : (r18 == r14 ? 0 : -1))
            if (r0 == 0) goto L_0x01bb
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 == 0) goto L_0x01bb
            long r14 = r18 - r16
        L_0x01bb:
            java.lang.String r0 = java.lang.String.valueOf(r14)     // Catch:{ all -> 0x01cd }
            r8.b((java.lang.String) r3, (java.lang.String) r0)     // Catch:{ all -> 0x01cd }
            r16 = 1000(0x3e8, double:4.94E-321)
            long r14 = r14 / r16
            java.lang.String r0 = java.lang.String.valueOf(r14)     // Catch:{ all -> 0x01cd }
            r8.a((java.lang.String) r3, (java.lang.String) r0)     // Catch:{ all -> 0x01cd }
        L_0x01cd:
            com.apm.insight.nativecrash.a$b r0 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r0 = r0.b()     // Catch:{ all -> 0x0035 }
            java.io.File r0 = com.apm.insight.l.j.g((java.io.File) r0)     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = ""
            boolean r4 = r0.exists()     // Catch:{ all -> 0x0035 }
            if (r4 == 0) goto L_0x01ef
            java.lang.String r0 = r0.getAbsolutePath()     // Catch:{ all -> 0x01e8 }
            java.lang.String r3 = com.apm.insight.l.m.a((java.lang.String) r0)     // Catch:{ all -> 0x01e8 }
            goto L_0x01ef
        L_0x01e8:
            r0 = move-exception
            com.apm.insight.c.a()     // Catch:{ all -> 0x0035 }
            com.apm.insight.runtime.j.a(r0, r6)     // Catch:{ all -> 0x0035 }
        L_0x01ef:
            com.apm.insight.nativecrash.a$b r0 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r0 = r0.b()     // Catch:{ all -> 0x0035 }
            java.io.File r0 = com.apm.insight.l.j.o(r0)     // Catch:{ all -> 0x0035 }
            boolean r4 = r0.exists()     // Catch:{ all -> 0x0035 }
            if (r4 == 0) goto L_0x021d
            java.lang.String r0 = com.apm.insight.nativecrash.a.C0002a.b(r0)     // Catch:{ all -> 0x0035 }
            boolean r4 = r3.isEmpty()     // Catch:{ all -> 0x0035 }
            if (r4 != 0) goto L_0x021c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0035 }
            r4.<init>()     // Catch:{ all -> 0x0035 }
            r4.append(r3)     // Catch:{ all -> 0x0035 }
            r4.append(r5)     // Catch:{ all -> 0x0035 }
            r4.append(r0)     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x0035 }
            goto L_0x021d
        L_0x021c:
            r3 = r0
        L_0x021d:
            boolean r0 = r3.isEmpty()     // Catch:{ all -> 0x0227 }
            if (r0 != 0) goto L_0x022e
            r8.a((java.lang.String) r2, (java.lang.Object) r3)     // Catch:{ all -> 0x0227 }
            goto L_0x022e
        L_0x0227:
            r0 = move-exception
            com.apm.insight.c.a()     // Catch:{ all -> 0x0035 }
            com.apm.insight.runtime.j.a(r0, r6)     // Catch:{ all -> 0x0035 }
        L_0x022e:
            r1.b(r8)     // Catch:{ all -> 0x0035 }
            r1.a((com.apm.insight.entity.a) r8)     // Catch:{ all -> 0x0035 }
            org.json.JSONObject r0 = r8.c()     // Catch:{ all -> 0x0035 }
            com.apm.insight.entity.d.b(r0)     // Catch:{ all -> 0x0035 }
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x0035 }
            r0.<init>()     // Catch:{ all -> 0x0035 }
            boolean r3 = k()     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "is_root"
            if (r3 == 0) goto L_0x024f
            r0.put(r4, r12)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r4, (java.lang.Object) r12)     // Catch:{ all -> 0x0035 }
            goto L_0x0255
        L_0x024f:
            r0.put(r4, r13)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r4, (java.lang.Object) r13)     // Catch:{ all -> 0x0035 }
        L_0x0255:
            com.apm.insight.nativecrash.a$b r3 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r3 = r3.b()     // Catch:{ all -> 0x0035 }
            java.io.File r3 = com.apm.insight.l.j.i((java.io.File) r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "has_fds_file"
            boolean r3 = r3.exists()     // Catch:{ all -> 0x0035 }
            if (r3 == 0) goto L_0x0269
            r3 = r12
            goto L_0x026a
        L_0x0269:
            r3 = r13
        L_0x026a:
            r0.put(r4, r3)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r3 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r3 = r3.b()     // Catch:{ all -> 0x0035 }
            java.io.File r3 = com.apm.insight.l.j.h((java.io.File) r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "has_logcat_file"
            boolean r5 = r3.exists()     // Catch:{ all -> 0x0035 }
            if (r5 == 0) goto L_0x028b
            long r14 = r3.length()     // Catch:{ all -> 0x0035 }
            r16 = 128(0x80, double:6.32E-322)
            int r3 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r3 <= 0) goto L_0x028b
            r3 = r12
            goto L_0x028c
        L_0x028b:
            r3 = r13
        L_0x028c:
            r0.put(r4, r3)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r3 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r3 = r3.b()     // Catch:{ all -> 0x0035 }
            java.io.File r3 = com.apm.insight.l.j.d((java.io.File) r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "has_maps_file"
            boolean r3 = r3.exists()     // Catch:{ all -> 0x0035 }
            if (r3 == 0) goto L_0x02a3
            r3 = r12
            goto L_0x02a4
        L_0x02a3:
            r3 = r13
        L_0x02a4:
            r0.put(r4, r3)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r3 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r3 = r3.b()     // Catch:{ all -> 0x0035 }
            java.io.File r3 = com.apm.insight.l.j.b((java.io.File) r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "has_tombstone_file"
            boolean r3 = r3.exists()     // Catch:{ all -> 0x0035 }
            if (r3 == 0) goto L_0x02bb
            r3 = r12
            goto L_0x02bc
        L_0x02bb:
            r3 = r13
        L_0x02bc:
            r0.put(r4, r3)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r3 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r3 = r3.b()     // Catch:{ all -> 0x0035 }
            java.io.File r3 = com.apm.insight.l.j.k(r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "has_meminfo_file"
            boolean r3 = r3.exists()     // Catch:{ all -> 0x0035 }
            if (r3 == 0) goto L_0x02d3
            r3 = r12
            goto L_0x02d4
        L_0x02d3:
            r3 = r13
        L_0x02d4:
            r0.put(r4, r3)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r3 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r3 = r3.b()     // Catch:{ all -> 0x0035 }
            java.io.File r3 = com.apm.insight.l.j.j((java.io.File) r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "has_threads_file"
            boolean r3 = r3.exists()     // Catch:{ all -> 0x0035 }
            if (r3 == 0) goto L_0x02eb
            r3 = r12
            goto L_0x02ec
        L_0x02eb:
            r3 = r13
        L_0x02ec:
            r0.put(r4, r3)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$c r3 = new com.apm.insight.nativecrash.a$c     // Catch:{ all -> 0x0035 }
            r3.<init>()     // Catch:{ all -> 0x0035 }
            int r3 = r3.a()     // Catch:{ all -> 0x0035 }
            if (r3 <= 0) goto L_0x0310
            r4 = 960(0x3c0, float:1.345E-42)
            java.lang.String r5 = "fd_leak"
            if (r3 <= r4) goto L_0x0304
            r0.put(r5, r12)     // Catch:{ all -> 0x0035 }
            goto L_0x0307
        L_0x0304:
            r0.put(r5, r13)     // Catch:{ all -> 0x0035 }
        L_0x0307:
            java.lang.String r4 = "fd_count"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r4, (java.lang.Object) r3)     // Catch:{ all -> 0x0035 }
        L_0x0310:
            com.apm.insight.nativecrash.a$f r3 = new com.apm.insight.nativecrash.a$f     // Catch:{ all -> 0x0035 }
            r3.<init>()     // Catch:{ all -> 0x0035 }
            int r3 = r3.a()     // Catch:{ all -> 0x0035 }
            if (r3 <= 0) goto L_0x0331
            r4 = 350(0x15e, float:4.9E-43)
            java.lang.String r5 = "threads_leak"
            if (r3 <= r4) goto L_0x0325
            r0.put(r5, r12)     // Catch:{ all -> 0x0035 }
            goto L_0x0328
        L_0x0325:
            r0.put(r5, r13)     // Catch:{ all -> 0x0035 }
        L_0x0328:
            java.lang.String r4 = "threads_count"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r4, (java.lang.Object) r3)     // Catch:{ all -> 0x0035 }
        L_0x0331:
            com.apm.insight.nativecrash.a$d r3 = new com.apm.insight.nativecrash.a$d     // Catch:{ all -> 0x0035 }
            r3.<init>()     // Catch:{ all -> 0x0035 }
            int r3 = r3.a()     // Catch:{ all -> 0x0035 }
            if (r3 <= 0) goto L_0x0357
            long r4 = (long) r3     // Catch:{ all -> 0x0035 }
            long r14 = g()     // Catch:{ all -> 0x0035 }
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            java.lang.String r5 = "memory_leak"
            if (r4 <= 0) goto L_0x034b
            r0.put(r5, r12)     // Catch:{ all -> 0x0035 }
            goto L_0x034e
        L_0x034b:
            r0.put(r5, r13)     // Catch:{ all -> 0x0035 }
        L_0x034e:
            java.lang.String r4 = "memory_size"
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r4, (java.lang.Object) r3)     // Catch:{ all -> 0x0035 }
        L_0x0357:
            java.lang.String r3 = "sdk_version"
            java.lang.String r4 = "2008-20250701130429"
            r0.put(r3, r4)     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = "has_java_stack"
            org.json.JSONObject r4 = r8.c()     // Catch:{ all -> 0x0035 }
            java.lang.Object r2 = r4.opt(r2)     // Catch:{ all -> 0x0035 }
            if (r2 == 0) goto L_0x036b
            goto L_0x036c
        L_0x036b:
            r10 = 0
        L_0x036c:
            java.lang.String r2 = java.lang.String.valueOf(r10)     // Catch:{ all -> 0x0035 }
            r0.put(r3, r2)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r2 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r2 = r2.c     // Catch:{ all -> 0x0035 }
            java.io.File r2 = com.apm.insight.l.j.l(r2)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r3 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r3 = r3.c     // Catch:{ all -> 0x0035 }
            java.io.File r3 = com.apm.insight.l.j.m(r3)     // Catch:{ all -> 0x0035 }
            org.json.JSONArray r2 = com.apm.insight.nativecrash.b.a(r2, r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = "leak_threads_count"
            int r4 = r2.length()     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x0035 }
            r0.put(r3, r4)     // Catch:{ all -> 0x0035 }
            int r3 = r2.length()     // Catch:{ all -> 0x0035 }
            if (r3 <= 0) goto L_0x03ab
            com.apm.insight.nativecrash.a$b r3 = r1.c     // Catch:{ all -> 0x03ab }
            java.io.File r3 = r3.c     // Catch:{ all -> 0x03ab }
            java.io.File r3 = com.apm.insight.l.j.n(r3)     // Catch:{ all -> 0x03ab }
            com.apm.insight.l.f.a((java.io.File) r3, (org.json.JSONArray) r2)     // Catch:{ all -> 0x03ab }
        L_0x03ab:
            r8.b()     // Catch:{ all -> 0x0035 }
            java.lang.String r2 = "is_64_devices"
            boolean r3 = com.apm.insight.entity.Header.a()     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r2 = "is_64_runtime"
            boolean r3 = com.apm.insight.nativecrash.NativeImpl.f()     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r2 = "is_x86_devices"
            boolean r3 = com.apm.insight.entity.Header.b()     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x0035 }
            r8.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ all -> 0x0035 }
            r8.c((java.util.Map<? extends java.lang.String, ? extends java.lang.String>) r0)     // Catch:{ all -> 0x0035 }
            com.apm.insight.nativecrash.a$b r0 = r1.c     // Catch:{ all -> 0x0035 }
            java.io.File r0 = r0.b()     // Catch:{ all -> 0x0035 }
            java.io.File r0 = com.apm.insight.l.j.f((java.io.File) r0)     // Catch:{ all -> 0x0035 }
            org.json.JSONObject r2 = r8.c()     // Catch:{ all -> 0x0035 }
            com.apm.insight.l.f.a((java.io.File) r0, (org.json.JSONObject) r2)     // Catch:{ all -> 0x0035 }
            return r2
        L_0x03ea:
            com.apm.insight.c.a()
            com.apm.insight.runtime.j.a(r0, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.a.h():org.json.JSONObject");
    }

    public final boolean i() {
        return com.apm.insight.l.f.a(this.c.b());
    }

    public final void j() {
        try {
            String absolutePath = this.c.b().getAbsolutePath();
            com.apm.insight.l.f.b(absolutePath, Environment.getExternalStorageDirectory().getAbsolutePath() + "/localDebug/" + com.apm.insight.e.g().getPackageName() + RemoteSettings.FORWARD_SLASH_STRING + this.c.b().getName() + ".zip");
        } catch (Throwable th) {
            com.apm.insight.c.a();
            j.a(th, "NPTH_CATCH");
        }
    }

    public final void a(File file) {
        this.c = new b(file);
    }

    public final boolean a() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.c();
        }
        return false;
    }

    private void a(com.apm.insight.entity.a aVar) {
        File a2 = com.apm.insight.l.j.a(this.c.b());
        if (a2.exists()) {
            try {
                String a3 = com.apm.insight.l.f.a(a2.getAbsolutePath(), "\n");
                JSONArray jSONArray = new JSONArray();
                if (a3 != null) {
                    for (String put : a3.split("\n")) {
                        jSONArray.put(put);
                    }
                }
                aVar.a("native_log", (Object) jSONArray);
            } catch (Throwable th) {
                com.apm.insight.c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
    }

    public class e {
        protected File a;

        /* renamed from: b  reason: collision with root package name */
        protected String f3224b;
        protected String c;
        protected int d;

        public e() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:21:0x0043 A[DONT_GENERATE] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final int a() {
            /*
                r5 = this;
                java.io.File r0 = r5.a
                boolean r0 = r0.exists()
                r1 = -1
                if (r0 == 0) goto L_0x004f
                java.io.File r0 = r5.a
                boolean r0 = r0.isFile()
                if (r0 != 0) goto L_0x0012
                goto L_0x004f
            L_0x0012:
                r0 = 0
                java.io.FileReader r2 = new java.io.FileReader     // Catch:{ all -> 0x0035 }
                java.io.File r3 = r5.a     // Catch:{ all -> 0x0035 }
                r2.<init>(r3)     // Catch:{ all -> 0x0035 }
                java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ all -> 0x0035 }
                r3.<init>(r2)     // Catch:{ all -> 0x0035 }
                r0 = r1
            L_0x0020:
                java.lang.String r2 = r3.readLine()     // Catch:{ all -> 0x002d }
                if (r2 == 0) goto L_0x0031
                int r0 = r5.a(r2)     // Catch:{ all -> 0x002d }
                if (r0 == r1) goto L_0x0020
                goto L_0x0031
            L_0x002d:
                r1 = move-exception
                r2 = r0
                r0 = r3
                goto L_0x0039
            L_0x0031:
                com.apm.insight.a.a((java.io.Closeable) r3)
                goto L_0x0047
            L_0x0035:
                r2 = move-exception
                r4 = r2
                r2 = r1
                r1 = r4
            L_0x0039:
                com.apm.insight.c.a()     // Catch:{ all -> 0x0048 }
                java.lang.String r3 = "NPTH_CATCH"
                com.apm.insight.runtime.j.a(r1, r3)     // Catch:{ all -> 0x0048 }
                if (r0 == 0) goto L_0x0046
                com.apm.insight.a.a((java.io.Closeable) r0)
            L_0x0046:
                r0 = r2
            L_0x0047:
                return r0
            L_0x0048:
                r1 = move-exception
                if (r0 == 0) goto L_0x004e
                com.apm.insight.a.a((java.io.Closeable) r0)
            L_0x004e:
                throw r1
            L_0x004f:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.a.e.a():int");
        }

        private int a(String str) {
            int i = this.d;
            if (!str.startsWith(this.f3224b)) {
                return i;
            }
            try {
                i = Integer.parseInt(str.split(this.c)[1].trim());
            } catch (NumberFormatException e2) {
                com.apm.insight.c.a();
                j.a(e2, "NPTH_CATCH");
            }
            if (i < 0) {
                return -2;
            }
            return i;
        }
    }

    private void b(com.apm.insight.entity.a aVar) {
        BufferedReader bufferedReader;
        File h = com.apm.insight.l.j.h(this.c.b());
        if (!h.exists()) {
            NativeImpl.a(h.getAbsolutePath(), String.valueOf(com.apm.insight.e.i().getLogcatDumpCount()), String.valueOf(com.apm.insight.e.i().getLogcatLevel()));
        }
        JSONArray jSONArray = new JSONArray();
        String OooO0oO = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR), this.c.f3223b.f().get("pid"), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        try {
            bufferedReader = new BufferedReader(new FileReader(h));
            try {
                if (h.length() > 512000) {
                    bufferedReader.skip(h.length() - 512000);
                }
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if ((readLine.length() > 32 ? readLine.substring(0, 31) : readLine).contains(OooO0oO)) {
                        jSONArray.put(readLine);
                    }
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        com.apm.insight.a.a((Closeable) bufferedReader);
        aVar.a("logcat", (Object) jSONArray);
    }

    private static String a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            if (str.length() < 16) {
                sb.append(str);
            } else {
                sb.append(str.charAt(6));
                sb.append(str.charAt(7));
                sb.append(str.charAt(4));
                sb.append(str.charAt(5));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(0));
                sb.append(str.charAt(1));
                sb.append(str.charAt(10));
                sb.append(str.charAt(11));
                sb.append(str.charAt(8));
                sb.append(str.charAt(9));
                sb.append(str.charAt(14));
                sb.append(str.charAt(15));
                sb.append(str.charAt(12));
                sb.append(str.charAt(13));
                if (str.length() >= 32) {
                    sb.append(str, 16, 32);
                    sb.append('0');
                }
            }
        } catch (Throwable th) {
            com.apm.insight.c.a();
            j.a(th, "NPTH_CATCH");
        }
        return sb.toString().toUpperCase();
    }
}
