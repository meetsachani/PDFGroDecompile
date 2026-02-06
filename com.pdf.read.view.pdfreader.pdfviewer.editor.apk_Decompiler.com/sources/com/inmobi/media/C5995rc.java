package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.rc  reason: case insensitive filesystem */
public final class C5995rc {
    public final S0 a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4564b;
    public final String c;
    public final String d;
    public String e;

    public C5995rc(S0 s0, String str, String str2, String str3) {
        C8255OooO0o0.OooOOO0(str3, "markupType");
        this.a = s0;
        this.f4564b = str;
        this.c = str2;
        this.d = str3;
    }

    public final LinkedHashMap a() {
        String m;
        String q;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        S0 s0 = this.a;
        if (!(s0 == null || (q = s0.a.q()) == null)) {
            linkedHashMap.put("adType", q);
        }
        S0 s02 = this.a;
        if (s02 != null) {
            linkedHashMap.put("plId", Long.valueOf(s02.a.I().l()));
        }
        S0 s03 = this.a;
        if (!(s03 == null || (m = s03.a.I().m()) == null)) {
            linkedHashMap.put("plType", m);
        }
        S0 s04 = this.a;
        if (s04 != null) {
            C6067x0 y = s04.a.y();
            Boolean o = y != null ? y.o() : null;
            if (o != null) {
                linkedHashMap.put("isRewarded", o);
            }
        }
        String str = this.c;
        if (str != null) {
            linkedHashMap.put("creativeId", str);
        }
        String str2 = this.f4564b;
        if (str2 != null) {
            linkedHashMap.put("creativeType", str2);
        }
        linkedHashMap.put("markupType", this.d);
        String str3 = this.e;
        if (str3 != null) {
            linkedHashMap.put("trigger", str3);
            S0 s05 = this.a;
            if (s05 != null && s05.a().length() > 0) {
                linkedHashMap.put("metadataBlob", this.a.a());
            }
            return linkedHashMap;
        }
        C8255OooO0o0.Ooooo00("triggerSource");
        throw null;
    }

    public final void b() {
        C6009sc scVar;
        AtomicBoolean atomicBoolean;
        S0 s0 = this.a;
        if (s0 == null || (scVar = s0.f4419b) == null || (atomicBoolean = scVar.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", E3.q());
            a().put(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2180);
            LinkedHashMap a2 = a();
            C5862ic icVar = C5862ic.a;
            C5862ic.b("AdImpressionSuccessful", a2, C5922mc.SDK);
        }
    }

    public final void c() {
        C6009sc scVar;
        AtomicBoolean atomicBoolean;
        S0 s0 = this.a;
        if (s0 == null || (scVar = s0.f4419b) == null || (atomicBoolean = scVar.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", E3.q());
            a().put(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2177);
            LinkedHashMap a2 = a();
            C5862ic icVar = C5862ic.a;
            C5862ic.b("AdImpressionSuccessful", a2, C5922mc.SDK);
        }
    }

    public final void d() {
        C6009sc scVar;
        AtomicBoolean atomicBoolean;
        S0 s0 = this.a;
        if (s0 == null || (scVar = s0.f4419b) == null || (atomicBoolean = scVar.a) == null || !atomicBoolean.getAndSet(true)) {
            a().put("networkType", E3.q());
            a().put(IronSourceConstants.EVENTS_ERROR_CODE, (short) 0);
            LinkedHashMap a2 = a();
            C5862ic icVar = C5862ic.a;
            C5862ic.b("AdImpressionSuccessful", a2, C5922mc.SDK);
        }
    }
}
