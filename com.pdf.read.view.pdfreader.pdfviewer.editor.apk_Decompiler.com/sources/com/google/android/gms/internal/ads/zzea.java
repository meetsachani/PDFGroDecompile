package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.net.UnknownHostException;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzea {
    private static final Object zza = new Object();

    public static String zza(String str, @Nullable Throwable th) {
        String str2;
        if (th != null) {
            synchronized (zza) {
                Throwable th2 = th;
                while (true) {
                    if (th2 == null) {
                        str2 = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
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
                }
            }
        } else {
            str2 = null;
        }
        return !TextUtils.isEmpty(str2) ? C3038OoooO.OooO0o(str, "\n  ", str2.replace("\n", "\n  "), "\n") : str;
    }

    public static void zzb(String str, String str2) {
        synchronized (zza) {
            Log.d(str, zza(str2, (Throwable) null));
        }
    }

    public static void zzc(String str, String str2) {
        synchronized (zza) {
            Log.e(str, zza(str2, (Throwable) null));
        }
    }

    public static void zzd(String str, String str2, @Nullable Throwable th) {
        synchronized (zza) {
            Log.e(str, zza(str2, th));
        }
    }

    public static void zze(String str, String str2) {
        synchronized (zza) {
            Log.i(str, zza(str2, (Throwable) null));
        }
    }

    public static void zzf(String str, String str2) {
        synchronized (zza) {
            Log.w(str, zza(str2, (Throwable) null));
        }
    }

    public static void zzg(String str, String str2, @Nullable Throwable th) {
        synchronized (zza) {
            Log.w(str, zza(str2, th));
        }
    }
}
