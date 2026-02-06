package oOOO0O0O.o00OoO0o;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import oOOO0O0O.o000O00O.OooO0O0;

public abstract class OyIbF7L6XB {
    private static final String CUR_PROFILES_BASE_DIR = "/data/misc/profiles/cur/0/";
    private static final String PROFILE_FILE_NAME = "primary.prof";
    private static final String PROFILE_INSTALLED_CACHE_FILE_NAME = "profileInstalled";
    private static final String REF_PROFILES_BASE_DIR = "/data/misc/profiles/ref/";
    private static final Object SYNC_OBJ = new Object();
    private static final String TAG = "ProfileVerifier";
    private static SJowARcXwM sCompilationStatus = null;
    private static final OooO0O0 sFuture = new Object();

    public static long HISPj7KHQ7(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? R7N8DF4OVS.HISPj7KHQ7(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static SJowARcXwM Wja3o2vx62(boolean z, boolean z2, boolean z3, int i) {
        SJowARcXwM sJowARcXwM = new SJowARcXwM(z, z2, z3);
        sCompilationStatus = sJowARcXwM;
        sFuture.set(sJowARcXwM);
        return sCompilationStatus;
    }

    public static void eyd3OXAZgV(Context context, boolean z) {
        boolean z2;
        cWbN6pumKk cwbn6pumkk;
        cWbN6pumKk cwbn6pumkk2;
        AssetFileDescriptor openFd;
        Throwable th;
        if (z || sCompilationStatus == null) {
            synchronized (SYNC_OBJ) {
                if (!z) {
                    if (sCompilationStatus != null) {
                        return;
                    }
                }
                int i = 0;
                try {
                    openFd = context.getAssets().openFd("dexopt/baseline.prof");
                    z2 = openFd.getLength() > 0;
                    openFd.close();
                } catch (IOException unused) {
                    z2 = false;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                if (Build.VERSION.SDK_INT == 30) {
                    Wja3o2vx62(false, false, z2, 262144);
                    return;
                }
                File file = new File(new File(REF_PROFILES_BASE_DIR, context.getPackageName()), PROFILE_FILE_NAME);
                long length = file.length();
                boolean z3 = file.exists() && length > 0;
                File file2 = new File(new File(CUR_PROFILES_BASE_DIR, context.getPackageName()), PROFILE_FILE_NAME);
                long length2 = file2.length();
                boolean z4 = file2.exists() && length2 > 0;
                try {
                    long HISPj7KHQ7 = HISPj7KHQ7(context);
                    File file3 = new File(context.getFilesDir(), PROFILE_INSTALLED_CACHE_FILE_NAME);
                    if (file3.exists()) {
                        try {
                            cwbn6pumkk = cWbN6pumKk.HISPj7KHQ7(file3);
                        } catch (IOException unused2) {
                            Wja3o2vx62(z3, z4, z2, 131072);
                            return;
                        }
                    } else {
                        cwbn6pumkk = null;
                    }
                    if (cwbn6pumkk != null && cwbn6pumkk.eyd3OXAZgV == HISPj7KHQ7) {
                        int i2 = cwbn6pumkk.Wja3o2vx62;
                        if (i2 != 2) {
                            i = i2;
                            if (z && z4 && i != 1) {
                                i = 2;
                            }
                            if (cwbn6pumkk != null && cwbn6pumkk.Wja3o2vx62 == 2 && i == 1 && length < cwbn6pumkk.DxDJysLV5r) {
                                i = 3;
                            }
                            cwbn6pumkk2 = new cWbN6pumKk(1, i, HISPj7KHQ7, length2);
                            if (cwbn6pumkk == null || !cwbn6pumkk.equals(cwbn6pumkk2)) {
                                cwbn6pumkk2.Wja3o2vx62(file3);
                            }
                            Wja3o2vx62(z3, z4, z2, i);
                            return;
                        }
                    }
                    if (!z2) {
                        i = 327680;
                    } else if (z3) {
                        i = 1;
                    } else if (z4) {
                        i = 2;
                    }
                    i = 2;
                    i = 3;
                    cwbn6pumkk2 = new cWbN6pumKk(1, i, HISPj7KHQ7, length2);
                    try {
                        cwbn6pumkk2.Wja3o2vx62(file3);
                    } catch (IOException unused3) {
                        i = 196608;
                    }
                    Wja3o2vx62(z3, z4, z2, i);
                    return;
                } catch (PackageManager.NameNotFoundException unused4) {
                    Wja3o2vx62(z3, z4, z2, 65536);
                    return;
                }
            }
        } else {
            return;
        }
        throw th;
    }
}
