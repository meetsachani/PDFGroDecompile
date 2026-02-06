package oOOO0O0O.oO000oOo;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO000oOo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7243HISPj7KHQ7 {
    @NotNull
    private static final String TAG = "DummyFileGenerator";
    private static boolean isInitialized;

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003a A[Catch:{ Exception -> 0x002a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList HISPj7KHQ7(android.content.Context r31) {
        /*
            r1 = r31
            java.lang.String r2 = "getAbsolutePath(...)"
            java.lang.String r3 = "msg"
            java.lang.String r0 = "Storage directory does not exist or is not a directory: "
            java.lang.String r4 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.io.File r5 = Wja3o2vx62(r31)     // Catch:{ Exception -> 0x002a }
            boolean r6 = isInitialized     // Catch:{ Exception -> 0x002a }
            if (r6 == 0) goto L_0x002d
            boolean r6 = r5.exists()     // Catch:{ Exception -> 0x002a }
            if (r6 == 0) goto L_0x002d
            java.io.File[] r6 = r5.listFiles()     // Catch:{ Exception -> 0x002a }
            if (r6 == 0) goto L_0x0034
            int r6 = r6.length     // Catch:{ Exception -> 0x002a }
            if (r6 != 0) goto L_0x0034
            goto L_0x002d
        L_0x002a:
            r0 = move-exception
            goto L_0x00e6
        L_0x002d:
            boolean r6 = eyd3OXAZgV(r31)     // Catch:{ Exception -> 0x002a }
            if (r6 != 0) goto L_0x0034
            return r4
        L_0x0034:
            boolean r6 = r5.exists()     // Catch:{ Exception -> 0x002a }
            if (r6 == 0) goto L_0x00d2
            boolean r6 = r5.isDirectory()     // Catch:{ Exception -> 0x002a }
            if (r6 != 0) goto L_0x0042
            goto L_0x00d2
        L_0x0042:
            r5.listFiles()     // Catch:{ Exception -> 0x002a }
            java.io.File[] r5 = r5.listFiles()     // Catch:{ Exception -> 0x002a }
            if (r5 == 0) goto L_0x00d1
            int r0 = r5.length     // Catch:{ Exception -> 0x002a }
            if (r0 != 0) goto L_0x0050
            goto L_0x00d1
        L_0x0050:
            int r6 = r5.length     // Catch:{ Exception -> 0x002a }
            r0 = 0
            r7 = r0
        L_0x0053:
            if (r7 >= r6) goto L_0x00fe
            r8 = r5[r7]     // Catch:{ Exception -> 0x002a }
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00a6 }
            java.lang.String r12 = r8.getName()     // Catch:{ Exception -> 0x00a6 }
            java.lang.String r0 = "getName(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r12, r0)     // Catch:{ Exception -> 0x00a6 }
            java.lang.String r13 = r8.getAbsolutePath()     // Catch:{ Exception -> 0x00a6 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r2)     // Catch:{ Exception -> 0x00a6 }
            boolean r14 = r8.isDirectory()     // Catch:{ Exception -> 0x00a6 }
            long r15 = r8.lastModified()     // Catch:{ Exception -> 0x00a6 }
            long r17 = r8.length()     // Catch:{ Exception -> 0x00a6 }
            java.lang.String r19 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0(r8)     // Catch:{ Exception -> 0x00a6 }
            java.lang.String r20 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoo(r8)     // Catch:{ Exception -> 0x00a6 }
            int r0 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.HISPj7KHQ7     // Catch:{ Exception -> 0x00a6 }
            java.lang.String r0 = r8.getAbsolutePath()     // Catch:{ Exception -> 0x00a6 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)     // Catch:{ Exception -> 0x00a6 }
            boolean r21 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOOoo(r1, r0)     // Catch:{ Exception -> 0x00a6 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity     // Catch:{ Exception -> 0x00a6 }
            r27 = 0
            r28 = 0
            r29 = 28160(0x6e00, float:3.946E-41)
            r30 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 1
            r9 = r0
            r9.<init>(r10, r12, r13, r14, r15, r17, r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30)     // Catch:{ Exception -> 0x00a6 }
            r4.add(r0)     // Catch:{ Exception -> 0x00a6 }
            goto L_0x00ce
        L_0x00a6:
            r0 = move-exception
            java.lang.String r8 = r8.getName()     // Catch:{ Exception -> 0x002a }
            java.lang.String r9 = r0.getMessage()     // Catch:{ Exception -> 0x002a }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002a }
            r10.<init>()     // Catch:{ Exception -> 0x002a }
            java.lang.String r11 = "Error processing file "
            r10.append(r11)     // Catch:{ Exception -> 0x002a }
            r10.append(r8)     // Catch:{ Exception -> 0x002a }
            java.lang.String r8 = ": "
            r10.append(r8)     // Catch:{ Exception -> 0x002a }
            r10.append(r9)     // Catch:{ Exception -> 0x002a }
            java.lang.String r8 = r10.toString()     // Catch:{ Exception -> 0x002a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r3)     // Catch:{ Exception -> 0x002a }
            r0.printStackTrace()     // Catch:{ Exception -> 0x002a }
        L_0x00ce:
            int r7 = r7 + 1
            goto L_0x0053
        L_0x00d1:
            return r4
        L_0x00d2:
            java.lang.String r1 = r5.getAbsolutePath()     // Catch:{ Exception -> 0x002a }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002a }
            r2.<init>(r0)     // Catch:{ Exception -> 0x002a }
            r2.append(r1)     // Catch:{ Exception -> 0x002a }
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x002a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r3)     // Catch:{ Exception -> 0x002a }
            return r4
        L_0x00e6:
            java.lang.String r1 = r0.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "ErrdummyFilesor getting dummy files: "
            r2.<init>(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            r0.printStackTrace()
        L_0x00fe:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO000oOo.C7243HISPj7KHQ7.HISPj7KHQ7(android.content.Context):java.util.ArrayList");
    }

    public static File Wja3o2vx62(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            File file = new File(context.getFilesDir(), "DummyFiles");
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            String absolutePath = file.getAbsolutePath();
            C8255OooO0o0.OooOOO0("Failed to create directory: " + absolutePath, "msg");
            return file;
        } catch (SecurityException e) {
            String message = e.getMessage();
            C8255OooO0o0.OooOOO0("Security exception creating directory: " + message, "msg");
            return new File(context.getFilesDir(), "DummyFiles");
        } catch (Exception e2) {
            String message2 = e2.getMessage();
            C8255OooO0o0.OooOOO0("Unexpected exception creating directory: " + message2, "msg");
            return new File(context.getFilesDir(), "DummyFiles");
        }
    }

    public static boolean eyd3OXAZgV(Context context) {
        File file;
        boolean z;
        Throwable th;
        Throwable th2;
        File[] listFiles;
        C8255OooO0o0.OooOOO0(context, "context");
        File Wja3o2vx62 = Wja3o2vx62(context);
        int i = 0;
        boolean z2 = true;
        if (isInitialized && Wja3o2vx62.exists() && (listFiles = Wja3o2vx62.listFiles()) != null) {
            if (!(listFiles.length == 0)) {
                return true;
            }
        }
        try {
            if (Wja3o2vx62.exists() || Wja3o2vx62.mkdirs()) {
                String[] list = context.getAssets().list("dummy_files");
                if (list == null || list.length == 0) {
                    return false;
                }
                int length = list.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    String str = list[i2];
                    File file2 = new File(Wja3o2vx62, str);
                    C8255OooO0o0.OooOOO0("Processing asset file: " + str, "msg");
                    try {
                        if (file2.exists()) {
                            if (file2.length() != 0) {
                                C8255OooO0o0.OooOOO0("File already exists: " + str + ", Size: " + file2.length() + " bytes", "msg");
                                i3 += z2 ? 1 : 0;
                                file = Wja3o2vx62;
                                z = z2;
                                i2 += z ? 1 : 0;
                                z2 = z;
                                Wja3o2vx62 = file;
                                i = 0;
                            }
                        }
                        file2.createNewFile();
                        InputStream open = context.getAssets().open("dummy_files/" + str);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int read = open.read(bArr);
                                    file = Wja3o2vx62;
                                    if (read == -1) {
                                        break;
                                    }
                                    try {
                                        fileOutputStream.write(bArr, i, read);
                                        Wja3o2vx62 = file;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th2 = th;
                                        throw th2;
                                    }
                                }
                                fileOutputStream.flush();
                                i3++;
                                C8255OooO0o0.OooOOO0("Successfully copied file: " + str + ", Size: " + file2.length() + " bytes", "msg");
                                Unit unit = Unit.INSTANCE;
                            } catch (Throwable th4) {
                                th = th4;
                                file = Wja3o2vx62;
                                th2 = th;
                                throw th2;
                            }
                            try {
                                C8255OooO0o0.OooOOo0(fileOutputStream, (Throwable) null);
                                try {
                                    C8255OooO0o0.OooOOo0(open, (Throwable) null);
                                } catch (IOException e) {
                                    e = e;
                                    C8255OooO0o0.OooOOO0("Error copying file " + str + ": " + e.getMessage(), "msg");
                                    e.printStackTrace();
                                    z = true;
                                    i2 += z ? 1 : 0;
                                    z2 = z;
                                    Wja3o2vx62 = file;
                                    i = 0;
                                } catch (Throwable th5) {
                                    Throwable th6 = th5;
                                    C8255OooO0o0.OooOOo0(open, th);
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            file = Wja3o2vx62;
                            th = th;
                            throw th;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        file = Wja3o2vx62;
                        C8255OooO0o0.OooOOO0("Error copying file " + str + ": " + e.getMessage(), "msg");
                        e.printStackTrace();
                        z = true;
                        i2 += z ? 1 : 0;
                        z2 = z;
                        Wja3o2vx62 = file;
                        i = 0;
                    }
                    z = true;
                    i2 += z ? 1 : 0;
                    z2 = z;
                    Wja3o2vx62 = file;
                    i = 0;
                }
                boolean z3 = z2;
                C8255OooO0o0.OooOOO0("Initialization complete. Files available: " + i3 + " out of " + list.length, "msg");
                boolean z4 = i3 > 0 ? z3 : false;
                isInitialized = z4;
                return z4;
            }
            C8255OooO0o0.OooOOO0("Failed to create storage directory: " + Wja3o2vx62.getAbsolutePath(), "msg");
            return false;
        } catch (IOException e3) {
            C8255OooO0o0.OooOOO0("Error initializing dummy files: " + e3.getMessage(), "msg");
            e3.printStackTrace();
            return false;
        }
    }
}
