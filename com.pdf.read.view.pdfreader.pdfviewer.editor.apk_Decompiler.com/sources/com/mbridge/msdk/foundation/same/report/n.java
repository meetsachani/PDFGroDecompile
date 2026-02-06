package com.mbridge.msdk.foundation.same.report;

import com.mbridge.msdk.tracker.network.q;
import com.mbridge.msdk.tracker.network.toolbox.f;
import com.mbridge.msdk.tracker.network.v;
import com.mbridge.msdk.tracker.w;
import java.io.UnsupportedEncodingException;

public class n extends w {
    public v<String> a(q qVar) {
        String str;
        try {
            str = new String(qVar.f6021b, f.a(qVar.c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(qVar.f6021b);
        }
        return v.a(str, f.a(qVar));
    }
}
