package oOOO0O0O.o0Oo0Oo;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooOOOo  reason: case insensitive filesystem */
public abstract class C4632OooOOOo {
    private static final Object lock = new Object();
    private static int logLevel = 0;
    private static boolean logStackTraces = true;
    private static OooOOOO logger = OooOOOO.OooOOo;

    public static void BsUTWEAMAI(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel <= 1) {
                    ((C4456OooO0O0) logger).getClass();
                    Log.i(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void DxDJysLV5r(String str, String str2, Throwable th) {
        eyd3OXAZgV(str, HISPj7KHQ7(str2, th));
    }

    public static String HISPj7KHQ7(String str, Throwable th) {
        String str2;
        synchronized (lock) {
            if (th == null) {
                try {
                    str2 = null;
                } catch (Throwable th2) {
                    while (true) {
                        throw th2;
                    }
                }
            } else {
                Throwable th3 = th;
                while (true) {
                    if (th3 == null) {
                        str2 = !logStackTraces ? th.getMessage() : Log.getStackTraceString(th).trim().replace("\t", "    ");
                    } else if (th3 instanceof UnknownHostException) {
                        str2 = "UnknownHostException (no network)";
                        break;
                    } else {
                        th3 = th3.getCause();
                    }
                }
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "\n  ");
        OooOO0o.append(str2.replace("\n", "\n  "));
        OooOO0o.append(10);
        return OooOO0o.toString();
    }

    public static void R7N8DF4OVS(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel <= 2) {
                    ((C4456OooO0O0) logger).getClass();
                    Log.w(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void Wja3o2vx62(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel == 0) {
                    ((C4456OooO0O0) logger).getClass();
                    Log.d(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void cWbN6pumKk(String str, String str2, Throwable th) {
        R7N8DF4OVS(str, HISPj7KHQ7(str2, th));
    }

    public static void eyd3OXAZgV(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel <= 3) {
                    ((C4456OooO0O0) logger).getClass();
                    Log.e(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
