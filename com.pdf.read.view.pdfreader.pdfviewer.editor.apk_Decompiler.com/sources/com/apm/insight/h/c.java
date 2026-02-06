package com.apm.insight.h;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.apm.insight.a;
import com.apm.insight.l.f;
import com.google.firebase.sessions.settings.RemoteSettings;
import dalvik.system.BaseDexClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class c {
    static {
        new ArrayList();
    }

    public static String a(Context context, String str, File file) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String a = a(applicationInfo.sourceDir, str, file);
        if (a == null) {
            return null;
        }
        for (String a2 : applicationInfo.splitSourceDirs) {
            a = a(a2, str, file);
            if (a == null) {
                return null;
            }
        }
        try {
            ClassLoader classLoader = c.class.getClassLoader();
            while (!(classLoader instanceof BaseDexClassLoader) && classLoader.getParent() != null) {
                classLoader = classLoader.getParent();
            }
            if (!(classLoader instanceof BaseDexClassLoader)) {
                return a;
            }
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            Field declaredField2 = obj.getClass().getDeclaredField("nativeLibraryDirectories");
            declaredField2.setAccessible(true);
            for (String file2 : (String[]) declaredField2.get(obj)) {
                File file3 = new File(file2, System.mapLibraryName(str));
                if (file3.exists()) {
                    f.a(file3, file);
                    a.a(file.getAbsolutePath());
                    return null;
                }
            }
            return "not_found";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    private static String a(String str, String str2, File file) {
        InputStream inputStream;
        ZipFile zipFile;
        String message;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            zipFile = new ZipFile(new File(str), 1);
            try {
                StringBuilder sb = new StringBuilder("lib/");
                String str3 = Build.CPU_ABI;
                sb.append(str3);
                sb.append(RemoteSettings.FORWARD_SLASH_STRING);
                sb.append(System.mapLibraryName(str2));
                ZipEntry entry = zipFile.getEntry(sb.toString());
                if (entry == null) {
                    int indexOf = str3.indexOf(45);
                    StringBuilder sb2 = new StringBuilder("lib/");
                    if (indexOf <= 0) {
                        indexOf = str3.length();
                    }
                    sb2.append(str3.substring(0, indexOf));
                    sb2.append(RemoteSettings.FORWARD_SLASH_STRING);
                    sb2.append(System.mapLibraryName(str2));
                    String sb3 = sb2.toString();
                    ZipEntry entry2 = zipFile.getEntry(sb3);
                    if (entry2 == null) {
                        message = "Library entry not found:".concat(String.valueOf(sb3));
                        a.a((Closeable) null);
                        a.a((Closeable) null);
                        a.a(zipFile);
                        return message;
                    }
                    entry = entry2;
                }
                file.createNewFile();
                InputStream inputStream2 = zipFile.getInputStream(entry);
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    Throwable th2 = th;
                    inputStream = inputStream2;
                    th = th2;
                    try {
                        message = th.getMessage();
                        a.a((Closeable) fileOutputStream2);
                        a.a((Closeable) inputStream);
                        a.a(zipFile);
                        return message;
                    } catch (Throwable th3) {
                        a.a((Closeable) fileOutputStream2);
                        a.a((Closeable) inputStream);
                        a.a(zipFile);
                        throw th3;
                    }
                }
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = inputStream2.read(bArr);
                        if (read > 0) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            a.a(file.getAbsolutePath());
                            a.a((Closeable) fileOutputStream);
                            a.a((Closeable) inputStream2);
                            a.a(zipFile);
                            return null;
                        }
                    }
                } catch (Throwable th4) {
                    fileOutputStream2 = fileOutputStream;
                    inputStream = inputStream2;
                    th = th4;
                    message = th.getMessage();
                    a.a((Closeable) fileOutputStream2);
                    a.a((Closeable) inputStream);
                    a.a(zipFile);
                    return message;
                }
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
                message = th.getMessage();
                a.a((Closeable) fileOutputStream2);
                a.a((Closeable) inputStream);
                a.a(zipFile);
                return message;
            }
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            zipFile = null;
            message = th.getMessage();
            a.a((Closeable) fileOutputStream2);
            a.a((Closeable) inputStream);
            a.a(zipFile);
            return message;
        }
    }
}
