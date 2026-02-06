package com.dropbox.core;

import com.fasterxml.jackson.core.JsonParseException;
import java.io.IOException;
import java.lang.reflect.Field;
import oOOO0O0O.o0O0o0O.C3826HISPj7KHQ7;
import oOOO0O0O.o0O0o0O.C3827OyIbF7L6XB;
import oOOO0O0O.o0O0o0O.C3830Wja3o2vx62;
import oOOO0O0O.o0O0o0O.OooO0OO;
import oOOO0O0O.o0O0o0OO.C3841Wja3o2vx62;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;
import oOOO0O0O.o0O0oo0O.C3944HISPj7KHQ7;

public final class n extends Exception {
    private final Object a;

    /* renamed from: b  reason: collision with root package name */
    private final String f4080b;
    private final OooO0OO c;

    public n(Object obj, String str, OooO0OO oooO0OO) {
        this.a = obj;
        this.f4080b = str;
        this.c = oooO0OO;
    }

    public static <T> n a(C3856eyd3OXAZgV eyd3oxazgv, C3841Wja3o2vx62 wja3o2vx62, String str) throws IOException, JsonParseException {
        String R7N8DF4OVS = C3827OyIbF7L6XB.R7N8DF4OVS(wja3o2vx62, "X-Dropbox-Request-Id");
        C3830Wja3o2vx62 wja3o2vx622 = (C3830Wja3o2vx62) new C3826HISPj7KHQ7(eyd3oxazgv).HISPj7KHQ7(wja3o2vx62.Wja3o2vx62());
        Object HISPj7KHQ7 = wja3o2vx622.HISPj7KHQ7();
        b((C3944HISPj7KHQ7) null, str, HISPj7KHQ7);
        a((C3944HISPj7KHQ7) null, str, HISPj7KHQ7);
        return new n(HISPj7KHQ7, R7N8DF4OVS, wja3o2vx622.Wja3o2vx62());
    }

    public String b() {
        return this.f4080b;
    }

    public OooO0OO c() {
        return this.c;
    }

    public static <T> void b(C3944HISPj7KHQ7 hISPj7KHQ7, String str, T t) {
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.a();
        }
    }

    public Object a() {
        return this.a;
    }

    public static void a(C3944HISPj7KHQ7 hISPj7KHQ7, String str, Object obj) {
        try {
            Object invoke = obj.getClass().getMethod("tag", (Class[]) null).invoke(obj, (Object[]) null);
            String str2 = invoke.toString().toLowerCase() + "value";
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getName().equalsIgnoreCase(str2)) {
                    field.setAccessible(true);
                    b(hISPj7KHQ7, str, field.get(obj));
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }
}
