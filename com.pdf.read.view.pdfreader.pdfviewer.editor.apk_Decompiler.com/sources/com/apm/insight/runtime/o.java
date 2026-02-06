package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.c;
import com.apm.insight.e;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.runtime.a.b;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class o {
    private static o a;

    /* renamed from: b  reason: collision with root package name */
    private File f3246b;
    private File c;
    private File d;
    private Context e;
    private a f = null;

    public static class a {
        /* access modifiers changed from: private */
        public long a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public long f3248b;
        /* access modifiers changed from: private */
        public File c;
        private JSONObject d;

        public /* synthetic */ a(File file, byte b2) {
            this(file);
        }

        private a(File file) {
            this.d = null;
            this.c = file;
            String[] split = file.getName().split("-|\\.");
            if (split.length >= 2) {
                this.a = Long.parseLong(split[0]);
                this.f3248b = Long.parseLong(split[1]);
                return;
            }
            String name = file.getName();
            if (!TextUtils.isEmpty(name) && name.length() >= 13) {
                String substring = name.substring(0, 13);
                if (TextUtils.isDigitsOnly(substring)) {
                    long parseLong = Long.parseLong(substring);
                    this.a = parseLong;
                    this.f3248b = parseLong;
                }
            }
        }

        /* access modifiers changed from: private */
        public JSONObject a() {
            if (this.d == null) {
                try {
                    this.d = new JSONObject(f.a(this.c.getAbsolutePath(), "\n"));
                } catch (Throwable unused) {
                }
                if (this.d == null) {
                    this.d = new JSONObject();
                }
            }
            return this.d;
        }

        public static /* synthetic */ boolean a(a aVar, long j) {
            long j2 = aVar.a;
            if (j2 > j && j2 - j > 604800000) {
                return true;
            }
            long j3 = aVar.f3248b;
            if (j3 >= j || j - j3 <= 604800000) {
                return aVar.c.lastModified() < j && j - aVar.c.lastModified() > 604800000;
            }
            return true;
        }
    }

    private o(Context context) {
        File c2 = j.c(context);
        if (!c2.exists() || (!c2.isDirectory() && c2.delete())) {
            c2.mkdirs();
            b.a();
        }
        this.f3246b = c2;
        this.c = new File(c2, "did");
        this.d = new File(c2, "device_uuid");
        this.e = context;
    }

    public static o a() {
        if (a == null) {
            a = new o(e.g());
        }
        return a;
    }

    public final String b() {
        try {
            return f.a(this.c.getAbsolutePath(), "\n");
        } catch (Throwable unused) {
            return "0";
        }
    }

    public final String c() {
        try {
            return f.a(this.d.getAbsolutePath(), "\n");
        } catch (Throwable unused) {
            return null;
        }
    }

    private ArrayList<a> c(final String str) {
        File[] listFiles = this.f3246b.listFiles(new FilenameFilter() {
            public final boolean accept(File file, String str) {
                return str.endsWith(str) && Pattern.compile("^\\d{1,13}-\\d{1,13}.*").matcher(str).matches();
            }
        });
        ArrayList<a> arrayList = new ArrayList<>();
        if (listFiles == null) {
            return arrayList;
        }
        com.apm.insight.a.a((Object) "foundRuntimeContextFiles " + listFiles.length);
        a aVar = null;
        for (File aVar2 : listFiles) {
            try {
                a aVar3 = new a(aVar2, (byte) 0);
                arrayList.add(aVar3);
                if (this.f == null && ".ctx".equals(str) && (aVar == null || aVar3.f3248b >= aVar.f3248b)) {
                    aVar = aVar3;
                }
            } catch (Throwable th) {
                c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
        if (this.f == null && aVar != null) {
            this.f = aVar;
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008a A[Catch:{ all -> 0x00a5 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008b A[Catch:{ all -> 0x00a5 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.util.Map<java.lang.String, java.lang.Object> r11, org.json.JSONArray r12) {
        /*
            r10 = this;
            android.content.Context r0 = r10.e
            com.apm.insight.entity.Header r0 = com.apm.insight.entity.Header.a((android.content.Context) r0)
            org.json.JSONObject r6 = r0.a((java.util.Map<java.lang.String, java.lang.Object>) r11)
            boolean r11 = com.apm.insight.entity.Header.c(r6)
            if (r11 == 0) goto L_0x0011
            return
        L_0x0011:
            long r8 = java.lang.System.currentTimeMillis()
            com.apm.insight.runtime.o$a r11 = r10.f
            if (r11 != 0) goto L_0x001e
            java.lang.String r11 = ".ctx"
            r10.c(r11)
        L_0x001e:
            com.apm.insight.runtime.o$a r11 = r10.f
            if (r11 != 0) goto L_0x002a
            r1 = r10
            r2 = r8
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            return
        L_0x002a:
            org.json.JSONObject r0 = r11.a()
            boolean r1 = com.apm.insight.entity.Header.c(r0)
            r2 = 1
            r3 = 2
            if (r1 != 0) goto L_0x005e
            boolean r1 = com.apm.insight.entity.Header.c(r6)
            if (r1 == 0) goto L_0x003e
            r0 = 0
            goto L_0x005f
        L_0x003e:
            java.lang.String r1 = "update_version_code"
            java.lang.Object r4 = r6.opt(r1)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.Object r1 = r0.opt(r1)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x005e
            boolean r0 = com.apm.insight.entity.Header.d(r0)
            if (r0 == 0) goto L_0x005e
            r0 = r2
            goto L_0x005f
        L_0x005e:
            r0 = r3
        L_0x005f:
            if (r0 == r2) goto L_0x006c
            if (r0 == r3) goto L_0x0064
            goto L_0x007d
        L_0x0064:
            r1 = r10
            r2 = r8
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            goto L_0x007d
        L_0x006c:
            long r2 = r11.a
            r1 = r10
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            java.io.File r11 = r11.c
            com.apm.insight.l.f.a((java.io.File) r11)
        L_0x007d:
            java.lang.String r11 = ""
            java.util.ArrayList r11 = r10.c(r11)     // Catch:{ all -> 0x00a5 }
            int r12 = r11.size()     // Catch:{ all -> 0x00a5 }
            r0 = 6
            if (r12 > r0) goto L_0x008b
            return
        L_0x008b:
            java.util.Iterator r11 = r11.iterator()     // Catch:{ all -> 0x00a5 }
        L_0x008f:
            boolean r12 = r11.hasNext()     // Catch:{ all -> 0x00a5 }
            if (r12 == 0) goto L_0x00a7
            java.lang.Object r12 = r11.next()     // Catch:{ all -> 0x00a5 }
            com.apm.insight.runtime.o$a r12 = (com.apm.insight.runtime.o.a) r12     // Catch:{ all -> 0x00a5 }
            boolean r0 = com.apm.insight.runtime.o.a.a(r12, r8)     // Catch:{ all -> 0x00a5 }
            if (r0 == 0) goto L_0x008f
            r12.c.delete()     // Catch:{ all -> 0x00a5 }
            goto L_0x008f
        L_0x00a5:
            r11 = move-exception
            goto L_0x00a8
        L_0x00a7:
            return
        L_0x00a8:
            com.apm.insight.c.a()
            java.lang.String r12 = "NPTH_CATCH"
            com.apm.insight.runtime.j.a(r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.o.a(java.util.Map, org.json.JSONArray):void");
    }

    public final void b(String str) {
        try {
            f.a(this.d, str, false);
        } catch (Throwable unused) {
        }
    }

    public final JSONArray b(long j) {
        File file;
        String str;
        Iterator<a> it2 = c(".allData").iterator();
        while (true) {
            if (!it2.hasNext()) {
                file = null;
                break;
            }
            a next = it2.next();
            if (j >= next.a && j <= next.f3248b) {
                file = next.c;
                break;
            }
        }
        if (file == null) {
            Iterator<a> it3 = c(".allData").iterator();
            a aVar = null;
            while (it3.hasNext()) {
                a next2 = it3.next();
                if (aVar == null || Math.abs(aVar.f3248b - j) > Math.abs(next2.f3248b - j)) {
                    aVar = next2;
                }
            }
            if (aVar == null) {
                file = null;
            } else {
                file = aVar.c;
            }
        }
        if (file == null) {
            return null;
        }
        try {
            str = f.a(file.getAbsolutePath(), "\n");
            try {
                return new JSONArray(str);
            } catch (Throwable th) {
                th = th;
                c.a();
                j.a(new IOException("content :".concat(String.valueOf(str)), th), "NPTH_CATCH");
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
            c.a();
            j.a(new IOException("content :".concat(String.valueOf(str)), th), "NPTH_CATCH");
            return null;
        }
    }

    private void a(long j, long j2, JSONObject jSONObject, JSONArray jSONArray) {
        File file = this.f3246b;
        File file2 = new File(file, j + "-" + j2 + ".ctx");
        File file3 = this.f3246b;
        File file4 = new File(file3, j + "-" + j2 + ".allData");
        try {
            f.a(file2, jSONObject);
            f.a(file4, jSONArray);
            this.f = new a(file2, (byte) 0);
        } catch (IOException e2) {
            c.a();
            j.a(e2, "NPTH_CATCH");
        }
    }

    public final void a(String str) {
        try {
            f.a(this.c, str, false);
        } catch (Throwable unused) {
        }
    }

    public final JSONObject a(long j) {
        JSONObject jSONObject;
        File file;
        File file2;
        boolean z;
        String str;
        Iterator<a> it2 = c(".ctx").iterator();
        while (true) {
            jSONObject = null;
            if (!it2.hasNext()) {
                file = null;
                break;
            }
            a next = it2.next();
            if (j >= next.a && j <= next.f3248b) {
                file = next.c;
                break;
            }
        }
        if (file2 == null) {
            Iterator<a> it3 = c(".ctx").iterator();
            a aVar = null;
            while (it3.hasNext()) {
                a next2 = it3.next();
                if (aVar == null || Math.abs(aVar.f3248b - j) > Math.abs(next2.f3248b - j)) {
                    aVar = next2;
                }
            }
            if (aVar == null) {
                file2 = null;
            } else {
                file2 = aVar.c;
            }
            z = true;
        } else {
            z = false;
        }
        if (file2 != null) {
            try {
                str = f.a(file2.getAbsolutePath(), "\n");
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    th = th;
                    c.a();
                    j.a(new IOException("content :".concat(String.valueOf(str)), th), "NPTH_CATCH");
                    try {
                        jSONObject.put("unauthentic_version", 1);
                    } catch (JSONException e2) {
                        c.a();
                        j.a(e2, "NPTH_CATCH");
                    }
                    return jSONObject;
                }
            } catch (Throwable th2) {
                th = th2;
                str = null;
                c.a();
                j.a(new IOException("content :".concat(String.valueOf(str)), th), "NPTH_CATCH");
                jSONObject.put("unauthentic_version", 1);
                return jSONObject;
            }
        }
        if (jSONObject != null && z) {
            jSONObject.put("unauthentic_version", 1);
        }
        return jSONObject;
    }
}
