package com.bytedance.sdk.component.utils;

import java.util.List;

public class vZ {
    public static boolean Is(List<?> list) {
        return list == null || list.size() == 0;
    }

    public static boolean vDE(List<?> list) {
        return !Is(list);
    }
}
