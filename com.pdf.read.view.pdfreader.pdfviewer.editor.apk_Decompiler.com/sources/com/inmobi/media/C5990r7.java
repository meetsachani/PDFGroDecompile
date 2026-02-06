package com.inmobi.media;

import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.r7  reason: case insensitive filesystem */
public final class C5990r7 implements Aa {
    public final /* synthetic */ C6018t7 a;

    public C5990r7(C6018t7 t7Var) {
        this.a = t7Var;
    }

    public final void a(String str) {
        C8255OooO0o0.OooOOO0(str, "triggerApi");
        HashMap hashMap = new HashMap();
        hashMap.put("creativeId", this.a.getCreativeId());
        hashMap.put("trigger", str);
        hashMap.put("impressionId", this.a.getImpressionId());
        hashMap.put("adType", "native");
        C5862ic icVar = C5862ic.a;
        C5862ic.b("BlockAutoRedirection", hashMap, C5922mc.SDK);
    }

    public final boolean d() {
        return true;
    }

    public final long getViewTouchTimestamp() {
        return -1;
    }
}
