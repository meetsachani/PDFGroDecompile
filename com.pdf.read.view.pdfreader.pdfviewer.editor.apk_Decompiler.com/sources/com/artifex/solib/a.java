package com.artifex.solib;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.UUID;
import oOOO0O0O.OooOO0O.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class a {
    private static SOSecureFS a;

    /* renamed from: b  reason: collision with root package name */
    private static String f3658b;

    public static int a(Object obj, byte[] bArr) {
        if (obj == null) {
            return -1;
        }
        SOSecureFS sOSecureFS = a;
        if (sOSecureFS != null) {
            return sOSecureFS.readFromFile(obj, bArr);
        }
        try {
            return ((FileInputStream) obj).read(bArr);
        } catch (IOException unused) {
            return -1;
        }
    }

    public static File b(Context context) {
        String str = f3658b;
        if (str == null) {
            return new File(Environment.getExternalStorageDirectory(), "Documents");
        }
        if (!b(str)) {
            c(f3658b);
        }
        return new File(f3658b);
    }

    public static String c(Context context) {
        SOSecureFS sOSecureFS = a;
        return sOSecureFS != null ? sOSecureFS.getTempPath() : context.getFilesDir().toString();
    }

    public static boolean d(Context context) {
        if (a != null) {
            return false;
        }
        boolean z = HISPj7KHQ7.HISPj7KHQ7(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (HISPj7KHQ7.HISPj7KHQ7(context, "android.permission.READ_EXTERNAL_STORAGE") != 0 || !z) {
            return false;
        }
        String externalStorageState = Environment.getExternalStorageState();
        return "mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState);
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        SOSecureFS sOSecureFS = a;
        if (sOSecureFS != null && sOSecureFS.isSecurePath(str)) {
            return a.deleteFile(str);
        }
        try {
            File file = new File(new File(str).getAbsolutePath());
            if (!file.exists()) {
                return true;
            }
            file.delete();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static Object f(String str) {
        if (str == null) {
            return null;
        }
        SOSecureFS sOSecureFS = a;
        if (sOSecureFS != null) {
            return sOSecureFS.getFileHandleForReading(str);
        }
        try {
            return new FileInputStream(str);
        } catch (FileNotFoundException | SecurityException unused) {
            return null;
        }
    }

    public static String g(String str) {
        if (str == null) {
            return "";
        }
        String[] split = str.split("\\.");
        return split.length <= 1 ? "" : split[split.length - 1].toLowerCase();
    }

    public static boolean h(String str) {
        return c(str, PdfSchema.DEFAULT_XPATH_ID) || c(str, "epub") || c(str, "svg") || c(str, "xps") || c(str, "fb2") || c(str, "cbz") || c(str, "xhtml");
    }

    private static boolean i(String str) {
        File file = new File(str);
        try {
            if (file.isDirectory()) {
                for (File path : file.listFiles()) {
                    i(path.getPath());
                }
            }
            file.delete();
            return true;
        } catch (SecurityException unused) {
            return false;
        } catch (NullPointerException unused2) {
            Log.e("FileUtils", "deleteRecursive() failed  [" + str + "]: Have storage permissions been granted");
            return false;
        }
    }

    public static long a(String str) {
        if (str == null) {
            return 0;
        }
        SOSecureFS sOSecureFS = a;
        return sOSecureFS != null ? sOSecureFS.getFileAttributes(str).lastModified : new File(str).lastModified();
    }

    public static String b(Context context, Uri uri) {
        StringBuilder sb;
        String str;
        String c = c(context, uri);
        if (g(c).equals("")) {
            c = C0810OooO0o.OooO0oo(c, ".", a(context, uri));
        }
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            try {
                String str2 = c(context) + "/shared/" + UUID.randomUUID();
                c(str2);
                String str3 = str2 + RemoteSettings.FORWARD_SLASH_STRING + c;
                if (b(str3)) {
                    e(str3);
                }
                SOSecureFS sOSecureFS = a;
                Object fileOutputStream = (sOSecureFS == null || !sOSecureFS.isSecurePath(str3)) ? new FileOutputStream(str3) : a.getFileHandleForWriting(str3);
                if (fileOutputStream == null) {
                    return "---";
                }
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = openInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    } else if (fileOutputStream instanceof FileOutputStream) {
                        ((FileOutputStream) fileOutputStream).write(bArr, 0, read);
                    } else {
                        a.writeToFile(fileOutputStream, Arrays.copyOf(bArr, read));
                    }
                }
                if (fileOutputStream instanceof FileOutputStream) {
                    ((FileOutputStream) fileOutputStream).close();
                    return str3;
                }
                a.closeFile(fileOutputStream);
                return str3;
            } catch (IOException e) {
                e = e;
                e.printStackTrace();
                sb = new StringBuilder();
                str = "---IOException ";
                sb.append(str);
                sb.append(e.getMessage());
                return sb.toString();
            } catch (SecurityException e2) {
                e = e2;
                e.printStackTrace();
                sb = new StringBuilder();
                str = "---SecurityException ";
                sb.append(str);
                sb.append(e.getMessage());
                return sb.toString();
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                sb = new StringBuilder();
                str = "---Exception ";
                sb.append(str);
                sb.append(e.getMessage());
                return sb.toString();
            }
        } catch (Exception unused) {
            return "---fileOpen";
        }
    }

    private static String c(Context context, Uri uri) {
        String scheme = uri.getScheme();
        String path = uri.getPath();
        String uri2 = uri.toString();
        if (scheme != null) {
            String str = "content";
            if (scheme.equalsIgnoreCase(str)) {
                String str2 = null;
                try {
                    Cursor query = context.getContentResolver().query(uri, new String[]{"_display_name"}, (String) null, (String[]) null, (String) null);
                    if (query != null && query.moveToFirst()) {
                        str2 = query.getString(query.getColumnIndex("_display_name"));
                        query.close();
                    }
                } catch (Exception unused) {
                }
                if (str2 != null) {
                    return str2;
                }
                if (uri2.contains("attachment") || uri2.contains("mail")) {
                    str = "attachment";
                }
                String a2 = a(context, uri);
                return (a2 == null || a2.length() <= 0) ? str : C0810OooO0o.OooO0oo(str, ".", a2);
            }
        }
        return path != null ? new File(path).getName() : "file";
    }

    public static boolean d(String str) {
        if (str == null) {
            return false;
        }
        SOSecureFS sOSecureFS = a;
        return (sOSecureFS == null || !sOSecureFS.isSecurePath(str)) ? i(str) : a.recursivelyRemoveDirectory(str);
    }

    public static String a(Context context, Uri uri) {
        return a(context, uri, (String) null);
    }

    public static String a(Context context, Uri uri, String str) {
        String scheme = uri.getScheme();
        if (scheme != null && scheme.equalsIgnoreCase("content")) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String type = context.getContentResolver().getType(uri);
            if (type != null) {
                str = type;
            }
            String extensionFromMimeType = singleton.getExtensionFromMimeType(str);
            if (extensionFromMimeType != null) {
                return extensionFromMimeType;
            }
        }
        return a(uri);
    }

    public static String a(Context context, String str) throws IOException {
        String c = c(context);
        if (b(c) || c(c)) {
            String OooO0oO = C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(c), File.separator, str);
            if (b(OooO0oO)) {
                e(OooO0oO);
            }
            Object fileHandleForWriting = a.getFileHandleForWriting(OooO0oO);
            if (fileHandleForWriting != null) {
                try {
                    InputStream open = context.getAssets().open(str);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = open.read(bArr);
                            if (read > 0) {
                                a.writeToFile(fileHandleForWriting, Arrays.copyOf(bArr, read));
                            } else {
                                a.closeFile(fileHandleForWriting);
                                open.close();
                                return OooO0oO;
                            }
                        }
                    } catch (Throwable th) {
                        open.close();
                        throw th;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    return null;
                }
            } else {
                throw new IOException();
            }
        } else {
            throw new IOException();
        }
    }

    public static String b(Context context, String str) {
        FileOutputStream fileOutputStream;
        if (a != null) {
            try {
                return a(context, str);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            File file = new File(context.getExternalCacheDir(), str);
            try {
                InputStream open = context.getAssets().open(str);
                try {
                    fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = open.read(bArr);
                        if (read > 0) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            fileOutputStream.close();
                            open.close();
                            return file.getAbsolutePath();
                        }
                    }
                } catch (Throwable th) {
                    open.close();
                    throw th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }

    public static String c(Context context, String str) {
        try {
            InputStream open = context.getAssets().open(str);
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            return new String(bArr, C.UTF8_NAME);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean b(String str) {
        if (str == null) {
            return false;
        }
        SOSecureFS sOSecureFS = a;
        return sOSecureFS != null ? sOSecureFS.fileExists(str) : new File(str).exists();
    }

    public static boolean c(String str) {
        if (str == null) {
            return false;
        }
        SOSecureFS sOSecureFS = a;
        if (sOSecureFS != null && sOSecureFS.isSecurePath(str)) {
            return a.createDirectory(str);
        }
        try {
            return new File(str).mkdirs();
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static boolean b(String str, String str2) {
        if (!b(str)) {
            return false;
        }
        boolean b2 = b(str2);
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str2, "xxx");
        if (b(OyIbF7L6XB)) {
            return false;
        }
        if (b2 && !a(str2, OyIbF7L6XB)) {
            return false;
        }
        if (!a(str, str2, true)) {
            if (b2) {
                a(OyIbF7L6XB, str2);
            }
            return false;
        }
        e(OyIbF7L6XB);
        return true;
    }

    public static boolean c(String str, String str2) {
        String lowerCase = str.toLowerCase();
        return lowerCase.endsWith("." + str2);
    }

    private static String a(Uri uri) {
        String name = new File(uri.getPath()).getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf > 0) {
            return name.substring(lastIndexOf + 1);
        }
        return null;
    }

    public static void a(Context context) {
        String str;
        try {
            SOSecureFS a2 = k.a();
            a = a2;
            if (a2 == null) {
                throw new ClassNotFoundException();
            }
        } catch (ExceptionInInitializerError unused) {
            str = "init() experienced unexpected exception [ExceptionInInitializerError]";
            Log.e("FileUtils", str);
        } catch (LinkageError unused2) {
            str = "init() experienced unexpected exception [LinkageError]";
            Log.e("FileUtils", str);
        } catch (SecurityException unused3) {
            str = "init() experienced unexpected exception [SecurityException]";
            Log.e("FileUtils", str);
        } catch (ClassNotFoundException unused4) {
            Log.i("FileUtils", "SecureFS implementation unavailable");
        }
    }

    /* JADX WARNING: type inference failed for: r5v1, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r5v2 */
    /* JADX WARNING: type inference failed for: r5v3, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r5v5 */
    /* JADX WARNING: type inference failed for: r5v6 */
    /* JADX WARNING: type inference failed for: r5v7 */
    /* JADX WARNING: type inference failed for: r5v9, types: [java.io.OutputStream, java.io.BufferedOutputStream] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0043 A[Catch:{ FileNotFoundException | IOException -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0048 A[Catch:{ FileNotFoundException | IOException -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x004f A[Catch:{ FileNotFoundException | IOException -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0054 A[Catch:{ FileNotFoundException | IOException -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(java.io.File r5, java.io.File r6) {
        /*
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = 0
            r2 = 0
            byte[] r0 = new byte[r0]     // Catch:{ Exception -> 0x004c, all -> 0x003e }
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x004c, all -> 0x003e }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ Exception -> 0x004c, all -> 0x003e }
            r4.<init>(r5)     // Catch:{ Exception -> 0x004c, all -> 0x003e }
            r3.<init>(r4)     // Catch:{ Exception -> 0x004c, all -> 0x003e }
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch:{ Exception -> 0x003b, all -> 0x0036 }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x003b, all -> 0x0036 }
            r4.<init>(r6, r1)     // Catch:{ Exception -> 0x003b, all -> 0x0036 }
            r5.<init>(r4)     // Catch:{ Exception -> 0x003b, all -> 0x0036 }
            r6 = r1
        L_0x001c:
            r2 = -1
            if (r6 == r2) goto L_0x002e
            int r6 = r3.read(r0)     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            if (r6 <= 0) goto L_0x001c
            r5.write(r0, r1, r6)     // Catch:{ Exception -> 0x002c, all -> 0x0029 }
            goto L_0x001c
        L_0x0029:
            r6 = move-exception
            r2 = r5
            goto L_0x0038
        L_0x002c:
            r2 = r5
            goto L_0x003b
        L_0x002e:
            r3.close()     // Catch:{ FileNotFoundException | IOException -> 0x0057 }
            r5.close()     // Catch:{ FileNotFoundException | IOException -> 0x0057 }
            r1 = 1
            goto L_0x0057
        L_0x0036:
            r5 = move-exception
            r6 = r5
        L_0x0038:
            r5 = r2
            r2 = r3
            goto L_0x0041
        L_0x003b:
            r5 = r2
            r2 = r3
            goto L_0x004d
        L_0x003e:
            r5 = move-exception
            r6 = r5
            r5 = r2
        L_0x0041:
            if (r2 == 0) goto L_0x0046
            r2.close()     // Catch:{ FileNotFoundException | IOException -> 0x0057 }
        L_0x0046:
            if (r5 == 0) goto L_0x004b
            r5.close()     // Catch:{ FileNotFoundException | IOException -> 0x0057 }
        L_0x004b:
            throw r6     // Catch:{ FileNotFoundException | IOException -> 0x0057 }
        L_0x004c:
            r5 = r2
        L_0x004d:
            if (r2 == 0) goto L_0x0052
            r2.close()     // Catch:{ FileNotFoundException | IOException -> 0x0057 }
        L_0x0052:
            if (r5 == 0) goto L_0x0057
            r5.close()     // Catch:{ FileNotFoundException | IOException -> 0x0057 }
        L_0x0057:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.solib.a.a(java.io.File, java.io.File):boolean");
    }

    public static boolean a(Object obj) {
        SOSecureFS sOSecureFS = a;
        if (sOSecureFS != null) {
            return sOSecureFS.closeFile(obj);
        }
        if (obj != null) {
            try {
                ((FileInputStream) obj).close();
            } catch (IOException unused) {
                return false;
            }
        }
        return obj != null;
    }

    public static boolean a(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        SOSecureFS sOSecureFS = a;
        return sOSecureFS != null ? sOSecureFS.renameFile(str, str2) : new File(str).renameTo(new File(str2));
    }

    public static boolean a(String str, String str2, boolean z) {
        if (str == null || str2 == null) {
            return false;
        }
        SOSecureFS sOSecureFS = a;
        if (sOSecureFS == null || (!sOSecureFS.isSecurePath(str) && !a.isSecurePath(str2))) {
            File file = new File(str2);
            File file2 = new File(str);
            if (!z && file.exists()) {
                return false;
            }
            if (!z || !file.exists() || e(str2)) {
                return a(file2, file);
            }
            return false;
        }
        if (!a.isSecurePath(str2)) {
            File file3 = new File(str2);
            if (!z && file3.exists()) {
                return false;
            }
            if (z && file3.exists() && !e(str2)) {
                return false;
            }
        } else if (!z && a.fileExists(str2)) {
            return false;
        } else {
            if (z && a.fileExists(str2) && !a.deleteFile(str2)) {
                return false;
            }
        }
        return a.copyFile(str, str2);
    }
}
