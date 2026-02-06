package com.bytedance.adsdk.ugeno.EM;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class nO {
    private static Map<String, bTR> Is = new HashMap();

    public static void Is(List<bTR> list) {
        if (list != null && list.size() > 0) {
            for (bTR next : list) {
                if (next != null) {
                    Is.put(next.Is(), next);
                }
            }
        }
    }

    public static bTR Is(String str) {
        return Is.get(str);
    }
}
