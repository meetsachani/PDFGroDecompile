package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class bb {
    /* access modifiers changed from: private */

    /* renamed from: ﾇ  reason: contains not printable characters */
    public Map<String, ba> f738 = new HashMap();

    public interface e extends p {
    }

    public bb() {
        new Handler(Looper.getMainLooper());
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ ba m968(bb bbVar, String str) {
        Map<String, ba> map = bbVar.f738;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m970(String str) {
        Map<String, ba> map = this.f738;
        ba baVar = map != null ? map.get(str) : null;
        if (baVar != null) {
            return baVar.m962();
        }
        return null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final synchronized boolean m971() {
        Iterator it2 = new ArrayList(this.f738.values()).iterator();
        while (it2.hasNext()) {
            if (((ba) it2.next()).m961()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m972(String str) {
        this.f738.put(str, new ba(str));
    }
}
