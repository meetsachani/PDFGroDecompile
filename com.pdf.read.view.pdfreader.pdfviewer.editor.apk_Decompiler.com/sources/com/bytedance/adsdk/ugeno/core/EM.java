package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EM {
    private static Map<String, vDE> Is = new HashMap();

    public static void Is(List<vDE> list) {
        if (list != null && list.size() > 0) {
            for (vDE next : list) {
                if (next != null) {
                    Is.put(next.Is(), next);
                }
            }
        }
    }

    public static vDE Is(String str) {
        return Is.get(str);
    }
}
