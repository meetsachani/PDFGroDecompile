package com.bytedance.adsdk.vDE.EM;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.eAq;
import com.ironsource.dc;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

public class Da {
    private final bTR Is;
    private final rJU vDE;

    public Da(bTR btr, rJU rju) {
        this.Is = btr;
        this.vDE = rju;
    }

    private eAq<bTR> Eq(Context context, String str, String str2) {
        EM em = null;
        try {
            em = this.vDE.Is(str);
            if (em.Is()) {
                eAq<bTR> Is2 = Is(context, str, em.vDE(), em.Eq(), str2);
                Is2.Is();
                try {
                    em.close();
                } catch (IOException unused) {
                }
                return Is2;
            }
            eAq<bTR> eaq = new eAq<>((Throwable) new IllegalArgumentException(em.EM()));
            try {
                em.close();
            } catch (IOException unused2) {
            }
            return eaq;
        } catch (Exception e) {
            eAq<bTR> eaq2 = new eAq<>((Throwable) e);
            if (em != null) {
                try {
                    em.close();
                } catch (IOException unused3) {
                }
            }
            return eaq2;
        } catch (Throwable th) {
            if (em != null) {
                try {
                    em.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    private bTR vDE(Context context, String str, String str2) {
        bTR btr;
        Pair<Eq, InputStream> Is2;
        if (str2 == null || (btr = this.Is) == null || (Is2 = btr.Is(str)) == null) {
            return null;
        }
        Eq eq = (Eq) Is2.first;
        InputStream inputStream = (InputStream) Is2.second;
        eAq<bTR> Is3 = eq == Eq.ZIP ? com.bytedance.adsdk.vDE.Da.Is(context, new ZipInputStream(inputStream), str2) : com.bytedance.adsdk.vDE.Da.vDE(inputStream, str2);
        if (Is3.Is() != null) {
            return Is3.Is();
        }
        return null;
    }

    public eAq<bTR> Is(Context context, String str, String str2) {
        bTR vDE2 = vDE(context, str, str2);
        if (vDE2 != null) {
            return new eAq<>(vDE2);
        }
        return Eq(context, str, str2);
    }

    private eAq<bTR> Is(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        eAq<bTR> eaq;
        Eq eq;
        bTR btr;
        if (str2 == null) {
            str2 = dc.L;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            Eq eq2 = Eq.ZIP;
            eaq = Is(context, str, inputStream, str3);
            eq = eq2;
        } else {
            eq = Eq.JSON;
            eaq = Is(str, inputStream, str3);
        }
        if (!(str3 == null || eaq.Is() == null || (btr = this.Is) == null)) {
            btr.Is(str, eq);
        }
        return eaq;
    }

    private eAq<bTR> Is(Context context, String str, InputStream inputStream, String str2) throws IOException {
        bTR btr;
        if (str2 == null || (btr = this.Is) == null) {
            return com.bytedance.adsdk.vDE.Da.Is(context, new ZipInputStream(inputStream), (String) null);
        }
        return com.bytedance.adsdk.vDE.Da.Is(context, new ZipInputStream(new FileInputStream(btr.Is(str, inputStream, Eq.ZIP))), str);
    }

    private eAq<bTR> Is(String str, InputStream inputStream, String str2) throws IOException {
        bTR btr;
        if (str2 == null || (btr = this.Is) == null) {
            return com.bytedance.adsdk.vDE.Da.vDE(inputStream, (String) null);
        }
        return com.bytedance.adsdk.vDE.Da.vDE((InputStream) new FileInputStream(btr.Is(str, inputStream, Eq.JSON).getAbsolutePath()), str);
    }
}
