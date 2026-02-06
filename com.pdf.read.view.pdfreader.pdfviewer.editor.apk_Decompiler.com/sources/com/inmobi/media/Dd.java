package com.inmobi.media;

import android.webkit.WebResourceResponse;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URLDecoder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

public abstract class Dd {
    public static WebResourceResponse a(String str, C5810f5 f5Var) {
        String str2;
        C8255OooO0o0.OooOOO0(str, "urlRaw");
        if (f5Var != null) {
            ((C5825g5) f5Var).c("IMResourceCacheManager", C5820g0.a("shouldInterceptRequest ", str));
        }
        try {
            str2 = URLDecoder.decode(OooOO0.o0000ooO(str).toString(), C.UTF8_NAME);
        } catch (Exception unused) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        if (OooOO0.o0Oo0oo(str2, "inmobicache=true", false)) {
            return Fd.a.a(str2, f5Var);
        }
        if (f5Var != null) {
            ((C5825g5) f5Var).a("IMResourceCacheManager", "Cache is not enabled for URL: ".concat(str2));
        }
        return null;
    }
}
