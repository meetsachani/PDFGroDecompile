package com.artifex.sonui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.supportv1.v4.app.FragmentActivity;
import android.util.Base64;
import android.util.Log;
import android.widget.Button;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.Utilities;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.UUID;
import oOOO0O0O.OooOO0O.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

abstract class AppFile {
    static EnumerateListener i;
    /* access modifiers changed from: private */
    public static CloudPermissionChecked k;
    /* access modifiers changed from: private */
    public static boolean l;
    int a;

    /* renamed from: b  reason: collision with root package name */
    String f3684b;
    String c;
    boolean d;
    long e;
    long f;
    String g;
    boolean h = false;
    protected ProgressDialog j;

    public interface AppFileListener {
        void a(a aVar);
    }

    public interface CloudPermissionChecked {
        void a(boolean z);
    }

    public interface EnumerateListener {
        void a(ArrayList<AppFile> arrayList);
    }

    public interface ExistsListener {
        void a(boolean z);
    }

    public interface LogoutListener {
        void a();
    }

    public enum a {
        Success,
        Fail,
        Cancel
    }

    public interface b {
        void a(int i);
    }

    public interface c {
        void a();
    }

    public static class d extends OutputStream {
        private OutputStream a;

        /* renamed from: b  reason: collision with root package name */
        private a f3689b;
        private long c = 0;
        private long d;

        public interface a {
            void a(long j, long j2);
        }

        public d(long j, OutputStream outputStream, a aVar) {
            this.a = outputStream;
            this.f3689b = aVar;
            this.d = j;
        }

        private void a(int i) {
            long j = this.c + ((long) i);
            this.c = j;
            this.f3689b.a(j, this.d);
        }

        public void write(int i) {
            try {
                this.a.write(i);
            } catch (IOException unused) {
            }
            a(1);
        }

        public void write(byte[] bArr) throws IOException {
            this.a.write(bArr);
            a(bArr.length);
        }

        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.a.write(bArr, i, i2);
            a(i2);
        }
    }

    public static AppFile b(AppFile appFile) {
        return d(a(appFile));
    }

    public static void checkCloudPermission(final BaseActivity baseActivity, final AppFile appFile, final CloudPermissionChecked cloudPermissionChecked) {
        if (!c.a("AppFileGoogleDrive", appFile) || HISPj7KHQ7.HISPj7KHQ7(baseActivity, "android.permission.GET_ACCOUNTS") == 0) {
            cloudPermissionChecked.a(true);
            return;
        }
        BaseActivity.setResumeHandler(new BaseActivity.ResumeHandler() {
            public void handle() {
                Runnable runnable;
                Handler handler;
                BaseActivity.setResumeHandler((BaseActivity.ResumeHandler) null);
                if (!AppFile.l) {
                    if (baseActivity.shouldShowRequestPermissionRationale("android.permission.GET_ACCOUNTS")) {
                        BaseActivity baseActivity = baseActivity;
                        Utilities.yesNoMessage(baseActivity, baseActivity.getString(C6676OooO0o.o00Ooo("sodk_editor_permission_denied")), baseActivity.getString(C6676OooO0o.o00Ooo("sodk_editor_permission_google_why")), baseActivity.getString(C6676OooO0o.o00Ooo("sodk_editor_yes")), baseActivity.getString(C6676OooO0o.o00Ooo("sodk_editor_no")), new Runnable() {
                            public void run() {
                                AnonymousClass3 r0 = AnonymousClass3.this;
                                AppFile.checkCloudPermission(baseActivity, appFile, cloudPermissionChecked);
                            }
                        }, new Runnable() {
                            public void run() {
                                BaseActivity baseActivity = baseActivity;
                                Utilities.showMessageAndWait(baseActivity, baseActivity.getString(C6676OooO0o.o00Ooo("sodk_editor_permission_denied")), baseActivity.getString(C6676OooO0o.o00Ooo("sodk_editor_permission_google_final")), new Runnable() {
                                    public void run() {
                                        if (AppFile.k != null) {
                                            new Handler().post(new Runnable() {
                                                public void run() {
                                                    AppFile.k.a(false);
                                                    CloudPermissionChecked unused = AppFile.k = null;
                                                }
                                            });
                                        }
                                    }
                                });
                            }
                        });
                        return;
                    } else if (AppFile.k != null) {
                        handler = new Handler();
                        runnable = new Runnable() {
                            public void run() {
                                AppFile.k.a(false);
                                CloudPermissionChecked unused = AppFile.k = null;
                            }
                        };
                    } else {
                        return;
                    }
                } else if (AppFile.k != null) {
                    handler = new Handler();
                    runnable = new Runnable() {
                        public void run() {
                            AppFile.k.a(AppFile.l);
                            CloudPermissionChecked unused = AppFile.k = null;
                        }
                    };
                } else {
                    return;
                }
                handler.post(runnable);
            }
        });
        BaseActivity.setPermissionResultHandler(new BaseActivity.PermissionResultHandler() {
            public boolean handle(int i, String[] strArr, int[] iArr) {
                BaseActivity.setPermissionResultHandler((BaseActivity.PermissionResultHandler) null);
                if (i != 2) {
                    return false;
                }
                boolean unused = AppFile.l = false;
                if (iArr.length > 0 && iArr[0] == 0) {
                    boolean unused2 = AppFile.l = true;
                }
                return true;
            }
        });
        k = cloudPermissionChecked;
        String[] strArr = {"android.permission.GET_ACCOUNTS"};
        if (baseActivity instanceof oOOO0O0O.OooOO0.HISPj7KHQ7) {
            oOOO0O0O.OooOO0.HISPj7KHQ7 hISPj7KHQ7 = (oOOO0O0O.OooOO0.HISPj7KHQ7) baseActivity;
            FragmentActivity.HISPj7KHQ7(2);
        }
        baseActivity.requestPermissions(strArr, 2);
    }

    public static AppFile d(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        String[] split = str.split("\\|");
        AppFile a2 = a(Integer.parseInt(split[0]));
        if (a2 == null) {
            return null;
        }
        a2.c = c(split[1]);
        a2.g = c(split[2]);
        a2.f3684b = c(split[3]);
        a2.d = split[4].equals("TRUE");
        a2.e = Long.parseLong(split[5], 10);
        a2.f = Long.parseLong(split[6], 10);
        return a2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean i() {
        /*
            r0 = 1
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newSingleThreadExecutor()     // Catch:{ Exception -> 0x001f }
            com.artifex.sonui.AppFile$1 r2 = new com.artifex.sonui.AppFile$1     // Catch:{ Exception -> 0x001f }
            r2.<init>()     // Catch:{ Exception -> 0x001f }
            java.util.concurrent.Future r1 = r1.submit(r2)     // Catch:{ Exception -> 0x001f }
            r2 = 3000(0xbb8, float:4.204E-42)
            long r2 = (long) r2     // Catch:{ Exception -> 0x001f }
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ Exception -> 0x001f }
            java.lang.Object r2 = r1.get(r2, r4)     // Catch:{ Exception -> 0x001f }
            java.net.InetAddress r2 = (java.net.InetAddress) r2     // Catch:{ Exception -> 0x001f }
            r1.cancel(r0)     // Catch:{ Exception -> 0x001d }
            goto L_0x0024
        L_0x001d:
            r1 = move-exception
            goto L_0x0021
        L_0x001f:
            r1 = move-exception
            r2 = 0
        L_0x0021:
            r1.printStackTrace()
        L_0x0024:
            if (r2 == 0) goto L_0x002f
            java.lang.String r1 = ""
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x002f
            goto L_0x0030
        L_0x002f:
            r0 = 0
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.AppFile.i():boolean");
    }

    public abstract void Logout(LogoutListener logoutListener);

    public int a() {
        return this.a;
    }

    public int c(Context context) {
        return Utilities.colorForDocType(context, b());
    }

    public abstract AppFile child(String str);

    public abstract void copyFromRemote(Context context, AppFileListener appFileListener);

    public abstract void copyToRemote(Context context, AppFileListener appFileListener);

    public abstract void deleteFile(Context context, AppFileListener appFileListener);

    public abstract AppFile duplicate();

    public long e() {
        return this.e;
    }

    public abstract AppFile enumerateDir(EnumerateListener enumerateListener);

    public abstract void exists(ExistsListener existsListener);

    public long f() {
        return this.f;
    }

    public abstract AppFile fromString(String str);

    public String g() {
        return this.g;
    }

    public abstract String getDisplayPath();

    public abstract int getFolderResourceId();

    public boolean h() {
        return this.h;
    }

    public abstract boolean isCloud();

    public abstract boolean isSameAs(AppFile appFile);

    public int j() {
        return Utilities.iconForDocType(b());
    }

    public void k() {
        this.j.dismiss();
    }

    public abstract void rename(String str, Context context, AppFileListener appFileListener);

    public abstract boolean serviceAvailable();

    public abstract String toString();

    public static void d(Context context) {
        File[] listFiles = new File(a(context)).listFiles();
        if (listFiles != null) {
            for (File a2 : listFiles) {
                a(a2);
            }
        }
    }

    public static AppFile e(String str) {
        return d(str).fromString(str);
    }

    public static void f(String str) {
        Log.d("sonui", str);
    }

    public String b() {
        return this.f3684b;
    }

    public String c() {
        return this.c;
    }

    private static AppFile a(int i2) {
        AppFile bVar = i2 == 1 ? new b() : null;
        if (i2 == 2) {
            bVar = c.a();
        }
        if (i2 == 3) {
            bVar = c.b();
        }
        return i2 == 4 ? c.c() : bVar;
    }

    public static String b(String str) {
        if (str == null) {
            return "--null--";
        }
        if (str.isEmpty()) {
            return "--empty--";
        }
        try {
            return Base64.encodeToString(str.getBytes(C.UTF8_NAME), 0);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static String c(String str) {
        if (str.equals("--null--")) {
            return null;
        }
        if (str.equals("--empty--")) {
            return "";
        }
        try {
            return new String(Base64.decode(str, 0), C.UTF8_NAME);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public boolean d() {
        return this.d;
    }

    public static String a(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getExternalCacheDir());
        return C2371HISPj7KHQ7.OooO0oO(sb, File.separator, "cloud");
    }

    public boolean b(Context context) {
        return Utilities.isDocTypeSupported(context, b());
    }

    public String a(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(a(context));
        String str2 = File.separator;
        sb.append(str2);
        sb.append(UUID.randomUUID());
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    public static String a(AppFile appFile) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O("" + String.valueOf(appFile.a) + "|"), b(appFile.c), "|")), b(appFile.g), "|")), b(appFile.f3684b), "|")), appFile.d ? "TRUE" : "FALSE", "|"));
        OooOO0O.append(String.valueOf(appFile.e));
        OooOO0O.append("|");
        StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O(OooOO0O.toString());
        OooOO0O2.append(String.valueOf(appFile.f));
        OooOO0O2.append("|");
        return OooOO0O2.toString();
    }

    public static void a(Activity activity, final b bVar, final int i2) {
        activity.runOnUiThread(new Runnable() {
            public void run() {
                bVar.a(i2);
            }
        });
    }

    public void a(Context context, String str, c cVar) {
        a(context, str, cVar, 0, true);
    }

    public void a(Context context, String str, final c cVar, int i2, boolean z) {
        ProgressDialog progressDialog = new ProgressDialog(context, C6676OooO0o.o00o0O("sodk_dialog_style"));
        this.j = progressDialog;
        progressDialog.setMessage(str);
        this.j.setProgressStyle(i2);
        this.j.setCancelable(false);
        this.j.setProgressNumberFormat("");
        if (z) {
            ProgressDialog progressDialog2 = this.j;
            progressDialog2.setButton(-2, progressDialog2.getContext().getString(C6676OooO0o.o00Ooo("sodk_editor_cancel")), new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    cVar.a();
                }
            });
        }
        this.j.show();
        Button button = this.j.getButton(-2);
        button.setBackground((Drawable) null);
        button.setTextSize(16.0f);
    }

    private static void a(File file) {
        if (file.isDirectory()) {
            for (File a2 : file.listFiles()) {
                a(a2);
            }
        }
        file.delete();
    }

    public void a(String str) {
        this.c = str;
    }

    public static void a(Throwable th) {
        Log.e("sonui", Log.getStackTraceString(th));
    }
}
