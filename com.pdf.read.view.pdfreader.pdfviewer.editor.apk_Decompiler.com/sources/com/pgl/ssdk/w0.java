package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class w0 {
    private static List<String> a = new ArrayList();

    public static class a {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public String f6845b;

        public a(int i, String... strArr) {
            this.a = i;
            JSONArray jSONArray = new JSONArray();
            for (String put : strArr) {
                jSONArray.put(put);
            }
            this.f6845b = jSONArray.toString();
        }
    }

    private static File a(Context context) {
        if (context == null || context.getFilesDir() == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "libso");
        if (!file.exists()) {
            s0.a(file.getAbsolutePath());
        }
        return file;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0062, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized com.pgl.ssdk.w0.a b(android.content.Context r6, java.lang.String r7) {
        /*
            java.lang.Class<com.pgl.ssdk.w0> r0 = com.pgl.ssdk.w0.class
            monitor-enter(r0)
            java.util.List<java.lang.String> r1 = a     // Catch:{ all -> 0x002b }
            boolean r1 = r1.contains(r7)     // Catch:{ all -> 0x002b }
            r2 = 0
            if (r1 == 0) goto L_0x000e
            monitor-exit(r0)
            return r2
        L_0x000e:
            r1 = 3
            java.lang.System.loadLibrary(r7)     // Catch:{ UnsatisfiedLinkError -> 0x001a, all -> 0x0018 }
            java.util.List<java.lang.String> r3 = a     // Catch:{ UnsatisfiedLinkError -> 0x001a, all -> 0x0018 }
            r3.add(r7)     // Catch:{ UnsatisfiedLinkError -> 0x001a, all -> 0x0018 }
            goto L_0x0061
        L_0x0018:
            r6 = move-exception
            goto L_0x001c
        L_0x001a:
            r3 = move-exception
            goto L_0x002d
        L_0x001c:
            com.pgl.ssdk.w0$a r7 = new com.pgl.ssdk.w0$a     // Catch:{ all -> 0x002b }
            java.lang.String r6 = r6.getMessage()     // Catch:{ all -> 0x002b }
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch:{ all -> 0x002b }
            r7.<init>(r1, r6)     // Catch:{ all -> 0x002b }
            monitor-exit(r0)
            return r7
        L_0x002b:
            r6 = move-exception
            goto L_0x0077
        L_0x002d:
            java.io.File r4 = a((android.content.Context) r6, (java.lang.String) r7)     // Catch:{ all -> 0x002b }
            if (r4 != 0) goto L_0x0044
            com.pgl.ssdk.w0$a r6 = new com.pgl.ssdk.w0$a     // Catch:{ all -> 0x002b }
            java.lang.String r7 = r3.getMessage()     // Catch:{ all -> 0x002b }
            java.lang.String r2 = "output null"
            java.lang.String[] r7 = new java.lang.String[]{r7, r2}     // Catch:{ all -> 0x002b }
            r6.<init>(r1, r7)     // Catch:{ all -> 0x002b }
            monitor-exit(r0)
            return r6
        L_0x0044:
            boolean r5 = r4.exists()     // Catch:{ all -> 0x002b }
            if (r5 == 0) goto L_0x004d
            r4.delete()     // Catch:{ all -> 0x002b }
        L_0x004d:
            com.pgl.ssdk.w0$a r6 = a((android.content.Context) r6, (java.lang.String) r7, (java.io.File) r4)     // Catch:{ all -> 0x002b }
            if (r6 == 0) goto L_0x0055
            monitor-exit(r0)
            return r6
        L_0x0055:
            java.lang.String r6 = r4.getAbsolutePath()     // Catch:{ all -> 0x0063 }
            java.lang.System.load(r6)     // Catch:{ all -> 0x0063 }
            java.util.List<java.lang.String> r6 = a     // Catch:{ all -> 0x0063 }
            r6.add(r7)     // Catch:{ all -> 0x0063 }
        L_0x0061:
            monitor-exit(r0)
            return r2
        L_0x0063:
            r6 = move-exception
            com.pgl.ssdk.w0$a r7 = new com.pgl.ssdk.w0$a     // Catch:{ all -> 0x002b }
            java.lang.String r2 = r3.getMessage()     // Catch:{ all -> 0x002b }
            java.lang.String r6 = r6.getMessage()     // Catch:{ all -> 0x002b }
            java.lang.String[] r6 = new java.lang.String[]{r2, r6}     // Catch:{ all -> 0x002b }
            r7.<init>(r1, r6)     // Catch:{ all -> 0x002b }
            monitor-exit(r0)
            return r7
        L_0x0077:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.w0.b(android.content.Context, java.lang.String):com.pgl.ssdk.w0$a");
    }

    private static File a(Context context, String str) {
        String mapLibraryName = System.mapLibraryName(str);
        File a2 = a(context);
        if (a2 != null) {
            return new File(a2, mapLibraryName);
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.io.InputStream} */
    /* JADX WARNING: type inference failed for: r0v0, types: [java.io.Closeable, com.pgl.ssdk.w0$a] */
    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.zip.ZipFile] */
    /* JADX WARNING: type inference failed for: r0v2 */
    /* JADX WARNING: type inference failed for: r0v3 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.pgl.ssdk.w0.a a(android.content.Context r6, java.lang.String r7, java.io.File r8) {
        /*
            r0 = 0
            android.content.pm.ApplicationInfo r6 = r6.getApplicationInfo()     // Catch:{ all -> 0x0081 }
            java.util.zip.ZipFile r1 = new java.util.zip.ZipFile     // Catch:{ all -> 0x0081 }
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x0081 }
            java.lang.String r6 = r6.sourceDir     // Catch:{ all -> 0x0081 }
            r2.<init>(r6)     // Catch:{ all -> 0x0081 }
            r6 = 1
            r1.<init>(r2, r6)     // Catch:{ all -> 0x0081 }
            java.lang.String r6 = android.os.Build.CPU_ABI     // Catch:{ all -> 0x0064 }
            java.util.zip.ZipEntry r6 = a((java.util.zip.ZipFile) r1, (java.lang.String) r6, (java.lang.String) r7)     // Catch:{ all -> 0x0064 }
            if (r6 != 0) goto L_0x0027
            java.lang.String r6 = android.os.Build.CPU_ABI2     // Catch:{ all -> 0x0021 }
            java.util.zip.ZipEntry r6 = a((java.util.zip.ZipFile) r1, (java.lang.String) r6, (java.lang.String) r7)     // Catch:{ all -> 0x0021 }
            goto L_0x0027
        L_0x0021:
            r6 = move-exception
            r7 = r0
            r8 = r7
        L_0x0024:
            r0 = r1
            goto L_0x0084
        L_0x0027:
            if (r6 == 0) goto L_0x0067
            r8.createNewFile()     // Catch:{ all -> 0x0064 }
            java.io.InputStream r6 = r1.getInputStream(r6)     // Catch:{ all -> 0x0064 }
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ all -> 0x005f }
            r7.<init>(r8)     // Catch:{ all -> 0x005f }
            r2 = 16384(0x4000, float:2.2959E-41)
            byte[] r2 = new byte[r2]     // Catch:{ all -> 0x0044 }
        L_0x0039:
            int r3 = r6.read(r2)     // Catch:{ all -> 0x0044 }
            if (r3 <= 0) goto L_0x0046
            r4 = 0
            r7.write(r2, r4, r3)     // Catch:{ all -> 0x0044 }
            goto L_0x0039
        L_0x0044:
            r8 = move-exception
            goto L_0x0059
        L_0x0046:
            java.lang.String r8 = r8.getAbsolutePath()     // Catch:{ all -> 0x0044 }
            r2 = 493(0x1ed, float:6.91E-43)
            com.pgl.ssdk.s0.a(r8, r2)     // Catch:{ all -> 0x0044 }
            com.pgl.ssdk.s0.a((java.io.Closeable) r7)
            com.pgl.ssdk.s0.a((java.io.Closeable) r6)
            com.pgl.ssdk.s0.a((java.util.zip.ZipFile) r1)
            return r0
        L_0x0059:
            r0 = r1
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L_0x0084
        L_0x005f:
            r7 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
            goto L_0x007f
        L_0x0064:
            r6 = move-exception
            r7 = r0
            goto L_0x007f
        L_0x0067:
            com.pgl.ssdk.w0$a r6 = new com.pgl.ssdk.w0$a     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = a((java.util.zip.ZipFile) r1, (java.lang.String) r7)     // Catch:{ all -> 0x0064 }
            java.lang.String[] r7 = new java.lang.String[]{r7}     // Catch:{ all -> 0x0064 }
            r8 = 2
            r6.<init>(r8, r7)     // Catch:{ all -> 0x0064 }
            com.pgl.ssdk.s0.a((java.io.Closeable) r0)
            com.pgl.ssdk.s0.a((java.io.Closeable) r0)
            com.pgl.ssdk.s0.a((java.util.zip.ZipFile) r1)
            return r6
        L_0x007f:
            r8 = r0
            goto L_0x0024
        L_0x0081:
            r6 = move-exception
            r7 = r0
            r8 = r7
        L_0x0084:
            com.pgl.ssdk.w0$a r1 = new com.pgl.ssdk.w0$a     // Catch:{ all -> 0x009c }
            java.lang.String r6 = r6.getMessage()     // Catch:{ all -> 0x009c }
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch:{ all -> 0x009c }
            r2 = 3
            r1.<init>(r2, r6)     // Catch:{ all -> 0x009c }
            com.pgl.ssdk.s0.a((java.io.Closeable) r8)
            com.pgl.ssdk.s0.a((java.io.Closeable) r7)
            com.pgl.ssdk.s0.a((java.util.zip.ZipFile) r0)
            return r1
        L_0x009c:
            r6 = move-exception
            com.pgl.ssdk.s0.a((java.io.Closeable) r8)
            com.pgl.ssdk.s0.a((java.io.Closeable) r7)
            com.pgl.ssdk.s0.a((java.util.zip.ZipFile) r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.w0.a(android.content.Context, java.lang.String, java.io.File):com.pgl.ssdk.w0$a");
    }

    private static String a(ZipFile zipFile, String str) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"armeabi-v7a", "arm64-v8a", "x86", "x86_64", "armeabi"};
        for (int i = 0; i < 5; i++) {
            String str2 = strArr[i];
            if (a(zipFile, str2, str) != null) {
                arrayList.add(str2);
            }
        }
        List asList = Arrays.asList(Build.SUPPORTED_ABIS);
        ArrayList arrayList2 = new ArrayList();
        String str3 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str3)) {
            arrayList2.add(str3);
        }
        String str4 = Build.CPU_ABI2;
        if (!TextUtils.isEmpty(str4)) {
            arrayList2.add(str4);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("supportedABIS", asList);
            jSONObject.put("curABIs", arrayList2);
            jSONObject.put("apkABIS", arrayList);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    private static ZipEntry a(ZipFile zipFile, String str, String str2) {
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("lib/", str, RemoteSettings.FORWARD_SLASH_STRING);
        OooOOO0.append(System.mapLibraryName(str2));
        ZipEntry entry = zipFile.getEntry(OooOOO0.toString());
        if (entry != null) {
            return entry;
        }
        int indexOf = str.indexOf(45);
        StringBuilder sb = new StringBuilder("lib/");
        if (indexOf <= 0) {
            indexOf = str.length();
        }
        sb.append(str.substring(0, indexOf));
        sb.append(RemoteSettings.FORWARD_SLASH_STRING);
        sb.append(System.mapLibraryName(str2));
        return zipFile.getEntry(sb.toString());
    }
}
