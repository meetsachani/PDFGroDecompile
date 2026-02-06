package com.mbridge.msdk.preload;

import java.util.Map;

public class a {
    public void a(Map<String, Object> map) {
    }

    public void b(Map<String, Object> map) {
    }

    public void a(Map<String, Object> map, int i) {
        Class<com.mbridge.msdk.mbnative.service.a> cls = com.mbridge.msdk.mbnative.service.a.class;
        try {
            cls.getMethod("preload", new Class[]{Map.class, Integer.TYPE}).invoke(cls.newInstance(), new Object[]{map, Integer.valueOf(i)});
        } catch (Exception unused) {
        }
    }
}
