package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.y3  reason: case insensitive filesystem */
public abstract class C6084y3 {
    public static final HashMap a = new HashMap();

    public static Config a(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "type");
        String b2 = b(str, str2);
        HashMap hashMap = a;
        Object obj = hashMap.get(b2);
        if (obj == null) {
            Config.Companion.getClass();
            obj = C2.a(str2, str);
            hashMap.put(b2, obj);
        }
        return (Config) obj;
    }

    public static String b(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "type");
        return str + '-' + str2;
    }
}
