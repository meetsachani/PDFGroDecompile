package com.apm.insight.l;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.a;
import com.apm.insight.c;
import com.apm.insight.e;
import com.apm.insight.entity.Header;
import com.apm.insight.f.b;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.fl;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class f {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private String f3214b;
    private JSONObject c;
    private byte[] d;

    public f(int i) {
        this.a = i;
    }

    public static void a(File file, String str, boolean z) throws IOException {
        if (!TextUtils.isEmpty(str)) {
            file.getParentFile().mkdirs();
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z);
                try {
                    fileOutputStream2.write(str.getBytes());
                    fileOutputStream2.flush();
                    a.a((Closeable) fileOutputStream2);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    a.a((Closeable) fileOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                a.a((Closeable) fileOutputStream);
                throw th;
            }
        }
    }

    private static String b(File file, String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine != null) {
                        if (!(sb.length() == 0 || str == null)) {
                            sb.append(str);
                        }
                        sb.append(readLine);
                    } else {
                        a.a((Closeable) bufferedReader2);
                        return sb.toString();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    a.a((Closeable) bufferedReader);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            a.a((Closeable) bufferedReader);
            throw th;
        }
    }

    public static Map<String, String> c(File file) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            Properties properties = new Properties();
            fileInputStream = new FileInputStream(file);
            try {
                properties.load(fileInputStream);
                Set<String> stringPropertyNames = properties.stringPropertyNames();
                HashMap hashMap = new HashMap();
                for (String next : stringPropertyNames) {
                    hashMap.put(next, properties.getProperty(next));
                }
                a.a((Closeable) fileInputStream);
                return hashMap;
            } catch (IOException e) {
                e = e;
                try {
                    a.b((Throwable) e);
                    a.a((Closeable) fileInputStream);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    a.a((Closeable) fileInputStream2);
                    throw th;
                }
            }
        } catch (IOException e2) {
            e = e2;
            fileInputStream = null;
            a.b((Throwable) e);
            a.a((Closeable) fileInputStream);
            return null;
        } catch (Throwable th2) {
            th = th2;
            a.a((Closeable) fileInputStream2);
            throw th;
        }
    }

    public static void d(File file) {
        File file2 = new File(file, "lock");
        try {
            file2.createNewFile();
            NativeImpl.c(file2.getAbsolutePath());
        } catch (Throwable th) {
            c.a();
            j.a(th, "NPTH_CATCH");
        }
    }

    public static boolean e(File file) {
        if (!file.isFile()) {
            file = new File(file, "lock");
        }
        if (!file.exists()) {
            return false;
        }
        try {
            int c2 = NativeImpl.c(file.getAbsolutePath());
            if (c2 <= 0) {
                return c2 < 0;
            }
            NativeImpl.a(c2);
            return false;
        } catch (Throwable th) {
            c.a();
            j.a(th, "NPTH_CATCH");
        }
    }

    private static com.apm.insight.entity.a f(File file) {
        com.apm.insight.entity.a a2 = a(new File(file, "logEventStack"), file.getName().contains("oom"));
        boolean z = false;
        for (int i = 0; i < 6; i++) {
            File a3 = j.a(file, ".".concat(String.valueOf(i)));
            if (a3.exists()) {
                try {
                    a2.c(new JSONObject(a(a3.getAbsolutePath(), "\n")));
                    z = true;
                } catch (Throwable unused) {
                }
            }
        }
        a2.a("crash_type", z ? "step" : "simple");
        JSONObject optJSONObject = a2.c().optJSONObject("header");
        e.g();
        JSONObject f = Header.a(a2.c().optLong("crash_time", 0)).f();
        if (optJSONObject == null) {
            a2.a(f);
        } else {
            a.a(optJSONObject, f);
        }
        return a2;
    }

    public f(byte[] bArr) {
        this.a = 204;
        this.d = bArr;
    }

    public f(int i, Throwable th) {
        this.a = i;
        this.f3214b = th.getMessage();
    }

    public static void a(File file, JSONObject jSONObject) throws IOException {
        BufferedWriter bufferedWriter;
        if (jSONObject != null) {
            file.getParentFile().mkdirs();
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    h.a(jSONObject, (Writer) bufferedWriter);
                    a.a((Closeable) bufferedWriter);
                } catch (Throwable unused) {
                    a.a((Closeable) bufferedWriter);
                }
            } catch (Throwable unused2) {
                bufferedWriter = null;
                a.a((Closeable) bufferedWriter);
            }
        }
    }

    public f(String str) {
        this.a = 206;
        this.f3214b = str;
    }

    public static boolean b(File file) {
        String[] list = file.list();
        return list == null || list.length == 0;
    }

    public static void a(File file, JSONArray jSONArray) throws IOException {
        BufferedWriter bufferedWriter;
        if (jSONArray != null) {
            file.getParentFile().mkdirs();
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    h.a(jSONArray, (Writer) bufferedWriter);
                    a.a((Closeable) bufferedWriter);
                } catch (Throwable unused) {
                    a.a((Closeable) bufferedWriter);
                }
            } catch (Throwable unused2) {
                bufferedWriter = null;
                a.a((Closeable) bufferedWriter);
            }
        }
    }

    public static b c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(a(str, "\n"));
            b bVar = new b();
            bVar.d(jSONObject.optString(fl.f4760b));
            bVar.c(jSONObject.optString("did"));
            bVar.e(jSONObject.optString("processName"));
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("alogFiles");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(optJSONArray.getString(i));
                }
                bVar.a((List<String>) arrayList);
            }
            return bVar;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public f(JSONObject jSONObject) {
        this.a = 0;
        this.c = jSONObject;
    }

    private static String b(File file, String str, String str2, JSONObject jSONObject, boolean z) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", str2);
            jSONObject2.put("body", jSONObject);
            jSONObject2.put("dump_file", "");
            jSONObject2.put("encrypt", z);
            a(file2, jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return file2.getAbsolutePath();
    }

    public static boolean a(File file) {
        boolean a2;
        boolean z = true;
        if (!file.exists()) {
            return true;
        }
        if (!file.canWrite()) {
            return false;
        }
        if (file.isFile()) {
            return file.delete();
        }
        if (!file.isDirectory()) {
            return true;
        }
        File[] listFiles = file.listFiles();
        int i = 0;
        while (listFiles != null && i < listFiles.length) {
            if (!listFiles[i].isFile()) {
                a2 = a(listFiles[i]);
            } else if (listFiles[i].canWrite()) {
                a2 = listFiles[i].delete();
            } else {
                z = false;
                i++;
            }
            z &= a2;
            i++;
        }
        return z & file.delete();
    }

    public static void b(String str, String str2) throws Exception {
        Throwable th;
        ZipOutputStream zipOutputStream;
        File file = new File(str);
        try {
            new File(str2).getParentFile().mkdirs();
            zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
            try {
                a(zipOutputStream, file, "");
                a.a((Closeable) zipOutputStream);
            } catch (Throwable th2) {
                th = th2;
                a.a((Closeable) zipOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            zipOutputStream = null;
            th = th3;
            a.a((Closeable) zipOutputStream);
            throw th;
        }
    }

    public static String a(String str, String str2) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return b(new File(str), str2);
    }

    public static b b(String str) {
        try {
            String a2 = a(str, "\n");
            if (a2 == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(a2);
            b bVar = new b();
            bVar.a(jSONObject.optString("url"));
            bVar.a(jSONObject.optJSONObject("body"));
            bVar.b(jSONObject.optString("dump_file"));
            bVar.a(jSONObject.optBoolean("encrypt", false));
            return bVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(File file, String str) throws IOException {
        return b(file, str);
    }

    public static JSONArray a(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return a(new File(str), -1);
    }

    public static JSONArray a(File file, long j) throws IOException {
        JSONArray jSONArray = new JSONArray();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            if (j > 0) {
                try {
                    bufferedReader2.skip(j);
                    bufferedReader2.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    a.a((Closeable) bufferedReader);
                    throw th;
                }
            }
            while (true) {
                String readLine = bufferedReader2.readLine();
                if (readLine != null) {
                    jSONArray.put(readLine);
                } else {
                    a.a((Closeable) bufferedReader2);
                    return jSONArray;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            a.a((Closeable) bufferedReader);
            throw th;
        }
    }

    public final byte[] b() {
        return this.d;
    }

    public static b a(File file, CrashType crashType) {
        String str;
        com.apm.insight.entity.a f = f(file);
        String name = file.getName();
        String substring = name.substring(name.lastIndexOf(95) + 1);
        JSONObject optJSONObject = f.c().optJSONObject("header");
        if (optJSONObject.optString("unique_key", (String) null) == null) {
            try {
                optJSONObject.put("unique_key", "android_" + e.c().a() + "_" + substring + "_" + CrashType.LAUNCH);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        b bVar = new b();
        if (crashType == CrashType.LAUNCH) {
            str = com.apm.insight.k.e.e();
        } else {
            str = com.apm.insight.k.e.c();
        }
        bVar.a(str);
        bVar.a(f.c());
        bVar.a(com.apm.insight.k.e.a());
        return bVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0108, code lost:
        if (r18 != false) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0021, code lost:
        if (r18 != false) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.apm.insight.entity.a a(java.io.File r17, boolean r18) {
        /*
            java.lang.String r0 = "\n"
            com.apm.insight.entity.a r1 = new com.apm.insight.entity.a
            r1.<init>()
            boolean r2 = r17.exists()
            java.lang.String r3 = "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n"
            java.lang.String r4 = "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n"
            if (r2 == 0) goto L_0x0108
            java.lang.String r2 = r17.getAbsolutePath()     // Catch:{ IOException -> 0x001a }
            java.lang.String r2 = a((java.lang.String) r2, (java.lang.String) r0)     // Catch:{ IOException -> 0x001a }
            goto L_0x001b
        L_0x001a:
            r2 = 0
        L_0x001b:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L_0x0028
            if (r18 == 0) goto L_0x0024
        L_0x0023:
            r3 = r4
        L_0x0024:
            r0 = 0
            r5 = 0
            goto L_0x010c
        L_0x0028:
            java.lang.String[] r2 = r2.split(r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r9 = r2.length
            r10 = 0
            r11 = r10
            r12 = r11
            r13 = r12
        L_0x0040:
            r14 = 1
            if (r11 >= r9) goto L_0x0075
            r15 = r2[r11]
            if (r12 != 0) goto L_0x0051
            java.lang.String r5 = "stack:"
            boolean r5 = r15.startsWith(r5)
            if (r5 == 0) goto L_0x0051
            r12 = r14
            goto L_0x0072
        L_0x0051:
            if (r13 != 0) goto L_0x005d
            java.lang.String r5 = "err:"
            boolean r5 = r15.startsWith(r5)
            if (r5 == 0) goto L_0x005d
            r13 = r14
            goto L_0x0072
        L_0x005d:
            if (r13 == 0) goto L_0x0066
            r8.append(r15)
            r8.append(r0)
            goto L_0x0072
        L_0x0066:
            if (r12 == 0) goto L_0x006f
            r7.append(r15)
            r7.append(r0)
            goto L_0x0072
        L_0x006f:
            r6.add(r15)
        L_0x0072:
            int r11 = r11 + 1
            goto L_0x0040
        L_0x0075:
            int r0 = r6.size()
            if (r0 <= 0) goto L_0x0082
            java.lang.Object r0 = r6.get(r10)
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x0083
        L_0x0082:
            r0 = 0
        L_0x0083:
            int r2 = r6.size()
            r5 = 2
            if (r2 < r5) goto L_0x0091
            java.lang.Object r2 = r6.get(r14)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x0092
        L_0x0091:
            r2 = 0
        L_0x0092:
            int r9 = r6.size()
            r10 = 3
            if (r9 < r10) goto L_0x00a0
            java.lang.Object r5 = r6.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            goto L_0x00a1
        L_0x00a0:
            r5 = 0
        L_0x00a1:
            int r9 = r6.size()
            r11 = 4
            if (r9 < r11) goto L_0x00b1
            java.lang.Object r6 = r6.get(r10)
            java.lang.String r6 = (java.lang.String) r6
            r16 = r6
            goto L_0x00b3
        L_0x00b1:
            r16 = 0
        L_0x00b3:
            if (r12 == 0) goto L_0x00c0
            int r6 = r7.length()
            if (r6 <= 0) goto L_0x00c0
            java.lang.String r3 = r7.toString()
            goto L_0x00e7
        L_0x00c0:
            java.lang.String r6 = "\nCaused by: "
            if (r5 == 0) goto L_0x00d3
            java.lang.StringBuilder r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r5, r6)
            if (r18 == 0) goto L_0x00cb
            r3 = r4
        L_0x00cb:
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            goto L_0x00e7
        L_0x00d3:
            if (r2 == 0) goto L_0x00e4
            java.lang.StringBuilder r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r2, r6)
            if (r18 == 0) goto L_0x00dc
            r3 = r4
        L_0x00dc:
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            goto L_0x00e7
        L_0x00e4:
            if (r18 == 0) goto L_0x00e7
            r3 = r4
        L_0x00e7:
            if (r13 == 0) goto L_0x0104
            int r2 = r8.length()
            if (r2 <= 0) goto L_0x0104
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r3)
            java.lang.String r3 = "\nCaused by: InvalidStack.CrashWhenWriteStack: Npth error when dumpping the stack:\n"
            r2.append(r3)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            r3 = r2
        L_0x0104:
            r5 = r0
            r0 = r16
            goto L_0x010c
        L_0x0108:
            if (r18 == 0) goto L_0x0024
            goto L_0x0023
        L_0x010c:
            java.lang.String r2 = "data"
            r1.a((java.lang.String) r2, (java.lang.Object) r3)
            java.lang.String r2 = "process_name"
            r1.a((java.lang.String) r2, (java.lang.Object) r5)
            java.lang.String r2 = "crash_thread_name"
            r1.a((java.lang.String) r2, (java.lang.Object) r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r18)
            java.lang.String r2 = "isOOM"
            r1.a((java.lang.String) r2, (java.lang.Object) r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.l.f.a(java.io.File, boolean):com.apm.insight.entity.a");
    }

    public static void a(File file, Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            FileOutputStream fileOutputStream = null;
            try {
                Properties properties = new Properties();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    for (Map.Entry next : map.entrySet()) {
                        properties.setProperty((String) next.getKey(), (String) next.getValue());
                    }
                    properties.store(fileOutputStream2, "no");
                    a.a((Closeable) fileOutputStream2);
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    try {
                        a.b((Throwable) e);
                        a.a((Closeable) fileOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        a.a((Closeable) fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    a.a((Closeable) fileOutputStream);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                a.b((Throwable) e);
                a.a((Closeable) fileOutputStream);
            }
        }
    }

    public static String a(File file, String str, String str2, JSONObject jSONObject, boolean z) {
        return b(file, str, str2, jSONObject, z);
    }

    public static void a(File file, File file2) {
        FileOutputStream fileOutputStream;
        if (file2 != null) {
            FileInputStream fileInputStream = null;
            try {
                file2.getParentFile().mkdirs();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = fileInputStream2.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        a.a((Closeable) fileInputStream2);
                    } catch (Exception e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        try {
                            e.printStackTrace();
                            a.a((Closeable) fileInputStream);
                            a.a((Closeable) fileOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            a.a((Closeable) fileInputStream);
                            a.a((Closeable) fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        a.a((Closeable) fileInputStream);
                        a.a((Closeable) fileOutputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = null;
                    fileInputStream = fileInputStream2;
                    e.printStackTrace();
                    a.a((Closeable) fileInputStream);
                    a.a((Closeable) fileOutputStream);
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                    fileInputStream = fileInputStream2;
                    a.a((Closeable) fileInputStream);
                    a.a((Closeable) fileOutputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileOutputStream = null;
                e.printStackTrace();
                a.a((Closeable) fileInputStream);
                a.a((Closeable) fileOutputStream);
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
                a.a((Closeable) fileInputStream);
                a.a((Closeable) fileOutputStream);
                throw th;
            }
            a.a((Closeable) fileOutputStream);
        }
    }

    public static void a(OutputStream outputStream, File... fileArr) throws IOException {
        ZipOutputStream zipOutputStream = null;
        try {
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(outputStream);
            try {
                zipOutputStream2.putNextEntry(new ZipEntry(RemoteSettings.FORWARD_SLASH_STRING));
                for (File a2 : fileArr) {
                    a(zipOutputStream2, a2);
                }
                a.a((Closeable) zipOutputStream2);
            } catch (Throwable th) {
                th = th;
                zipOutputStream = zipOutputStream2;
                a.a((Closeable) zipOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            a.a((Closeable) zipOutputStream);
            throw th;
        }
    }

    private static void a(ZipOutputStream zipOutputStream, File file) throws IOException {
        File[] fileArr;
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                fileArr = file.listFiles();
            } else {
                fileArr = new File[]{file};
            }
            if (fileArr != null) {
                for (File file2 : fileArr) {
                    a(zipOutputStream, file2, file2.getName());
                }
            }
        }
    }

    private static void a(ZipOutputStream zipOutputStream, File file, String str) throws IOException {
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    zipOutputStream.putNextEntry(new ZipEntry(C2371HISPj7KHQ7.OyIbF7L6XB(str, RemoteSettings.FORWARD_SLASH_STRING)));
                    String concat = str.length() == 0 ? "" : str.concat(RemoteSettings.FORWARD_SLASH_STRING);
                    for (int i = 0; i < listFiles.length; i++) {
                        File file2 = listFiles[i];
                        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(concat);
                        OooOO0O.append(listFiles[i].getName());
                        a(zipOutputStream, file2, OooOO0O.toString());
                    }
                    return;
                }
                return;
            }
            zipOutputStream.putNextEntry(new ZipEntry(str));
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = fileInputStream2.read(bArr);
                        if (-1 != read) {
                            zipOutputStream.write(bArr, 0, read);
                        } else {
                            a.a((Closeable) fileInputStream2);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    a.a((Closeable) fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                a.a((Closeable) fileInputStream);
                throw th;
            }
        }
    }

    public final boolean a() {
        return this.a != 207;
    }
}
