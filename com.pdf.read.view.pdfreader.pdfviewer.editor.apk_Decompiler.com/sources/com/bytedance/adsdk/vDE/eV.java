package com.bytedance.adsdk.vDE;

import android.content.Context;
import android.os.Trace;
import com.bytedance.adsdk.vDE.EM.Da;
import com.bytedance.adsdk.vDE.EM.bTR;
import com.bytedance.adsdk.vDE.EM.rJU;
import com.bytedance.adsdk.vDE.EM.vDE;
import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class eV {
    private static int Da = 0;
    private static boolean EM = true;
    private static boolean Eq = true;
    public static boolean Is = false;
    private static volatile Da PLq = null;
    private static rJU VH = null;
    private static int bTR = 0;
    private static volatile bTR eAq = null;
    private static String[] eV = null;
    private static com.bytedance.adsdk.vDE.EM.eV nO = null;
    private static long[] rJU = null;
    private static boolean vDE = false;

    public static void Is(String str) {
        if (vDE) {
            int i = bTR;
            if (i == 20) {
                Da++;
                return;
            }
            eV[i] = str;
            rJU[i] = System.nanoTime();
            Trace.beginSection(str);
            bTR++;
        }
    }

    public static float vDE(String str) {
        int i = Da;
        if (i > 0) {
            Da = i - 1;
            return 0.0f;
        } else if (!vDE) {
            return 0.0f;
        } else {
            int i2 = bTR - 1;
            bTR = i2;
            if (i2 == -1) {
                throw new IllegalStateException("Can't end trace section. There are none.");
            } else if (str.equals(eV[i2])) {
                Trace.endSection();
                return ((float) (System.nanoTime() - rJU[bTR])) / 1000000.0f;
            } else {
                throw new IllegalStateException(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOOO0("Unbalanced trace call ", str, ". Expected "), eV[bTR], "."));
            }
        }
    }

    public static Da Is(Context context) {
        Da da;
        Da da2 = PLq;
        if (da2 != null) {
            return da2;
        }
        synchronized (Da.class) {
            try {
                da = PLq;
                if (da == null) {
                    bTR vDE2 = vDE(context);
                    rJU rju = VH;
                    if (rju == null) {
                        rju = new vDE();
                    }
                    da = new Da(vDE2, rju);
                    PLq = da;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return da;
    }

    public static boolean Is() {
        return EM;
    }

    public static bTR vDE(Context context) {
        bTR btr;
        if (!Eq) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        bTR btr2 = eAq;
        if (btr2 != null) {
            return btr2;
        }
        synchronized (bTR.class) {
            try {
                btr = eAq;
                if (btr == null) {
                    com.bytedance.adsdk.vDE.EM.eV eVVar = nO;
                    if (eVVar == null) {
                        eVVar = new com.bytedance.adsdk.vDE.EM.eV() {
                            public File Is() {
                                return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                            }
                        };
                    }
                    btr = new bTR(eVVar);
                    eAq = btr;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return btr;
    }
}
