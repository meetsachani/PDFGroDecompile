package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.Da;
import com.ironsource.d9;

public class rJU {
    public static String Is(String str) {
        if (!sWS.EM() || TextUtils.isEmpty(str)) {
            return str;
        }
        Da da = new Da(VH.vDE().sWS());
        StringBuilder sb = new StringBuilder(str);
        for (String contains : da.vDE()) {
            if (sb.toString().contains(contains)) {
                if (sb.toString().contains("?")) {
                    sb.append(d9.i.c);
                    sb.append(da.Is());
                } else {
                    sb.append("?");
                    sb.append(da.Is());
                }
            }
        }
        return sb.toString();
    }
}
