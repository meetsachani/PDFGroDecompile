package oOOO0O0O.oO0OO00O;

import com.vungle.ads.internal.util.UnzipUtility$ZipSecurityException;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OO00O.OooOOo  reason: case insensitive filesystem */
public final class C7757OooOOo {
    private static final int BUFFER_SIZE = 4096;
    @NotNull
    public static final C7757OooOOo INSTANCE = new C7757OooOOo();
    private static final String TAG = C7757OooOOo.class.getCanonicalName();

    private C7757OooOOo() {
    }

    public static /* synthetic */ List unzip$default(C7757OooOOo oooOOo, String str, String str2, C7758OooOOo0 oooOOo0, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            oooOOo0 = null;
        }
        return oooOOo.unzip(str, str2, oooOOo0);
    }

    private final String validateFilename(String str, String str2) throws IOException {
        String canonicalPath = new File(str).getCanonicalPath();
        String canonicalPath2 = new File(str2).getCanonicalPath();
        C8255OooO0o0.OooOO0o(canonicalPath, "canonicalPath");
        C8255OooO0o0.OooOO0o(canonicalPath2, "canonicalID");
        if (C8337OooOOo0.o0ooOOo(canonicalPath, canonicalPath2, false)) {
            return canonicalPath;
        }
        C7754OooO0oo oooO0oo = OooO.Companion;
        String str3 = TAG;
        C8255OooO0o0.OooOO0o(str3, "TAG");
        oooO0oo.e(str3, "File is outside extraction target directory.");
        throw new UnzipUtility$ZipSecurityException("File is outside extraction target directory.");
    }

    public final void extractFile(@NotNull InputStream inputStream, @Nullable String str) throws IOException {
        BufferedOutputStream bufferedOutputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        C8255OooO0o0.OooOOO0(inputStream, "zipIn");
        File file = new File(str);
        OooO00o.delete(file);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            fileOutputStream = new FileOutputStream(str);
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
                OooO00o oooO00o = OooO00o.INSTANCE;
                oooO00o.closeQuietly(inputStream);
                oooO00o.closeQuietly(bufferedOutputStream);
                oooO00o.closeQuietly(fileOutputStream);
                throw th;
            }
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        bufferedOutputStream.write(bArr, 0, read);
                    } else {
                        OooO00o oooO00o2 = OooO00o.INSTANCE;
                        oooO00o2.closeQuietly(inputStream);
                        oooO00o2.closeQuietly(bufferedOutputStream);
                        oooO00o2.closeQuietly(fileOutputStream);
                        return;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                OooO00o oooO00o3 = OooO00o.INSTANCE;
                oooO00o3.closeQuietly(inputStream);
                oooO00o3.closeQuietly(bufferedOutputStream);
                oooO00o3.closeQuietly(fileOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            fileOutputStream = null;
            th = th4;
            bufferedOutputStream = null;
            OooO00o oooO00o32 = OooO00o.INSTANCE;
            oooO00o32.closeQuietly(inputStream);
            oooO00o32.closeQuietly(bufferedOutputStream);
            oooO00o32.closeQuietly(fileOutputStream);
            throw th;
        }
    }

    @NotNull
    public final List<File> unzip(@Nullable String str, @NotNull String str2) throws IOException {
        C8255OooO0o0.OooOOO0(str2, "destDirectory");
        return unzip$default(this, str, str2, (C7758OooOOo0) null, 4, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x009d A[SYNTHETIC, Splitter:B:36:0x009d] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.io.File> unzip(@org.jetbrains.annotations.Nullable java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.Nullable oOOO0O0O.oO0OO00O.C7758OooOOo0 r8) throws java.io.IOException {
        /*
            r5 = this;
            java.lang.String r0 = "destDirectory"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            if (r6 == 0) goto L_0x00a9
            int r0 = r6.length()
            if (r0 == 0) goto L_0x00a9
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            boolean r6 = r0.exists()
            if (r6 == 0) goto L_0x00a1
            java.io.File r6 = new java.io.File
            r6.<init>(r7)
            boolean r1 = r6.exists()
            if (r1 != 0) goto L_0x0026
            r6.mkdirs()
        L_0x0026:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r1 = 0
            java.util.zip.ZipFile r2 = new java.util.zip.ZipFile     // Catch:{ all -> 0x009a }
            r2.<init>(r0)     // Catch:{ all -> 0x009a }
            java.util.Enumeration r0 = r2.entries()     // Catch:{ all -> 0x007f }
        L_0x0035:
            boolean r1 = r0.hasMoreElements()     // Catch:{ all -> 0x007f }
            if (r1 == 0) goto L_0x0096
            java.lang.Object r1 = r0.nextElement()     // Catch:{ all -> 0x007f }
            java.util.zip.ZipEntry r1 = (java.util.zip.ZipEntry) r1     // Catch:{ all -> 0x007f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x007f }
            r3.<init>()     // Catch:{ all -> 0x007f }
            r3.append(r7)     // Catch:{ all -> 0x007f }
            java.lang.String r4 = java.io.File.separator     // Catch:{ all -> 0x007f }
            r3.append(r4)     // Catch:{ all -> 0x007f }
            java.lang.String r4 = r1.getName()     // Catch:{ all -> 0x007f }
            r3.append(r4)     // Catch:{ all -> 0x007f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x007f }
            if (r8 == 0) goto L_0x0067
            r4 = r8
            oOOO0O0O.oOo00o0o.BsUTWEAMAI r4 = (oOOO0O0O.oOo00o0o.C9883BsUTWEAMAI) r4     // Catch:{ all -> 0x007f }
            boolean r4 = r4.matches(r3)     // Catch:{ all -> 0x007f }
            if (r4 == 0) goto L_0x0035
            goto L_0x0067
        L_0x0065:
            r1 = r2
            goto L_0x009b
        L_0x0067:
            r5.validateFilename(r3, r7)     // Catch:{ all -> 0x007f }
            boolean r4 = r1.isDirectory()     // Catch:{ all -> 0x007f }
            if (r4 == 0) goto L_0x0081
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x007f }
            r1.<init>(r3)     // Catch:{ all -> 0x007f }
            boolean r3 = r1.exists()     // Catch:{ all -> 0x007f }
            if (r3 != 0) goto L_0x0035
            r1.mkdirs()     // Catch:{ all -> 0x007f }
            goto L_0x0035
        L_0x007f:
            r6 = move-exception
            goto L_0x0065
        L_0x0081:
            java.io.InputStream r1 = r2.getInputStream(r1)     // Catch:{ all -> 0x007f }
            java.lang.String r4 = "zipFile.getInputStream(entry)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r4)     // Catch:{ all -> 0x007f }
            r5.extractFile(r1, r3)     // Catch:{ all -> 0x007f }
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x007f }
            r1.<init>(r3)     // Catch:{ all -> 0x007f }
            r6.add(r1)     // Catch:{ all -> 0x007f }
            goto L_0x0035
        L_0x0096:
            r2.close()     // Catch:{ IOException -> 0x0099 }
        L_0x0099:
            return r6
        L_0x009a:
            r6 = move-exception
        L_0x009b:
            if (r1 == 0) goto L_0x00a0
            r1.close()     // Catch:{ IOException -> 0x00a0 }
        L_0x00a0:
            throw r6
        L_0x00a1:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r7 = "File does not exist"
            r6.<init>(r7)
            throw r6
        L_0x00a9:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r7 = "Path is empty"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OO00O.C7757OooOOo.unzip(java.lang.String, java.lang.String, oOOO0O0O.oO0OO00O.OooOOo0):java.util.List");
    }
}
