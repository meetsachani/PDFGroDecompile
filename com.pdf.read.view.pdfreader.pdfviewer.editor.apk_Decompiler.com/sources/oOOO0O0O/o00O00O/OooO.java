package oOOO0O0O.o00O00O;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class OooO {
    private static final Object lock = new Object();
    private static int logLevel = 0;
    private static boolean logStackTraces = true;
    private static C1911OooO0oo logger = C1911OooO0oo.OyIbF7L6XB;

    public static void BsUTWEAMAI(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel <= 1) {
                    ((C1303OooOO0o) logger).getClass();
                    Log.i(str, HISPj7KHQ7(str2, (Throwable) null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void DxDJysLV5r(String str, String str2, Throwable th) {
        synchronized (lock) {
            try {
                if (logLevel <= 3) {
                    ((C1303OooOO0o) logger).getClass();
                    Log.e(str, HISPj7KHQ7(str2, th));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String HISPj7KHQ7(String str, Throwable th) {
        String str2;
        if (th == null) {
            str2 = null;
        } else {
            synchronized (lock) {
                Throwable th2 = th;
                while (true) {
                    if (th2 != null) {
                        try {
                            if (th2 instanceof UnknownHostException) {
                                str2 = "UnknownHostException (no network)";
                                break;
                            }
                            th2 = th2.getCause();
                        } catch (Throwable th3) {
                            while (true) {
                                throw th3;
                            }
                        }
                    } else {
                        str2 = !logStackTraces ? th.getMessage() : Log.getStackTraceString(th).trim().replace("\t", "    ");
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
                    ((C1303OooOO0o) logger).getClass();
                    Log.w(str, HISPj7KHQ7(str2, (Throwable) null));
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
                    ((C1303OooOO0o) logger).getClass();
                    Log.d(str, HISPj7KHQ7(str2, (Throwable) null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void cWbN6pumKk(String str, String str2, Throwable th) {
        synchronized (lock) {
            try {
                if (logLevel <= 2) {
                    ((C1303OooOO0o) logger).getClass();
                    Log.w(str, HISPj7KHQ7(str2, th));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void eyd3OXAZgV(String str, String str2) {
        synchronized (lock) {
            try {
                if (logLevel <= 3) {
                    ((C1303OooOO0o) logger).getClass();
                    Log.e(str, HISPj7KHQ7(str2, (Throwable) null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
