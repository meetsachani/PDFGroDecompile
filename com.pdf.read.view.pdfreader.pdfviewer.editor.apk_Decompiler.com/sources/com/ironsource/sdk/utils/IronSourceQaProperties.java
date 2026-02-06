package com.ironsource.sdk.utils;

import java.util.HashMap;
import java.util.Map;

public class IronSourceQaProperties {
    private static IronSourceQaProperties a;

    /* renamed from: b  reason: collision with root package name */
    private static Map<String, String> f5218b = new HashMap();

    private IronSourceQaProperties() {
    }

    public static IronSourceQaProperties getInstance() {
        if (a == null) {
            a = new IronSourceQaProperties();
        }
        return a;
    }

    public static boolean isInitialized() {
        return a != null;
    }

    public Map<String, String> getParameters() {
        return f5218b;
    }

    public void setQaParameter(String str, String str2) {
        if (str != null && str2 != null) {
            f5218b.put(str, str2);
        }
    }
}
