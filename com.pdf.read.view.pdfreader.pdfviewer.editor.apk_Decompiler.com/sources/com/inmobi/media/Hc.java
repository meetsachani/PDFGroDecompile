package com.inmobi.media;

import java.util.HashMap;
import java.util.LinkedHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Hc {
    public final byte a;

    /* renamed from: b  reason: collision with root package name */
    public HashMap f4360b = new LinkedHashMap();

    public Hc(byte b2) {
        this.a = b2;
    }

    public final Object a(String str, Class cls) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(cls, "classType");
        Object obj = this.f4360b.get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }
}
