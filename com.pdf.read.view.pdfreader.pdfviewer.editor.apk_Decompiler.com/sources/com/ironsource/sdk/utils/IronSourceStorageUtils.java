package com.ironsource.sdk.utils;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.on;
import com.ironsource.q9;
import com.ironsource.vf;
import com.ironsource.vh;
import com.ironsource.vu;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.ArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class IronSourceStorageUtils {
    private static final String a = "supersonicads";

    /* renamed from: b  reason: collision with root package name */
    private static vu f5219b = null;
    private static boolean c = false;

    private static void a(Context context) {
        vu vuVar = f5219b;
        if (vuVar != null && vuVar.b()) {
            deleteCacheDirectories(context);
        }
        vu vuVar2 = f5219b;
        if (vuVar2 != null && vuVar2.c()) {
            deleteFilesDirectories(context);
        }
    }

    private static File b(Context context) {
        vf f = on.U().f();
        vu vuVar = f5219b;
        return (vuVar == null || !vuVar.d()) ? f.u(context) : f.e(context);
    }

    public static String buildAbsolutePathToDirInCache(String str, String str2) {
        return str2 == null ? str : C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(str), File.separator, str2);
    }

    public static JSONObject buildFilesMap(String str, String str2) {
        String name;
        File file = new File(str, str2);
        JSONObject jSONObject = new JSONObject();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                try {
                    Object c2 = c(file2);
                    if (c2 instanceof JSONArray) {
                        name = "files";
                    } else if (c2 instanceof JSONObject) {
                        name = file2.getName();
                    }
                    jSONObject.put(name, c(file2));
                } catch (JSONException e) {
                    q9.d().a((Throwable) e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }
        return jSONObject;
    }

    public static JSONObject buildFilesMapOfDirectory(vh vhVar, JSONObject jSONObject) throws Exception {
        String name;
        JSONObject buildFilesMapOfDirectory;
        if (vhVar == null || !vhVar.isDirectory()) {
            return new JSONObject();
        }
        File[] listFiles = vhVar.listFiles();
        if (listFiles == null) {
            return new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        for (File path : listFiles) {
            vh vhVar2 = new vh(path.getPath());
            if (vhVar2.isFile()) {
                name = vhVar2.getName();
                buildFilesMapOfDirectory = vhVar2.a();
                if (jSONObject.has(name)) {
                    buildFilesMapOfDirectory = SDKUtils.mergeJSONObjects(buildFilesMapOfDirectory, jSONObject.getJSONObject(name));
                }
            } else if (vhVar2.isDirectory()) {
                name = vhVar2.getName();
                buildFilesMapOfDirectory = buildFilesMapOfDirectory(vhVar2, jSONObject);
            }
            jSONObject2.put(name, buildFilesMapOfDirectory);
        }
        return jSONObject2;
    }

    private static File c(Context context) {
        vf f = on.U().f();
        vu vuVar = f5219b;
        return (vuVar == null || !vuVar.d()) ? f.x(context) : f.k(context);
    }

    public static void deleteCacheDirectories(Context context) {
        vf f = on.U().f();
        a(f.e(context));
        a(f.k(context));
    }

    public static synchronized boolean deleteFile(vh vhVar) {
        synchronized (IronSourceStorageUtils.class) {
            if (!vhVar.exists()) {
                return false;
            }
            boolean delete = vhVar.delete();
            return delete;
        }
    }

    public static void deleteFilesDirectories(Context context) {
        vf f = on.U().f();
        a(f.u(context));
        a(f.x(context));
    }

    public static synchronized boolean deleteFolder(String str) {
        boolean z;
        synchronized (IronSourceStorageUtils.class) {
            File file = new File(str);
            z = deleteFolderContentRecursive(file) && file.delete();
        }
        return z;
    }

    public static boolean deleteFolderContentRecursive(File file) {
        File[] listFiles = file.listFiles();
        boolean z = true;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    z &= deleteFolderContentRecursive(file2);
                }
                if (!file2.delete()) {
                    z = false;
                }
            }
        }
        return z;
    }

    public static void ensurePathSafety(File file, String str) throws Exception {
        vu vuVar = f5219b;
        if (vuVar == null || !vuVar.e()) {
            String canonicalPath = new File(str).getCanonicalPath();
            String canonicalPath2 = file.getCanonicalPath();
            if (!canonicalPath2.startsWith(canonicalPath)) {
                throw new Exception(d9.c.u.concat(canonicalPath2));
            }
        }
    }

    public static String getCachedFilesMap(String str, String str2) {
        JSONObject buildFilesMap = buildFilesMap(str, str2);
        try {
            buildFilesMap.put("path", str2);
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
        return buildFilesMap.toString();
    }

    public static String getDiskCacheDirPath(Context context) {
        File b2;
        if (!a() || !SDKUtils.isExternalStorageAvailable() || (b2 = b(context)) == null || !b2.canWrite()) {
            return c(context).getPath();
        }
        c = true;
        return b2.getPath();
    }

    public static ArrayList<vh> getFilesInFolderRecursive(vh vhVar) {
        if (vhVar == null || !vhVar.isDirectory()) {
            return new ArrayList<>();
        }
        ArrayList<vh> arrayList = new ArrayList<>();
        File[] listFiles = vhVar.listFiles();
        if (listFiles != null) {
            for (File path : listFiles) {
                vh vhVar2 = new vh(path.getPath());
                if (vhVar2.isDirectory()) {
                    arrayList.addAll(getFilesInFolderRecursive(vhVar2));
                }
                if (vhVar2.isFile()) {
                    arrayList.add(vhVar2);
                }
            }
        }
        return arrayList;
    }

    public static String getNetworkStorageDir(Context context) {
        File b2 = b(new File(getDiskCacheDirPath(context)));
        if (!b2.exists()) {
            b2.mkdir();
        }
        return b2.getPath();
    }

    public static long getTotalSizeOfDir(vh vhVar) {
        long totalSizeOfDir;
        long j = 0;
        if (vhVar != null && vhVar.isDirectory()) {
            File[] listFiles = vhVar.listFiles();
            if (listFiles == null) {
                return 0;
            }
            for (File path : listFiles) {
                vh vhVar2 = new vh(path.getPath());
                if (vhVar2.isFile()) {
                    totalSizeOfDir = vhVar2.length();
                } else if (vhVar2.isDirectory()) {
                    totalSizeOfDir = getTotalSizeOfDir(vhVar2);
                }
                j = totalSizeOfDir + j;
            }
        }
        return j;
    }

    public static void initializeCacheDirectory(@NotNull Context context, @NotNull vu vuVar) {
        f5219b = vuVar;
        a(context);
    }

    public static boolean isPathExist(String str, String str2) {
        return new File(str, str2).exists();
    }

    public static boolean isUxt() {
        return c;
    }

    public static String makeDir(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file.getPath();
        }
        return null;
    }

    public static String readFile(vh vhVar) throws Exception {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(vhVar));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
                sb.append(10);
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }

    public static boolean renameFile(String str, String str2) throws Exception {
        return new File(str).renameTo(new File(str2));
    }

    public static int saveFile(byte[] bArr, String str) throws Exception {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            byte[] bArr2 = new byte[102400];
            int i = 0;
            while (true) {
                int read = byteArrayInputStream.read(bArr2);
                if (read == -1) {
                    return i;
                }
                fileOutputStream.write(bArr2, 0, read);
                i += read;
            }
        } finally {
            fileOutputStream.close();
            byteArrayInputStream.close();
        }
    }

    private static void a(File file) {
        if (file != null) {
            deleteFolder(b(file).getPath());
        }
    }

    private static File b(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append(file.getAbsolutePath());
        String str = File.separator;
        return new File(C0810OooO0o.OooOO0O(sb, str, a, str));
    }

    private static Object c(File file) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (file.isFile()) {
                jSONArray.put(file.getName());
                return jSONArray;
            }
            for (File file2 : file.listFiles()) {
                if (file2.isDirectory()) {
                    jSONObject.put(file2.getName(), c(file2));
                } else {
                    jSONArray.put(file2.getName());
                    jSONObject.put("files", jSONArray);
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r0 = f5219b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean a() {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 > r1) goto L_0x0008
            return r2
        L_0x0008:
            com.ironsource.vu r0 = f5219b
            if (r0 == 0) goto L_0x0013
            boolean r0 = r0.a()
            if (r0 == 0) goto L_0x0013
            r2 = 1
        L_0x0013:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.utils.IronSourceStorageUtils.a():boolean");
    }
}
