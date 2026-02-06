package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.hp;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class cs extends cz {
    /* renamed from: ﻐ  reason: contains not printable characters */
    public static Field m2475(List<Object> list) {
        Class cls = Class.class;
        if (list.get(0) instanceof Class) {
            Class cls2 = (Class) cz.m2562(list, 0, cls);
            if (list.get(1) instanceof Class) {
                return hr.m3249().m3251().m3219(cls2, (Class) cz.m2562(list, 1, cls));
            }
            return hr.m3249().m3251().m3220(cls2, (hp) cz.m2562(list, 1, hp.class));
        }
        Object r0 = cz.m2562(list, 0, Object.class);
        return hr.m3249().m3251().m3219((Class) r0.getClass(), (Class) cz.m2562(list, 1, cls));
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static List<Field> m2476(List<Object> list) {
        boolean z = false;
        if (!(list.get(0) instanceof Class)) {
            Object r1 = cz.m2562(list, 0, Object.class);
            if (list.size() > 1) {
                z = ((Boolean) cz.m2562(list, 1, Boolean.class)).booleanValue();
            }
            hr.m3249().m3251();
            Field[] r4 = ho.m3218(r1.getClass(), z, -1, (List<String>) null);
            if (r4 != null) {
                return Arrays.asList(r4);
            }
        } else if (list.size() > 1) {
            return hr.m3249().m3251().m3222((Class) cz.m2562(list, 0, Class.class), (hp) cz.m2562(list, 1, hp.class));
        }
        return new ArrayList();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static Field m2477(List<Object> list) {
        return hr.m3249().m3251().m3220((Class) cz.m2562(list, 0, Class.class), (hp) cz.m2562(list, 1, hp.class));
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static Field m2478(List<Object> list) {
        return hr.m3249().m3251().m3221((Class) cz.m2562(list, 0, Class.class), (String) cz.m2562(list, 1, String.class));
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static hp.e m2474() {
        hr.m3249().m3251();
        return ho.m3216();
    }
}
