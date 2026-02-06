package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.openadsdk.core.uQ;
import java.util.ArrayList;
import java.util.List;

public class ID {
    public static void Is() {
        Context Is = uQ.Is();
        if (Is != null && sWS.EM()) {
            String packageName = Is.getPackageName();
            int i = Is.getApplicationInfo().targetSdkVersion;
            try {
                String[] strArr = Is.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    List<String> vDE = vDE();
                    for (String str : strArr) {
                        if (str != null) {
                            vDE.remove(str);
                        }
                    }
                    if (!vDE.isEmpty()) {
                        for (String next : vDE) {
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static List<String> vDE() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }
}
