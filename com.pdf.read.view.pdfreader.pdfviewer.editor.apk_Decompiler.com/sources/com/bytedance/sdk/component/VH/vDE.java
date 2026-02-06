package com.bytedance.sdk.component.VH;

import java.util.List;
import java.util.regex.Pattern;

public class vDE {
    public static boolean Is(List<String> list, String str) {
        if (list != null && !list.isEmpty()) {
            for (String matches : list) {
                try {
                    if (Pattern.matches(matches, str)) {
                        return true;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return false;
    }
}
