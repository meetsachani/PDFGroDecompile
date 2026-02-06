package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class m0 extends u {

    public class a implements Runnable {
        public void run() {
            try {
                g d = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (d == null) {
                    d = h.b().a();
                }
                m0.b(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_RES_MANAGER_DIR), d.N());
                m0.a(System.currentTimeMillis() - ((long) (d.e() * 1000)));
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public class b implements Runnable {
        public void run() {
            try {
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    m0.b(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_VC));
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public class c implements FileFilter {
        public boolean accept(File file) {
            return !file.isHidden() || file.isDirectory();
        }
    }

    public class d implements Comparator<File> {
        /* renamed from: a */
        public int compare(File file, File file2) {
            int i = ((file.lastModified() - file2.lastModified()) > 0 ? 1 : ((file.lastModified() - file2.lastModified()) == 0 ? 0 : -1));
            if (i > 0) {
                return 1;
            }
            return i == 0 ? 0 : -1;
        }

        public boolean equals(Object obj) {
            return true;
        }
    }

    /* access modifiers changed from: private */
    public static void b(String str, int i) {
        try {
            if (d(new File(str)) > ((long) (i * 1048576))) {
                f(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable unused) {
            o0.b("SameFileTool", "clean memory failed");
        }
    }

    public static File[] c(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.listFiles();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return SameMD5.getMD5(z0.b(str.trim()));
        }
        return "";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        r4 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0036, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0037, code lost:
        r2 = r4;
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002e A[ExcHandler: all (th java.lang.Throwable), Splitter:B:5:0x000e] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0045 A[SYNTHETIC, Splitter:B:23:0x0045] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0055 A[SYNTHETIC, Splitter:B:34:0x0055] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String e(java.io.File r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch:{ IOException -> 0x003c, all -> 0x003a }
            java.io.FileReader r2 = new java.io.FileReader     // Catch:{ IOException -> 0x003c, all -> 0x003a }
            r2.<init>(r4)     // Catch:{ IOException -> 0x003c, all -> 0x003a }
            r1.<init>(r2)     // Catch:{ IOException -> 0x003c, all -> 0x003a }
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch:{ IOException -> 0x0036, all -> 0x002e }
            r4.<init>()     // Catch:{ IOException -> 0x0036, all -> 0x002e }
        L_0x0013:
            java.lang.String r2 = r1.readLine()     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            if (r2 == 0) goto L_0x0032
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r3.<init>()     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r3.append(r2)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            java.lang.String r2 = "\n"
            r3.append(r2)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            java.lang.String r2 = r3.toString()     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            r4.append(r2)     // Catch:{ IOException -> 0x0030, all -> 0x002e }
            goto L_0x0013
        L_0x002e:
            r4 = move-exception
            goto L_0x0053
        L_0x0030:
            r2 = move-exception
            goto L_0x0040
        L_0x0032:
            r1.close()     // Catch:{ IOException -> 0x0048 }
            goto L_0x0048
        L_0x0036:
            r4 = move-exception
            r2 = r4
            r4 = r0
            goto L_0x0040
        L_0x003a:
            r4 = move-exception
            goto L_0x0052
        L_0x003c:
            r4 = move-exception
            r2 = r4
            r4 = r0
            r1 = r4
        L_0x0040:
            r2.printStackTrace()     // Catch:{ all -> 0x0050 }
            if (r1 == 0) goto L_0x0048
            r1.close()     // Catch:{ IOException -> 0x0048 }
        L_0x0048:
            if (r4 == 0) goto L_0x004f
            java.lang.String r4 = r4.toString()
            return r4
        L_0x004f:
            return r0
        L_0x0050:
            r4 = move-exception
            r0 = r1
        L_0x0052:
            r1 = r0
        L_0x0053:
            if (r1 == 0) goto L_0x0058
            r1.close()     // Catch:{ IOException -> 0x0058 }
        L_0x0058:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.m0.e(java.io.File):java.lang.String");
    }

    public static void f(String str) {
        try {
            ArrayList<File> b2 = b(new File(str));
            Collections.sort(b2, new d());
            int size = (b2.size() - 1) / 2;
            for (int i = 0; i < size; i++) {
                File file = b2.get(i);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
            o0.b("SameFileTool", "del memory failed");
        }
    }

    public static void a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                g d2 = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (d2 == null) {
                    d2 = h.b().a();
                }
                long currentTimeMillis = System.currentTimeMillis() - ((long) (d2.e() * 1000));
                File file = new File(str);
                if (file.exists() && file.isDirectory()) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            if (file2.lastModified() + currentTimeMillis < currentTimeMillis2) {
                                a(file2);
                                try {
                                    File file3 = new File(str + ".zip");
                                    if (file3.exists() && file3.isFile()) {
                                        a(file3);
                                    }
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0035 A[SYNTHETIC, Splitter:B:22:0x0035] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0040 A[SYNTHETIC, Splitter:B:28:0x0040] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static long c(java.io.File r4) throws java.lang.Exception {
        /*
            r0 = 0
            r2 = 0
            boolean r3 = r4.exists()     // Catch:{ Exception -> 0x001c }
            if (r3 == 0) goto L_0x001e
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x001c }
            r3.<init>(r4)     // Catch:{ Exception -> 0x001c }
            int r4 = r3.available()     // Catch:{ Exception -> 0x0017, all -> 0x0015 }
            long r0 = (long) r4
            r2 = r3
            goto L_0x0028
        L_0x0015:
            r4 = move-exception
            goto L_0x003e
        L_0x0017:
            r4 = move-exception
            r2 = r3
            goto L_0x0030
        L_0x001a:
            r4 = move-exception
            goto L_0x003d
        L_0x001c:
            r4 = move-exception
            goto L_0x0030
        L_0x001e:
            r4.createNewFile()     // Catch:{ Exception -> 0x001c }
            java.lang.String r4 = "获取文件大小"
            java.lang.String r3 = "文件不存在!"
            com.mbridge.msdk.foundation.tools.o0.b(r4, r3)     // Catch:{ Exception -> 0x001c }
        L_0x0028:
            if (r2 == 0) goto L_0x003c
            r2.close()     // Catch:{ Exception -> 0x002e }
            goto L_0x003c
        L_0x002e:
            r4 = move-exception
            goto L_0x0039
        L_0x0030:
            r4.printStackTrace()     // Catch:{ all -> 0x001a }
            if (r2 == 0) goto L_0x003c
            r2.close()     // Catch:{ Exception -> 0x002e }
            goto L_0x003c
        L_0x0039:
            r4.printStackTrace()
        L_0x003c:
            return r0
        L_0x003d:
            r3 = r2
        L_0x003e:
            if (r3 == 0) goto L_0x0048
            r3.close()     // Catch:{ Exception -> 0x0044 }
            goto L_0x0048
        L_0x0044:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0048:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.m0.c(java.io.File):long");
    }

    private static long d(File file) throws Exception {
        long c2;
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null) {
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isDirectory()) {
                    c2 = d(listFiles[i]);
                } else {
                    c2 = c(listFiles[i]);
                }
                j += c2;
            }
        }
        return j;
    }

    public static void b() {
        new Thread(new b()).start();
    }

    public static void b(String str) {
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                for (File file2 : c(str)) {
                    if (file2.exists() && file2.isFile()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean e(String str) {
        if (com.mbridge.msdk.foundation.same.image.e.a(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        return true;
    }

    private static ArrayList<File> b(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        for (File file2 : file.listFiles(new c())) {
            if (!file2.isDirectory()) {
                arrayList.add(file2);
            } else {
                arrayList.addAll(b(file2));
            }
        }
        return arrayList;
    }

    public static void a() {
        a aVar = new a();
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
        } else {
            aVar.run();
        }
    }

    public static void a(long j) {
        try {
            Iterator<File> it2 = b(new File(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_RES_MANAGER_DIR))).iterator();
            while (it2.hasNext()) {
                File next = it2.next();
                if (next.lastModified() < j && next.exists() && next.isFile()) {
                    next.delete();
                }
            }
        } catch (Throwable th) {
            o0.b("SameFileTool", th.getMessage(), th);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: java.io.FileOutputStream} */
    /* JADX WARNING: type inference failed for: r8v0, types: [java.io.FileOutputStream] */
    /* JADX WARNING: type inference failed for: r8v1 */
    /* JADX WARNING: type inference failed for: r8v2, types: [java.io.FileOutputStream] */
    /* JADX WARNING: type inference failed for: r8v3 */
    /* JADX WARNING: type inference failed for: r6v1, types: [java.io.FileOutputStream] */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0126, code lost:
        if (r12 == null) goto L_0x0130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:?, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x012c, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x012d, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("SameFileTool", "unzip error", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0149, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("SameFileTool", "unzip error", r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:?, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x015c, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x015d, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("SameFileTool", "unzip error", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0166, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0167, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("SameFileTool", "unzip error", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:?, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0174, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0175, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("SameFileTool", "unzip error", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x017e, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x017f, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("SameFileTool", "unzip error", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x005a, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x005b, code lost:
        r0 = r13;
        r13 = r12;
        r12 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0060, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0061, code lost:
        r0 = r13;
        r13 = r12;
        r12 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00f7, code lost:
        if (r12 == null) goto L_0x0101;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00fd, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00fe, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("SameFileTool", "unzip error", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0096 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0149 A[Catch:{ all -> 0x014d }] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0158 A[SYNTHETIC, Splitter:B:124:0x0158] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0162 A[SYNTHETIC, Splitter:B:129:0x0162] */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0170 A[SYNTHETIC, Splitter:B:136:0x0170] */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x017a A[SYNTHETIC, Splitter:B:141:0x017a] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x00ae A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x005a A[ExcHandler: all (r13v17 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:13:0x0033] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00af A[Catch:{ IOException -> 0x0060, all -> 0x005a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b(java.lang.String r12, java.lang.String r13) {
        /*
            java.lang.String r0 = "../"
            java.lang.String r1 = ".."
            java.lang.String r2 = "unzip error"
            java.lang.String r3 = "SameFileTool"
            if (r12 == 0) goto L_0x0183
            if (r13 != 0) goto L_0x000e
            goto L_0x0183
        L_0x000e:
            java.lang.String r4 = "/"
            boolean r5 = r13.endsWith(r4)
            if (r5 != 0) goto L_0x001a
            java.lang.String r13 = r13.concat(r4)
        L_0x001a:
            java.io.File r4 = new java.io.File
            r4.<init>(r12)
            boolean r12 = r4.exists()
            if (r12 != 0) goto L_0x0028
            java.lang.String r12 = "unzip file not exists"
            return r12
        L_0x0028:
            r12 = 0
            java.util.zip.ZipFile r5 = new java.util.zip.ZipFile     // Catch:{ IOException -> 0x013f, all -> 0x013b }
            r5.<init>(r4)     // Catch:{ IOException -> 0x013f, all -> 0x013b }
            java.util.Enumeration r4 = r5.entries()     // Catch:{ IOException -> 0x013f, all -> 0x013b }
            r6 = r12
        L_0x0033:
            boolean r7 = r4.hasMoreElements()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            java.lang.String r8 = ""
            if (r7 == 0) goto L_0x0123
            java.lang.Object r7 = r4.nextElement()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            java.util.zip.ZipEntry r7 = (java.util.zip.ZipEntry) r7     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r7 != 0) goto L_0x0066
            java.lang.String r13 = "unzip zipEntry is null"
            if (r12 == 0) goto L_0x004f
            r12.close()     // Catch:{ IOException -> 0x004b }
            goto L_0x004f
        L_0x004b:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x004f:
            if (r6 == 0) goto L_0x0059
            r6.close()     // Catch:{ IOException -> 0x0055 }
            goto L_0x0059
        L_0x0055:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x0059:
            return r13
        L_0x005a:
            r13 = move-exception
            r0 = r13
            r13 = r12
            r12 = r6
            goto L_0x016b
        L_0x0060:
            r13 = move-exception
            r0 = r13
            r13 = r12
            r12 = r6
            goto L_0x0142
        L_0x0066:
            java.lang.String r9 = r7.getName()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            boolean r10 = android.text.TextUtils.isEmpty(r9)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r10 != 0) goto L_0x010c
            boolean r10 = r9.startsWith(r1)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r10 != 0) goto L_0x010c
            boolean r10 = r9.startsWith(r0)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r10 == 0) goto L_0x007e
            goto L_0x010c
        L_0x007e:
            java.io.File r10 = new java.io.File     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            r11.<init>()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            r11.append(r13)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            r11.append(r9)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            java.lang.String r9 = r11.toString()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            r10.<init>(r9)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            java.lang.String r8 = r10.getCanonicalPath()     // Catch:{ IOException -> 0x0096, all -> 0x005a }
        L_0x0096:
            boolean r9 = android.text.TextUtils.isEmpty(r8)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r9 != 0) goto L_0x00f5
            boolean r9 = r8.startsWith(r13)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r9 == 0) goto L_0x00f5
            boolean r9 = r8.startsWith(r1)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r9 != 0) goto L_0x00f5
            boolean r8 = r8.startsWith(r0)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r8 == 0) goto L_0x00af
            goto L_0x00f5
        L_0x00af:
            boolean r8 = r7.isDirectory()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r8 == 0) goto L_0x00ba
            r10.mkdirs()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            goto L_0x0033
        L_0x00ba:
            java.io.File r8 = r10.getParentFile()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r8 == 0) goto L_0x00d1
            java.io.File r8 = r10.getParentFile()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            boolean r8 = r8.exists()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r8 != 0) goto L_0x00d1
            java.io.File r8 = r10.getParentFile()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            r8.mkdirs()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
        L_0x00d1:
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            r8.<init>(r10)     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            java.io.InputStream r12 = r5.getInputStream(r7)     // Catch:{ IOException -> 0x00f0, all -> 0x00ed }
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r6]     // Catch:{ IOException -> 0x00f0, all -> 0x00ed }
        L_0x00de:
            r9 = 0
            int r10 = r12.read(r7, r9, r6)     // Catch:{ IOException -> 0x00f0, all -> 0x00ed }
            r11 = -1
            if (r10 == r11) goto L_0x00f2
            r8.write(r7, r9, r10)     // Catch:{ IOException -> 0x00f0, all -> 0x00ed }
            r8.flush()     // Catch:{ IOException -> 0x00f0, all -> 0x00ed }
            goto L_0x00de
        L_0x00ed:
            r13 = move-exception
            goto L_0x016e
        L_0x00f0:
            r13 = move-exception
            goto L_0x0145
        L_0x00f2:
            r6 = r8
            goto L_0x0033
        L_0x00f5:
            java.lang.String r13 = "unzip zipEntry canonicalPath is not available"
            if (r12 == 0) goto L_0x0101
            r12.close()     // Catch:{ IOException -> 0x00fd }
            goto L_0x0101
        L_0x00fd:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x0101:
            if (r6 == 0) goto L_0x010b
            r6.close()     // Catch:{ IOException -> 0x0107 }
            goto L_0x010b
        L_0x0107:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x010b:
            return r13
        L_0x010c:
            java.lang.String r13 = "unzip zipEntry name is not available"
            if (r12 == 0) goto L_0x0118
            r12.close()     // Catch:{ IOException -> 0x0114 }
            goto L_0x0118
        L_0x0114:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x0118:
            if (r6 == 0) goto L_0x0122
            r6.close()     // Catch:{ IOException -> 0x011e }
            goto L_0x0122
        L_0x011e:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x0122:
            return r13
        L_0x0123:
            r5.close()     // Catch:{ IOException -> 0x0060, all -> 0x005a }
            if (r12 == 0) goto L_0x0130
            r12.close()     // Catch:{ IOException -> 0x012c }
            goto L_0x0130
        L_0x012c:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x0130:
            if (r6 == 0) goto L_0x013a
            r6.close()     // Catch:{ IOException -> 0x0136 }
            goto L_0x013a
        L_0x0136:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x013a:
            return r8
        L_0x013b:
            r13 = move-exception
            r0 = r13
            r13 = r12
            goto L_0x016b
        L_0x013f:
            r13 = move-exception
            r0 = r13
            r13 = r12
        L_0x0142:
            r8 = r12
            r12 = r13
            r13 = r0
        L_0x0145:
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x014d }
            if (r0 == 0) goto L_0x0152
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r13)     // Catch:{ all -> 0x014d }
            goto L_0x0152
        L_0x014d:
            r13 = move-exception
            r0 = r13
            r13 = r12
            r12 = r8
            goto L_0x016b
        L_0x0152:
            java.lang.String r13 = r13.getMessage()     // Catch:{ all -> 0x014d }
            if (r12 == 0) goto L_0x0160
            r12.close()     // Catch:{ IOException -> 0x015c }
            goto L_0x0160
        L_0x015c:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x0160:
            if (r8 == 0) goto L_0x016a
            r8.close()     // Catch:{ IOException -> 0x0166 }
            goto L_0x016a
        L_0x0166:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x016a:
            return r13
        L_0x016b:
            r8 = r12
            r12 = r13
            r13 = r0
        L_0x016e:
            if (r12 == 0) goto L_0x0178
            r12.close()     // Catch:{ IOException -> 0x0174 }
            goto L_0x0178
        L_0x0174:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x0178:
            if (r8 == 0) goto L_0x0182
            r8.close()     // Catch:{ IOException -> 0x017e }
            goto L_0x0182
        L_0x017e:
            r12 = move-exception
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2, r12)
        L_0x0182:
            throw r13
        L_0x0183:
            java.lang.String r12 = "unzip srcFile or destDir is null "
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.m0.b(java.lang.String, java.lang.String):java.lang.String");
    }

    public static String a(File file) {
        try {
            if (file.isFile()) {
                file.delete();
                return "";
            } else if (!file.isDirectory()) {
                return "";
            } else {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    if (listFiles.length != 0) {
                        for (File a2 : listFiles) {
                            a(a2);
                        }
                        file.delete();
                        return "";
                    }
                }
                file.delete();
                return "";
            }
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public static List<String> a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    File file = new File(str + File.separator + "template_config.json");
                    if (file.isFile()) {
                        if (file.exists()) {
                            String e = e(file);
                            if (TextUtils.isEmpty(e)) {
                                return arrayList;
                            }
                            try {
                                JSONArray jSONArray = new JSONArray(e);
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                                    if (jSONObject != null) {
                                        if (str2.equals(jSONObject.optString("xml_type"))) {
                                            arrayList.add(str + File.separator + jSONObject.optString("name"));
                                            if (jSONObject.has("ext_template")) {
                                                jSONObject.put("folder_dir", str);
                                                arrayList.add(jSONObject.toString());
                                            }
                                        }
                                    }
                                }
                                return arrayList;
                            } catch (JSONException e2) {
                                o0.b("SameFileTool", e2.getMessage());
                                return arrayList;
                            }
                        }
                    }
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Exception e3) {
            o0.b("SameFileTool", e3.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0034 A[SYNTHETIC, Splitter:B:24:0x0034] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0041 A[SYNTHETIC, Splitter:B:30:0x0041] */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(byte[] r2, java.io.File r3) {
        /*
            r0 = 0
            java.io.File r1 = r3.getParentFile()     // Catch:{ Exception -> 0x0017 }
            if (r1 == 0) goto L_0x0019
            boolean r1 = r3.exists()     // Catch:{ Exception -> 0x0017 }
            if (r1 != 0) goto L_0x0019
            java.io.File r1 = r3.getParentFile()     // Catch:{ Exception -> 0x0017 }
            r1.mkdirs()     // Catch:{ Exception -> 0x0017 }
            goto L_0x0019
        L_0x0015:
            r2 = move-exception
            goto L_0x003e
        L_0x0017:
            r2 = move-exception
            goto L_0x002f
        L_0x0019:
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0017 }
            r1.<init>(r3)     // Catch:{ Exception -> 0x0017 }
            r1.write(r2)     // Catch:{ Exception -> 0x002d, all -> 0x002b }
            r1.close()     // Catch:{ IOException -> 0x0025 }
            goto L_0x0029
        L_0x0025:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0029:
            r2 = 1
            return r2
        L_0x002b:
            r2 = move-exception
            goto L_0x003f
        L_0x002d:
            r2 = move-exception
            r0 = r1
        L_0x002f:
            r2.printStackTrace()     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x003c
            r0.close()     // Catch:{ IOException -> 0x0038 }
            goto L_0x003c
        L_0x0038:
            r2 = move-exception
            r2.printStackTrace()
        L_0x003c:
            r2 = 0
            return r2
        L_0x003e:
            r1 = r0
        L_0x003f:
            if (r1 == 0) goto L_0x0049
            r1.close()     // Catch:{ IOException -> 0x0045 }
            goto L_0x0049
        L_0x0045:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0049:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.m0.a(byte[], java.io.File):boolean");
    }
}
