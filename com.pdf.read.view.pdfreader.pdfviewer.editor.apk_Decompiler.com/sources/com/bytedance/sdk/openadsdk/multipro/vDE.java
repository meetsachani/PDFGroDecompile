package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.multipro.EM.Is;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

public class vDE {
    public static Boolean Is;

    public static boolean Eq() {
        Boolean bool = Is;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!Bm.eV()) {
            return false;
        }
        if (Is == null) {
            Is = Boolean.valueOf(Is.Is("sp_multi_info", "is_support_multi_process", false));
        }
        return Is.booleanValue();
    }

    public static void Is() {
        Boolean bool = Boolean.TRUE;
        Is = bool;
        Is.Is("sp_multi_info", "is_support_multi_process", bool);
    }

    public static void vDE() {
        Is = Boolean.FALSE;
        BinderPoolService.Is = true;
    }
}
