package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.ironsource.m5;
import com.ironsource.mediationsdk.d;
import java.util.Map;

public class aW {
    public static void Is(feP fep, Double d) {
        if (fep != null && fep.XLR() != null) {
            Map<String, Object> XLR = fep.XLR();
            try {
                Object obj = fep.XLR().get(TTAdConstant.SDK_BIDDING_TYPE);
                if (obj == null) {
                    return;
                }
                if (Integer.parseInt(obj.toString()) == 2) {
                    String str = (String) XLR.get(m5.A);
                    if (!TextUtils.isEmpty(str)) {
                        if (d != null) {
                            str = str.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d));
                        }
                        uQ.Eq().Is(str);
                    }
                }
            } catch (Throwable unused) {
                ySz.Eq("report Win error", new Object[0]);
            }
        }
    }

    public static void Is(feP fep, Double d, String str, String str2) {
        if (fep != null && fep.XLR() != null) {
            Map<String, Object> XLR = fep.XLR();
            try {
                Object obj = fep.XLR().get(TTAdConstant.SDK_BIDDING_TYPE);
                if (obj == null) {
                    return;
                }
                if (Integer.parseInt(obj.toString()) == 2) {
                    String str3 = (String) XLR.get(m5.z);
                    if (!TextUtils.isEmpty(str3)) {
                        if (d != null) {
                            str3 = str3.replace(d.n, String.valueOf(d));
                        }
                        if (str != null) {
                            str3 = str3.replace(d.l, str);
                        }
                        if (str2 != null) {
                            str3 = str3.replace("${AUCTION_WINNER}", str2);
                        }
                        uQ.Eq().Is(str3);
                    }
                }
            } catch (Throwable unused) {
                ySz.Eq("report Loss error", new Object[0]);
            }
        }
    }
}
