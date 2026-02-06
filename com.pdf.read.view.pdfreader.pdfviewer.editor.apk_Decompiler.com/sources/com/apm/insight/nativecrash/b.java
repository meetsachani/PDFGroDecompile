package com.apm.insight.nativecrash;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.ICommonParams;
import com.apm.insight.runtime.j;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.fl;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

public final class b {
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private ICommonParams f3225b;
    private ICommonParams c;

    public static class a extends c {
        public a(File file) {
            super(file);
            this.f3226b = "Total FD Count:";
            this.c = ":";
            this.d = -2;
        }
    }

    /* renamed from: com.apm.insight.nativecrash.b$b  reason: collision with other inner class name */
    public static class C0003b extends c {
        public C0003b(File file) {
            super(file);
            this.f3226b = "VmSize:";
            this.c = "\\s+";
            this.d = -1;
        }
    }

    public static class d extends c {
        public d(File file) {
            super(file);
        }

        public final HashMap<String, List<String>> b() {
            HashMap<String, List<String>> hashMap = new HashMap<>();
            try {
                JSONArray a = com.apm.insight.l.f.a(this.a.getAbsolutePath());
                if (a == null) {
                    return hashMap;
                }
                for (int i = 0; i < a.length(); i++) {
                    String optString = a.optString(i);
                    if (!TextUtils.isEmpty(optString) && optString.startsWith("[tid:0") && optString.endsWith("sigstack:0x0]")) {
                        int indexOf = optString.indexOf("[routine:0x");
                        int i2 = indexOf + 11;
                        String substring = indexOf > 0 ? optString.substring(i2, optString.indexOf(93, i2)) : "unknown addr";
                        List list = hashMap.get(substring);
                        if (list == null) {
                            list = new ArrayList();
                            hashMap.put(substring, list);
                        }
                        list.add(optString);
                    }
                }
                return hashMap;
            } catch (IOException unused) {
            } catch (Throwable th) {
                com.apm.insight.c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
    }

    public static class e extends c {
        public e(File file) {
            super(file);
        }

        public final JSONArray a(HashMap<String, List<String>> hashMap) {
            int indexOf;
            List<String> list;
            JSONArray jSONArray = new JSONArray();
            if (hashMap.isEmpty()) {
                return jSONArray;
            }
            try {
                JSONArray a = com.apm.insight.l.f.a(this.a.getAbsolutePath());
                if (a == null) {
                    return jSONArray;
                }
                for (int i = 0; i < a.length(); i++) {
                    String optString = a.optString(i);
                    if (!TextUtils.isEmpty(optString) && (indexOf = optString.indexOf(":")) > 2) {
                        String substring = optString.substring(2, indexOf);
                        if (hashMap.containsKey(substring) && (list = hashMap.get(substring)) != null) {
                            for (String str : list) {
                                jSONArray.put(str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + optString);
                            }
                            hashMap.remove(substring);
                        }
                    }
                }
                for (List<String> it2 : hashMap.values()) {
                    for (String str2 : it2) {
                        jSONArray.put(str2 + "  0x000000:unknown");
                    }
                }
                return jSONArray;
            } catch (IOException unused) {
            } catch (Throwable th) {
                com.apm.insight.c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
    }

    public static class f extends c {
        public f(File file) {
            super(file);
            this.f3226b = "Total Threads Count:";
            this.c = ":";
            this.d = -2;
        }
    }

    public b(Context context, ICommonParams iCommonParams) {
        this(context, iCommonParams, (b) null);
    }

    public static JSONArray a(File file, File file2) {
        return new e(file2).a(new d(file).b());
    }

    public static int b(String str) {
        return new f(com.apm.insight.l.j.c(str)).a();
    }

    public static int c(String str) {
        return new C0003b(com.apm.insight.l.j.d(str)).a();
    }

    public final String d() {
        try {
            return this.f3225b.getDeviceId();
        } catch (Throwable unused) {
            return "";
        }
    }

    public final String e() {
        try {
            return String.valueOf(this.f3225b.getCommonParams().get(fl.f4760b));
        } catch (Throwable unused) {
            return "4444";
        }
    }

    public final long f() {
        try {
            return this.f3225b.getUserId();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public b(Context context, ICommonParams iCommonParams, b bVar) {
        ICommonParams iCommonParams2;
        this.a = context;
        this.f3225b = iCommonParams;
        if (bVar == null) {
            iCommonParams2 = null;
        } else {
            iCommonParams2 = bVar.f3225b;
        }
        this.c = iCommonParams2;
    }

    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0045 A[SYNTHETIC, Splitter:B:23:0x0045] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a3 A[SYNTHETIC, Splitter:B:36:0x00a3] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map<java.lang.String, java.lang.Object> b() {
        /*
            r9 = this;
            java.lang.String r0 = "version_name"
            java.lang.String r1 = "update_version_code"
            java.lang.String r2 = "version_code"
            r3 = 0
            com.apm.insight.ICommonParams r4 = r9.c     // Catch:{ all -> 0x0010 }
            if (r4 == 0) goto L_0x0013
            java.util.Map r4 = r4.getCommonParams()     // Catch:{ all -> 0x0010 }
            goto L_0x0018
        L_0x0010:
            r4 = move-exception
            r5 = r3
            goto L_0x0027
        L_0x0013:
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ all -> 0x0010 }
            r4.<init>()     // Catch:{ all -> 0x0010 }
        L_0x0018:
            com.apm.insight.ICommonParams r5 = r9.f3225b     // Catch:{ all -> 0x0023 }
            java.util.Map r5 = r5.getCommonParams()     // Catch:{ all -> 0x0023 }
            r4.putAll(r5)     // Catch:{ all -> 0x0023 }
            r5 = r3
            goto L_0x002a
        L_0x0023:
            r5 = move-exception
            r8 = r5
            r5 = r4
            r4 = r8
        L_0x0027:
            r8 = r5
            r5 = r4
            r4 = r8
        L_0x002a:
            if (r4 != 0) goto L_0x003d
            java.util.HashMap r4 = new java.util.HashMap
            r6 = 4
            r4.<init>(r6)
            if (r5 == 0) goto L_0x003d
            java.lang.String r6 = "err_info"
            java.lang.String r5 = com.apm.insight.l.m.a((java.lang.Throwable) r5)     // Catch:{ all -> 0x003d }
            r4.put(r6, r5)     // Catch:{ all -> 0x003d }
        L_0x003d:
            boolean r5 = a((java.util.Map<java.lang.String, java.lang.Object>) r4)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 == 0) goto L_0x00a3
            android.content.Context r5 = r9.a     // Catch:{ all -> 0x007f }
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch:{ all -> 0x007f }
            android.content.Context r7 = r9.a     // Catch:{ all -> 0x007f }
            java.lang.String r7 = r7.getPackageName()     // Catch:{ all -> 0x007f }
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r7, r6)     // Catch:{ all -> 0x007f }
            java.lang.String r6 = r5.versionName     // Catch:{ all -> 0x007f }
            r4.put(r0, r6)     // Catch:{ all -> 0x007f }
            int r6 = r5.versionCode     // Catch:{ all -> 0x007f }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x007f }
            r4.put(r2, r6)     // Catch:{ all -> 0x007f }
            java.lang.Object r6 = r4.get(r1)     // Catch:{ all -> 0x007f }
            if (r6 != 0) goto L_0x00e9
            android.content.pm.ApplicationInfo r5 = r5.applicationInfo     // Catch:{ all -> 0x007f }
            android.os.Bundle r5 = r5.metaData     // Catch:{ all -> 0x007f }
            if (r5 == 0) goto L_0x0075
            java.lang.String r3 = "UPDATE_VERSION_CODE"
            java.lang.Object r3 = r5.get(r3)     // Catch:{ all -> 0x007f }
        L_0x0075:
            if (r3 != 0) goto L_0x007b
            java.lang.Object r3 = r4.get(r2)     // Catch:{ all -> 0x007f }
        L_0x007b:
            r4.put(r1, r3)     // Catch:{ all -> 0x007f }
            goto L_0x00e9
        L_0x007f:
            android.content.Context r3 = r9.a
            java.lang.String r3 = com.apm.insight.l.a.c(r3)
            r4.put(r0, r3)
            android.content.Context r0 = r9.a
            int r0 = com.apm.insight.l.a.d(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.put(r2, r0)
            java.lang.Object r0 = r4.get(r1)
            if (r0 != 0) goto L_0x00e9
            java.lang.Object r0 = r4.get(r2)
            r4.put(r1, r0)
            goto L_0x00e9
        L_0x00a3:
            android.content.Context r0 = r9.a     // Catch:{ all -> 0x00e9 }
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch:{ all -> 0x00e9 }
            android.content.Context r1 = r9.a     // Catch:{ all -> 0x00e9 }
            java.lang.String r1 = r1.getPackageName()     // Catch:{ all -> 0x00e9 }
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r6)     // Catch:{ all -> 0x00e9 }
            java.lang.String r0 = r0.versionName     // Catch:{ all -> 0x00e9 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e9 }
            r1.<init>()     // Catch:{ all -> 0x00e9 }
            android.content.Context r2 = r9.a     // Catch:{ all -> 0x00e9 }
            java.lang.String r2 = r2.getPackageName()     // Catch:{ all -> 0x00e9 }
            r1.append(r2)     // Catch:{ all -> 0x00e9 }
            java.lang.String r2 = ".BuildConfig"
            r1.append(r2)     // Catch:{ all -> 0x00e9 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00e9 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x00e9 }
            java.lang.String r2 = "VERSION_NAME"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch:{ all -> 0x00e9 }
            java.lang.Object r1 = r1.get(r3)     // Catch:{ all -> 0x00e9 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x00e9 }
            if (r0 == 0) goto L_0x00e9
            boolean r1 = r0.equals(r1)     // Catch:{ all -> 0x00e9 }
            if (r1 != 0) goto L_0x00e9
            java.lang.String r1 = "manifest_version"
            r4.put(r1, r0)     // Catch:{ all -> 0x00e9 }
        L_0x00e9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.b.b():java.util.Map");
    }

    public final ICommonParams c() {
        return this.f3225b;
    }

    public static int a(String str) {
        return new a(com.apm.insight.l.j.b(str)).a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r2 = r0.get(com.ironsource.fl.f4760b);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map<java.lang.String, java.lang.Object> a() {
        /*
            r3 = this;
            java.util.Map r0 = r3.b()
            java.lang.String r1 = "aid"
            if (r0 == 0) goto L_0x0013
            java.lang.Object r2 = r0.get(r1)
            if (r2 == 0) goto L_0x0013
            java.lang.String r2 = java.lang.String.valueOf(r2)
            goto L_0x0014
        L_0x0013:
            r2 = 0
        L_0x0014:
            if (r2 != 0) goto L_0x001f
            r2 = 4444(0x115c, float:6.227E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
        L_0x001f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.b.a():java.util.Map");
    }

    public static class c {
        protected File a;

        /* renamed from: b  reason: collision with root package name */
        protected String f3226b;
        protected String c;
        protected int d;

        public c(File file) {
            this.a = file;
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
            throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.nativecrash.b.c.a():int");
        }

        private int a(String str) {
            int i = this.d;
            if (!str.startsWith(this.f3226b)) {
                return i;
            }
            try {
                i = Integer.parseInt(str.split(this.c)[1].trim());
            } catch (NumberFormatException e) {
                com.apm.insight.c.a();
                j.a(e, "NPTH_CATCH");
            }
            if (i < 0) {
                return -2;
            }
            return i;
        }
    }

    public static boolean a(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return true;
        }
        return (!map.containsKey("app_version") && !map.containsKey("version_name")) || !map.containsKey("version_code") || !map.containsKey("update_version_code");
    }
}
