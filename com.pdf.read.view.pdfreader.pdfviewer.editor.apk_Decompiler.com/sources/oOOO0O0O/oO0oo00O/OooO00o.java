package oOOO0O0O.oO0OO00O;

import android.webkit.URLUtil;
import com.vungle.ads.AssetFailedToDeleteError;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import oOOO0O0O.o0oooOoO.C7044OooO0o;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO00o {
    @NotNull
    public static final OooO00o INSTANCE = new OooO00o();
    private static final String TAG = OooO00o.class.getSimpleName();
    @NotNull
    private static final List<Class<?>> allowedClasses = OooOO0O.o00Ooo(LinkedHashSet.class, HashSet.class, HashMap.class, ArrayList.class, File.class);
    @NotNull
    private static OyIbF7L6XB objectInputStreamProvider = new C7044OooO0o(5);

    private OooO00o() {
    }

    public static final void delete(@Nullable File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        deleteContents(file);
                    }
                    if (!file.delete()) {
                        C7754OooO0oo oooO0oo = OooO.Companion;
                        String str = TAG;
                        C8255OooO0o0.OooOO0o(str, "TAG");
                        oooO0oo.d(str, "Failed to delete file: " + file);
                    }
                }
            } catch (Exception e) {
                C7754OooO0oo oooO0oo2 = OooO.Companion;
                String str2 = TAG;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                oooO0oo2.e(str2, "Failed to delete file: " + e.getLocalizedMessage());
            }
        }
    }

    public static final void deleteAndLogIfFailed(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "file");
        try {
            Files.delete(file.toPath());
        } catch (Exception e) {
            new AssetFailedToDeleteError("Failed to delete " + file.getName() + " with error :" + e.getMessage()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    public static final void deleteContents(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "folder");
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File delete : listFiles) {
                delete(delete);
            }
        }
    }

    public static /* synthetic */ void getAllowedClasses$vungle_ads_release$annotations() {
    }

    private final String getIndentString(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("|  ");
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }

    public static /* synthetic */ String guessFileName$default(OooO00o oooO00o, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return oooO00o.guessFileName(str, str2);
    }

    /* access modifiers changed from: private */
    /* renamed from: objectInputStreamProvider$lambda-0  reason: not valid java name */
    public static final ObjectInputStream m4414objectInputStreamProvider$lambda0(InputStream inputStream) {
        return new OooOOO(inputStream, allowedClasses);
    }

    public static final void printDirectoryTree(@Nullable File file) {
    }

    private final void printFile(File file, int i, StringBuilder sb) {
        sb.append(getIndentString(i));
        sb.append("+--");
        sb.append(file.getName());
        sb.append(10);
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:31:0x005c=Splitter:B:31:0x005c, B:34:0x007f=Splitter:B:34:0x007f} */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> T readSerializable(@org.jetbrains.annotations.NotNull java.io.File r8) {
        /*
            java.lang.String r0 = "TAG"
            java.lang.String r1 = "IOException: "
            java.lang.String r2 = "ClassNotFoundException: "
            java.lang.String r3 = "cannot read serializable "
            java.lang.String r4 = "file"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r4)
            boolean r4 = r8.exists()
            r5 = 0
            if (r4 != 0) goto L_0x0015
            return r5
        L_0x0015:
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0058, ClassNotFoundException -> 0x0054, Exception -> 0x0050, all -> 0x004c }
            r4.<init>(r8)     // Catch:{ IOException -> 0x0058, ClassNotFoundException -> 0x0054, Exception -> 0x0050, all -> 0x004c }
            oOOO0O0O.oO0OO00O.OyIbF7L6XB r6 = objectInputStreamProvider     // Catch:{ IOException -> 0x004a, ClassNotFoundException -> 0x0048, Exception -> 0x0046, all -> 0x0043 }
            oOOO0O0O.o0oooOoO.OooO0o r6 = (oOOO0O0O.o0oooOoO.C7044OooO0o) r6     // Catch:{ IOException -> 0x004a, ClassNotFoundException -> 0x0048, Exception -> 0x0046, all -> 0x0043 }
            r6.getClass()     // Catch:{ IOException -> 0x004a, ClassNotFoundException -> 0x0048, Exception -> 0x0046, all -> 0x0043 }
            java.io.ObjectInputStream r6 = m4414objectInputStreamProvider$lambda0(r4)     // Catch:{ IOException -> 0x004a, ClassNotFoundException -> 0x0048, Exception -> 0x0046, all -> 0x0043 }
            java.lang.Object r8 = r6.readObject()     // Catch:{ IOException -> 0x003a, ClassNotFoundException -> 0x0038, Exception -> 0x0036 }
            oOOO0O0O.oO0OO00O.OooO00o r0 = INSTANCE
            r0.closeQuietly(r6)
            r0.closeQuietly(r4)
            return r8
        L_0x0032:
            r8 = move-exception
            r5 = r6
            goto L_0x00b9
        L_0x0036:
            r1 = move-exception
            goto L_0x005c
        L_0x0038:
            r1 = move-exception
            goto L_0x007f
        L_0x003a:
            r2 = move-exception
            goto L_0x009a
        L_0x003d:
            r6 = r5
            goto L_0x005c
        L_0x003f:
            r6 = r5
            goto L_0x007f
        L_0x0041:
            r6 = r5
            goto L_0x009a
        L_0x0043:
            r8 = move-exception
            goto L_0x00b9
        L_0x0046:
            r1 = move-exception
            goto L_0x003d
        L_0x0048:
            r1 = move-exception
            goto L_0x003f
        L_0x004a:
            r2 = move-exception
            goto L_0x0041
        L_0x004c:
            r8 = move-exception
            r4 = r5
            goto L_0x00b9
        L_0x0050:
            r1 = move-exception
            r4 = r5
            r6 = r4
            goto L_0x005c
        L_0x0054:
            r1 = move-exception
            r4 = r5
            r6 = r4
            goto L_0x007f
        L_0x0058:
            r2 = move-exception
            r4 = r5
            r6 = r4
            goto L_0x009a
        L_0x005c:
            oOOO0O0O.oO0OO00O.OooO0oo r2 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0032 }
            java.lang.String r7 = TAG     // Catch:{ all -> 0x0032 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r0)     // Catch:{ all -> 0x0032 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0032 }
            r0.<init>(r3)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = r1.getMessage()     // Catch:{ all -> 0x0032 }
            r0.append(r1)     // Catch:{ all -> 0x0032 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0032 }
            r2.e(r7, r0)     // Catch:{ all -> 0x0032 }
        L_0x0076:
            oOOO0O0O.oO0OO00O.OooO00o r0 = INSTANCE
            r0.closeQuietly(r6)
            r0.closeQuietly(r4)
            goto L_0x00b5
        L_0x007f:
            oOOO0O0O.oO0OO00O.OooO0oo r3 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0032 }
            java.lang.String r7 = TAG     // Catch:{ all -> 0x0032 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r0)     // Catch:{ all -> 0x0032 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0032 }
            r0.<init>(r2)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = r1.getMessage()     // Catch:{ all -> 0x0032 }
            r0.append(r1)     // Catch:{ all -> 0x0032 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0032 }
            r3.e(r7, r0)     // Catch:{ all -> 0x0032 }
            goto L_0x0076
        L_0x009a:
            oOOO0O0O.oO0OO00O.OooO0oo r3 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0032 }
            java.lang.String r7 = TAG     // Catch:{ all -> 0x0032 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r0)     // Catch:{ all -> 0x0032 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0032 }
            r0.<init>(r1)     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = r2.getMessage()     // Catch:{ all -> 0x0032 }
            r0.append(r1)     // Catch:{ all -> 0x0032 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0032 }
            r3.e(r7, r0)     // Catch:{ all -> 0x0032 }
            goto L_0x0076
        L_0x00b5:
            delete(r8)     // Catch:{ IOException -> 0x00b8 }
        L_0x00b8:
            return r5
        L_0x00b9:
            oOOO0O0O.oO0OO00O.OooO00o r0 = INSTANCE
            r0.closeQuietly(r5)
            r0.closeQuietly(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OO00O.OooO00o.readSerializable(java.io.File):java.lang.Object");
    }

    public static final void writeSerializable(@NotNull File file, @Nullable Serializable serializable) {
        OutputStream outputStream;
        ObjectOutputStream objectOutputStream;
        C8255OooO0o0.OooOOO0(file, "file");
        if (file.exists()) {
            deleteAndLogIfFailed(file);
        }
        if (serializable != null) {
            ObjectOutputStream objectOutputStream2 = null;
            try {
                outputStream = new FileOutputStream(file);
                try {
                    objectOutputStream = new ObjectOutputStream(outputStream);
                } catch (IOException e) {
                    e = e;
                    objectOutputStream = null;
                    objectOutputStream2 = outputStream;
                    try {
                        C7754OooO0oo oooO0oo = OooO.Companion;
                        String str = TAG;
                        C8255OooO0o0.OooOO0o(str, "TAG");
                        oooO0oo.e(str, String.valueOf(e.getMessage()));
                        OooO00o oooO00o = INSTANCE;
                        oooO00o.closeQuietly(objectOutputStream);
                        oooO00o.closeQuietly(objectOutputStream2);
                    } catch (Throwable th) {
                        th = th;
                        outputStream = objectOutputStream2;
                        objectOutputStream2 = objectOutputStream;
                        OooO00o oooO00o2 = INSTANCE;
                        oooO00o2.closeQuietly(objectOutputStream2);
                        oooO00o2.closeQuietly(outputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    OooO00o oooO00o22 = INSTANCE;
                    oooO00o22.closeQuietly(objectOutputStream2);
                    oooO00o22.closeQuietly(outputStream);
                    throw th;
                }
                try {
                    objectOutputStream.writeObject(serializable);
                    objectOutputStream.reset();
                    OooO00o oooO00o3 = INSTANCE;
                    oooO00o3.closeQuietly(objectOutputStream);
                    oooO00o3.closeQuietly(outputStream);
                } catch (IOException e2) {
                    e = e2;
                    objectOutputStream2 = outputStream;
                    C7754OooO0oo oooO0oo2 = OooO.Companion;
                    String str2 = TAG;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    oooO0oo2.e(str2, String.valueOf(e.getMessage()));
                    OooO00o oooO00o4 = INSTANCE;
                    oooO00o4.closeQuietly(objectOutputStream);
                    oooO00o4.closeQuietly(objectOutputStream2);
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream2 = objectOutputStream;
                    OooO00o oooO00o222 = INSTANCE;
                    oooO00o222.closeQuietly(objectOutputStream2);
                    oooO00o222.closeQuietly(outputStream);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                objectOutputStream = null;
                C7754OooO0oo oooO0oo22 = OooO.Companion;
                String str22 = TAG;
                C8255OooO0o0.OooOO0o(str22, "TAG");
                oooO0oo22.e(str22, String.valueOf(e.getMessage()));
                OooO00o oooO00o42 = INSTANCE;
                oooO00o42.closeQuietly(objectOutputStream);
                oooO00o42.closeQuietly(objectOutputStream2);
            } catch (Throwable th4) {
                th = th4;
                outputStream = null;
                OooO00o oooO00o2222 = INSTANCE;
                oooO00o2222.closeQuietly(objectOutputStream2);
                oooO00o2222.closeQuietly(outputStream);
                throw th;
            }
        }
    }

    public final void closeQuietly(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @NotNull
    public final List<Class<?>> getAllowedClasses$vungle_ads_release() {
        return allowedClasses;
    }

    @NotNull
    public final OyIbF7L6XB getObjectInputStreamProvider() {
        return objectInputStreamProvider;
    }

    @NotNull
    public final String guessFileName(@NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        String guessFileName = URLUtil.guessFileName(str, (String) null, str2);
        C8255OooO0o0.OooOO0o(guessFileName, "guessFileName(url, null, ext)");
        return guessFileName;
    }

    public final boolean isValidUrl(@Nullable String str) {
        return (str == null || str.length() == 0 || HttpUrl.Companion.parse(str) == null) ? false : true;
    }

    @Nullable
    public final String readString(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "file");
        if (!file.exists()) {
            return null;
        }
        try {
            return OyIbF7L6XB.Oooo0O0(file);
        } catch (IOException e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            String str = TAG;
            C8255OooO0o0.OooOO0o(str, "TAG");
            oooO0oo.e(str, "IOException: " + e.getMessage());
            return null;
        } catch (Exception e2) {
            C7754OooO0oo oooO0oo2 = OooO.Companion;
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            oooO0oo2.e(str2, "cannot read string " + e2.getMessage());
            return null;
        }
    }

    public final void setObjectInputStreamProvider(@NotNull OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "<set-?>");
        objectInputStreamProvider = oyIbF7L6XB;
    }

    public final long size(@Nullable File file) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            if (!(listFiles.length == 0)) {
                for (File size : listFiles) {
                    j += size(size);
                }
            }
        }
        return j;
    }

    public final void writeString(@NotNull File file, @Nullable String str) {
        C8255OooO0o0.OooOOO0(file, "file");
        if (str != null) {
            try {
                OyIbF7L6XB.Oooo0o0(file, str, eyd3OXAZgV.HISPj7KHQ7);
            } catch (IOException e) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                String str2 = TAG;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                oooO0oo.e(str2, String.valueOf(e.getMessage()));
            }
        }
    }

    private final void printDirectoryTree(File file, int i, StringBuilder sb) {
        if (file != null) {
            if (file.isDirectory()) {
                sb.append(getIndentString(i));
                sb.append("+--");
                sb.append(file.getName());
                sb.append("/\n");
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        if (file2.isDirectory()) {
                            printDirectoryTree(file2, i + 1, sb);
                        } else {
                            printFile(file2, i + 1, sb);
                        }
                    }
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("folder is not a Directory".toString());
        }
    }
}
