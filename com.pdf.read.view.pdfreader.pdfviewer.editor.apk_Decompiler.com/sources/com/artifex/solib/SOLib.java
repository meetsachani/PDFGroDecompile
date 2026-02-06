package com.artifex.solib;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class SOLib extends k {

    /* renamed from: b  reason: collision with root package name */
    private static SOLib f3650b;
    private static SOSecureFS f = null;
    private Activity c;
    private Thread d;
    private Thread e;
    private long internal;

    static {
        Log.w("SOLib", "loading shared library");
        System.loadLibrary("so");
    }

    private SOLib(Activity activity) {
        String str;
        try {
            SOSecureFS sOSecureFS = f;
            if (sOSecureFS != null) {
                initSecureFS(sOSecureFS);
                preInitLib();
                g();
                this.c = activity;
                String language = Locale.getDefault().getLanguage();
                String country = Locale.getDefault().getCountry();
                if (country != null && !country.isEmpty()) {
                    language = C0810OooO0o.OooO0oo(language, "-", country);
                }
                long initLib = initLib(language);
                this.internal = initLib;
                if (initLib != 0) {
                    String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(a.c((Context) activity), "/tmp/");
                    if (a.b(OyIbF7L6XB)) {
                        a.d(OyIbF7L6XB);
                    }
                    a.c(OyIbF7L6XB);
                    if (setTempPath(OyIbF7L6XB) != 0) {
                        throw new IllegalArgumentException("SOLib error in setTempPath");
                    } else if (installFonts("/system/fonts/") != 0) {
                        throw new IllegalArgumentException("SOLib error in installFonts");
                    }
                } else {
                    throw new NullPointerException("SOLib initialisation failed");
                }
            } else {
                throw new ClassNotFoundException();
            }
        } catch (ExceptionInInitializerError unused) {
            str = "SOLib() experienced unexpected exception [ExceptionInInitializerError]";
            Log.e("SOLib", str);
        } catch (LinkageError unused2) {
            str = "SOLib() experienced unexpected exception [LinkageError]";
            Log.e("SOLib", str);
        } catch (SecurityException unused3) {
            str = "SOLib() experienced unexpected exception [SecurityException]";
            Log.e("SOLib", str);
        } catch (ClassNotFoundException unused4) {
            Log.i("SOLib", "SecureFS implementation unavailable");
        }
    }

    public static j e() {
        return k.a;
    }

    public static SOSecureFS f() {
        return f;
    }

    private native void finLib();

    private void g() {
        AnonymousClass2 r0 = new Thread() {
            public void run() {
                SOLib.this.logStdout();
            }
        };
        this.d = r0;
        r0.start();
        AnonymousClass3 r02 = new Thread() {
            public void run() {
                SOLib.this.logStderr();
            }
        };
        this.e = r02;
        r02.start();
    }

    private void h() {
        stopLoggingOutputInternal();
        try {
            Thread thread = this.d;
            if (thread != null) {
                thread.join();
            }
            Thread thread2 = this.e;
            if (thread2 != null) {
                thread2.join();
            }
        } catch (InterruptedException unused) {
        }
    }

    private native long initLib(String str);

    /* access modifiers changed from: private */
    public native void logStderr();

    /* access modifiers changed from: private */
    public native void logStdout();

    private native void preInitLib();

    private native int setTempPath(String str);

    private native void stopLoggingOutputInternal();

    public SOBitmap a(int i, int i2) {
        return new SOBitmap(i, i2);
    }

    public native void finSecureFS();

    public void finalize() throws Throwable {
        try {
            finSecureFS();
            finLib();
            h();
        } finally {
            super.finalize();
        }
    }

    public native String[] getFormulae(String str);

    public native String[] getFormulaeCategories();

    public native String[] getVersionInfo();

    public native void initSecureFS(SOSecureFS sOSecureFS);

    public native int installFonts(String str);

    public native boolean isAnimationEnabled();

    public native boolean isDocTypeDoc(String str);

    public native boolean isDocTypeExcel(String str);

    public native boolean isDocTypeOther(String str);

    public native boolean isDocTypePowerPoint(String str);

    public native boolean isTrackChangesEnabled();

    public native SODoc openDocumentInternal(String str, SODocLoadListenerInternal sODocLoadListenerInternal);

    public native void setTrackChangesEnabled(boolean z);

    public SODoc a(String str, final l lVar, Context context) {
        AnonymousClass1 r3 = new SODocLoadListenerInternal() {
            /* access modifiers changed from: private */
            public SODoc c = null;

            public void error(final int i, final int i2) {
                SOLib.a((Runnable) new Runnable() {
                    public void run() {
                        lVar.a(i, i2);
                    }
                });
            }

            public void onLayoutCompleted() {
                SOLib.a((Runnable) new Runnable() {
                    public void run() {
                        lVar.b();
                    }
                });
            }

            public void onSelectionChanged(final int i, final int i2) {
                SOLib.a((Runnable) new Runnable() {
                    public void run() {
                        AnonymousClass1.this.c.d(i);
                        AnonymousClass1.this.c.e(i2);
                        lVar.b(i, i2);
                    }
                });
            }

            public void progress(final int i, final boolean z) {
                SOLib.a((Runnable) new Runnable() {
                    public void run() {
                        if (AnonymousClass1.this.c != null) {
                            AnonymousClass1.this.c.c(i);
                        }
                        lVar.a(i);
                        if (z) {
                            lVar.a();
                        }
                    }
                });
            }

            public void a(SODoc sODoc) {
                this.c = sODoc;
            }
        };
        SODoc openDocumentInternal = openDocumentInternal(str, r3);
        r3.a(openDocumentInternal);
        return openDocumentInternal;
    }

    public static SOLib a(Activity activity) {
        SOLib sOLib;
        synchronized (SOLib.class) {
            try {
                if (f3650b == null) {
                    Log.w("SOLib", "creating new SOLib");
                    f3650b = new SOLib(activity);
                    if (k.a == null) {
                        k.a((Context) activity);
                    }
                }
                sOLib = f3650b;
            } catch (Throwable th) {
                Class<SOLib> cls = SOLib.class;
                throw th;
            }
        }
        return sOLib;
    }

    public static final void a(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }
}
