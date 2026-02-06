package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooo0.C3428DxDJysLV5r;

public class m {
    private final String a = "FileManager";

    /* renamed from: b  reason: collision with root package name */
    private final k f3513b;
    private final o c;
    private final Object d = new Object();
    private final Set e = new HashSet();
    private final boolean f;

    public m(k kVar) {
        this.f3513b = kVar;
        this.c = kVar.O();
        this.f = ((Boolean) kVar.a(l4.R0)).booleanValue();
    }

    private boolean e(File file) {
        if (file == null) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            try {
                if (this.e.contains(absolutePath)) {
                    return false;
                }
                d(file);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean g(File file) {
        if (o.a()) {
            o oVar = this.c;
            oVar.a("FileManager", "Removing file " + file.getName() + " from filesystem...");
        }
        try {
            d(file);
            boolean delete = file.delete();
            if (!delete) {
                HashMap<String, String> hashMap = CollectionUtils.hashMap("path", file.getAbsolutePath());
                hashMap.put("details", b(file));
                this.f3513b.E().a(y1.v0, "removeFile", (Map) hashMap);
            }
            h(file);
            return delete;
        } catch (Throwable th) {
            h(file);
            throw th;
        }
    }

    private void h(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            try {
                if (!this.e.remove(absolutePath)) {
                    this.f3513b.E().a(y1.v0, "unlockFile", (Map) CollectionUtils.hashMap("path", absolutePath));
                }
                this.d.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public File a(String str, Context context) {
        return a(str, true, context);
    }

    public void b(Context context) {
        if (this.f3513b.E0()) {
            if (o.a()) {
                this.c.a("FileManager", "Compacting cache...");
            }
            a(a(context), context);
        }
    }

    public void c(b bVar, Context context) {
        this.f3513b.q0().a((w4) new f6(this.f3513b, false, "removeCachedResourcesForAd", new C3428DxDJysLV5r(this, bVar, context, 0)), r5.b.CACHING);
    }

    public void d(b bVar, Context context) {
        this.f3513b.q0().a((w4) new f6(this.f3513b, false, "removeCachedVideoResourceForAd", new C3428DxDJysLV5r(this, bVar, context, 1)), r5.b.CACHING);
    }

    public String f(File file) {
        FileInputStream fileInputStream;
        if (file == null) {
            return null;
        }
        if (o.a()) {
            this.c.a("FileManager", "Reading resource from filesystem: " + file.getName());
        }
        boolean z = true;
        boolean z2 = false;
        try {
            fileInputStream = new FileInputStream(file);
            d(file);
            String a2 = a((InputStream) fileInputStream);
            if (a2 == null) {
                z2 = true;
            }
            fileInputStream.close();
            if (z2 && ((Boolean) this.f3513b.a(l4.J0)).booleanValue()) {
                a(file, "removeFileAfterReadFail");
            }
            h(file);
            return a2;
        } catch (FileNotFoundException e2) {
            z = z2;
            if (o.a()) {
                this.c.d("FileManager", "File not found. " + e2);
            }
            this.c.a("FileManager", (Throwable) e2);
            this.f3513b.E().a("FileManager", "readFileNotFound", (Throwable) e2);
            if (z && ((Boolean) this.f3513b.a(l4.J0)).booleanValue()) {
                a(file, "removeFileAfterReadFail");
            }
            h(file);
            return null;
        } catch (IOException e3) {
            if (o.a()) {
                this.c.a("FileManager", "Failed to read file: " + file.getName() + e3);
            }
            this.c.a("FileManager", (Throwable) e3);
            this.f3513b.E().a("FileManager", "readFileIO", (Throwable) e3);
            if (((Boolean) this.f3513b.a(l4.J0)).booleanValue()) {
                a(file, "removeFileAfterReadFail");
            }
            h(file);
            return null;
        } catch (Throwable th) {
            th = th;
            a(file, "removeFileAfterReadFail");
            h(file);
            throw th;
        }
        throw th;
    }

    private File a(String str, boolean z, Context context) {
        if (!StringUtils.isValidString(str)) {
            if (o.a()) {
                this.c.a("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (o.a()) {
            C3038OoooO.OooOOO0("Looking up cached resource: ", str, this.c, "FileManager");
        }
        if (str.contains("icon")) {
            str = str.replace(RemoteSettings.FORWARD_SLASH_STRING, "_").replace(".", "_");
        }
        File d2 = d(context);
        File file = new File(d2, str);
        if (z) {
            try {
                d2.mkdirs();
            } catch (Throwable th) {
                if (o.a()) {
                    o oVar = this.c;
                    oVar.a("FileManager", "Unable to make cache directory at " + d2, th);
                }
                this.f3513b.E().a("FileManager", "createCacheDir", th);
                return null;
            }
        }
        return file;
    }

    private boolean c(File file) {
        boolean contains;
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            contains = this.e.contains(absolutePath);
        }
        return contains;
    }

    private void d(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            boolean add = this.e.add(absolutePath);
            while (!add) {
                try {
                    this.d.wait();
                    add = this.e.add(absolutePath);
                } catch (InterruptedException e2) {
                    if (o.a()) {
                        o oVar = this.c;
                        oVar.a("FileManager", "Lock '" + absolutePath + "' interrupted", e2);
                    }
                    throw new RuntimeException(e2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(b bVar, Context context) {
        if (bVar.w0() != null) {
            g(a(bVar.w0().getLastPathSegment(), context));
        }
    }

    private List c(Context context) {
        File[] listFiles;
        File d2 = d(context);
        if (!d2.isDirectory() || (listFiles = d2.listFiles()) == null) {
            return Collections.emptyList();
        }
        return Arrays.asList(listFiles);
    }

    public void e(Context context) {
        try {
            a(".nomedia", context);
            File file = new File(d(context), ".nomedia");
            if (!a(file)) {
                if (o.a()) {
                    o oVar = this.c;
                    oVar.a("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
                }
                if (!file.createNewFile()) {
                    if (o.a()) {
                        this.c.b("FileManager", "Failed to create .nomedia file");
                    }
                    this.f3513b.E().a(y1.v0, "createNoMediaFile");
                }
            }
        } catch (IOException e2) {
            if (o.a()) {
                this.c.a("FileManager", "Failed to create .nomedia file", e2);
            }
        }
    }

    private String b(File file) {
        try {
            boolean exists = file.exists();
            boolean isDirectory = file.isDirectory();
            String[] list = file.list();
            boolean z = false;
            boolean z2 = isDirectory && list != null && list.length == 0;
            File parentFile = file.getParentFile();
            boolean z3 = parentFile != null && parentFile.exists();
            if (z3 && parentFile.canWrite()) {
                z = true;
            }
            return "fileExists: " + exists + "\nisDirectory: " + isDirectory + "\nisEmptyDirectory: " + z2 + "\nparentDirectoryExists: " + z3 + "\nisParentDirectoryWritable: " + z;
        } catch (Throwable th) {
            return "Error retrieving file deletion failure reason: " + th;
        }
    }

    private File d(Context context) {
        return new File(context.getFilesDir(), CampaignEx.JSON_KEY_AD_AL);
    }

    public boolean c(String str, Context context) {
        if (this.f) {
            return b(str, context);
        }
        boolean z = false;
        File a2 = a(str, false, context);
        if (!e(a2)) {
            return false;
        }
        if (a2.exists() && !a2.isDirectory()) {
            z = true;
        }
        h(a2);
        return z;
    }

    public boolean b(String str, Context context) {
        return a(a(str, false, context));
    }

    public String a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr, 0, 8192);
                if (read >= 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString(C.UTF8_NAME);
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream2;
                }
            }
        } catch (Throwable th) {
            this.c.a("FileManager", th);
            this.f3513b.E().a("FileManager", "readInputStreamAsString", th);
            return null;
        }
        throw th;
    }

    public boolean a(InputStream inputStream, File file, boolean z) {
        return a(inputStream, file, z, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: oOOO0O0O.o000OooO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: oOOO0O0O.o000OooO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: oOOO0O0O.o000OooO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: oOOO0O0O.o000OooO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: oOOO0O0O.o000OooO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: oOOO0O0O.o000OooO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: oOOO0O0O.o000OooO.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: oOOO0O0O.o000OooO.HISPj7KHQ7} */
    /* JADX WARNING: type inference failed for: r4v2, types: [java.io.FileOutputStream] */
    /* JADX WARNING: type inference failed for: r4v8 */
    /* JADX WARNING: type inference failed for: r4v14 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x01c9 A[Catch:{ all -> 0x01cf }] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x01f5  */
    /* JADX WARNING: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ed A[Catch:{ all -> 0x00f3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0116  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a(java.io.InputStream r18, java.io.File r19, boolean r20, boolean r21) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r19
            java.lang.String r3 = "removeFileAfterCacheFail"
            boolean r4 = com.applovin.impl.sdk.o.a()
            java.lang.String r5 = "FileManager"
            if (r4 == 0) goto L_0x0027
            com.applovin.impl.sdk.o r4 = r1.c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Writing resource to filesystem: "
            r6.<init>(r7)
            java.lang.String r7 = r19.getName()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r4.a((java.lang.String) r5, (java.lang.String) r6)
        L_0x0027:
            boolean r4 = r1.f
            java.lang.String r6 = "writeResource"
            java.lang.String r7 = "Unknown failure to write file."
            java.lang.String r8 = "writeResourceStream"
            java.lang.String r9 = "Failed to write next buffer to file"
            java.lang.String r11 = "cacheResourceOverwriteAttempted"
            java.lang.String r12 = "path"
            java.lang.String r13 = " - aborting write."
            r14 = 1
            java.lang.String r15 = "Overwrite not allowed for local resource: "
            if (r4 != 0) goto L_0x011a
            if (r21 != 0) goto L_0x0041
            r1.d((java.io.File) r2)
        L_0x0041:
            com.applovin.impl.sdk.k r4 = r1.f3513b
            com.applovin.impl.l4 r10 = com.applovin.impl.l4.N0
            java.lang.Object r4 = r4.a((com.applovin.impl.l4) r10)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x008b
            if (r20 != 0) goto L_0x008b
            boolean r4 = r19.exists()
            if (r4 == 0) goto L_0x008b
            boolean r0 = com.applovin.impl.sdk.o.a()
            if (r0 == 0) goto L_0x0077
            com.applovin.impl.sdk.o r0 = r1.c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r15)
            java.lang.String r4 = r19.getName()
            r3.append(r4)
            r3.append(r13)
            java.lang.String r3 = r3.toString()
            r0.a((java.lang.String) r5, (java.lang.String) r3)
        L_0x0077:
            java.lang.String r0 = r19.getAbsolutePath()
            java.util.HashMap r0 = com.applovin.impl.sdk.utils.CollectionUtils.hashMap(r12, r0)
            com.applovin.impl.sdk.k r2 = r1.f3513b
            com.applovin.impl.m1 r2 = r2.E()
            com.applovin.impl.y1 r3 = com.applovin.impl.y1.v0
            r2.a((com.applovin.impl.y1) r3, (java.lang.String) r11, (java.util.Map) r0)
            return r14
        L_0x008b:
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ all -> 0x00d9 }
            r4.<init>(r2)     // Catch:{ all -> 0x00d9 }
            r10 = 8192(0x2000, float:1.14794E-41)
            byte[] r11 = new byte[r10]     // Catch:{ all -> 0x00af }
        L_0x0094:
            r12 = 0
            int r13 = r0.read(r11, r12, r10)     // Catch:{ all -> 0x00af }
            if (r13 < 0) goto L_0x00d0
            r4.write(r11, r12, r13)     // Catch:{ all -> 0x00a1 }
            r10 = 8192(0x2000, float:1.14794E-41)
            goto L_0x0094
        L_0x00a1:
            r0 = move-exception
            r10 = r0
            boolean r0 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00af }
            if (r0 == 0) goto L_0x00b3
            com.applovin.impl.sdk.o r0 = r1.c     // Catch:{ all -> 0x00af }
            r0.a(r5, r9, r10)     // Catch:{ all -> 0x00af }
            goto L_0x00b3
        L_0x00af:
            r0 = move-exception
            r9 = r0
            r8 = 0
            goto L_0x00dc
        L_0x00b3:
            com.applovin.impl.sdk.k r0 = r1.f3513b     // Catch:{ all -> 0x00cc }
            com.applovin.impl.m1 r0 = r0.E()     // Catch:{ all -> 0x00cc }
            r0.a((java.lang.String) r5, (java.lang.String) r8, (java.lang.Throwable) r10)     // Catch:{ all -> 0x00cc }
            r4.close()     // Catch:{ all -> 0x00c9 }
            r1.a((java.io.File) r2, (java.lang.String) r3)
            if (r21 != 0) goto L_0x00c7
            r1.h(r2)
        L_0x00c7:
            r2 = 0
            return r2
        L_0x00c9:
            r0 = move-exception
            r8 = r14
            goto L_0x00e7
        L_0x00cc:
            r0 = move-exception
            r9 = r0
            r8 = r14
            goto L_0x00dc
        L_0x00d0:
            r4.close()     // Catch:{ all -> 0x00d9 }
            if (r21 != 0) goto L_0x00d8
            r1.h(r2)
        L_0x00d8:
            return r14
        L_0x00d9:
            r0 = move-exception
            r8 = 0
            goto L_0x00e7
        L_0x00dc:
            r4.close()     // Catch:{ all -> 0x00e0 }
            goto L_0x00e5
        L_0x00e0:
            r0 = move-exception
            r4 = r0
            r9.addSuppressed(r4)     // Catch:{ all -> 0x00e6 }
        L_0x00e5:
            throw r9     // Catch:{ all -> 0x00e6 }
        L_0x00e6:
            r0 = move-exception
        L_0x00e7:
            boolean r4 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00f3 }
            if (r4 == 0) goto L_0x00f6
            com.applovin.impl.sdk.o r4 = r1.c     // Catch:{ all -> 0x00f3 }
            r4.a(r5, r7, r0)     // Catch:{ all -> 0x00f3 }
            goto L_0x00f6
        L_0x00f3:
            r0 = move-exception
            r14 = r8
            goto L_0x010f
        L_0x00f6:
            com.applovin.impl.sdk.o r4 = r1.c     // Catch:{ all -> 0x00f3 }
            r4.a((java.lang.String) r5, (java.lang.Throwable) r0)     // Catch:{ all -> 0x00f3 }
            com.applovin.impl.sdk.k r4 = r1.f3513b     // Catch:{ all -> 0x010e }
            com.applovin.impl.m1 r4 = r4.E()     // Catch:{ all -> 0x010e }
            r4.a((java.lang.String) r5, (java.lang.String) r6, (java.lang.Throwable) r0)     // Catch:{ all -> 0x010e }
            r1.a((java.io.File) r2, (java.lang.String) r3)
            if (r21 != 0) goto L_0x010c
            r1.h(r2)
        L_0x010c:
            r2 = 0
            return r2
        L_0x010e:
            r0 = move-exception
        L_0x010f:
            if (r14 == 0) goto L_0x0114
            r1.a((java.io.File) r2, (java.lang.String) r3)
        L_0x0114:
            if (r21 != 0) goto L_0x0119
            r1.h(r2)
        L_0x0119:
            throw r0
        L_0x011a:
            r3 = 0
            if (r21 != 0) goto L_0x0124
            r1.d((java.io.File) r2)     // Catch:{ all -> 0x0121 }
            goto L_0x0124
        L_0x0121:
            r0 = move-exception
            goto L_0x01c1
        L_0x0124:
            com.applovin.impl.sdk.k r4 = r1.f3513b     // Catch:{ all -> 0x0121 }
            com.applovin.impl.l4 r10 = com.applovin.impl.l4.N0     // Catch:{ all -> 0x0121 }
            java.lang.Object r4 = r4.a((com.applovin.impl.l4) r10)     // Catch:{ all -> 0x0121 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0121 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0121 }
            if (r4 == 0) goto L_0x0173
            if (r20 != 0) goto L_0x0173
            boolean r4 = r19.exists()     // Catch:{ all -> 0x0121 }
            if (r4 == 0) goto L_0x0173
            boolean r0 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0121 }
            if (r0 == 0) goto L_0x015a
            com.applovin.impl.sdk.o r0 = r1.c     // Catch:{ all -> 0x0121 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0121 }
            r4.<init>(r15)     // Catch:{ all -> 0x0121 }
            java.lang.String r8 = r19.getName()     // Catch:{ all -> 0x0121 }
            r4.append(r8)     // Catch:{ all -> 0x0121 }
            r4.append(r13)     // Catch:{ all -> 0x0121 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0121 }
            r0.a((java.lang.String) r5, (java.lang.String) r4)     // Catch:{ all -> 0x0121 }
        L_0x015a:
            java.lang.String r0 = r19.getAbsolutePath()     // Catch:{ all -> 0x0121 }
            java.util.HashMap r0 = com.applovin.impl.sdk.utils.CollectionUtils.hashMap(r12, r0)     // Catch:{ all -> 0x0121 }
            com.applovin.impl.sdk.k r4 = r1.f3513b     // Catch:{ all -> 0x0121 }
            com.applovin.impl.m1 r4 = r4.E()     // Catch:{ all -> 0x0121 }
            com.applovin.impl.y1 r8 = com.applovin.impl.y1.v0     // Catch:{ all -> 0x0121 }
            r4.a((com.applovin.impl.y1) r8, (java.lang.String) r11, (java.util.Map) r0)     // Catch:{ all -> 0x0121 }
            if (r21 != 0) goto L_0x0172
            r1.h(r2)
        L_0x0172:
            return r14
        L_0x0173:
            oOOO0O0O.o000OooO.HISPj7KHQ7 r4 = new oOOO0O0O.o000OooO.HISPj7KHQ7     // Catch:{ all -> 0x0121 }
            r4.<init>(r2)     // Catch:{ all -> 0x0121 }
            java.io.FileOutputStream r3 = r4.DxDJysLV5r()     // Catch:{ all -> 0x0199 }
            r10 = 8192(0x2000, float:1.14794E-41)
            byte[] r11 = new byte[r10]     // Catch:{ all -> 0x0199 }
        L_0x0180:
            r12 = 0
            int r13 = r0.read(r11, r12, r10)     // Catch:{ all -> 0x0199 }
            if (r13 < 0) goto L_0x01b2
            r3.write(r11, r12, r13)     // Catch:{ all -> 0x018b }
            goto L_0x0180
        L_0x018b:
            r0 = move-exception
            r10 = r0
            boolean r0 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0199 }
            if (r0 == 0) goto L_0x019c
            com.applovin.impl.sdk.o r0 = r1.c     // Catch:{ all -> 0x0199 }
            r0.a(r5, r9, r10)     // Catch:{ all -> 0x0199 }
            goto L_0x019c
        L_0x0199:
            r0 = move-exception
            r12 = 0
            goto L_0x01bb
        L_0x019c:
            com.applovin.impl.sdk.k r0 = r1.f3513b     // Catch:{ all -> 0x01af }
            com.applovin.impl.m1 r0 = r0.E()     // Catch:{ all -> 0x01af }
            r0.a((java.lang.String) r5, (java.lang.String) r8, (java.lang.Throwable) r10)     // Catch:{ all -> 0x01af }
            r4.HISPj7KHQ7(r3)
            if (r21 != 0) goto L_0x01ad
            r1.h(r2)
        L_0x01ad:
            r2 = 0
            return r2
        L_0x01af:
            r0 = move-exception
            r12 = r14
            goto L_0x01bb
        L_0x01b2:
            r4.Wja3o2vx62(r3)
            if (r21 != 0) goto L_0x01ba
            r1.h(r2)
        L_0x01ba:
            return r14
        L_0x01bb:
            r16 = r4
            r4 = r3
            r3 = r16
            goto L_0x01c3
        L_0x01c1:
            r4 = r3
            r12 = 0
        L_0x01c3:
            boolean r8 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x01cf }
            if (r8 == 0) goto L_0x01d2
            com.applovin.impl.sdk.o r8 = r1.c     // Catch:{ all -> 0x01cf }
            r8.a(r5, r7, r0)     // Catch:{ all -> 0x01cf }
            goto L_0x01d2
        L_0x01cf:
            r0 = move-exception
            r14 = r12
            goto L_0x01e8
        L_0x01d2:
            com.applovin.impl.sdk.k r7 = r1.f3513b     // Catch:{ all -> 0x01e7 }
            com.applovin.impl.m1 r7 = r7.E()     // Catch:{ all -> 0x01e7 }
            r7.a((java.lang.String) r5, (java.lang.String) r6, (java.lang.Throwable) r0)     // Catch:{ all -> 0x01e7 }
            if (r3 == 0) goto L_0x01e0
            r3.HISPj7KHQ7(r4)
        L_0x01e0:
            if (r21 != 0) goto L_0x01e5
            r1.h(r2)
        L_0x01e5:
            r2 = 0
            return r2
        L_0x01e7:
            r0 = move-exception
        L_0x01e8:
            if (r3 == 0) goto L_0x01f3
            if (r14 == 0) goto L_0x01f0
            r3.HISPj7KHQ7(r4)
            goto L_0x01f3
        L_0x01f0:
            r3.Wja3o2vx62(r4)
        L_0x01f3:
            if (r21 != 0) goto L_0x01f8
            r1.h(r2)
        L_0x01f8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.m.a(java.io.InputStream, java.io.File, boolean, boolean):boolean");
    }

    public boolean a(File file, String str, List list, int i, String str2, Map map) {
        return a(file, str, list, true, i, str2, map);
    }

    private boolean a(File file, String str, List list, boolean z, int i, String str2, Map map) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("url", str);
        hashMap.putAll(map);
        this.f3513b.g().d(y1.x, (Map) hashMap);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = i;
        for (int i3 = 1; i3 <= i2; i3++) {
            if (a(file, str, list, z, str2, map)) {
                a(true, str, i3, elapsedRealtime, map);
                return true;
            }
        }
        a(false, str, i, elapsedRealtime, map);
        return false;
    }

    private boolean a(File file, String str, List list, boolean z, String str2, Map map) {
        InputStream a2;
        Throwable th;
        File file2 = file;
        String str3 = str;
        Map map2 = map;
        Boolean bool = (Boolean) this.f3513b.a(l4.S0);
        if (bool.booleanValue()) {
            d(file);
        }
        if (a(file)) {
            if (o.a()) {
                C3038OoooO.OooOOO0("File exists for ", str3, this.c, "FileManager");
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("url", str3);
            hashMap.putAll(map2);
            this.f3513b.g().d(y1.y, (Map) hashMap);
            if (!bool.booleanValue()) {
                return true;
            }
            h(file);
            return true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            a2 = a(str3, list, z, map2);
            if (o.a()) {
                o oVar = this.c;
                oVar.a("FileManager", "Caching " + file.getAbsolutePath() + "...");
            }
            boolean a3 = a(a2, file2, false, bool.booleanValue());
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            if (a3) {
                if (o.a()) {
                    o oVar2 = this.c;
                    oVar2.a("FileManager", "Caching completed for " + file2);
                }
                double d2 = a7.d(elapsedRealtime2);
                double c2 = a7.c(file.length());
                long j = (long) (c2 / d2);
                Map a4 = a(file, str, elapsedRealtime2, map);
                CollectionUtils.putObjectToStringIfValid("network_throughput_kbps", Long.valueOf(j), a4);
                CollectionUtils.putObjectToStringIfValid("details", Double.valueOf(c2), a4);
                this.f3513b.g().d(y1.C, a4);
                if (StringUtils.isValidString(str2) && str3.endsWith(str2)) {
                    this.f3513b.B().a(Long.valueOf(j));
                }
            } else {
                if (o.a()) {
                    o oVar3 = this.c;
                    oVar3.b("FileManager", "Unable to cache " + file.getAbsolutePath());
                }
                this.f3513b.g().d(y1.D, a(file, str, elapsedRealtime2, map));
            }
            if (a2 != null) {
                a2.close();
            }
            if (bool.booleanValue()) {
                h(file);
            }
            return a3;
        } catch (Throwable th2) {
            try {
                this.c.a("FileManager", th2);
                this.f3513b.E().a("FileManager", "loadAndCacheResource", th2);
                return false;
            } finally {
                if (bool.booleanValue()) {
                    h(file);
                }
            }
        }
        throw th;
    }

    private Map a(File file, String str, long j, Map map) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("path", file.getAbsolutePath());
        CollectionUtils.putStringIfValid("url", str, hashMap);
        CollectionUtils.putObjectToStringIfValid("duration_ms", Long.valueOf(j), hashMap);
        hashMap.putAll(map);
        return hashMap;
    }

    private void a(boolean z, String str, int i, long j, Map map) {
        y1 y1Var = z ? y1.z : y1.A;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        HashMap hashMap = new HashMap(3);
        hashMap.put("attempt_number", Integer.toString(i));
        hashMap.put("url", str);
        hashMap.put("duration_ms", String.valueOf(elapsedRealtime));
        hashMap.putAll(map);
        this.f3513b.g().d(y1Var, (Map) hashMap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00fc A[Catch:{ all -> 0x010e }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x012d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.io.InputStream a(java.lang.String r8, java.util.List r9, boolean r10, java.util.Map r11) {
        /*
            r7 = this;
            java.lang.String r0 = "loadResource"
            java.lang.String r1 = "Error loading "
            java.lang.String r2 = "Opened stream to resource "
            r3 = 0
            java.lang.String r4 = "FileManager"
            if (r10 == 0) goto L_0x001f
            boolean r9 = com.applovin.impl.a7.a((java.lang.String) r8, (java.util.List) r9)
            if (r9 != 0) goto L_0x001f
            boolean r9 = com.applovin.impl.sdk.o.a()
            if (r9 == 0) goto L_0x001e
            com.applovin.impl.sdk.o r9 = r7.c
            java.lang.String r10 = "Domain is not whitelisted, skipping precache for url: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO0(r10, r8, r9, r4)
        L_0x001e:
            return r3
        L_0x001f:
            java.lang.String r8 = com.applovin.impl.sdk.utils.StringUtils.toHttpsString(r8)
            boolean r9 = com.applovin.impl.sdk.o.a()
            if (r9 == 0) goto L_0x0041
            com.applovin.impl.sdk.o r9 = r7.c
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r5 = "Loading "
            r10.<init>(r5)
            r10.append(r8)
            java.lang.String r5 = "..."
            r10.append(r5)
            java.lang.String r10 = r10.toString()
            r9.a((java.lang.String) r4, (java.lang.String) r10)
        L_0x0041:
            java.lang.String r9 = "url"
            java.util.HashMap r10 = com.applovin.impl.sdk.utils.CollectionUtils.hashMap(r9, r8)
            r10.putAll(r11)
            com.applovin.impl.sdk.k r11 = r7.f3513b
            com.applovin.impl.f r11 = r11.g()
            com.applovin.impl.y1 r5 = com.applovin.impl.y1.B
            r11.d((com.applovin.impl.y1) r5, (java.util.Map) r10)
            java.net.URL r10 = new java.net.URL     // Catch:{ all -> 0x00f4 }
            r10.<init>(r8)     // Catch:{ all -> 0x00f4 }
            java.net.URLConnection r10 = r10.openConnection()     // Catch:{ all -> 0x00f4 }
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch:{ all -> 0x00f4 }
            com.applovin.impl.sdk.k r11 = r7.f3513b     // Catch:{ all -> 0x00c2 }
            com.applovin.impl.l4 r5 = com.applovin.impl.l4.L2     // Catch:{ all -> 0x00c2 }
            java.lang.Object r11 = r11.a((com.applovin.impl.l4) r5)     // Catch:{ all -> 0x00c2 }
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch:{ all -> 0x00c2 }
            int r11 = r11.intValue()     // Catch:{ all -> 0x00c2 }
            r10.setConnectTimeout(r11)     // Catch:{ all -> 0x00c2 }
            com.applovin.impl.sdk.k r11 = r7.f3513b     // Catch:{ all -> 0x00c2 }
            com.applovin.impl.l4 r5 = com.applovin.impl.l4.M2     // Catch:{ all -> 0x00c2 }
            java.lang.Object r11 = r11.a((com.applovin.impl.l4) r5)     // Catch:{ all -> 0x00c2 }
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch:{ all -> 0x00c2 }
            int r11 = r11.intValue()     // Catch:{ all -> 0x00c2 }
            r10.setReadTimeout(r11)     // Catch:{ all -> 0x00c2 }
            r11 = 1
            r10.setDefaultUseCaches(r11)     // Catch:{ all -> 0x00c2 }
            r10.setUseCaches(r11)     // Catch:{ all -> 0x00c2 }
            r5 = 0
            r10.setAllowUserInteraction(r5)     // Catch:{ all -> 0x00c2 }
            r10.setInstanceFollowRedirects(r11)     // Catch:{ all -> 0x00c2 }
            int r11 = r10.getResponseCode()     // Catch:{ all -> 0x00c2 }
            com.applovin.impl.sdk.k r5 = r7.f3513b     // Catch:{ all -> 0x00c2 }
            com.applovin.impl.m1 r5 = r5.E()     // Catch:{ all -> 0x00c2 }
            java.lang.String r6 = r10.getResponseMessage()     // Catch:{ all -> 0x00c2 }
            r5.a((java.lang.String) r0, (java.lang.String) r8, (int) r11, (java.lang.String) r6)     // Catch:{ all -> 0x00c2 }
            r5 = 200(0xc8, float:2.8E-43)
            if (r11 < r5) goto L_0x00de
            r5 = 300(0x12c, float:4.2E-43)
            if (r11 < r5) goto L_0x00aa
            goto L_0x00de
        L_0x00aa:
            boolean r11 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00c2 }
            if (r11 == 0) goto L_0x00c4
            com.applovin.impl.sdk.o r11 = r7.c     // Catch:{ all -> 0x00c2 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c2 }
            r5.<init>(r2)     // Catch:{ all -> 0x00c2 }
            r5.append(r8)     // Catch:{ all -> 0x00c2 }
            java.lang.String r2 = r5.toString()     // Catch:{ all -> 0x00c2 }
            r11.a((java.lang.String) r4, (java.lang.String) r2)     // Catch:{ all -> 0x00c2 }
            goto L_0x00c4
        L_0x00c2:
            r11 = move-exception
            goto L_0x00f6
        L_0x00c4:
            java.io.InputStream r8 = r10.getInputStream()     // Catch:{ all -> 0x00c2 }
            com.applovin.impl.sdk.k r9 = r7.f3513b
            com.applovin.impl.l4 r11 = com.applovin.impl.l4.j3
            java.lang.Object r9 = r9.a((com.applovin.impl.l4) r11)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x00dd
            com.applovin.impl.sdk.k r9 = r7.f3513b
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r10, (com.applovin.impl.sdk.k) r9)
        L_0x00dd:
            return r8
        L_0x00de:
            com.applovin.impl.sdk.k r8 = r7.f3513b
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.j3
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x00f3
            com.applovin.impl.sdk.k r8 = r7.f3513b
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r10, (com.applovin.impl.sdk.k) r8)
        L_0x00f3:
            return r3
        L_0x00f4:
            r11 = move-exception
            r10 = r3
        L_0x00f6:
            boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x010e }
            if (r2 == 0) goto L_0x0110
            com.applovin.impl.sdk.o r2 = r7.c     // Catch:{ all -> 0x010e }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x010e }
            r5.<init>(r1)     // Catch:{ all -> 0x010e }
            r5.append(r8)     // Catch:{ all -> 0x010e }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x010e }
            r2.a(r4, r1, r11)     // Catch:{ all -> 0x010e }
            goto L_0x0110
        L_0x010e:
            r8 = move-exception
            goto L_0x0133
        L_0x0110:
            java.util.HashMap r8 = com.applovin.impl.sdk.utils.CollectionUtils.hashMap(r9, r8)     // Catch:{ all -> 0x010e }
            com.applovin.impl.sdk.k r9 = r7.f3513b     // Catch:{ all -> 0x010e }
            com.applovin.impl.m1 r9 = r9.E()     // Catch:{ all -> 0x010e }
            r9.a((java.lang.String) r4, (java.lang.String) r0, (java.lang.Throwable) r11, (java.util.Map) r8)     // Catch:{ all -> 0x010e }
            com.applovin.impl.sdk.k r8 = r7.f3513b
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.j3
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0132
            com.applovin.impl.sdk.k r8 = r7.f3513b
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r10, (com.applovin.impl.sdk.k) r8)
        L_0x0132:
            return r3
        L_0x0133:
            com.applovin.impl.sdk.k r9 = r7.f3513b
            com.applovin.impl.l4 r11 = com.applovin.impl.l4.j3
            java.lang.Object r9 = r9.a((com.applovin.impl.l4) r11)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x0148
            com.applovin.impl.sdk.k r9 = r7.f3513b
            com.applovin.impl.a7.a((java.net.HttpURLConnection) r10, (com.applovin.impl.sdk.k) r9)
        L_0x0148:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.m.a(java.lang.String, java.util.List, boolean, java.util.Map):java.io.InputStream");
    }

    public int a(String str, b bVar) {
        List d0 = bVar.d0();
        if (bVar.Y0() || d0.contains(str)) {
            return bVar.K();
        }
        return 1;
    }

    public String a(Context context, String str, String str2, List list, boolean z, int i, String str3, Map map) {
        return a(context, str, str2, list, z, false, i, str3, map);
    }

    public String a(Context context, String str, String str2, List list, boolean z, boolean z2, int i, String str3, Map map) {
        if (!StringUtils.isValidString(str)) {
            if (o.a()) {
                this.c.a("FileManager", "Nothing to cache, skipping...");
            }
            this.f3513b.E().a(y1.v0, "cacheResource");
            return null;
        }
        String a2 = a7.a(Uri.parse(str), str2, this.f3513b);
        Context context2 = context;
        File a3 = a(a2, context);
        if (!a(a3, str, list, z, i, str3, map)) {
            return null;
        }
        if (o.a()) {
            C3038OoooO.OooOOO0("Caching succeeded for file ", a2, this.c, "FileManager");
        }
        return z2 ? Uri.fromFile(a3).toString() : a2;
    }

    private long a(Context context) {
        boolean z;
        long a2 = a();
        boolean z2 = a2 != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List c2 = this.f3513b.c(l4.H0);
        long j = 0;
        for (File file : c(context)) {
            if (!z2 || c2.contains(file.getName()) || c(file) || seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) <= a2) {
                z = false;
            } else {
                if (o.a()) {
                    this.c.a("FileManager", "File " + file.getName() + " has expired, removing...");
                }
                z = g(file);
            }
            if (!z) {
                j += file.length();
            }
        }
        return j;
    }

    private void a(long j, Context context) {
        long intValue = (long) ((Integer) this.f3513b.a(l4.D0)).intValue();
        if (intValue == -1) {
            if (o.a()) {
                this.c.a("FileManager", "Cache has no maximum size set; skipping drop...");
            }
        } else if (a(j) > intValue) {
            if (o.a()) {
                this.c.a("FileManager", "Cache has exceeded maximum size; dropping...");
            }
            for (File g : c(context)) {
                g(g);
            }
        } else if (o.a()) {
            this.c.a("FileManager", "Cache is present but under size limit; not dropping...");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(b bVar, Context context) {
        ArrayList arrayList = new ArrayList(bVar.l());
        CollectionUtils.addObjectIfExists(bVar.w0(), arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            g(a(((Uri) it2.next()).getLastPathSegment(), context));
        }
    }

    public void a(File file, String str) {
        if (o.a()) {
            o oVar = this.c;
            oVar.a("FileManager", "Removing file " + file.getName() + " for source " + str + ".");
        }
        try {
            if (!file.delete()) {
                HashMap<String, String> hashMap = CollectionUtils.hashMap("path", file.getAbsolutePath());
                hashMap.put("details", b(file));
                this.f3513b.E().a(y1.v0, str, (Map) hashMap);
            }
        } catch (Throwable th) {
            if (o.a()) {
                o oVar2 = this.c;
                oVar2.a("FileManager", "Failed to remove file " + file.getName() + " from filesystem after failed operation.", th);
            }
            this.f3513b.E().a("FileManager", str, th);
        }
    }

    private long a() {
        long longValue = ((Long) this.f3513b.a(l4.C0)).longValue();
        if (longValue >= 0) {
            return longValue;
        }
        return -1;
    }

    private long a(long j) {
        return j / 1048576;
    }

    public boolean a(File file) {
        return file != null && file.exists() && !file.isDirectory();
    }
}
